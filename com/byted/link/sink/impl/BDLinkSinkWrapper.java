package com.byted.link.sink.impl;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.Logger;
import com.byted.cast.common.MainThreadExecutor;
import com.byted.cast.common.api.IActionListener;
import com.byted.cast.common.api.IBrowseDataListener;
import com.byted.cast.common.api.ICastSink;
import com.byted.cast.common.api.IMediaServiceListener;
import com.byted.cast.common.api.IReverseControl;
import com.byted.cast.common.api.ISendResultListener;
import com.byted.cast.common.api.IServerListener;
import com.byted.cast.common.api.cloud.ICastIdListener;
import com.byted.cast.common.api.multiple.IMultipleActiveControl;
import com.byted.cast.common.api.multiple.IMultipleLoader;
import com.byted.cast.common.bean.DanmakuBean;
import com.byted.cast.common.bean.DeviceInfo;
import com.byted.cast.common.bean.DramaBean;
import com.byted.cast.common.bean.Resolution;
import com.byted.cast.common.bean.Speed;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IInitListener;
import com.byted.cast.common.sink.CastInfo;
import com.byted.cast.common.sink.ClientInfo;
import com.byted.cast.common.sink.IMessageListener;
import com.byted.cast.common.sink.IMirrorListener;
import com.byted.cast.common.sink.IPreemptListener;
import com.byted.cast.common.sink.ISendResultListener;
import com.byted.cast.common.sink.IServerListener;
import com.byted.cast.common.sink.ISourceDeviceInfoListener;
import com.byted.cast.common.sink.ServerInfo;
import com.byted.cast.common.sink.ServiceInfo;
import com.byted.cast.common.sink.Statistics;
import com.byted.link.sink.api.BDLinkServiceInfo;
import com.byted.link.sink.api.BDLinkSink;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class BDLinkSinkWrapper implements ICastSink {
    public Handler mHandler;
    public MainThreadExecutor mainThreadExecutor = new MainThreadExecutor();
    public BDLinkSink bdLinkSink = new BDLinkSink();

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void addCastIdListener(ICastIdListener iCastIdListener) {
        ICastSink.CC.$default$addCastIdListener(this, iCastIdListener);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void deliverIntent(Intent intent) {
        ICastSink.CC.$default$deliverIntent(this, intent);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ DeviceInfo getDeviceInfo(String str) {
        return ICastSink.CC.$default$getDeviceInfo(this, str);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ IMultipleActiveControl getMultipleActiveControl() {
        return ICastSink.CC.$default$getMultipleActiveControl(this);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ IMultipleLoader getMultipleLoader() {
        return ICastSink.CC.$default$getMultipleLoader(this);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ Object getOption(int i, Object... objArr) {
        return ICastSink.CC.$default$getOption(this, i, objArr);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ Statistics getStatistics() {
        return ICastSink.CC.$default$getStatistics(this);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public String getVersion() {
        return "6.72.0.15";
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void requestIdrFromSource(CastInfo castInfo) {
        ICastSink.CC.$default$requestIdrFromSource(this, castInfo);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ boolean reverseConnect(String str, int i) {
        return ICastSink.CC.$default$reverseConnect(this, str, i);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ boolean reverseDisconnect() {
        return ICastSink.CC.$default$reverseDisconnect(this);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ boolean reverseInvite(String str) {
        return ICastSink.CC.$default$reverseInvite(this, str);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void send(CastInfo castInfo, String str, ISendResultListener iSendResultListener) {
        ICastSink.CC.$default$send(this, castInfo, str, iSendResultListener);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void setLogEnabled(boolean z) {
        ICastSink.CC.$default$setLogEnabled(this, z);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ void setMirrorListener(IMirrorListener iMirrorListener) {
        ICastSink.CC.$default$setMirrorListener(this, iMirrorListener);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public final /* synthetic */ boolean stopInvite(String str) {
        return ICastSink.CC.$default$stopInvite(this, str);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void stopServer() throws JSONException {
        this.bdLinkSink.stopServer();
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void stopSsdpServer() {
        this.bdLinkSink.stopSsdpServer();
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void destroy() {
        Handler handler = this.mHandler;
        if (handler != null) {
            QmiHandler.removeCallbacksAndMessages2(handler, null);
        }
    }

    @Override // com.byted.cast.common.api.ICastSink
    public ServiceInfo getServiceInfo() {
        BDLinkServiceInfo serviceInfo = this.bdLinkSink.getServiceInfo();
        if (serviceInfo == null) {
            return null;
        }
        ServiceInfo serviceInfo2 = new ServiceInfo();
        serviceInfo2.ip = serviceInfo.ip;
        serviceInfo2.ipv6 = serviceInfo.ipv6;
        serviceInfo2.port = serviceInfo.port;
        serviceInfo2.bdlinkVersion = "6.72.0.15";
        return serviceInfo2;
    }

    public BDLinkSinkWrapper() {
        TransmitHandler transmitHandler = new TransmitHandler(Dispatcher.getInstance().getByteCastThreadLooper());
        QmiHandler.setName2(transmitHandler, "BDLinkSinkWrapper_<init>_mHandler");
        this.mHandler = transmitHandler;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public List<ServiceInfo> getRegisterList() {
        ArrayList arrayList = new ArrayList();
        List<BDLinkServiceInfo> registerList = this.bdLinkSink.getRegisterList();
        if (registerList == null) {
            return null;
        }
        for (BDLinkServiceInfo bDLinkServiceInfo : registerList) {
            ServiceInfo serviceInfo = new ServiceInfo();
            serviceInfo.name = bDLinkServiceInfo.name;
            serviceInfo.ip = bDLinkServiceInfo.ip;
            serviceInfo.port = bDLinkServiceInfo.port;
            serviceInfo.types = bDLinkServiceInfo.types;
            serviceInfo.protocols = bDLinkServiceInfo.protocols;
            arrayList.add(serviceInfo);
        }
        return arrayList;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void setMediaServiceEnable(boolean z) {
        this.bdLinkSink.setMediaServiceEnable(z);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void setPrivateChannel(String str) {
        this.bdLinkSink.setPrivateChannel(str);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void setSourceDeviceInfoListener(ISourceDeviceInfoListener iSourceDeviceInfoListener) {
        this.bdLinkSink.setSourceDeviceInfoListener(iSourceDeviceInfoListener);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void setSsdpPrivateChannel(String str) {
        this.bdLinkSink.setSsdpPrivateChannel(str);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void startServer(String str) throws JSONException {
        this.bdLinkSink.startServer(str);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void startSsdpServer(String str) {
        this.bdLinkSink.startSsdpServer(str);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void upDateServerName(String str) {
        this.bdLinkSink.upDateServerName(str);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void setActionListener(final IActionListener iActionListener) {
        this.bdLinkSink.setActionListener(new IActionListener() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.4
            @Override // com.byted.cast.common.api.IActionListener
            public final /* synthetic */ void onAddDramaList(DramaBean[] dramaBeanArr, String str) {
                IActionListener.CC.$default$onAddDramaList(this, dramaBeanArr, str);
            }

            @Override // com.byted.cast.common.api.IActionListener
            public final /* synthetic */ void onRepeatMode(int i) {
                IActionListener.CC.$default$onRepeatMode(this, i);
            }

            @Override // com.byted.cast.common.api.IActionListener
            public void onAddVolume() {
                if (iActionListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.4.7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            Logger.d("BDLinkSinkWrapper", "addVolume");
                            iActionListener.onAddVolume();
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IActionListener
            public void onClearDramaList() {
                if (iActionListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.4.14
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            Logger.d("BDLinkSinkWrapper", "onClearDramaList");
                            iActionListener.onClearDramaList();
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IActionListener
            public void onPause() {
                if (iActionListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.4.3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            Logger.d("BDLinkSinkWrapper", "onPause");
                            iActionListener.onPause();
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IActionListener
            public void onPlayNextDrama() {
                if (iActionListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.4.11
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            Logger.d("BDLinkSinkWrapper", "onPlayNextDrama");
                            iActionListener.onPlayNextDrama();
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IActionListener
            public void onPlayPreDrama() {
                if (iActionListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.4.12
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            Logger.d("BDLinkSinkWrapper", "onPlayPreDrama");
                            iActionListener.onPlayPreDrama();
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IActionListener
            public void onStop() {
                if (iActionListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.4.4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            Logger.d("BDLinkSinkWrapper", "onStop");
                            iActionListener.onStop();
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IActionListener
            public void onSubVolume() {
                if (iActionListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.4.8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            Logger.d("BDLinkSinkWrapper", "subVolume");
                            iActionListener.onSubVolume();
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IActionListener
            public void onPlay(final float f) {
                if (iActionListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.4.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onPlay speed:");
                            sb.append(f);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iActionListener.onPlay(f);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IActionListener
            public void onPlayDramaId(final String str) {
                if (iActionListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.4.13
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onPlayDramaId dramaId:");
                            sb.append(str);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iActionListener.onPlayDramaId(str);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IActionListener
            public void onSetDramaList(final DramaBean[] dramaBeanArr) {
                if (iActionListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.4.10
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onSetDramaList dramaList:");
                            sb.append(dramaBeanArr);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iActionListener.onSetDramaList(dramaBeanArr);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IActionListener
            public void onSetUrlSuccess(final CastInfo castInfo) {
                if (iActionListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.4.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onSetUrlSuccess castInfo:");
                            sb.append(castInfo);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            CastInfo castInfo2 = castInfo;
                            castInfo2.protocol = 2;
                            iActionListener.onSetUrlSuccess(com.byted.cast.common.Utils.conversionCastInfo(castInfo2));
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IActionListener
            public void onSpeed(final float f) {
                if (iActionListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.4.9
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onSpeed:");
                            sb.append(f);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iActionListener.onSpeed(f);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IActionListener
            public void onVolume(final int i) {
                if (iActionListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.4.6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onVolume desiredVolume:");
                            sb.append(i);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iActionListener.onVolume(i);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IActionListener
            public void onSeek(final long j, final int i) {
                if (iActionListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.4.5
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onSeek position:");
                            sb.append(j);
                            sb.append(", tag:");
                            sb.append(i);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iActionListener.onSeek(j, i);
                        }
                    });
                }
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void setBrowseDataListener(final IBrowseDataListener iBrowseDataListener) {
        this.bdLinkSink.setBrowseDataListener(new IBrowseDataListener() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.8
            @Override // com.byted.cast.common.api.IBrowseDataListener
            public String getBrowseData() {
                IBrowseDataListener iBrowseDataListener2 = iBrowseDataListener;
                if (iBrowseDataListener2 != null) {
                    return iBrowseDataListener2.getBrowseData();
                }
                return "";
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void setMediaServiceListener(final IMediaServiceListener iMediaServiceListener) {
        if (iMediaServiceListener == null) {
            return;
        }
        this.bdLinkSink.setMediaServiceListener(new IMediaServiceListener() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.9
            @Override // com.byted.cast.common.api.IMediaServiceListener
            public final /* synthetic */ String getMediaInfo(String str) {
                return IMediaServiceListener.CC.$default$getMediaInfo(this, str);
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public final /* synthetic */ void onError(String str, int i, String str2) {
                IMediaServiceListener.CC.$default$onError(this, str, i, str2);
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public final /* synthetic */ void onRepeatMode(String str, int i) {
                IMediaServiceListener.CC.$default$onRepeatMode(this, str, i);
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public int getCurrentPosition(String str) {
                if (TextUtils.isEmpty(str)) {
                    return -1;
                }
                return iMediaServiceListener.getCurrentPosition(str);
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public String getDramaId(String str) {
                if (TextUtils.isEmpty(str)) {
                    return "";
                }
                return iMediaServiceListener.getDramaId(str);
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public DramaBean[] getDramaList(String str) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                return iMediaServiceListener.getDramaList(str);
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public int getDuration(String str) {
                if (TextUtils.isEmpty(str)) {
                    return -1;
                }
                return iMediaServiceListener.getDuration(str);
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public String getPlayState(String str) {
                if (TextUtils.isEmpty(str)) {
                    return "";
                }
                return iMediaServiceListener.getPlayState(str);
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public int getVolume(String str) {
                if (TextUtils.isEmpty(str)) {
                    return -1;
                }
                return iMediaServiceListener.getVolume(str);
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public void onAddVolume(final String str) {
                if (!TextUtils.isEmpty(str) && iMediaServiceListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.9.8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("mediaService onAddVolume clientId:");
                            sb.append(str);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iMediaServiceListener.onAddVolume(str);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public void onClearDramaList(final String str) {
                if (!TextUtils.isEmpty(str) && iMediaServiceListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.9.14
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("mediaService onClearDramaList clientId:");
                            sb.append(str);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iMediaServiceListener.onClearDramaList(str);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public void onPause(final String str) {
                if (!TextUtils.isEmpty(str) && iMediaServiceListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.9.4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("mediaService onPause clientId:");
                            sb.append(str);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iMediaServiceListener.onPause(str);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public void onPlayNextDrama(final String str) {
                if (!TextUtils.isEmpty(str) && iMediaServiceListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.9.11
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("mediaService onPlayNextDrama clientId:");
                            sb.append(str);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iMediaServiceListener.onPlayNextDrama(str);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public void onPlayPreDrama(final String str) {
                if (!TextUtils.isEmpty(str) && iMediaServiceListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.9.12
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("mediaService onPlayPreDrama clientId:");
                            sb.append(str);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iMediaServiceListener.onPlayPreDrama(str);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public void onSetUrlSuccess(final CastInfo castInfo) {
                if (castInfo != null && iMediaServiceListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.9.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("mediaService onPlay castInfo:");
                            sb.append(castInfo);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iMediaServiceListener.onSetUrlSuccess(castInfo);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public void onStop(final String str) {
                if (!TextUtils.isEmpty(str) && iMediaServiceListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.9.5
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("mediaService onStop clientId:");
                            sb.append(str);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iMediaServiceListener.onStop(str);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public void onSubVolume(final String str) {
                if (!TextUtils.isEmpty(str) && iMediaServiceListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.9.9
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("mediaService onSubVolume clientId:");
                            sb.append(str);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iMediaServiceListener.onSubVolume(str);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public void onDanmakuSetting(final String str, final DanmakuBean danmakuBean) {
                if (!TextUtils.isEmpty(str) && iMediaServiceListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.9.15
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("mediaService onDanmakuSetting clientId:");
                            sb.append(str);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iMediaServiceListener.onDanmakuSetting(str, danmakuBean);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public void onPlay(final String str, final float f) {
                if (!TextUtils.isEmpty(str) && iMediaServiceListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.9.3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("mediaService onPlay clientId:");
                            sb.append(str);
                            sb.append(" speed:");
                            sb.append(f);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iMediaServiceListener.onPlay(str, f);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public void onPlayDramaId(final String str, final String str2) {
                if (!TextUtils.isEmpty(str) && iMediaServiceListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.9.13
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("mediaService onPlayDramaId clientId:");
                            sb.append(str);
                            sb.append(", dramaId:");
                            sb.append(str2);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iMediaServiceListener.onPlayDramaId(str, str2);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public void onResolution(final String str, final Resolution resolution) {
                if (!TextUtils.isEmpty(str) && iMediaServiceListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.9.16
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("mediaService onResolution clientId:");
                            sb.append(str);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iMediaServiceListener.onResolution(str, resolution);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public void onSetDramaList(final String str, final DramaBean[] dramaBeanArr) {
                if (!TextUtils.isEmpty(str) && iMediaServiceListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.9.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("mediaService onSetDramaList clientId:");
                            sb.append(str);
                            sb.append(" dramaList:");
                            sb.append(dramaBeanArr);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iMediaServiceListener.onSetDramaList(str, dramaBeanArr);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public void onSpeed(final String str, final Speed speed) {
                if (!TextUtils.isEmpty(str) && iMediaServiceListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.9.17
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("mediaService onSpeed clientId:");
                            sb.append(str);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iMediaServiceListener.onSpeed(str, speed);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public void onVolume(final String str, final int i) {
                if (!TextUtils.isEmpty(str) && iMediaServiceListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.9.7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("mediaService onVolume clientId:");
                            sb.append(str);
                            sb.append(", desiredVolume:");
                            sb.append(i);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iMediaServiceListener.onVolume(str, i);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public void onSpeed(final String str, final float f) {
                if (!TextUtils.isEmpty(str) && iMediaServiceListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.9.10
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("mediaService onSpeed clientId:");
                            sb.append(str);
                            sb.append(", speed:");
                            sb.append(f);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iMediaServiceListener.onSpeed(str, f);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public void onAddDramaList(final String str, final DramaBean[] dramaBeanArr, final String str2) {
                if (!TextUtils.isEmpty(str) && iMediaServiceListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.9.18
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("mediaService onSpeed clientId:");
                            sb.append(str);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iMediaServiceListener.onAddDramaList(str, dramaBeanArr, str2);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IMediaServiceListener
            public void onSeek(final String str, final long j, final int i) {
                if (!TextUtils.isEmpty(str) && iMediaServiceListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.9.6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("mediaService onSeek clientId:");
                            sb.append(str);
                            sb.append(", position:");
                            sb.append(j);
                            Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                            iMediaServiceListener.onSeek(str, j, i);
                        }
                    });
                }
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void setMessageListener(final IMessageListener iMessageListener) {
        this.bdLinkSink.setMessageListener(new com.byted.link.sink.api.IMessageListener() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.7
            @Override // com.byted.link.sink.api.IMessageListener
            public String onMessageSync(String str) {
                IMessageListener iMessageListener2 = iMessageListener;
                if (iMessageListener2 != null) {
                    return iMessageListener2.onMessageSync(str);
                }
                return "";
            }

            @Override // com.byted.link.sink.api.IMessageListener
            public void onMessage(final BDLinkServiceInfo bDLinkServiceInfo, final String str) {
                if (bDLinkServiceInfo != null && iMessageListener != null && !TextUtils.isEmpty(str)) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.7.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            ServiceInfo serviceInfo = new ServiceInfo();
                            BDLinkServiceInfo bDLinkServiceInfo2 = bDLinkServiceInfo;
                            serviceInfo.data = bDLinkServiceInfo2.data;
                            serviceInfo.ip = bDLinkServiceInfo2.ip;
                            serviceInfo.name = bDLinkServiceInfo2.name;
                            serviceInfo.port = bDLinkServiceInfo2.port;
                            serviceInfo.types = bDLinkServiceInfo2.types;
                            serviceInfo.protocols = bDLinkServiceInfo2.protocols;
                            iMessageListener.onMessage(serviceInfo, str);
                        }
                    });
                }
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void setPreemptListener(final IPreemptListener iPreemptListener) {
        this.bdLinkSink.setPreemptListener(new IPreemptListener() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.6
            @Override // com.byted.cast.common.sink.IPreemptListener
            public final /* synthetic */ void onPreempt(String str, ClientInfo clientInfo) {
                IPreemptListener.CC.$default$onPreempt(this, str, clientInfo);
            }

            @Override // com.byted.cast.common.sink.IPreemptListener
            public void onPreempt(ClientInfo clientInfo) {
                if (iPreemptListener != null) {
                    ClientInfo clientInfo2 = new ClientInfo();
                    clientInfo2.clientID = clientInfo.clientID;
                    clientInfo2.icon = clientInfo.icon;
                    clientInfo2.mirrorSourceType = clientInfo.mirrorSourceType;
                    clientInfo2.name = clientInfo.name;
                    clientInfo2.sourceType = clientInfo.sourceType;
                    clientInfo2.ip = clientInfo.ip;
                    iPreemptListener.onPreempt("BDLink", clientInfo2);
                }
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void setReverseControl(final IReverseControl iReverseControl) {
        if (iReverseControl == null) {
            return;
        }
        this.bdLinkSink.setReverseControl(new IReverseControl() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.5
            @Override // com.byted.cast.common.api.IReverseControl
            public final /* synthetic */ String getDramaId() {
                return IReverseControl.CC.$default$getDramaId(this);
            }

            @Override // com.byted.cast.common.api.IReverseControl
            public final /* synthetic */ DramaBean[] getDramaList() {
                return IReverseControl.CC.$default$getDramaList(this);
            }

            @Override // com.byted.cast.common.api.IReverseControl
            public long getCurrentPosition() {
                return iReverseControl.getCurrentPosition();
            }

            @Override // com.byted.cast.common.api.IReverseControl
            public long getDuration() {
                return iReverseControl.getDuration();
            }

            @Override // com.byted.cast.common.api.IReverseControl
            public String getPlayState() {
                return iReverseControl.getPlayState();
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void setServerListener(final IServerListener iServerListener) {
        this.bdLinkSink.setServerListener(new IServerListener() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.3
            @Override // com.byted.cast.common.sink.IServerListener
            public void onConnect(int i, ClientInfo clientInfo) {
            }

            @Override // com.byted.cast.common.sink.IServerListener
            public void onDisconnect(int i, ClientInfo clientInfo) {
            }

            @Override // com.byted.cast.common.sink.IServerListener
            public void onStop(final int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStop serviceId:");
                sb.append(i);
                Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                if (iServerListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.3.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iServerListener.onStop(i);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.sink.IServerListener
            public void onStart(final int i, final ServerInfo serverInfo) {
                Handler handler;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStart id:");
                sb.append(i);
                sb.append(", serviceInfo:");
                sb.append(serverInfo);
                Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                if (iServerListener != null && (handler = BDLinkSinkWrapper.this.mHandler) != null) {
                    handler.post(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.3.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            if (serverInfo == null) {
                                return;
                            }
                            ServerInfo serverInfo2 = new ServerInfo();
                            ServerInfo serverInfo3 = serverInfo;
                            serverInfo2.surfaceType = serverInfo3.surfaceType;
                            serverInfo2.showFps = serverInfo3.showFps;
                            serverInfo2.serviceStatus = serverInfo3.serviceStatus;
                            serverInfo2.serverPort = serverInfo3.serverPort;
                            serverInfo2.resolution = serverInfo3.resolution;
                            serverInfo2.remotePort = serverInfo3.remotePort;
                            serverInfo2.playerType = serverInfo3.playerType;
                            serverInfo2.networkName = serverInfo3.networkName;
                            serverInfo2.netDelay = serverInfo3.netDelay;
                            serverInfo2.maxFps = serverInfo3.maxFps;
                            serverInfo2.localPreemptModel = serverInfo3.localPreemptModel;
                            serverInfo2.language = serverInfo3.language;
                            serverInfo2.forceResetMirrorPlayer = serverInfo3.forceResetMirrorPlayer;
                            serverInfo2.displayMode = serverInfo3.displayMode;
                            serverInfo2.deviceName = serverInfo3.deviceName;
                            serverInfo2.cloudPreemptModel = serverInfo3.cloudPreemptModel;
                            serverInfo2.aliasName = "BDLink";
                            iServerListener.onStart(i, serverInfo2);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.sink.IServerListener
            public void onError(final int i, final int i2, final String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError serviceId: ");
                sb.append(i);
                sb.append("errCode:");
                sb.append(i2);
                sb.append(", errMsg:");
                sb.append(str);
                Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                if (iServerListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.3.3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iServerListener.onError(i, i2, str);
                        }
                    });
                }
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void setServerListener(final com.byted.cast.common.api.IServerListener iServerListener) {
        this.bdLinkSink.setServerListener(new com.byted.cast.common.api.IServerListener() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.2
            @Override // com.byted.cast.common.api.IServerListener
            public final /* synthetic */ void onAudioFrame(byte[] bArr, int i, int i2, int i3, int i4, long j) {
                IServerListener.CC.$default$onAudioFrame(this, bArr, i, i2, i3, i4, j);
            }

            @Override // com.byted.cast.common.api.IServerListener
            public void onAuthSDK(int i, int i2) {
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final /* synthetic */ void onConnect(int i, ClientInfo clientInfo) {
                IServerListener.CC.$default$onConnect(this, i, clientInfo);
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final /* synthetic */ void onDisconnect(int i, ClientInfo clientInfo) {
                IServerListener.CC.$default$onDisconnect(this, i, clientInfo);
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final /* synthetic */ void onSinkLatencyStat(int i, String str, String str2) {
                IServerListener.CC.$default$onSinkLatencyStat(this, i, str, str2);
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final /* synthetic */ void onSinkStuckStat(int i, String str, String str2) {
                IServerListener.CC.$default$onSinkStuckStat(this, i, str, str2);
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final /* synthetic */ void onStart(int i) {
                IServerListener.CC.$default$onStart(this, i);
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final /* synthetic */ boolean onStartMirrorAuthorization() {
                return IServerListener.CC.$default$onStartMirrorAuthorization(this);
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final /* synthetic */ void onStartRecorder(int i) {
                Logger.d("onStartRecorder");
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final /* synthetic */ void onStatistics(Statistics statistics) {
                IServerListener.CC.$default$onStatistics(this, statistics);
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final /* synthetic */ void onStopRecorder(int i) {
                Logger.d("onStopRecorder");
            }

            @Override // com.byted.cast.common.api.IServerListener
            public void onStop(final int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStop serviceId:");
                sb.append(i);
                Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                if (iServerListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.2.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iServerListener.onStop(i);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IServerListener
            public void onCast(final int i, final CastInfo castInfo) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCast clientId:");
                sb.append(i);
                sb.append(",CastInfo:");
                sb.append(castInfo);
                Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                if (iServerListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.2.4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            CastInfo castInfo2 = castInfo;
                            castInfo2.protocol = 2;
                            iServerListener.onCast(i, com.byted.cast.common.Utils.conversionCastInfo(castInfo2));
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IServerListener
            public void onStart(final int i, final ServerInfo serverInfo) {
                Handler handler;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStart id:");
                sb.append(i);
                sb.append(", serviceInfo:");
                sb.append(serverInfo);
                Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                if (iServerListener != null && (handler = BDLinkSinkWrapper.this.mHandler) != null) {
                    handler.post(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.2.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            if (serverInfo == null) {
                                return;
                            }
                            ServerInfo serverInfo2 = new ServerInfo();
                            ServerInfo serverInfo3 = serverInfo;
                            serverInfo2.surfaceType = serverInfo3.surfaceType;
                            serverInfo2.showFps = serverInfo3.showFps;
                            serverInfo2.serviceStatus = serverInfo3.serviceStatus;
                            serverInfo2.serverPort = serverInfo3.serverPort;
                            serverInfo2.resolution = serverInfo3.resolution;
                            serverInfo2.remotePort = serverInfo3.remotePort;
                            serverInfo2.playerType = serverInfo3.playerType;
                            serverInfo2.networkName = serverInfo3.networkName;
                            serverInfo2.netDelay = serverInfo3.netDelay;
                            serverInfo2.maxFps = serverInfo3.maxFps;
                            serverInfo2.localPreemptModel = serverInfo3.localPreemptModel;
                            serverInfo2.language = serverInfo3.language;
                            serverInfo2.forceResetMirrorPlayer = serverInfo3.forceResetMirrorPlayer;
                            serverInfo2.displayMode = serverInfo3.displayMode;
                            serverInfo2.deviceName = serverInfo3.deviceName;
                            serverInfo2.cloudPreemptModel = serverInfo3.cloudPreemptModel;
                            serverInfo2.aliasName = "BDLink";
                            iServerListener.onStart(i, serverInfo2);
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.api.IServerListener
            public void onError(final int i, final int i2, final int i3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError id:");
                sb.append(i);
                sb.append(", what:");
                sb.append(i2);
                sb.append(", extra:");
                sb.append(i3);
                Logger.d("BDLinkSinkWrapper", StringBuilderCache.release(sb));
                if (iServerListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.2.3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iServerListener.onError(i, i2, i3);
                        }
                    });
                }
            }
        });
    }

    @Override // com.byted.cast.common.api.ICastSink
    public Object setOption(int i, Object... objArr) throws JSONException {
        if (i != 10054) {
            return null;
        }
        this.bdLinkSink.sendDramaInfo();
        return Boolean.TRUE;
    }

    @Override // com.byted.cast.common.api.ICastSink
    public String sendSync(ServiceInfo serviceInfo, String str) {
        BDLinkServiceInfo bDLinkServiceInfo = new BDLinkServiceInfo();
        bDLinkServiceInfo.name = serviceInfo.name;
        bDLinkServiceInfo.ip = serviceInfo.ip;
        bDLinkServiceInfo.port = serviceInfo.port;
        bDLinkServiceInfo.types = serviceInfo.types;
        bDLinkServiceInfo.protocols = serviceInfo.protocols;
        return this.bdLinkSink.sendSync(bDLinkServiceInfo, str);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public boolean notifyPreempt(boolean z, ClientInfo clientInfo) {
        ClientInfo clientInfo2 = new ClientInfo();
        clientInfo2.clientID = clientInfo.clientID;
        clientInfo2.name = clientInfo.name;
        clientInfo2.icon = clientInfo.icon;
        clientInfo2.sourceType = clientInfo.sourceType;
        clientInfo2.mirrorSourceType = clientInfo.mirrorSourceType;
        clientInfo2.ip = clientInfo.ip;
        return this.bdLinkSink.notifyPreempt(z, clientInfo2);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void init(Context context, Config config, IInitListener iInitListener) throws JSONException {
        this.bdLinkSink.init(context, config);
    }

    @Override // com.byted.cast.common.api.ICastSink
    public void send(ServiceInfo serviceInfo, String str, final com.byted.cast.common.sink.ISendResultListener iSendResultListener) throws JSONException {
        BDLinkServiceInfo bDLinkServiceInfo = new BDLinkServiceInfo();
        bDLinkServiceInfo.name = serviceInfo.name;
        bDLinkServiceInfo.ip = serviceInfo.ip;
        bDLinkServiceInfo.port = serviceInfo.port;
        bDLinkServiceInfo.types = serviceInfo.types;
        bDLinkServiceInfo.protocols = serviceInfo.protocols;
        this.bdLinkSink.send(bDLinkServiceInfo, str, new com.byted.cast.common.sink.ISendResultListener() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.1
            @Override // com.byted.cast.common.api.ISendResultListener
            public final /* synthetic */ void onFailure(int i, String str2) {
                ISendResultListener.CC.$default$onFailure(this, i, str2);
            }

            @Override // com.byted.cast.common.sink.ISendResultListener, com.byted.cast.common.api.ISendResultListener
            public final /* synthetic */ void onReceive(String str2) {
                ISendResultListener.CC.$default$onReceive(this, str2);
            }

            @Override // com.byted.cast.common.sink.ISendResultListener, com.byted.cast.common.api.ISendResultListener
            public void onSuccess() {
                if (iSendResultListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.1.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iSendResultListener.onSuccess();
                        }
                    });
                }
            }

            @Override // com.byted.cast.common.sink.ISendResultListener
            public void onError(final String str2, final int i, final String str3) {
                if (iSendResultListener != null) {
                    BDLinkSinkWrapper.this.mainThreadExecutor.execute(new Runnable() { // from class: com.byted.link.sink.impl.BDLinkSinkWrapper.1.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            iSendResultListener.onError(str2, i, str3);
                        }
                    });
                }
            }
        });
    }
}
