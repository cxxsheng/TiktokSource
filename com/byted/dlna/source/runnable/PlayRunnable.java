package com.byted.dlna.source.runnable;

import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.CommandExecuteStatus;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.Utils;
import com.byted.cast.common.utils.DLNAOptionUtils;
import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.dlna.source.action.Play;
import com.byted.dlna.source.action.Seek;
import com.byted.dlna.source.action.SetAVTransportURI;
import com.byted.dlna.source.api.DLNAPlayerInfo;
import com.byted.dlna.source.api.IDLNAPlayerListener;
import com.byted.dlna.source.bean.SetAvTransportURIInfo;
import com.byted.dlna.source.impl.DLNASourceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.cast.sourcecommon.monitor.SourceMonitor;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class PlayRunnable implements Runnable {
    public CallbackRunnable _d_p;
    public Device device;
    public IDLNAPlayerListener listener;
    public ContextManager.CastContext mCastContext;
    public String mConnectId;
    public DLNASourceImpl mDLNASourceImpl;
    public CastLogger mLogger;
    public CastMonitor mMonitor;
    public SourceMonitor mSourceMonitor;
    public DLNAPlayerInfo playerInfo;
    public TeaEventTrack teaEventTrack;

    private void trackUrlIsNull() throws JSONException {
        this.mSourceMonitor.LIZLLL(getCurrentDeviceInfo(), "BDDLNA failed due to null url in play info", 22500003, this.mConnectId, false);
        this.mSourceMonitor.LIZLLL(getDeviceInfoAndPlayerInfo(), "BDDLNA failed due to null url in play info", 22500003, this.mConnectId, true);
    }

    private String getContent() {
        if (this.playerInfo != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playInfo:");
            sb.append(this.playerInfo);
            sb.append(", device:");
            sb.append(this.device);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("url:, device:");
        sb2.append(this.device);
        return StringBuilderCache.release(sb2);
    }

    private HashMap<String, String> getDeviceInfoAndPlayerInfo() {
        HashMap<String, String> map = new HashMap<>();
        Device device = this.device;
        if (device != null) {
            map.putAll(device.getDeviceMap());
        } else {
            DLNAPlayerInfo dLNAPlayerInfo = this.playerInfo;
            if (dLNAPlayerInfo != null && dLNAPlayerInfo.getDevice() != null) {
                map.putAll(this.playerInfo.getDevice().getDeviceMap());
            }
        }
        DLNAPlayerInfo dLNAPlayerInfo2 = this.playerInfo;
        if (dLNAPlayerInfo2 != null) {
            map.putAll(dLNAPlayerInfo2.getPlayerInfoMap());
        }
        return map;
    }

    private HashMap<String, String> getCurrentDeviceInfo() {
        HashMap<String, String> map = new HashMap<>();
        map.put("url", "");
        Device device = this.device;
        if (device == null) {
            DLNAPlayerInfo dLNAPlayerInfo = this.playerInfo;
            if (dLNAPlayerInfo != null && dLNAPlayerInfo.getDevice() != null) {
                map.put("manufacture", this.playerInfo.getDevice().manufacture);
                map.put("friendlyName", this.playerInfo.getDevice().name);
            }
            return map;
        }
        map.put("manufacture", device.getManufacture());
        map.put("friendlyName", this.device.getFriendlyName());
        map.put("location", this.device.getLocation());
        return map;
    }

    private boolean shouldRePushWhenUpnpError() {
        int dlnaUpnpErrorRepushMode = DLNAOptionUtils.getDlnaUpnpErrorRepushMode(this.mCastContext);
        if (dlnaUpnpErrorRepushMode != 0 && this.device != null) {
            if (dlnaUpnpErrorRepushMode == 1) {
                return true;
            }
            if (dlnaUpnpErrorRepushMode == 2) {
                String[] dlnaUpnpErrorRepushManuList = DLNAOptionUtils.getDlnaUpnpErrorRepushManuList(this.mCastContext);
                if (dlnaUpnpErrorRepushManuList != null && dlnaUpnpErrorRepushManuList.length > 0) {
                    String manufacture = this.device.getManufacture();
                    for (String str : dlnaUpnpErrorRepushManuList) {
                        if (manufacture.contains(str)) {
                            return true;
                        }
                    }
                }
                String[] dlnaUpnpErrorRepushFriendlyNameList = DLNAOptionUtils.getDlnaUpnpErrorRepushFriendlyNameList(this.mCastContext);
                if (dlnaUpnpErrorRepushFriendlyNameList != null && dlnaUpnpErrorRepushFriendlyNameList.length > 0) {
                    String friendlyName = this.device.getFriendlyName();
                    for (String str2 : dlnaUpnpErrorRepushFriendlyNameList) {
                        if (friendlyName.contains(str2)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        if (this.device == null) {
            CastMonitor castMonitor = this.mMonitor;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PlayRunnable device == null ");
            sb.append(getContent());
            castMonitor.sendSourceEvent("BDDLNA_Play_Failure_Info", StringBuilderCache.release(sb), this.mConnectId);
        }
        if (this.playerInfo != null) {
            playPlayerInfo();
            return;
        }
        this.mLogger.i("PlayRunnable", "resume");
        boolean zBooleanValue = ((Boolean) new Play(this.mCastContext, this.device, this.playerInfo, this.mConnectId, true).execute()).booleanValue();
        CastLogger castLogger = this.mLogger;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("resume result ");
        sb2.append(zBooleanValue);
        castLogger.i("PlayRunnable", StringBuilderCache.release(sb2));
        if (zBooleanValue) {
            this.mLogger.d("PlayRunnable", "onStart");
        } else {
            notifyError(210040, 210012);
        }
    }

    private void playPlayerInfo() throws JSONException {
        boolean zIsSuccess;
        Device deviceUpdateCurrentDevice;
        DLNAPlayerInfo dLNAPlayerInfo = this.playerInfo;
        if (dLNAPlayerInfo != null && dLNAPlayerInfo.isFakePlay()) {
            pushSuccess();
            return;
        }
        SetAvTransportURIInfo aVTransportURI = setAVTransportURI(this.playerInfo);
        if (aVTransportURI != null) {
            zIsSuccess = aVTransportURI.isSuccess();
        } else {
            zIsSuccess = false;
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_DLNA_START_PLAY setAVTransportURI result ");
        sb.append(zIsSuccess);
        castLogger.i("PlayRunnable", StringBuilderCache.release(sb));
        if (zIsSuccess) {
            pushSuccess();
            return;
        }
        if (shouldRePushWhenUpnpError() && aVTransportURI != null && aVTransportURI.getCommandExecuteStatus().isUpnpError() && (deviceUpdateCurrentDevice = this.mDLNASourceImpl.updateCurrentDevice()) != null) {
            this.device = deviceUpdateCurrentDevice;
            aVTransportURI = setAVTransportURI(this.playerInfo);
            if (aVTransportURI != null) {
                zIsSuccess = aVTransportURI.isSuccess();
            }
            CastLogger castLogger2 = this.mLogger;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("_DLNA_START_PLAY setAVTransportURI re push result ");
            sb2.append(zIsSuccess);
            castLogger2.i("PlayRunnable", StringBuilderCache.release(sb2));
            if (zIsSuccess) {
                pushSuccess();
                return;
            }
        }
        CastLogger castLogger3 = this.mLogger;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("_DLNA_START_PLAY setAVTransportURI failure: ");
        sb3.append(aVTransportURI);
        castLogger3.w("PlayRunnable", StringBuilderCache.release(sb3));
        notifyError(210010, 210013);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("SetAVTransportURI failure ,");
        sb4.append(aVTransportURI);
        sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb4.append(getContent());
        this.mSourceMonitor.LJ(StringBuilderCache.release(sb4), this.playerInfo.getUrl(), this.mConnectId);
        if (aVTransportURI == null) {
            notifyError(22000001, "info is null");
            return;
        }
        CommandExecuteStatus commandExecuteStatus = aVTransportURI.getCommandExecuteStatus();
        if (commandExecuteStatus == null) {
            notifyError(22000002, "status is null");
        } else {
            notifyError(commandExecuteStatus.getPlayErrorCode(), commandExecuteStatus.getDescription());
        }
    }

    private void pushSuccess() throws JSONException {
        DLNAPlayerInfo dLNAPlayerInfo;
        if (this.listener != null && (dLNAPlayerInfo = this.playerInfo) != null && !dLNAPlayerInfo.isFakePlay()) {
            this.listener.onLoading();
        }
        this.mDLNASourceImpl.startQueryTransportState();
        this.mMonitor.sendSourceEvent("BDDLNA_Play_Cmd_Success", getContent(), this.mConnectId);
        trackDlnaPlay("success");
        DLNAPlayerInfo dLNAPlayerInfo2 = this.playerInfo;
        if (dLNAPlayerInfo2 != null && dLNAPlayerInfo2.isFakePlay()) {
            IDLNAPlayerListener iDLNAPlayerListener = this.listener;
            if (iDLNAPlayerListener != null) {
                iDLNAPlayerListener.onPlayCommandSuccess();
                return;
            }
            return;
        }
        boolean zBooleanValue = ((Boolean) new Play(this.mCastContext, this.device, this.playerInfo, this.mConnectId, false).execute()).booleanValue();
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_DLNA_START_PLAY play result ");
        sb.append(zBooleanValue);
        castLogger.i("PlayRunnable", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            IDLNAPlayerListener iDLNAPlayerListener2 = this.listener;
            if (iDLNAPlayerListener2 != null) {
                iDLNAPlayerListener2.onPlayCommandSuccess();
            }
            if (this.playerInfo.getStartPosition() != 0 && !DLNAOptionUtils.isEnableNewSeekLogic(this.mCastContext) && !((Boolean) new Seek(this.device, Utils.changeToTime(this.playerInfo.getStartPosition()), true).execute()).booleanValue()) {
                this.mLogger.w("PlayRunnable", "_DLNA_START_PLAY seek failure");
                notifyError(210090, 210012);
                Device device = this.device;
                if (device != null && device.getRootNode() != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Seek failure ");
                    sb2.append(getContent());
                    sb2.append(",deviceNode: ");
                    sb2.append(this.device.getRootNode().toString());
                    this.mSourceMonitor.LJ(StringBuilderCache.release(sb2), this.playerInfo.getUrl(), this.mConnectId);
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Seek failure ");
                sb3.append(getContent());
                sb3.append(",device:");
                sb3.append(this.device);
                this.mSourceMonitor.LJ(StringBuilderCache.release(sb3), this.playerInfo.getUrl(), this.mConnectId);
                return;
            }
            return;
        }
        this.mLogger.d("PlayRunnable", "Play failure");
        notifyError(210010, 210012);
        Device device2 = this.device;
        if (device2 != null && device2.getRootNode() != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Play failure ");
            sb4.append(getContent());
            sb4.append(",deviceNode: ");
            sb4.append(this.device.getRootNode().toString());
            this.mSourceMonitor.LJ(StringBuilderCache.release(sb4), this.playerInfo.getUrl(), this.mConnectId);
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("Play failure ");
        sb5.append(getContent());
        sb5.append(",device:");
        sb5.append(this.device);
        this.mSourceMonitor.LJ(StringBuilderCache.release(sb5), this.playerInfo.getUrl(), this.mConnectId);
    }

    private void trackDlnaPlay(String str) throws JSONException {
        if (this.teaEventTrack != null) {
            HashMap map = new HashMap();
            map.put("state", str);
            map.put("connect_id", this.mConnectId);
            map.put("cast_protocol", "BDDLNA");
            map.putAll(getDeviceInfoAndPlayerInfo());
            this.teaEventTrack.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_BDDLNA_PLAY, map);
        }
    }

    private SetAvTransportURIInfo setAVTransportURI(DLNAPlayerInfo dLNAPlayerInfo) throws JSONException {
        String friendlyName;
        if (!TextUtils.isEmpty(dLNAPlayerInfo.getUrl())) {
            Device device = this.device;
            if (device != null) {
                friendlyName = device.getFriendlyName();
            } else {
                friendlyName = "";
            }
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_DLNA_START_PLAY setAVTransportURI device:");
            sb.append(friendlyName);
            castLogger.i("PlayRunnable", StringBuilderCache.release(sb));
            return (SetAvTransportURIInfo) new SetAVTransportURI(this.mCastContext, this.device, dLNAPlayerInfo, this.mConnectId).execute();
        }
        trackUrlIsNull();
        return null;
    }

    private void notifyError(int i, String str) {
        IDLNAPlayerListener iDLNAPlayerListener = this.listener;
        if (iDLNAPlayerListener != null) {
            iDLNAPlayerListener.onError(i, str);
        }
    }

    private void notifyError(int i, int i2) {
        IDLNAPlayerListener iDLNAPlayerListener = this.listener;
        if (iDLNAPlayerListener != null) {
            iDLNAPlayerListener.onError(i, i2);
        }
    }

    public PlayRunnable(ContextManager.CastContext castContext, Device device, DLNASourceImpl dLNASourceImpl, IDLNAPlayerListener iDLNAPlayerListener) {
        this.device = device;
        this.listener = iDLNAPlayerListener;
        this.mDLNASourceImpl = dLNASourceImpl;
        this.mCastContext = castContext;
        this.mMonitor = ContextManager.getMonitor(castContext);
        this.teaEventTrack = ContextManager.getTeaEventTrack(this.mCastContext);
        this.mSourceMonitor = SourceMonitor.getSourceMonitor(castContext);
        this.mLogger = ContextManager.getLogger(this.mCastContext);
    }

    public PlayRunnable(ContextManager.CastContext castContext, Device device, DLNAPlayerInfo dLNAPlayerInfo, String str, DLNASourceImpl dLNASourceImpl, IDLNAPlayerListener iDLNAPlayerListener) {
        this.device = device;
        this.playerInfo = dLNAPlayerInfo;
        this.mConnectId = str;
        this.listener = iDLNAPlayerListener;
        this.mDLNASourceImpl = dLNASourceImpl;
        this.mCastContext = castContext;
        this.mMonitor = ContextManager.getMonitor(castContext);
        this.mLogger = ContextManager.getLogger(this.mCastContext);
        this.teaEventTrack = ContextManager.getTeaEventTrack(this.mCastContext);
        this.mSourceMonitor = SourceMonitor.getSourceMonitor(castContext);
    }
}
