package com.byted.dlna.source.impl;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.NetworkUtil;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.TimeUtils;
import com.byted.cast.common.Utils;
import com.byted.cast.common.api.ICastSource;
import com.byted.cast.common.api.IGetDeviceInfoListener;
import com.byted.cast.common.api.IResultListener;
import com.byted.cast.common.api.PlayerInfo;
import com.byted.cast.common.bean.DanmakuBean;
import com.byted.cast.common.bean.DeviceInfo;
import com.byted.cast.common.bean.DramaBean;
import com.byted.cast.common.bean.ErrorInfo;
import com.byted.cast.common.bean.MediaAssetBean;
import com.byted.cast.common.bean.MediaInfo;
import com.byted.cast.common.bean.Resolution;
import com.byted.cast.common.bean.RuntimeInfo;
import com.byted.cast.common.bean.Speed;
import com.byted.cast.common.bean.StatusInfo;
import com.byted.cast.common.bean.Subtitle;
import com.byted.cast.common.bean.UrlBean;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IMediaInfoListener;
import com.byted.cast.common.network.NetworkMonitor;
import com.byted.cast.common.source.IMessageListener;
import com.byted.cast.common.source.IPlayerListener;
import com.byted.cast.common.source.ISendResultListener;
import com.byted.cast.common.source.ISinkRuntimeInfoListener;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.threadpool.CastThreadExecutorsUtils;
import com.byted.cast.common.threadpool.CastThreadFactory;
import com.byted.cast.common.utils.DLNAOptionUtils;
import com.byted.cast.common.utils.PlayerInfoUtils;
import com.byted.cast.linkcommon.cybergarage.upnp.ControlPoint;
import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.cast.linkcommon.cybergarage.upnp.SSDPPacketCache;
import com.byted.dlna.source.action.GetMediaInfo;
import com.byted.dlna.source.action.GetPositionInfo;
import com.byted.dlna.source.action.GetTransportInfo;
import com.byted.dlna.source.action.Seek;
import com.byted.dlna.source.api.DLNAPlayerInfo;
import com.byted.dlna.source.api.DLNAServiceInfo;
import com.byted.dlna.source.api.IDLNABrowseListener;
import com.byted.dlna.source.api.IDLNAPlayerListener;
import com.byted.dlna.source.bean.GetStatusInfo;
import com.byted.dlna.source.bean.PositionInfo;
import com.byted.dlna.source.bean.StateTrack;
import com.byted.dlna.source.bean.TransportInfo;
import com.byted.dlna.source.runnable.GetVolumeRunnable;
import com.byted.dlna.source.runnable.PauseRunnable;
import com.byted.dlna.source.runnable.PlayRunnable;
import com.byted.dlna.source.runnable.SeekRunnable;
import com.byted.dlna.source.runnable.SetVolumeRunnable;
import com.byted.dlna.source.runnable.StartBrowserRunnable;
import com.byted.dlna.source.runnable.StopBrowserRunnable;
import com.byted.dlna.source.runnable.StopRunnable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.cast.sourcecommon.monitor.SourceMonitor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class DLNASourceImpl implements IDLNASource {
    public IDLNABrowseListener browseListener;
    public Context context;
    public ControlPoint controlPoint;
    public Device currentDevice;
    public int currentMediaType;
    public DeviceManager deviceManager;
    public long largerDurationMs;
    public long largerPositionMs;
    public long lastPositionMs;
    public ICastSource mBdLeSource;
    public ContextManager.CastContext mCastContext;
    public SourceCustomizedService mCustomizedService;
    public String mCustomizedServiceState;
    public boolean mEnableDLNA;
    public CastLogger mLogger;
    public CastMonitor mMonitor;
    public NetworkMonitor mNetworkMonitor;
    public DLNAPlayerInfo mPlayerInfo;
    public SourceMonitor mSourceMonitor;
    public TeaEventTrack mTeaEventTrack;
    public IMediaInfoListener mediaInfoListener;
    public IDLNAPlayerListener playerListener;
    public Handler positionHandler;
    public HandlerThread positionThread;
    public Handler stateHandler;
    public HandlerThread stateThread;
    public String transportState;
    public boolean useBdLedService;
    public boolean useCustomizedService;
    public ExecutorService singleThreadExecutor = CastThreadExecutorsUtils.newSingleThreadExecutor(new CastThreadFactory("DlnaCommand"));
    public ExecutorService singleThreadBrowseExecutor = CastThreadExecutorsUtils.newSingleThreadExecutor(new CastThreadFactory("DlnaBrowse"));
    public int currentVolume = 0;
    public boolean isStartBrowse = false;
    public boolean mShouldSendQueryStateStartTrack = false;
    public boolean mShouldSendQueryStateSuccessTrack = false;
    public boolean mShouldSendNotifyStartStateTrack = false;
    public ArrayList<StateTrack> mStateTracks = new ArrayList<>();
    public int mGetTransportStateErrorCount = 0;
    public int mGetStopStateCount = 0;
    public boolean mShouldRestartBrowse = false;
    public long mStartPosition = 0;
    public boolean isPositionTaskStart = false;

    public Device getCurrentDevice() {
        return this.currentDevice;
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void clearDramaList() {
        if (isUseBdLedService()) {
            this.mBdLeSource.clearDramaList();
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void playNextDrama() {
        if (isUseBdLedService()) {
            this.mBdLeSource.playNextDrama();
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void playPreDrama() {
        if (isUseBdLedService()) {
            this.mBdLeSource.playPreDrama();
        }
    }

    public Device updateCurrentDevice() {
        Device anotherSameIpDevice = this.deviceManager.getAnotherSameIpDevice(this.currentDevice);
        if (anotherSameIpDevice != null) {
            this.currentDevice = anotherSameIpDevice;
            return anotherSameIpDevice;
        }
        return null;
    }

    private void startDlnaStateTask() {
        if (!Dispatcher.getInstance().taskIsAlive("dlna_state_track")) {
            Dispatcher.getInstance().schedule("dlna_state_track", new Runnable() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.24
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    DLNASourceImpl.this.trackDlnaStateEvent();
                }
            }, 10, 0);
        }
    }

    private void stopDlnaStateTask() throws JSONException {
        if (!Dispatcher.getInstance().taskIsAlive("dlna_state_track")) {
            trackDlnaStateEvent();
            Dispatcher.getInstance().shutdownScheduleService("dlna_state_track");
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void destroy() {
        this.isStartBrowse = false;
        this.singleThreadBrowseExecutor.execute(new StopBrowserRunnable(this.controlPoint, this.deviceManager));
        NetworkMonitor networkMonitor = this.mNetworkMonitor;
        if (networkMonitor != null) {
            networkMonitor.stop();
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public ServiceInfo getServiceInfo() {
        ServiceInfo serviceInfo = new ServiceInfo();
        ControlPoint controlPoint = this.controlPoint;
        if (controlPoint != null) {
            serviceInfo.ip = controlPoint.getHttpServerIp();
            serviceInfo.port = this.controlPoint.getHTTPPort();
            serviceInfo.protocols = "BDDLNA";
        }
        return serviceInfo;
    }

    public boolean isUseBdLedService() {
        if (this.currentDevice != null && this.useBdLedService && DLNAOptionUtils.isEnableBdLePrivateProtocol(this.mCastContext) && this.mBdLeSource != null) {
            return this.currentDevice.isBdLeDevice();
        }
        return false;
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void onNetworkChangeReady() throws JSONException {
        this.mLogger.d("DLNASourceImpl", "onNetworkChangeReady");
        if (this.mShouldRestartBrowse) {
            stopBrowse();
            startBrowse();
        }
    }

    private void checkAndCreatePositionThread() {
        if (this.positionThread == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("DLNA-Position");
            this.positionThread = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
        }
        if (this.positionHandler == null) {
            TransmitHandler transmitHandler = new TransmitHandler(this.positionThread.getLooper()) { // from class: com.byted.dlna.source.impl.DLNASourceImpl.23
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        com_byted_dlna_source_impl_DLNASourceImpl$23_fork_by_async_handleMessage(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                public void com_byted_dlna_source_impl_DLNASourceImpl$23_fork_by_async_handleMessage(Message message) {
                    long jChangeToTimestamp;
                    long jChangeToTimestamp2;
                    super.handleMessage(message);
                    if (message.what == 1) {
                        PositionInfo positionInfo = (PositionInfo) new GetPositionInfo(DLNASourceImpl.this.currentDevice).execute();
                        CastLogger castLogger = DLNASourceImpl.this.mLogger;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("positionInfo:");
                        sb.append(positionInfo);
                        castLogger.d("DLNASourceImpl", StringBuilderCache.release(sb));
                        if (positionInfo != null) {
                            if (!TextUtils.isEmpty(positionInfo.absTime)) {
                                jChangeToTimestamp = Utils.changeToTimestamp(positionInfo.absTime);
                            } else if (!TextUtils.isEmpty(positionInfo.relTime)) {
                                jChangeToTimestamp = Utils.changeToTimestamp(positionInfo.relTime);
                            } else {
                                jChangeToTimestamp = 0;
                            }
                            if (!TextUtils.isEmpty(positionInfo.trackDuration)) {
                                jChangeToTimestamp2 = Utils.changeToTimestamp(positionInfo.trackDuration);
                            } else {
                                jChangeToTimestamp2 = 0;
                            }
                            DLNASourceImpl dLNASourceImpl = DLNASourceImpl.this;
                            dLNASourceImpl.largerPositionMs = Math.max(jChangeToTimestamp, dLNASourceImpl.largerPositionMs);
                            DLNASourceImpl dLNASourceImpl2 = DLNASourceImpl.this;
                            dLNASourceImpl2.largerDurationMs = Math.max(jChangeToTimestamp2, dLNASourceImpl2.largerDurationMs);
                            IDLNAPlayerListener iDLNAPlayerListener = DLNASourceImpl.this.playerListener;
                            if (iDLNAPlayerListener != null) {
                                iDLNAPlayerListener.onPositionUpdate(jChangeToTimestamp2, jChangeToTimestamp);
                                if (Math.abs(jChangeToTimestamp - DLNASourceImpl.this.lastPositionMs) >= PageSessionHandleDelay.DEFAULT) {
                                    DLNASourceImpl.this.playerListener.onSeekComplete(jChangeToTimestamp);
                                }
                            }
                            DLNASourceImpl dLNASourceImpl3 = DLNASourceImpl.this;
                            dLNASourceImpl3.lastPositionMs = jChangeToTimestamp;
                            if (DLNAOptionUtils.isEnableNewSeekLogic(dLNASourceImpl3.mCastContext) && DLNASourceImpl.this.mStartPosition > 0 && jChangeToTimestamp > 0) {
                                DLNASourceImpl dLNASourceImpl4 = DLNASourceImpl.this;
                                boolean zBooleanValue = ((Boolean) new Seek(dLNASourceImpl4.currentDevice, Utils.changeToTime(dLNASourceImpl4.mStartPosition), false).execute()).booleanValue();
                                DLNASourceImpl dLNASourceImpl5 = DLNASourceImpl.this;
                                dLNASourceImpl5.mStartPosition = 0L;
                                if (zBooleanValue) {
                                    dLNASourceImpl5.mLogger.d("DLNASourceImpl", "_DLNA_START_PLAY seek success");
                                } else {
                                    dLNASourceImpl5.mLogger.w("DLNASourceImpl", "_DLNA_START_PLAY seek failure");
                                }
                            }
                        } else {
                            DLNASourceImpl.this.mLogger.w("DLNASourceImpl", "_DLNA_START_PLAY positionInfo is null");
                        }
                        DLNASourceImpl dLNASourceImpl6 = DLNASourceImpl.this;
                        if (dLNASourceImpl6.isPositionTaskStart) {
                            int i = dLNASourceImpl6.currentMediaType;
                            if (i == 0 || i == 1) {
                                dLNASourceImpl6.startQueryPositionState();
                            }
                        }
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "DLNASourceImpl_checkAndCreatePositionThread_positionHandler");
            this.positionHandler = transmitHandler;
        }
    }

    private void checkAndCreateStateThread() {
        if (this.stateThread == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("DLNA-State");
            this.stateThread = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
        }
        if (this.stateHandler == null) {
            TransmitHandler transmitHandler = new TransmitHandler(this.stateThread.getLooper()) { // from class: com.byted.dlna.source.impl.DLNASourceImpl.22
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        com_byted_dlna_source_impl_DLNASourceImpl$22_fork_by_async_handleMessage(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                public void com_byted_dlna_source_impl_DLNASourceImpl$22_fork_by_async_handleMessage(Message message) throws JSONException {
                    IDLNAPlayerListener iDLNAPlayerListener;
                    super.handleMessage(message);
                    int i = message.what;
                    String status = "";
                    if (i != 2) {
                        if (i == 3) {
                            DLNASourceImpl dLNASourceImpl = DLNASourceImpl.this;
                            if (dLNASourceImpl.mShouldSendQueryStateStartTrack) {
                                dLNASourceImpl.mShouldSendQueryStateStartTrack = false;
                                dLNASourceImpl.trackDlnaQueryStateEvent("query_start", "");
                            }
                            GetStatusInfo statusInfo = DLNASourceImpl.this.mCustomizedService.getStatusInfo();
                            DLNASourceImpl dLNASourceImpl2 = DLNASourceImpl.this;
                            if (dLNASourceImpl2.mShouldSendQueryStateSuccessTrack) {
                                dLNASourceImpl2.mShouldSendQueryStateSuccessTrack = false;
                                if (statusInfo != null) {
                                    status = statusInfo.getStatus();
                                }
                                dLNASourceImpl2.trackDlnaQueryStateEvent("query_success", status);
                            }
                            if (statusInfo == null) {
                                DLNASourceImpl.this.saveState("null");
                                return;
                            }
                            IDLNAPlayerListener iDLNAPlayerListener2 = DLNASourceImpl.this.playerListener;
                            if (iDLNAPlayerListener2 != null) {
                                iDLNAPlayerListener2.onPositionUpdate(statusInfo.getDuration(), statusInfo.getPosition());
                            }
                            QmiHandler.removeMessages2(DLNASourceImpl.this.stateHandler, 3);
                            DLNASourceImpl dLNASourceImpl3 = DLNASourceImpl.this;
                            if (dLNASourceImpl3.currentDevice != null) {
                                dLNASourceImpl3.stateHandler.sendEmptyMessageDelayed(3, DLNAOptionUtils.getQueryStateInterval(dLNASourceImpl3.mCastContext));
                            }
                            String status2 = statusInfo.getStatus();
                            DLNASourceImpl.this.onMediaInfoUpdate(statusInfo.getMediaInfo());
                            CastLogger castLogger = DLNASourceImpl.this.mLogger;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(" mCustomizedServiceState is: ");
                            sb.append(DLNASourceImpl.this.mCustomizedServiceState);
                            sb.append(" currentState is :");
                            sb.append(status2);
                            castLogger.d("DLNASourceImpl", StringBuilderCache.release(sb));
                            if (TextUtils.equals(DLNASourceImpl.this.mCustomizedServiceState, status2)) {
                                return;
                            }
                            if (DLNASourceImpl.this.mCustomizedServiceState == null && TextUtils.equals(status2, "STOPPED")) {
                                DLNASourceImpl.this.saveState(status2);
                            }
                            DLNASourceImpl.this.saveState(status2);
                            DLNASourceImpl.this.mCustomizedServiceState = status2;
                            status2.getClass();
                            switch (status2.hashCode()) {
                                case -1166336595:
                                    if (status2.equals("STOPPED")) {
                                        DLNASourceImpl.this.stopQueryTransportState();
                                        IDLNAPlayerListener iDLNAPlayerListener3 = DLNASourceImpl.this.playerListener;
                                        if (iDLNAPlayerListener3 != null) {
                                            iDLNAPlayerListener3.onStop();
                                            break;
                                        }
                                    }
                                    break;
                                case -953262580:
                                    if (status2.equals("PAUSED_PLAYBACK") && (iDLNAPlayerListener = DLNASourceImpl.this.playerListener) != null) {
                                        iDLNAPlayerListener.onPause();
                                        break;
                                    }
                                    break;
                                case 224418830:
                                    if (status2.equals("PLAYING")) {
                                        DLNASourceImpl dLNASourceImpl4 = DLNASourceImpl.this;
                                        if (dLNASourceImpl4.playerListener != null) {
                                            if (dLNASourceImpl4.mShouldSendNotifyStartStateTrack) {
                                                dLNASourceImpl4.mShouldSendNotifyStartStateTrack = false;
                                                dLNASourceImpl4.trackDlnaQueryStateEvent("notify_success", status2);
                                            }
                                            DLNASourceImpl.this.playerListener.onStart();
                                            break;
                                        }
                                    }
                                    break;
                                case 1383663147:
                                    if (status2.equals("COMPLETED")) {
                                        DLNASourceImpl.this.stopQueryTransportState();
                                        IDLNAPlayerListener iDLNAPlayerListener4 = DLNASourceImpl.this.playerListener;
                                        if (iDLNAPlayerListener4 != null) {
                                            iDLNAPlayerListener4.onCompletion();
                                            break;
                                        }
                                    }
                                    break;
                            }
                        }
                        return;
                    }
                    DLNASourceImpl dLNASourceImpl5 = DLNASourceImpl.this;
                    if (dLNASourceImpl5.mShouldSendQueryStateStartTrack) {
                        dLNASourceImpl5.mShouldSendQueryStateStartTrack = false;
                        dLNASourceImpl5.trackDlnaQueryStateEvent("query_start", "");
                    }
                    DLNASourceImpl dLNASourceImpl6 = DLNASourceImpl.this;
                    TransportInfo transportInfo = (TransportInfo) new GetTransportInfo(dLNASourceImpl6.mCastContext, dLNASourceImpl6.currentDevice).execute();
                    CastLogger castLogger2 = DLNASourceImpl.this.mLogger;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("transportInfo:");
                    sb2.append(transportInfo);
                    castLogger2.d("DLNASourceImpl", StringBuilderCache.release(sb2));
                    DLNASourceImpl dLNASourceImpl7 = DLNASourceImpl.this;
                    if (dLNASourceImpl7.mShouldSendQueryStateSuccessTrack) {
                        dLNASourceImpl7.mShouldSendQueryStateSuccessTrack = false;
                        if (transportInfo != null) {
                            status = transportInfo.currentTransportState;
                        }
                        dLNASourceImpl7.trackDlnaQueryStateEvent("query_success", status);
                    }
                    DLNASourceImpl dLNASourceImpl8 = DLNASourceImpl.this;
                    dLNASourceImpl8.mGetTransportStateErrorCount++;
                    if (transportInfo == null) {
                        dLNASourceImpl8.saveState("null");
                        DLNASourceImpl dLNASourceImpl9 = DLNASourceImpl.this;
                        if (dLNASourceImpl9.mGetTransportStateErrorCount >= DLNAOptionUtils.getQueryStateErrorRetryCount(dLNASourceImpl9.mCastContext)) {
                            IDLNAPlayerListener iDLNAPlayerListener5 = DLNASourceImpl.this.playerListener;
                            if (iDLNAPlayerListener5 != null) {
                                iDLNAPlayerListener5.onError(210080, 210012);
                                return;
                            }
                            return;
                        }
                        QmiHandler.removeMessages2(DLNASourceImpl.this.stateHandler, 2);
                        DLNASourceImpl dLNASourceImpl10 = DLNASourceImpl.this;
                        if (dLNASourceImpl10.currentDevice == null) {
                            return;
                        }
                        dLNASourceImpl10.stateHandler.sendEmptyMessageDelayed(2, DLNAOptionUtils.getQueryStateInterval(dLNASourceImpl10.mCastContext));
                        return;
                    }
                    dLNASourceImpl8.mGetTransportStateErrorCount = 0;
                    String str = transportInfo.currentTransportState;
                    QmiHandler.removeMessages2(dLNASourceImpl8.stateHandler, 2);
                    DLNASourceImpl dLNASourceImpl11 = DLNASourceImpl.this;
                    if (dLNASourceImpl11.currentDevice != null) {
                        dLNASourceImpl11.stateHandler.sendEmptyMessageDelayed(2, DLNAOptionUtils.getQueryStateInterval(dLNASourceImpl11.mCastContext));
                    }
                    if (TextUtils.equals(DLNASourceImpl.this.transportState, "STOPPED")) {
                        DLNASourceImpl.this.mGetStopStateCount++;
                    }
                    if (TextUtils.equals(DLNASourceImpl.this.transportState, str)) {
                        if (!TextUtils.equals(DLNASourceImpl.this.transportState, "STOPPED")) {
                            return;
                        }
                        DLNASourceImpl dLNASourceImpl12 = DLNASourceImpl.this;
                        if (dLNASourceImpl12.mGetStopStateCount < DLNAOptionUtils.getQueryStopStateRetryCount(dLNASourceImpl12.mCastContext)) {
                            return;
                        }
                        DLNASourceImpl.this.stopQueryPositionState();
                        DLNASourceImpl.this.stopQueryTransportState();
                        return;
                    }
                    if (DLNASourceImpl.this.transportState == null && !TextUtils.equals(str, "PLAYING")) {
                        DLNASourceImpl.this.saveState(str);
                        return;
                    }
                    DLNASourceImpl.this.saveState(str);
                    DLNASourceImpl.this.transportState = str;
                    str.getClass();
                    switch (str.hashCode()) {
                        case -1166336595:
                            if (str.equals("STOPPED")) {
                                DLNASourceImpl dLNASourceImpl13 = DLNASourceImpl.this;
                                dLNASourceImpl13.mGetStopStateCount = 0;
                                if (dLNASourceImpl13.playerListener != null) {
                                    long j = dLNASourceImpl13.largerDurationMs;
                                    if (j >= 2000 && Math.abs(j - dLNASourceImpl13.largerPositionMs) <= 2000) {
                                        DLNASourceImpl.this.playerListener.onCompletion();
                                        break;
                                    } else {
                                        DLNASourceImpl.this.playerListener.onStop();
                                        break;
                                    }
                                }
                            }
                            break;
                        case -953262580:
                            if (str.equals("PAUSED_PLAYBACK")) {
                                DLNASourceImpl.this.stopQueryPositionState();
                                IDLNAPlayerListener iDLNAPlayerListener6 = DLNASourceImpl.this.playerListener;
                                if (iDLNAPlayerListener6 != null) {
                                    iDLNAPlayerListener6.onPause();
                                    break;
                                }
                            }
                            break;
                        case 224418830:
                            if (str.equals("PLAYING")) {
                                DLNASourceImpl dLNASourceImpl14 = DLNASourceImpl.this;
                                int i2 = dLNASourceImpl14.currentMediaType;
                                if (i2 == 0 || i2 == 1) {
                                    dLNASourceImpl14.startQueryPositionState();
                                }
                                DLNASourceImpl dLNASourceImpl15 = DLNASourceImpl.this;
                                if (dLNASourceImpl15.playerListener != null) {
                                    if (dLNASourceImpl15.mShouldSendNotifyStartStateTrack) {
                                        dLNASourceImpl15.mShouldSendNotifyStartStateTrack = false;
                                        dLNASourceImpl15.trackDlnaQueryStateEvent("notify_success", str);
                                    }
                                    DLNASourceImpl.this.playerListener.onStart();
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "DLNASourceImpl_checkAndCreateStateThread_stateHandler");
            this.stateHandler = transmitHandler;
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void pause() {
        this.mLogger.i("DLNASourceImpl", "pause");
        if (isSupportCustomizedService()) {
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    SourceCustomizedService sourceCustomizedService = DLNASourceImpl.this.mCustomizedService;
                    if (sourceCustomizedService != null) {
                        sourceCustomizedService.pause();
                    }
                }
            });
        } else if (isUseBdLedService()) {
            this.mBdLeSource.pause();
        } else {
            this.singleThreadExecutor.execute(new PauseRunnable(this.mCastContext, this.currentDevice, this.playerListener));
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void resume() {
        this.mLogger.i("DLNASourceImpl", "resume");
        if (isSupportCustomizedService()) {
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    SourceCustomizedService sourceCustomizedService = DLNASourceImpl.this.mCustomizedService;
                    if (sourceCustomizedService != null) {
                        sourceCustomizedService.resume();
                    }
                }
            });
        } else if (isUseBdLedService()) {
            this.mBdLeSource.resume();
        } else {
            this.singleThreadExecutor.execute(new PlayRunnable(this.mCastContext, this.currentDevice, this, this.playerListener));
        }
    }

    public void startQueryPositionState() {
        if (isSupportCustomizedService()) {
            this.mLogger.d("DLNASourceImpl", " startQueryPositionState is use customized service");
            return;
        }
        this.isPositionTaskStart = true;
        checkAndCreatePositionThread();
        Handler handler = this.positionHandler;
        if (handler == null) {
            this.mLogger.i("DLNASourceImpl", " startQueryPositionState handler is null");
            return;
        }
        QmiHandler.removeMessages2(handler, 1);
        if (this.currentDevice != null) {
            this.positionHandler.sendEmptyMessageDelayed(1, 1000L);
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void stopBrowse() throws JSONException {
        this.mLogger.i("DLNASourceImpl", "_DLNA_SEARCH stopBrowse");
        this.isStartBrowse = false;
        SSDPPacketCache.writeSPCache(this.context, this.mCastContext);
        if (DLNAOptionUtils.isEnableDlnaSearch(this.mCastContext)) {
            Dispatcher.getInstance().shutdownScheduleService("dlna_browse");
        }
        this.singleThreadBrowseExecutor.execute(new StopBrowserRunnable(this.controlPoint, this.deviceManager));
    }

    public void stopQueryPositionState() {
        if (isSupportCustomizedService()) {
            this.mLogger.d("DLNASourceImpl", " stopQueryPositionState is use customized service");
            return;
        }
        this.isPositionTaskStart = false;
        Handler handler = this.positionHandler;
        if (handler == null) {
            this.mLogger.i("DLNASourceImpl", " stopQueryPositionState handler is null");
        } else {
            QmiHandler.removeMessages2(handler, 1);
        }
    }

    public void stopQueryTransportState() throws JSONException {
        this.mLogger.d("DLNASourceImpl", " stopQueryTransportState");
        if (this.stateHandler == null) {
            this.mLogger.i("DLNASourceImpl", " stopQueryTransportState handler is null");
            return;
        }
        stopDlnaStateTask();
        QmiHandler.removeMessages2(this.stateHandler, 2);
        QmiHandler.removeMessages2(this.stateHandler, 3);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void addVolume() {
        int i = this.currentVolume;
        if (i <= 90) {
            this.currentVolume = i + 10;
        } else {
            this.currentVolume = 100;
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add volume to ");
        sb.append(this.currentVolume);
        castLogger.d("DLNASourceImpl", StringBuilderCache.release(sb));
        if (isSupportCustomizedService()) {
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.10
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    SourceCustomizedService sourceCustomizedService = DLNASourceImpl.this.mCustomizedService;
                    if (sourceCustomizedService != null) {
                        sourceCustomizedService.addVolume();
                    }
                }
            });
        } else if (isUseBdLedService()) {
            this.mBdLeSource.addVolume();
        } else {
            this.singleThreadExecutor.execute(new SetVolumeRunnable(this.currentDevice, this.currentVolume, this.playerListener));
        }
    }

    public boolean isSupportCustomizedService() {
        if (this.currentDevice != null && this.useCustomizedService && DLNAOptionUtils.isEnableDlnaSourceCustomizedService(this.mCastContext)) {
            if (this.currentDevice.getSSDPPacket() != null) {
                String customizedService = this.currentDevice.getSSDPPacket().getCustomizedService();
                if (TextUtils.isEmpty(customizedService)) {
                    this.mLogger.d("DLNASourceImpl", " isSupportCustomizedService version is null");
                    return false;
                }
                try {
                    if (Integer.parseInt(customizedService) >= 1) {
                        return true;
                    }
                } catch (NumberFormatException e) {
                    this.mLogger.e("DLNASourceImpl", " isSupportCustomizedService ", e);
                }
            }
            return false;
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" isSupportCustomizedService useCustomizedService is ");
        sb.append(this.useCustomizedService);
        castLogger.d("DLNASourceImpl", StringBuilderCache.release(sb));
        return false;
    }

    public void startQueryTransportState() throws JSONException {
        this.mLogger.d("DLNASourceImpl", " startQueryTransportState");
        checkAndCreateStateThread();
        if (this.stateHandler == null) {
            this.mLogger.i("DLNASourceImpl", " startQueryTransportState handler is null");
            trackDlnaQueryStateEvent("handler_error", "");
            return;
        }
        trackDlnaQueryStateEvent("before_query", "");
        startDlnaStateTask();
        QmiHandler.removeMessages2(this.stateHandler, 2);
        QmiHandler.removeMessages2(this.stateHandler, 3);
        if (isSupportCustomizedService() && this.currentDevice != null) {
            this.stateHandler.sendEmptyMessageDelayed(3, DLNAOptionUtils.getFirstQueryStateDelayTime(this.mCastContext));
            trackDlnaQueryStateEvent("send_delay_query_state", "");
        } else if (this.currentDevice != null) {
            this.stateHandler.sendEmptyMessageDelayed(2, DLNAOptionUtils.getFirstQueryStateDelayTime(this.mCastContext));
            trackDlnaQueryStateEvent("send_delay_query_state", "");
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void stop() {
        this.mLogger.i("DLNASourceImpl", "stop");
        ControlPoint controlPoint = this.controlPoint;
        if (controlPoint != null) {
            controlPoint.setCurrentDevice(null);
        }
        if (isSupportCustomizedService()) {
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    SourceCustomizedService sourceCustomizedService = DLNASourceImpl.this.mCustomizedService;
                    if (sourceCustomizedService != null) {
                        sourceCustomizedService.stop();
                    }
                }
            });
        } else if (isUseBdLedService()) {
            this.mBdLeSource.stop();
        } else {
            this.singleThreadExecutor.execute(new StopRunnable(this.mCastContext, this.currentDevice, this.currentMediaType, this.playerListener));
            stopQueryPositionState();
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void subVolume() {
        if (isSupportCustomizedService()) {
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.11
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    SourceCustomizedService sourceCustomizedService = DLNASourceImpl.this.mCustomizedService;
                    if (sourceCustomizedService != null) {
                        sourceCustomizedService.subVolume();
                    }
                }
            });
            return;
        }
        if (isUseBdLedService()) {
            this.mBdLeSource.subVolume();
            return;
        }
        int i = this.currentVolume;
        if (i >= 10) {
            this.currentVolume = i - 10;
        } else {
            this.currentVolume = 0;
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sub volume to ");
        sb.append(this.currentVolume);
        castLogger.d("DLNASourceImpl", StringBuilderCache.release(sb));
        this.singleThreadExecutor.execute(new SetVolumeRunnable(this.currentDevice, this.currentVolume, this.playerListener));
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void startBrowse() throws JSONException {
        if (this.isStartBrowse) {
            this.mLogger.i("DLNASourceImpl", "_DLNA_SEARCH startBrowse isStartBrowse true");
            if (this.deviceManager != null) {
                this.deviceManager.setBrowseListener(this.browseListener);
            }
            ControlPoint controlPoint = this.controlPoint;
            if (controlPoint != null) {
                controlPoint.setSendSearchSuccess(false);
            }
            if (!DLNAOptionUtils.isEnableDlnaSearch(this.mCastContext) && this.controlPoint != null) {
                this.singleThreadBrowseExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        DeviceManager deviceManager = DLNASourceImpl.this.deviceManager;
                        if (deviceManager != null) {
                            deviceManager.onBrowseAlreadyExistDeviceList();
                        }
                        ControlPoint controlPoint2 = DLNASourceImpl.this.controlPoint;
                        if (controlPoint2 != null) {
                            controlPoint2.search("upnp:rootdevice", 3);
                            if (DLNASourceImpl.this.controlPoint.isStart()) {
                                return;
                            }
                            DLNASourceImpl.this.stopBrowse();
                            DLNASourceImpl.this.startBrowse();
                            DLNASourceImpl.this.trackDlnaBrowseError(null, 22900011, " startBrowse control point is not start", "");
                        }
                    }
                });
                return;
            }
            DeviceManager deviceManager = this.deviceManager;
            if (deviceManager != null) {
                deviceManager.onBrowseAlreadyExistDeviceList();
            }
            ControlPoint controlPoint2 = this.controlPoint;
            if (controlPoint2 == null) {
                return;
            }
            controlPoint2.resetSsdpCycleSearchCount();
            if (!Dispatcher.getInstance().taskIsAlive("dlna_browse")) {
                this.controlPoint.search("upnp:rootdevice", 3);
            }
            if (this.controlPoint.isStart()) {
                return;
            }
            stopBrowse();
            startBrowse();
            trackDlnaBrowseError(null, 22900011, " startBrowse control point is not start", "");
            return;
        }
        this.mLogger.i("DLNASourceImpl", "_DLNA_SEARCH startBrowse isStartBrowse false");
        if (this.deviceManager != null) {
            this.deviceManager.setBrowseListener(this.browseListener);
        }
        this.isStartBrowse = true;
        SSDPPacketCache.readSPCache(this.context, this.mCastContext);
        HashMap map = new HashMap();
        CastMonitor castMonitor = this.mMonitor;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(SSDPPacketCache.isEnableCache(this.mCastContext));
        castMonitor.sendSourceEvent("BDDLNA_Browse_Cache", StringBuilderCache.release(sb));
        if (SSDPPacketCache.isEnableCache(this.mCastContext)) {
            map.putAll(SSDPPacketCache.ssdpPackets);
        }
        ControlPoint controlPoint3 = this.controlPoint;
        if (controlPoint3 != null) {
            controlPoint3.setSsdpPackets(map);
            this.controlPoint.setExpiredDeviceMonitoringInterval(DLNAOptionUtils.getDlnaOfflineInterval(this.mCastContext));
            this.controlPoint.setSendSearchSuccess(false);
        }
        this.singleThreadBrowseExecutor.execute(new StartBrowserRunnable(this.mCastContext, this.controlPoint, this.browseListener));
    }

    public void trackDlnaStateEvent() throws JSONException {
        if (this.mStateTracks.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator<StateTrack> it = this.mStateTracks.iterator();
            while (it.hasNext()) {
                StateTrack next = it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("dlna_get_state", next.getState());
                jSONObject.put("dlna_get_state_time", next.getTime());
                jSONArray.put(jSONObject);
            }
        } catch (JSONException e) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" trackDlnaStateEvent ");
            sb.append(e.getMessage());
            castLogger.d("DLNASourceImpl", StringBuilderCache.release(sb));
        }
        this.mStateTracks.clear();
        HashMap map = new HashMap();
        map.put("dlna_get_state_list", jSONArray.toString());
        DLNAPlayerInfo dLNAPlayerInfo = this.mPlayerInfo;
        if (dLNAPlayerInfo != null) {
            map.putAll(dLNAPlayerInfo.getPlayerInfoMap());
        }
        Device device = this.currentDevice;
        if (device != null) {
            map.putAll(device.getDeviceMap());
        }
        this.mTeaEventTrack.trackSourceEvent("bytecastsdk_debug_dlna_get_state_regular", map);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setBrowseResultListener(IDLNABrowseListener iDLNABrowseListener) {
        this.browseListener = iDLNABrowseListener;
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setShouldRestartBrowse(boolean z) {
        this.mShouldRestartBrowse = z;
    }

    public void updateCurrentDevice(Device device) {
        this.currentDevice = device;
    }

    public void updateCurrentState(String str) {
        this.transportState = str;
    }

    public Device getDevice(DLNAServiceInfo dLNAServiceInfo) {
        return this.deviceManager.getDevice(dLNAServiceInfo);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setMessageListener(IMessageListener iMessageListener) {
        SourceCustomizedService sourceCustomizedService = this.mCustomizedService;
        if (sourceCustomizedService != null) {
            sourceCustomizedService.setMessageListener(iMessageListener);
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void deleteDramaList(List<String> list) {
        if (isUseBdLedService()) {
            this.mBdLeSource.deleteDramaList(list);
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void getVolume(IResultListener iResultListener) {
        if (isUseBdLedService()) {
            this.mBdLeSource.getVolume(iResultListener);
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setMediaInfoListener(IMediaInfoListener iMediaInfoListener) {
        this.mediaInfoListener = iMediaInfoListener;
        ICastSource iCastSource = this.mBdLeSource;
        if (iCastSource != null) {
            iCastSource.setMediaInfoListener(iMediaInfoListener);
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setPlayerListener(final IPlayerListener iPlayerListener) {
        ICastSource iCastSource = this.mBdLeSource;
        if (iCastSource != null) {
            iCastSource.setPlayerListener(new IPlayerListener() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.19
                @Override // com.byted.cast.common.source.IPlayerListener
                public void onCompletion() {
                    IPlayerListener iPlayerListener2;
                    if (DLNASourceImpl.this.isUseBdLedService() && (iPlayerListener2 = iPlayerListener) != null) {
                        iPlayerListener2.onCompletion();
                    }
                }

                @Override // com.byted.cast.common.source.IPlayerListener
                public void onLoading() {
                    IPlayerListener iPlayerListener2;
                    if (DLNASourceImpl.this.isUseBdLedService() && (iPlayerListener2 = iPlayerListener) != null) {
                        iPlayerListener2.onLoading();
                    }
                }

                @Override // com.byted.cast.common.source.IPlayerListener
                public void onPause() {
                    IPlayerListener iPlayerListener2;
                    if (DLNASourceImpl.this.isUseBdLedService() && (iPlayerListener2 = iPlayerListener) != null) {
                        iPlayerListener2.onPause();
                    }
                }

                @Override // com.byted.cast.common.source.IPlayerListener
                public void onPlayCommandSuccess() {
                    IPlayerListener iPlayerListener2;
                    if (DLNASourceImpl.this.isUseBdLedService() && (iPlayerListener2 = iPlayerListener) != null) {
                        iPlayerListener2.onPlayCommandSuccess();
                    }
                }

                @Override // com.byted.cast.common.source.IPlayerListener
                public void onStart() {
                    IPlayerListener iPlayerListener2;
                    if (DLNASourceImpl.this.isUseBdLedService() && (iPlayerListener2 = iPlayerListener) != null) {
                        iPlayerListener2.onStart();
                    }
                }

                @Override // com.byted.cast.common.source.IPlayerListener
                public void onStop() {
                    IPlayerListener iPlayerListener2;
                    if (DLNASourceImpl.this.isUseBdLedService() && (iPlayerListener2 = iPlayerListener) != null) {
                        iPlayerListener2.onStop();
                    }
                }

                @Override // com.byted.cast.common.source.IPlayerListener
                public void onSeekComplete(long j) {
                    IPlayerListener iPlayerListener2;
                    if (DLNASourceImpl.this.isUseBdLedService() && (iPlayerListener2 = iPlayerListener) != null) {
                        iPlayerListener2.onSeekComplete(j);
                    }
                }

                @Override // com.byted.cast.common.source.IPlayerListener
                public void onVolumeChanged(float f) {
                    IPlayerListener iPlayerListener2;
                    if (DLNASourceImpl.this.isUseBdLedService() && (iPlayerListener2 = iPlayerListener) != null) {
                        iPlayerListener2.onVolumeChanged(f);
                    }
                }

                @Override // com.byted.cast.common.source.IPlayerListener
                public void onDramaId(ServiceInfo serviceInfo, String str) {
                    IPlayerListener iPlayerListener2;
                    if (DLNASourceImpl.this.isUseBdLedService() && (iPlayerListener2 = iPlayerListener) != null) {
                        iPlayerListener2.onDramaId(serviceInfo, str);
                    }
                }

                @Override // com.byted.cast.common.source.IPlayerListener
                public void onDramaList(ServiceInfo serviceInfo, DramaBean[] dramaBeanArr) {
                    IPlayerListener iPlayerListener2;
                    if (DLNASourceImpl.this.isUseBdLedService() && (iPlayerListener2 = iPlayerListener) != null) {
                        iPlayerListener2.onDramaList(serviceInfo, dramaBeanArr);
                    }
                }

                @Override // com.byted.cast.common.source.IPlayerListener
                public void onError(int i, int i2) {
                    IPlayerListener iPlayerListener2;
                    if (DLNASourceImpl.this.isUseBdLedService() && (iPlayerListener2 = iPlayerListener) != null) {
                        iPlayerListener2.onError(i, i2);
                    }
                }

                @Override // com.byted.cast.common.source.IPlayerListener
                public void onInfo(int i, int i2) {
                    IPlayerListener iPlayerListener2;
                    if (DLNASourceImpl.this.isUseBdLedService() && (iPlayerListener2 = iPlayerListener) != null) {
                        iPlayerListener2.onInfo(i, i2);
                    }
                }

                @Override // com.byted.cast.common.source.IPlayerListener
                public void onPositionUpdate(long j, long j2) {
                    IPlayerListener iPlayerListener2;
                    if (DLNASourceImpl.this.isUseBdLedService() && (iPlayerListener2 = iPlayerListener) != null) {
                        iPlayerListener2.onPositionUpdate(j, j2);
                    }
                }

                @Override // com.byted.cast.common.source.IPlayerListener
                public void onError(int i, String str) {
                    IPlayerListener iPlayerListener2;
                    if (DLNASourceImpl.this.isUseBdLedService() && (iPlayerListener2 = iPlayerListener) != null) {
                        iPlayerListener2.onError(i, str);
                    }
                }

                @Override // com.byted.cast.common.source.IPlayerListener
                public void onInfo(int i, int i2, String str) {
                    IPlayerListener iPlayerListener2;
                    if (DLNASourceImpl.this.isUseBdLedService() && (iPlayerListener2 = iPlayerListener) != null) {
                        iPlayerListener2.onInfo(i, i2, str);
                    }
                }

                @Override // com.byted.cast.common.source.IPlayerListener
                public void onError(ServiceInfo serviceInfo, int i, String str) {
                    IPlayerListener iPlayerListener2;
                    if (DLNASourceImpl.this.isUseBdLedService() && (iPlayerListener2 = iPlayerListener) != null) {
                        iPlayerListener2.onError(serviceInfo, i, str);
                    }
                }
            });
        }
    }

    private void updateXmlParserKeys(String str) {
        DeviceManager deviceManager = this.deviceManager;
        if (deviceManager != null) {
            deviceManager.setKeys(str);
        } else {
            this.mLogger.d("DLNASourceImpl", " updateXmlParserKeys deviceManager is null");
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void changeDanmakuSetting(final DanmakuBean danmakuBean) {
        if (isSupportCustomizedService()) {
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.14
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    SourceCustomizedService sourceCustomizedService = DLNASourceImpl.this.mCustomizedService;
                    if (sourceCustomizedService != null) {
                        sourceCustomizedService.changeDanmukuSetting(danmakuBean);
                    }
                }
            });
        } else if (isUseBdLedService()) {
            this.mBdLeSource.changeDanmakuSetting(danmakuBean);
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void changeResolution(final Resolution resolution) {
        if (isSupportCustomizedService()) {
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.15
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    SourceCustomizedService sourceCustomizedService = DLNASourceImpl.this.mCustomizedService;
                    if (sourceCustomizedService != null) {
                        sourceCustomizedService.changeResolution(resolution);
                    }
                }
            });
        } else if (isUseBdLedService()) {
            this.mBdLeSource.changeResolution(resolution);
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void changeSpeed(final Speed speed) {
        if (isSupportCustomizedService()) {
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.16
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    SourceCustomizedService sourceCustomizedService = DLNASourceImpl.this.mCustomizedService;
                    if (sourceCustomizedService != null) {
                        sourceCustomizedService.changeSpeed(speed);
                    }
                }
            });
        } else if (isUseBdLedService()) {
            this.mBdLeSource.changeSpeed(speed);
        }
    }

    public void saveState(String str) {
        StateTrack stateTrack = new StateTrack();
        stateTrack.setState(str);
        stateTrack.setTime(TimeUtils.getCurrentMillisTime());
        this.mStateTracks.add(stateTrack);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setPlayerListener(IDLNAPlayerListener iDLNAPlayerListener) {
        this.playerListener = iDLNAPlayerListener;
        SourceCustomizedService sourceCustomizedService = this.mCustomizedService;
        if (sourceCustomizedService != null) {
            sourceCustomizedService.setPlayerListener(iDLNAPlayerListener);
        }
    }

    public void onMediaInfoUpdate(String str) {
        if (this.mediaInfoListener == null) {
            this.mLogger.i("DLNASourceImpl", " onMediaInfoUpdate mediaInfoListener is null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.mLogger.d("DLNASourceImpl", " onMediaInfoUpdate info is null");
            return;
        }
        MediaInfo mediaInfo = new MediaInfo();
        HashMap<String, String> map = new HashMap<>();
        map.put("mediaInfo", str);
        mediaInfo.extraParam = map;
        if (this.currentDevice != null) {
            ServiceInfo serviceInfo = new ServiceInfo();
            serviceInfo.name = this.currentDevice.getFriendlyName();
            serviceInfo.ip = this.currentDevice.getRemoteAddress();
            serviceInfo.port = this.currentDevice.getRemotePort();
            serviceInfo.manufacture = this.currentDevice.getManufacture();
            mediaInfo.serviceInfo = serviceInfo;
        }
        this.mediaInfoListener.onSuccess(mediaInfo);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setVolume(final int i) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVolume volume:");
        sb.append(i);
        castLogger.d("DLNASourceImpl", StringBuilderCache.release(sb));
        if (isSupportCustomizedService()) {
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.12
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    DLNASourceImpl dLNASourceImpl = DLNASourceImpl.this;
                    SourceCustomizedService sourceCustomizedService = dLNASourceImpl.mCustomizedService;
                    if (sourceCustomizedService != null) {
                        sourceCustomizedService.setVolume(dLNASourceImpl.currentDevice, i);
                    }
                }
            });
        } else if (isUseBdLedService()) {
            this.mBdLeSource.setVolume(i);
        } else {
            this.singleThreadExecutor.execute(new SetVolumeRunnable(this.currentDevice, i, this.playerListener));
        }
    }

    public DLNASourceImpl(ContextManager.CastContext castContext) {
        this.mCastContext = castContext;
        this.mLogger = ContextManager.getLogger(castContext);
        this.mMonitor = ContextManager.getMonitor(castContext);
        this.mTeaEventTrack = ContextManager.getTeaEventTrack(castContext);
        this.mSourceMonitor = SourceMonitor.getSourceMonitor(castContext);
        this.mCustomizedService = new SourceCustomizedService(this.mCastContext, this);
        ControlPoint controlPoint = new ControlPoint(this.mCastContext);
        this.controlPoint = controlPoint;
        controlPoint.addCustomizedEventListener(this.mCustomizedService);
        try {
            this.mBdLeSource = (ICastSource) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.cast.api.BDLESourceWrapper").getDeclaredConstructor(ContextManager.CastContext.class).newInstance(this.mCastContext);
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BDLESourceWrapper: ");
            sb.append(this.mBdLeSource);
            castLogger.i("DLNASourceImpl", StringBuilderCache.release(sb));
        } catch (Throwable th) {
            CastLogger castLogger2 = this.mLogger;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("BDLESourceWrapper throwable : ");
            sb2.append(th);
            castLogger2.i("DLNASourceImpl", StringBuilderCache.release(sb2));
        }
        this.deviceManager = new DeviceManager(this.mCastContext, this.controlPoint, this.mCustomizedService, this.mBdLeSource, this);
    }

    private void playWithBdle(DLNAPlayerInfo dLNAPlayerInfo) {
        PlayerInfo playerInfo = new PlayerInfo();
        playerInfo.setDramaBeans(dLNAPlayerInfo.getDramaBeans());
        playerInfo.setStartDramaId(dLNAPlayerInfo.getStartDramaId());
        playerInfo.setLoopMode(dLNAPlayerInfo.getLoopMode());
        playerInfo.setShuffle(dLNAPlayerInfo.getShuffle());
        playerInfo.setSpeed(dLNAPlayerInfo.getSpeed());
        playerInfo.setStretch(dLNAPlayerInfo.getStretch());
        playerInfo.setDanmaku(dLNAPlayerInfo.getDanmaku());
        playerInfo.setMute(dLNAPlayerInfo.isMute());
        playerInfo.setSkip(dLNAPlayerInfo.getSkip());
        playerInfo.setInheritConfig(dLNAPlayerInfo.getInheritConfig());
        playerInfo.setFakePlay(dLNAPlayerInfo.isFakePlay());
        playerInfo.setFeatureConfig(dLNAPlayerInfo.getFeatureConfig());
        if (dLNAPlayerInfo.getDevice() != null) {
            Device device = this.deviceManager.getDevice(dLNAPlayerInfo.getDevice());
            ServiceInfo serviceInfo = new ServiceInfo();
            serviceInfo.ip = device.getRemoteAddress();
            serviceInfo.port = device.getLeCustomizedRemotePort();
            serviceInfo.name = device.getFriendlyName();
            serviceInfo.protocols = "BDDLNA";
            serviceInfo.serviceIdentifierUDN = device.getUDN();
            if (isUseBdLedService()) {
                HashMap map = new HashMap();
                map.put("supportAbility", String.valueOf(device.bitmap));
                map.put("platform", device.platform);
                map.put("version", device.version);
                map.put("deviceModel", device.deviceModel);
                map.put("deviceBrand", device.deviceBrand);
                map.put("appName", device.appName);
                map.put("appVersion", device.appVersion);
                map.put("deviceId", device.deviceId);
                map.put("cryptoUniqueKey", device.cryptoUniqueKey);
                serviceInfo.deviceParams = map;
            }
            playerInfo.setServiceInfo(serviceInfo);
        }
        this.mBdLeSource.setSinkRuntimeInfoListener(new ISinkRuntimeInfoListener() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.6
            @Override // com.byted.cast.common.source.ISinkRuntimeInfoListener
            public void onNotify(ServiceInfo serviceInfo2, RuntimeInfo runtimeInfo) {
                ErrorInfo error;
                if (serviceInfo2 == null || runtimeInfo == null || (error = runtimeInfo.getError()) == null || !TextUtils.equals(error.getType(), "Decrypt")) {
                    return;
                }
                DLNASourceImpl.this.deviceManager.updateBdleCryptoUniqueKey(serviceInfo2);
            }
        });
        this.mBdLeSource.play(playerInfo);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void getMediaInfo(final ServiceInfo serviceInfo) {
        DLNAServiceInfo dLNAServiceInfo = new DLNAServiceInfo();
        dLNAServiceInfo.name = serviceInfo.name;
        dLNAServiceInfo.ip = serviceInfo.ip;
        dLNAServiceInfo.port = serviceInfo.port;
        dLNAServiceInfo.connectId = serviceInfo.connectID;
        dLNAServiceInfo.manufacture = serviceInfo.manufacture;
        dLNAServiceInfo.deviceParams = serviceInfo.deviceParams;
        final Device device = this.deviceManager.getDevice(dLNAServiceInfo);
        if (device == null) {
            return;
        }
        Map<String, String> map = serviceInfo.deviceParams;
        if (map != null && Boolean.parseBoolean(map.get("isSupportBdle"))) {
            if (this.mBdLeSource != null) {
                ServiceInfo serviceInfo2 = new ServiceInfo();
                serviceInfo2.ip = device.getRemoteAddress();
                serviceInfo2.port = device.getLeCustomizedRemotePort();
                serviceInfo2.name = device.getFriendlyName();
                serviceInfo2.protocols = "BDDLNA";
                serviceInfo2.serviceIdentifierUDN = device.getUDN();
                HashMap map2 = new HashMap();
                map2.put("supportAbility", String.valueOf(device.bitmap));
                map2.put("platform", device.platform);
                map2.put("version", device.version);
                map2.put("deviceModel", device.deviceModel);
                map2.put("deviceBrand", device.deviceBrand);
                map2.put("appName", device.appName);
                map2.put("appVersion", device.appVersion);
                map2.put("deviceId", device.deviceId);
                map2.put("cryptoUniqueKey", device.cryptoUniqueKey);
                serviceInfo2.deviceParams = map2;
                this.mBdLeSource.getMediaInfo(serviceInfo2);
                return;
            }
            return;
        }
        this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.18
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                com.byted.dlna.source.bean.MediaInfo mediaInfo = (com.byted.dlna.source.bean.MediaInfo) new GetMediaInfo(device).execute();
                if (mediaInfo != null && DLNASourceImpl.this.mediaInfoListener != null) {
                    MediaInfo mediaInfo2 = new MediaInfo();
                    UrlBean urlBean = new UrlBean();
                    urlBean.setUrl(mediaInfo.currentURI);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(urlBean);
                    DramaBean dramaBean = new DramaBean();
                    dramaBean.setUrlBeans(arrayList);
                    MediaAssetBean mediaAssetBean = new MediaAssetBean();
                    mediaAssetBean.setDuration(Utils.changeToTimestamp(mediaInfo.mediaDuration));
                    dramaBean.setMediaAssetBean(mediaAssetBean);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(dramaBean);
                    mediaInfo2.setDramaBeans(arrayList2);
                    mediaInfo2.serviceInfo = serviceInfo;
                    DLNASourceImpl.this.mediaInfoListener.onSuccess(mediaInfo2);
                }
            }
        });
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void play(final DLNAPlayerInfo dLNAPlayerInfo) throws JSONException {
        if (dLNAPlayerInfo == null) {
            this.mSourceMonitor.LIZLLL(null, "BDDLNA failed due to null url in player info", 22000001, "", false);
            this.mSourceMonitor.LIZLLL(null, "BDDLNA failed due to null url in player info", 22000001, "", true);
            return;
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_DLNA_START_PLAY play playerInfo ");
        sb.append(dLNAPlayerInfo);
        castLogger.i("DLNASourceImpl", StringBuilderCache.release(sb));
        this.mPlayerInfo = dLNAPlayerInfo;
        String str = "";
        if (this.mShouldSendNotifyStartStateTrack) {
            trackDlnaQueryStateEvent("query_stop", "");
        }
        if (DLNAOptionUtils.isShouldStopStateTaskBeforePlay(this.mCastContext)) {
            stopQueryTransportState();
        }
        if (DLNAOptionUtils.isShouldStopPositionTaskBeforePlay(this.mCastContext)) {
            stopQueryPositionState();
        }
        this.transportState = null;
        this.mCustomizedServiceState = null;
        this.mShouldSendQueryStateStartTrack = true;
        this.mShouldSendQueryStateSuccessTrack = true;
        this.mShouldSendNotifyStartStateTrack = true;
        this.mGetStopStateCount = 0;
        this.largerDurationMs = 0L;
        this.largerPositionMs = 0L;
        this.lastPositionMs = 0L;
        this.mStartPosition = dLNAPlayerInfo.getStartPosition();
        this.currentDevice = this.deviceManager.getDevice(dLNAPlayerInfo.getDevice());
        this.useCustomizedService = dLNAPlayerInfo.getUseCustomizedService();
        this.useBdLedService = dLNAPlayerInfo.isUseBdLedService();
        ControlPoint controlPoint = this.controlPoint;
        if (controlPoint != null) {
            controlPoint.setCurrentDevice(this.currentDevice);
        }
        this.currentMediaType = dLNAPlayerInfo.getType();
        if (isSupportCustomizedService()) {
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    String str2;
                    DLNASourceImpl dLNASourceImpl = DLNASourceImpl.this;
                    if (dLNASourceImpl.mCustomizedService == null) {
                        dLNASourceImpl.mLogger.i("DLNASourceImpl", "_DLNA_START_PLAY mCustomizedService is null");
                        return;
                    }
                    if (dLNAPlayerInfo.getDevice() != null) {
                        str2 = dLNAPlayerInfo.getDevice().connectId;
                    } else {
                        str2 = "";
                    }
                    DLNASourceImpl dLNASourceImpl2 = DLNASourceImpl.this;
                    dLNASourceImpl2.mCustomizedService.play(dLNASourceImpl2.currentDevice, dLNAPlayerInfo, str2);
                    DLNASourceImpl.this.startQueryTransportState();
                }
            });
            return;
        }
        if (isUseBdLedService()) {
            playWithBdle(dLNAPlayerInfo);
            return;
        }
        dLNAPlayerInfo.setUrl(PlayerInfoUtils.getBdLinkUrl(dLNAPlayerInfo.getUrl()));
        if (!TextUtils.isEmpty(dLNAPlayerInfo.getUrl())) {
            if (dLNAPlayerInfo.getDevice() != null) {
                str = dLNAPlayerInfo.getDevice().connectId;
            }
            this.singleThreadExecutor.execute(new PlayRunnable(this.mCastContext, this.currentDevice, dLNAPlayerInfo, str, this, this.playerListener));
            this.singleThreadExecutor.execute(new GetVolumeRunnable(this.currentDevice, new IGetVolumeListener() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.5
                @Override // com.byted.dlna.source.impl.IGetVolumeListener
                public void onGetVolume(int i) {
                    DLNASourceImpl.this.currentVolume = i;
                }
            }));
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void getDeviceInfo(final DLNAServiceInfo dLNAServiceInfo, final IGetDeviceInfoListener iGetDeviceInfoListener) {
        this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.17
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SourceCustomizedService sourceCustomizedService = DLNASourceImpl.this.mCustomizedService;
                if (sourceCustomizedService != null) {
                    sourceCustomizedService.getDeviceInfo(dLNAServiceInfo, iGetDeviceInfoListener);
                }
            }
        });
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void playDramaId(String str, IResultListener iResultListener) {
        if (isUseBdLedService()) {
            this.mBdLeSource.playDramaId(str, iResultListener);
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setInheritConfig(int i, IResultListener iResultListener) {
        if (isUseBdLedService()) {
            this.mBdLeSource.setInheritConfig(i, iResultListener);
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setRepeatMode(int i, IResultListener iResultListener) {
        if (isUseBdLedService()) {
            this.mBdLeSource.setRepeatMode(i, iResultListener);
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setSkip(int i, IResultListener iResultListener) {
        if (isUseBdLedService()) {
            this.mBdLeSource.setSkip(i, iResultListener);
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setStretchMode(int i, IResultListener iResultListener) {
        if (isUseBdLedService()) {
            this.mBdLeSource.setStretchMode(i, iResultListener);
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setSubtitle(Subtitle subtitle, IResultListener iResultListener) {
        if (isUseBdLedService()) {
            this.mBdLeSource.setSubtitle(subtitle, iResultListener);
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public DeviceInfo getSinkDeviceInfo(String str, int i) throws IOException {
        Device deviceAddDeviceByIp = this.controlPoint.addDeviceByIp(str, i, "description.xml");
        if (deviceAddDeviceByIp != null) {
            DeviceInfo deviceInfo = new DeviceInfo();
            deviceInfo.data = deviceAddDeviceByIp.getData();
            return deviceInfo;
        }
        return null;
    }

    public void setOption(int i, Object... objArr) {
        if (i == 100039) {
            Object obj = objArr[0];
            if (obj instanceof String) {
                updateXmlParserKeys(String.valueOf(obj));
            }
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void init(Context context, Config config) {
        boolean z;
        this.context = context;
        if (config != null && !TextUtils.isEmpty(config.getLocalProtocols()) && config.getLocalProtocols().contains("BDDLNA")) {
            z = true;
        } else {
            z = false;
        }
        this.mEnableDLNA = z;
        if (this.mNetworkMonitor == null) {
            this.mNetworkMonitor = new NetworkMonitor(this.mCastContext, 1, new NetworkMonitor.INetworkChangeListener() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.1
                @Override // com.byted.cast.common.network.NetworkMonitor.INetworkChangeListener
                public void onLost(NetworkUtil.NetworkType networkType) {
                    DLNASourceImpl.this.mLogger.d("DLNASourceImpl", "onLost");
                }

                @Override // com.byted.cast.common.network.NetworkMonitor.INetworkChangeListener
                public void onAvailable(NetworkUtil.NetworkType networkType, NetworkUtil.NetworkType networkType2) throws JSONException {
                    DLNASourceImpl.this.mLogger.d("DLNASourceImpl", "onAvailable");
                    DLNASourceImpl dLNASourceImpl = DLNASourceImpl.this;
                    if (dLNASourceImpl.mEnableDLNA) {
                        dLNASourceImpl.onNetworkChangeReady();
                    }
                }
            });
        }
        this.mNetworkMonitor.start();
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void seekTo(final long j, final int i) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seekTo ");
        sb.append(j);
        castLogger.d("DLNASourceImpl", StringBuilderCache.release(sb));
        if (isSupportCustomizedService()) {
            this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    SourceCustomizedService sourceCustomizedService = DLNASourceImpl.this.mCustomizedService;
                    if (sourceCustomizedService != null) {
                        sourceCustomizedService.seekTo(j, i);
                    }
                }
            });
        } else if (isUseBdLedService()) {
            this.mBdLeSource.seekTo(j, i);
        } else {
            this.singleThreadExecutor.execute(new SeekRunnable(this.currentDevice, j, this.playerListener));
        }
    }

    public void trackDlnaQueryStateEvent(String str, String str2) throws JSONException {
        String str3;
        HashMap map = new HashMap();
        DLNAPlayerInfo dLNAPlayerInfo = this.mPlayerInfo;
        if (dLNAPlayerInfo != null) {
            if (dLNAPlayerInfo.getDevice() != null) {
                str3 = this.mPlayerInfo.getDevice().connectId;
            } else {
                str3 = "";
            }
            if (!TextUtils.isEmpty(str3)) {
                map.put("connect_id", str3);
            }
            map.putAll(this.mPlayerInfo.getPlayerInfoMap());
        }
        map.put("cast_protocol", "BDDLNA");
        map.put("dlna_query_state", str);
        map.put("dlna_play_state", str2);
        map.put("dlna_query_start", String.valueOf(this.mShouldSendQueryStateStartTrack));
        Device device = this.currentDevice;
        if (device != null) {
            map.putAll(device.getDeviceMap());
        }
        this.mTeaEventTrack.trackSourceEvent(TeaEventTrack.BYTECASTSDK_DEBUG_BDDLNA_PLAY_STASTE, map);
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void getStatusAndMediaInfo(final ServiceInfo serviceInfo, final IResultListener iResultListener) {
        DLNAServiceInfo dLNAServiceInfo = new DLNAServiceInfo();
        dLNAServiceInfo.name = serviceInfo.name;
        dLNAServiceInfo.ip = serviceInfo.ip;
        dLNAServiceInfo.port = serviceInfo.port;
        dLNAServiceInfo.connectId = serviceInfo.connectID;
        dLNAServiceInfo.manufacture = serviceInfo.manufacture;
        dLNAServiceInfo.deviceParams = serviceInfo.deviceParams;
        final Device device = this.deviceManager.getDevice(dLNAServiceInfo);
        if (device == null) {
            if (iResultListener != null) {
                iResultListener.onFail(22700001, "device is null");
                return;
            }
            return;
        }
        Map<String, String> map = serviceInfo.deviceParams;
        if (map != null && Boolean.parseBoolean(map.get("isSupportBdle"))) {
            if (this.mBdLeSource != null) {
                ServiceInfo serviceInfo2 = new ServiceInfo();
                serviceInfo2.ip = device.getRemoteAddress();
                serviceInfo2.port = device.getLeCustomizedRemotePort();
                serviceInfo2.name = device.getFriendlyName();
                serviceInfo2.protocols = "BDDLNA";
                serviceInfo2.serviceIdentifierUDN = device.getUDN();
                HashMap map2 = new HashMap();
                map2.put("supportAbility", String.valueOf(device.bitmap));
                map2.put("platform", device.platform);
                map2.put("version", device.version);
                map2.put("deviceModel", device.deviceModel);
                map2.put("deviceBrand", device.deviceBrand);
                map2.put("appName", device.appName);
                map2.put("appVersion", device.appVersion);
                map2.put("deviceId", device.deviceId);
                map2.put("cryptoUniqueKey", device.cryptoUniqueKey);
                serviceInfo2.deviceParams = map2;
                this.mBdLeSource.getStatusAndMediaInfo(serviceInfo2, iResultListener);
                return;
            }
            return;
        }
        this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.20
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                com.byted.dlna.source.bean.MediaInfo mediaInfo = (com.byted.dlna.source.bean.MediaInfo) new GetMediaInfo(device).execute();
                if (mediaInfo == null) {
                    IResultListener iResultListener2 = iResultListener;
                    if (iResultListener2 != null) {
                        iResultListener2.onFail(22700010, "media info is null");
                        return;
                    }
                    return;
                }
                MediaInfo mediaInfo2 = new MediaInfo();
                UrlBean urlBean = new UrlBean();
                urlBean.setUrl(mediaInfo.currentURI);
                ArrayList arrayList = new ArrayList();
                arrayList.add(urlBean);
                DramaBean dramaBean = new DramaBean();
                dramaBean.setUrlBeans(arrayList);
                MediaAssetBean mediaAssetBean = new MediaAssetBean();
                mediaAssetBean.setDuration(Utils.changeToTimestamp(mediaInfo.mediaDuration));
                dramaBean.setMediaAssetBean(mediaAssetBean);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(dramaBean);
                mediaInfo2.setDramaBeans(arrayList2);
                mediaInfo2.serviceInfo = serviceInfo;
                TransportInfo transportInfo = (TransportInfo) new GetTransportInfo(DLNASourceImpl.this.mCastContext, device).execute();
                if (transportInfo == null) {
                    IResultListener iResultListener3 = iResultListener;
                    if (iResultListener3 != null) {
                        iResultListener3.onFail(22700011, "status info is null");
                        return;
                    }
                    return;
                }
                StatusInfo statusInfo = new StatusInfo();
                statusInfo.setStatus(transportInfo.currentTransportState);
                statusInfo.setMediaInfo(mediaInfo2);
                IResultListener iResultListener4 = iResultListener;
                if (iResultListener4 != null) {
                    iResultListener4.onSuccess(statusInfo);
                }
            }
        });
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void getStatusInfo(ServiceInfo serviceInfo, final IResultListener iResultListener) {
        DLNAServiceInfo dLNAServiceInfo = new DLNAServiceInfo();
        dLNAServiceInfo.name = serviceInfo.name;
        dLNAServiceInfo.ip = serviceInfo.ip;
        dLNAServiceInfo.port = serviceInfo.port;
        dLNAServiceInfo.connectId = serviceInfo.connectID;
        dLNAServiceInfo.manufacture = serviceInfo.manufacture;
        dLNAServiceInfo.deviceParams = serviceInfo.deviceParams;
        final Device device = this.deviceManager.getDevice(dLNAServiceInfo);
        if (device == null) {
            if (iResultListener != null) {
                iResultListener.onFail(22700001, "device is null");
                return;
            }
            return;
        }
        Map<String, String> map = serviceInfo.deviceParams;
        if (map != null && Boolean.parseBoolean(map.get("isSupportBdle"))) {
            if (this.mBdLeSource != null) {
                ServiceInfo serviceInfo2 = new ServiceInfo();
                serviceInfo2.ip = device.getRemoteAddress();
                serviceInfo2.port = device.getLeCustomizedRemotePort();
                serviceInfo2.name = device.getFriendlyName();
                serviceInfo2.protocols = "BDDLNA";
                serviceInfo2.serviceIdentifierUDN = device.getUDN();
                HashMap map2 = new HashMap();
                map2.put("supportAbility", String.valueOf(device.bitmap));
                map2.put("platform", device.platform);
                map2.put("version", device.version);
                map2.put("deviceModel", device.deviceModel);
                map2.put("deviceBrand", device.deviceBrand);
                map2.put("appName", device.appName);
                map2.put("appVersion", device.appVersion);
                map2.put("deviceId", device.deviceId);
                map2.put("cryptoUniqueKey", device.cryptoUniqueKey);
                serviceInfo2.deviceParams = map2;
                this.mBdLeSource.getStatusInfo(serviceInfo2, iResultListener);
                return;
            }
            return;
        }
        this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.21
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                TransportInfo transportInfo = (TransportInfo) new GetTransportInfo(DLNASourceImpl.this.mCastContext, device).execute();
                if (transportInfo == null) {
                    IResultListener iResultListener2 = iResultListener;
                    if (iResultListener2 != null) {
                        iResultListener2.onFail(22700011, "status info is null");
                        return;
                    }
                    return;
                }
                StatusInfo statusInfo = new StatusInfo();
                statusInfo.setStatus(transportInfo.currentTransportState);
                IResultListener iResultListener3 = iResultListener;
                if (iResultListener3 != null) {
                    iResultListener3.onSuccess(statusInfo);
                }
            }
        });
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void addDramaList(DramaBean[] dramaBeanArr, String str, IResultListener iResultListener) {
        if (isUseBdLedService()) {
            this.mBdLeSource.addDramaList(dramaBeanArr, str, iResultListener);
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void send(final DLNAServiceInfo dLNAServiceInfo, final String str, final ISendResultListener iSendResultListener) {
        this.singleThreadExecutor.execute(new Runnable() { // from class: com.byted.dlna.source.impl.DLNASourceImpl.13
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SourceCustomizedService sourceCustomizedService = DLNASourceImpl.this.mCustomizedService;
                if (sourceCustomizedService != null) {
                    sourceCustomizedService.sendMessage(dLNAServiceInfo, str, iSendResultListener);
                    return;
                }
                ISendResultListener iSendResultListener2 = iSendResultListener;
                if (iSendResultListener2 == null) {
                    return;
                }
                iSendResultListener2.onError(com.byted.dlna.source.utils.Utils.generateServiceInfo(dLNAServiceInfo), 22568600, "customize service is null");
            }
        });
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void setLoopMode(int i, int i2, IResultListener iResultListener) {
        if (isUseBdLedService()) {
            this.mBdLeSource.setLoopMode(i, i2, iResultListener);
        }
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public int detect(ServiceInfo serviceInfo, int i, int i2) {
        boolean z = true;
        if (this.controlPoint != null && serviceInfo != null) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" detect serviceInfo is");
            sb.append(serviceInfo);
            castLogger.d("DLNASourceImpl", StringBuilderCache.release(sb));
            DLNAServiceInfo dLNAServiceInfo = new DLNAServiceInfo();
            dLNAServiceInfo.name = serviceInfo.name;
            dLNAServiceInfo.ip = serviceInfo.ip;
            dLNAServiceInfo.port = serviceInfo.port;
            dLNAServiceInfo.deviceParams = serviceInfo.deviceParams;
            Device device = this.deviceManager.getDevice(dLNAServiceInfo);
            if (device == null) {
                return 22700001;
            }
            Map<String, String> map = serviceInfo.deviceParams;
            if (map == null || !Boolean.parseBoolean(map.get("isSupportBdle"))) {
                z = false;
            }
            if (DLNAOptionUtils.isEnablePrivateProtPlayOpt(this.mCastContext) && z) {
                serviceInfo.ip = device.getRemoteAddress();
                serviceInfo.port = device.getLeCustomizedRemotePort();
                int iDetect = this.mBdLeSource.detect(serviceInfo, i, i2);
                if (iDetect != 0) {
                    this.deviceManager.removeBdleDevice(device);
                }
                return iDetect;
            }
            return this.controlPoint.isCurrentDeviceOnline(device, i, i2);
        }
        CastLogger castLogger2 = this.mLogger;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" detect serviceInfo is null");
        if (serviceInfo != null) {
            z = false;
        }
        sb2.append(z);
        castLogger2.w("DLNASourceImpl", StringBuilderCache.release(sb2));
        return 22700009;
    }

    @Override // com.byted.dlna.source.impl.IDLNASource
    public void playDramaList(ServiceInfo serviceInfo, List<DramaBean> list, String str, IResultListener iResultListener) {
        if (isUseBdLedService()) {
            this.mBdLeSource.playDramaList(serviceInfo, list, str, iResultListener);
        }
    }

    public void trackDlnaBrowseError(Device device, int i, String str, String str2) throws JSONException {
        HashMap<String, String> map;
        if (device != null) {
            map = new HashMap<>();
            map.put("manufacture", device.getManufacture());
            map.put("friendlyName", device.getFriendlyName());
            map.put("location", device.getLocation());
            map.put("urlBase", device.getURLBase());
            map.put("modelName", device.getModelName());
            map.put("err_exception", str2);
        } else {
            map = null;
        }
        this.mMonitor.getSourceMonitor().sendDlnaBrowseError(i, str, map);
        if (this.mTeaEventTrack != null) {
            HashMap<String, String> map2 = new HashMap<>();
            if (device != null) {
                map2.putAll(device.getDeviceMap());
            }
            map2.put("err_code", String.valueOf(i));
            map2.put("err_msg", str);
            map2.put("err_exception", str2);
            this.mTeaEventTrack.trackDlnaBrowse("failure", map2);
        }
    }
}
