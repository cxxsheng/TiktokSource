package com.byted.cast.vcast;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.projection.MediaProjection;
import android.os.Build;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.config.Config;
import com.byted.cast.mediacommon.IMediaRecorder;
import com.byted.cast.mediacommon.IMediaRecorderCallback;
import com.byted.cast.mediacommon.MediaSetting;
import com.byted.cast.mediacommon.render.parameters.CodecId;
import com.byted.cast.mediacommon.utils.HandlerWrapper;
import com.byted.cast.mediacommon.utils.Logger;
import com.byted.cast.vcast.api.ILocalServerListener;
import com.byted.cast.vcast.net.NetWorkChangeListener;
import com.byted.cast.vcast.server.ConnectionService;
import com.byted.cast.vcast.server.INativeServerListener;
import com.byted.cast.vcast.server.LogLevel;
import com.byted.cast.vcast.server.NativeServer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes43.dex */
public class LocalServer {
    public boolean bIsOverSeas;
    public String filesDir;
    public Config mConfig;
    public Context mContext;
    public ILocalServerListener mListener;
    public final LocalServerThread mLocalServerThread;
    public final HandlerWrapper mLocalServerThreadHandler;
    public CastLogger mLogger;
    public IMediaRecorder mMediaRecorder;
    public CastMonitor mMonitor;
    public NativeServer mNativeServer;
    public MediaSetting mSetting;
    public NetWorkChangeListener netWorkChangReceiver;
    public Object vLock = new Object();
    public volatile boolean bSet = false;
    public volatile int bAuthorization = 0;
    public boolean bStartServer = false;
    public boolean bEnableNetWorkListener = false;
    public boolean bNeddRequestProjection = true;
    public boolean bStartRecorder = false;
    public boolean bIsSink = false;
    public boolean bNetworkWatcher = true;
    public INativeServerListener mNativeServerListener = new INativeServerListener() { // from class: com.byted.cast.vcast.LocalServer.1
        public volatile boolean bPause;
        public volatile int currentLevel = 1;
        public double a = 20.0d;
        public double b = 20.0d;

        private int getLevel(int i) {
            if (i < 50) {
                return 16384;
            }
            if (i < 100) {
                return 8192;
            }
            if (i < 200) {
                return 4096;
            }
            if (i < 400) {
                return 2048;
            }
            if (i < 800) {
                return 1024;
            }
            return i < 1600 ? 512 : 128;
        }

        @Override // com.byted.cast.vcast.server.INativeServerListener
        public void onStopServer() {
            LocalServer.this.mNativeServer.logger(LogLevel.LL_INFO, "LocalServer", "onStopCastProxy");
            ILocalServerListener iLocalServerListener = LocalServer.this.mListener;
            if (iLocalServerListener != null) {
                iLocalServerListener.onStop();
            }
        }

        @Override // com.byted.cast.vcast.server.INativeServerListener
        public int onStartMirrorAuthorization() {
            NativeServer nativeServer = LocalServer.this.mNativeServer;
            LogLevel logLevel = LogLevel.LL_INFO;
            nativeServer.logger(logLevel, "LocalServer", "onStartMirrorAuthorization ");
            LocalServer localServer = LocalServer.this;
            if (localServer.mListener != null) {
                localServer.bSet = false;
                LocalServer.this.bAuthorization = 0;
                LocalServer.this.mListener.onStartMirrorAuthorization();
                NativeServer nativeServer2 = LocalServer.this.mNativeServer;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setAuthorizationState bSet:");
                sb.append(LocalServer.this.bSet);
                nativeServer2.logger(logLevel, "LocalServer", StringBuilderCache.release(sb));
                synchronized (LocalServer.this.vLock) {
                    if (!LocalServer.this.bSet) {
                        LocalServer.this.mNativeServer.logger(logLevel, "LocalServer", "setAuthorizationState waitting ...");
                        try {
                            LocalServer.this.vLock.wait(30000L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }
                NativeServer nativeServer3 = LocalServer.this.mNativeServer;
                LogLevel logLevel2 = LogLevel.LL_INFO;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setAuthorizationState bAuthorization:");
                sb2.append(LocalServer.this.bAuthorization);
                nativeServer3.logger(logLevel2, "LocalServer", StringBuilderCache.release(sb2));
                return LocalServer.this.bAuthorization;
            }
            return 1;
        }

        private int getPreValue(int i) {
            double d = this.a * 0.2d;
            double d2 = this.b;
            double d3 = d + (0.3d * d2) + (i * 0.5d);
            this.a = d2;
            this.b = d3;
            return (int) d3;
        }

        @Override // com.byted.cast.vcast.server.INativeServerListener
        public boolean onRequestScreenshot(String str) {
            LocalServer.this.mNativeServer.logger(LogLevel.LL_INFO, "LocalServer", "onRequestScreenshot ");
            IMediaRecorder iMediaRecorder = LocalServer.this.mMediaRecorder;
            if (iMediaRecorder != null) {
                return iMediaRecorder.getPicture(str);
            }
            return false;
        }

        @Override // com.byted.cast.vcast.server.INativeServerListener
        public void onStartServer(int i) {
            NativeServer nativeServer = LocalServer.this.mNativeServer;
            LogLevel logLevel = LogLevel.LL_INFO;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStartServer:");
            sb.append(i);
            nativeServer.logger(logLevel, "LocalServer", StringBuilderCache.release(sb));
            ILocalServerListener iLocalServerListener = LocalServer.this.mListener;
            if (iLocalServerListener != null) {
                iLocalServerListener.onStart(i);
            }
        }

        @Override // com.byted.cast.vcast.server.INativeServerListener
        public void onStuck(int i, int i2) {
            LocalServer.this.mListener.onStuck(i, i2);
        }

        @Override // com.byted.cast.vcast.server.INativeServerListener
        public void onError(int i, String str) {
            ILocalServerListener iLocalServerListener = LocalServer.this.mListener;
            if (iLocalServerListener != null) {
                iLocalServerListener.onError(i, str);
            }
        }

        @Override // com.byted.cast.vcast.server.INativeServerListener
        public void onLogger(LogLevel logLevel, String str) {
            ILocalServerListener iLocalServerListener = LocalServer.this.mListener;
            if (iLocalServerListener != null) {
                iLocalServerListener.onLogger(logLevel, str);
            }
        }

        @Override // com.byted.cast.vcast.server.INativeServerListener
        public void onMonitor(String str, String str2) {
            ILocalServerListener iLocalServerListener = LocalServer.this.mListener;
            if (iLocalServerListener != null) {
                iLocalServerListener.onMonitor(str, str2);
            }
        }

        @Override // com.byted.cast.vcast.server.INativeServerListener
        public void onCastRequest(String str, String str2) {
            LocalServer.this.mNativeServer.logger(LogLevel.LL_INFO, "LocalServer", "onCastRequest ");
            ILocalServerListener iLocalServerListener = LocalServer.this.mListener;
            if (iLocalServerListener != null) {
                iLocalServerListener.onCastRequest(str, str2);
            }
        }

        @Override // com.byted.cast.vcast.server.INativeServerListener
        public void onMessage(String str, String str2) {
            NativeServer nativeServer = LocalServer.this.mNativeServer;
            LogLevel logLevel = LogLevel.LL_INFO;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMessage ");
            sb.append(str);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(str2);
            nativeServer.logger(logLevel, "LocalServer", StringBuilderCache.release(sb));
            if (str.equals("requestIDR")) {
                IMediaRecorder iMediaRecorder = LocalServer.this.mMediaRecorder;
                if (iMediaRecorder != null) {
                    iMediaRecorder.requestIDR();
                    return;
                }
                return;
            }
            if (str.equals("insertFrame")) {
                IMediaRecorder iMediaRecorder2 = LocalServer.this.mMediaRecorder;
                if (iMediaRecorder2 == null) {
                    return;
                }
                iMediaRecorder2.insertFrame();
                return;
            }
            ILocalServerListener iLocalServerListener = LocalServer.this.mListener;
            if (iLocalServerListener == null) {
                return;
            }
            iLocalServerListener.onMessage(str, str2);
        }

        @Override // com.byted.cast.vcast.server.INativeServerListener
        public void onStatistics(int i, int i2) {
            ILocalServerListener iLocalServerListener = LocalServer.this.mListener;
            if (iLocalServerListener != null && i2 > 0) {
                iLocalServerListener.onStatistics(i2);
                LocalServer.this.mListener.onMonitor("VASTCAST_STATISTICS", String.valueOf(i2));
            }
            if (LocalServer.this.mMediaRecorder != null) {
                if (i > 0) {
                    if (i > 20) {
                        if (!this.bPause) {
                            NativeServer nativeServer = LocalServer.this.mNativeServer;
                            LogLevel logLevel = LogLevel.LL_INFO;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onStatistics mMediaRecorder will pause, current size ");
                            sb.append(i);
                            nativeServer.logger(logLevel, "LocalServer", StringBuilderCache.release(sb));
                            LocalServer.this.mMediaRecorder.pause();
                            this.bPause = true;
                        }
                    } else if (i < 10 && this.bPause) {
                        NativeServer nativeServer2 = LocalServer.this.mNativeServer;
                        LogLevel logLevel2 = LogLevel.LL_INFO;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onStatistics mMediaRecorder will resume, current size ");
                        sb2.append(i);
                        nativeServer2.logger(logLevel2, "LocalServer", StringBuilderCache.release(sb2));
                        LocalServer.this.mMediaRecorder.resume();
                        this.bPause = false;
                    }
                }
                if (i2 > 0) {
                    int preValue = getPreValue(i2);
                    int level = getLevel(preValue);
                    NativeServer nativeServer3 = LocalServer.this.mNativeServer;
                    LogLevel logLevel3 = LogLevel.LL_INFO;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onStatistics delay:");
                    sb3.append(i2);
                    sb3.append(" pre:");
                    sb3.append(preValue);
                    nativeServer3.logger(logLevel3, "LocalServer", StringBuilderCache.release(sb3));
                    if (this.currentLevel != level) {
                        NativeServer nativeServer4 = LocalServer.this.mNativeServer;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("onStatistics mMediaRecorder setBitrateKps ");
                        sb4.append(level);
                        sb4.append("kbps, delay ");
                        sb4.append(i2);
                        nativeServer4.logger(logLevel3, "LocalServer", StringBuilderCache.release(sb4));
                        this.currentLevel = level;
                    }
                }
            }
        }

        @Override // com.byted.cast.vcast.server.INativeServerListener
        public void onCancelRequest(String str, long j, long j2) {
            LocalServer.this.mNativeServer.logger(LogLevel.LL_INFO, "LocalServer", "onCancelRequest ");
            ILocalServerListener iLocalServerListener = LocalServer.this.mListener;
            if (iLocalServerListener != null) {
                iLocalServerListener.onCancelRequest(str, j, j2);
            }
        }

        @Override // com.byted.cast.vcast.server.INativeServerListener
        public void onReceiveAudio(String str, CodecId codecId, byte[] bArr, long j) {
            LocalServer.this.mNativeServer.logger(LogLevel.LL_INFO, "LocalServer", "onReceiveAudio");
            ILocalServerListener iLocalServerListener = LocalServer.this.mListener;
            if (iLocalServerListener != null) {
                iLocalServerListener.onReceiveAudio(str, codecId, bArr, j);
            }
        }

        @Override // com.byted.cast.vcast.server.INativeServerListener
        public void onConnected(int i, String str, int i2, String str2) {
            NativeServer nativeServer = LocalServer.this.mNativeServer;
            LogLevel logLevel = LogLevel.LL_INFO;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onConnected server: ");
            sb.append(i);
            sb.append(" ");
            sb.append(str);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(i2);
            sb.append(" data:");
            sb.append(str2);
            nativeServer.logger(logLevel, "LocalServer", StringBuilderCache.release(sb));
            ILocalServerListener iLocalServerListener = LocalServer.this.mListener;
            if (iLocalServerListener != null) {
                iLocalServerListener.onConnected(i, str, i2, str2);
            }
        }

        @Override // com.byted.cast.vcast.server.INativeServerListener
        public void onVideoSizeChanged(String str, int i, int i2, int i3, int i4) {
            LocalServer.this.mListener.onVideoSizeChanged(str, i, i2, i3, i4);
        }

        @Override // com.byted.cast.vcast.server.INativeServerListener
        public void onDisconnected(int i, String str, int i2, int i3, String str2) {
            NativeServer nativeServer = LocalServer.this.mNativeServer;
            LogLevel logLevel = LogLevel.LL_INFO;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDisconnected server");
            sb.append(i);
            sb.append(" ");
            sb.append(str);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(i2);
            sb.append(" exitReason:");
            sb.append(i3);
            sb.append(" data:");
            sb.append(str2);
            nativeServer.logger(logLevel, "LocalServer", StringBuilderCache.release(sb));
            ILocalServerListener iLocalServerListener = LocalServer.this.mListener;
            if (iLocalServerListener != null) {
                iLocalServerListener.onDisconnected(i, str, i2, i3, str2);
            }
        }

        @Override // com.byted.cast.vcast.server.INativeServerListener
        public void onAudioOutput(String str, int i, byte[] bArr, int i2, int i3, int i4, int i5, long j) {
            LocalServer.this.mNativeServer.logger(LogLevel.LL_INFO, "LocalServer", "onAudioOutput");
            ILocalServerListener iLocalServerListener = LocalServer.this.mListener;
            if (iLocalServerListener != null) {
                iLocalServerListener.onAudioOutput(str, i, bArr, i2, i3, i4, i5, j);
            }
        }
    };
    public IMediaRecorderCallback mRecorderListener = new IMediaRecorderCallback() { // from class: com.byted.cast.vcast.LocalServer.2
        public byte[] spspps;

        @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
        public void onAudioRecordFailed(int i) {
        }

        @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
        public void onFocusChanged(int i) {
        }

        @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
        public void onVideoFrameStatistic(double d, long j, long j2) {
        }

        @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
        public void onPaused() {
            LocalServer.this.mNativeServer.logger(LogLevel.LL_INFO, "LocalServer", "zhy test onPaused:");
        }

        @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
        public void onResumed() {
            LocalServer.this.mNativeServer.logger(LogLevel.LL_INFO, "LocalServer", "zhy test onResumed:");
            ILocalServerListener iLocalServerListener = LocalServer.this.mListener;
            if (iLocalServerListener != null) {
                iLocalServerListener.onStartRecorder();
            }
        }

        @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
        public void onStopped() {
            LocalServer.this.mNativeServer.logger(LogLevel.LL_INFO, "LocalServer", "zhy test onStopped:");
            ILocalServerListener iLocalServerListener = LocalServer.this.mListener;
            if (iLocalServerListener != null) {
                iLocalServerListener.onStopRecorder();
            }
        }

        @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
        public void onVideoRecordError(int i, String str) {
            NativeServer nativeServer;
            NativeServer nativeServer2 = LocalServer.this.mNativeServer;
            LogLevel logLevel = LogLevel.LL_INFO;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("zhy test onVideoRecordError:");
            sb.append(i);
            sb.append(str);
            nativeServer2.logger(logLevel, "LocalServer", StringBuilderCache.release(sb));
            LocalServer localServer = LocalServer.this;
            if (localServer.mMediaRecorder != null && (nativeServer = localServer.mNativeServer) != null) {
                nativeServer.setRecorderStatus(0);
            }
        }

        @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
        public void onAudioFrameAvailable(byte[] bArr, int i, MediaSetting.ACODEC_ID acodec_id, long j) {
            LocalServer localServer = LocalServer.this;
            if (localServer.bStartServer) {
                localServer.sendData(20, bArr, i, 0L, j, j);
            }
        }

        @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
        public void onAudioEncoder(String str, int i, int i2, int i3, int i4) {
            int i5;
            if (LocalServer.this.mNativeServer != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -53558318) {
                    if (iHashCode == 1504891608 && str.equals("audio/opus")) {
                        i5 = 3;
                    }
                    LocalServer.this.mNativeServer.setAudioProfile(i5, i, i2, i3, i4);
                }
                str.equals("audio/mp4a-latm");
                i5 = 9;
                LocalServer.this.mNativeServer.setAudioProfile(i5, i, i2, i3, i4);
            }
        }

        @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
        public void onAudioPcm(byte[] bArr, int i, int i2, int i3, int i4, long j) {
            LocalServer localServer = LocalServer.this;
            if (localServer.bStartServer) {
                localServer.sendData(22, bArr, bArr.length, 0L, j, j);
            }
        }

        @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
        public void onVideoEncoder(String str, int i, int i2, int i3, int i4, boolean z, int i5) {
            if (LocalServer.this.mNativeServer != null) {
                int iHashCode = str.hashCode();
                int i6 = 1;
                if (iHashCode != -1662541442) {
                    if (iHashCode == 1331836730) {
                        str.equals("video/avc");
                    }
                } else if (str.equals("video/hevc")) {
                    i6 = 2;
                }
                LocalServer.this.mNativeServer.setVideoProfile(i6, i, i2, i3, i4 / 1024);
            }
        }

        @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
        public void onVideoFrameCodec(byte[] bArr, int i, int i2, int i3, MediaSetting.VideoFormat videoFormat, long j, int i4) {
            NativeServer nativeServer = LocalServer.this.mNativeServer;
            LogLevel logLevel = LogLevel.LL_INFO;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onVideoFrameCodec:");
            sb.append(i);
            nativeServer.logger(logLevel, "LocalServer", StringBuilderCache.release(sb));
            if (LocalServer.this.bStartServer) {
                byte[] bArr2 = new byte[bArr.length];
                this.spspps = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, i);
            }
        }

        @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
        public void onVideoFrameAvailable(byte[] bArr, int i, int i2, int i3, MediaSetting.VideoFormat videoFormat, long j, int i4, int i5) {
            LocalServer localServer = LocalServer.this;
            if (localServer.bStartServer) {
                if (i5 == 1) {
                    byte[] bArr2 = this.spspps;
                    byte[] bArr3 = new byte[bArr2.length + i];
                    System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
                    System.arraycopy(bArr, 0, bArr3, this.spspps.length, i);
                    LocalServer.this.sendData(10, bArr3, this.spspps.length + i, i5, j, j);
                    return;
                }
                localServer.sendData(10, bArr, i, i5, j, j);
            }
        }
    };

    public interface VideoPacketCallback {
        void onVideoPacket(byte[] bArr);
    }

    public String getVersion() {
        return "6.72.0.15";
    }

    public void destroy() {
        NativeServer nativeServer = this.mNativeServer;
        if (nativeServer != null) {
            nativeServer.destroy();
        }
        try {
            finalize();
        } catch (Throwable unused) {
        }
    }

    public void rmContext() {
        NetWorkChangeListener netWorkChangeListener;
        Context context = this.mContext;
        if (context != null && (netWorkChangeListener = this.netWorkChangReceiver) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, netWorkChangeListener);
            this.netWorkChangReceiver = null;
        }
    }

    public void startServer() {
        this.mLocalServerThreadHandler.post(new Runnable() { // from class: X.1BcL
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$startServer$2();
            }
        });
    }

    public void finalize() throws Throwable {
        NetWorkChangeListener netWorkChangeListener;
        super.finalize();
        Context context = this.mContext;
        if (context != null && (netWorkChangeListener = this.netWorkChangReceiver) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, netWorkChangeListener);
            this.netWorkChangReceiver = null;
        }
    }

    public void pause() {
        this.mNativeServer.logger(LogLevel.LL_INFO, "LocalServer", "onpause");
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.pause();
        }
    }

    public void resume() {
        this.mNativeServer.logger(LogLevel.LL_INFO, "LocalServer", "onresume");
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.resume();
        }
    }

    public void stopServer() {
        this.mContext.stopService(new Intent(this.mContext, (Class<?>) ConnectionService.class));
        this.mLocalServerThreadHandler.post(new Runnable() { // from class: X.1BcP
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$stopServer$3();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopServer$3() {
        this.mNativeServer.logger(LogLevel.LL_INFO, "LocalServer", "stopServer");
        this.bEnableNetWorkListener = false;
        if (!this.bStartServer) {
            return;
        }
        this.bStartServer = false;
        NativeServer nativeServer = this.mNativeServer;
        if (nativeServer != null) {
            nativeServer.stopServer();
            ILocalServerListener iLocalServerListener = this.mListener;
            if (iLocalServerListener != null) {
                iLocalServerListener.onMonitor("VASTCAST_STOP_SERVER", "");
            }
        }
    }

    public String getFlvUrl() {
        String flvUrl;
        NativeServer nativeServer = this.mNativeServer;
        if (nativeServer != null) {
            flvUrl = nativeServer.getFlvUrl();
        } else {
            flvUrl = "";
        }
        NativeServer nativeServer2 = this.mNativeServer;
        LogLevel logLevel = LogLevel.LL_INFO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHttpFlvAddr: ");
        sb.append(flvUrl);
        nativeServer2.logger(logLevel, "LocalServer", StringBuilderCache.release(sb));
        ILocalServerListener iLocalServerListener = this.mListener;
        if (iLocalServerListener != null) {
            iLocalServerListener.onMonitor("VASTCAST_FLV_URL", flvUrl);
        }
        return flvUrl;
    }

    public String getHttpPlayUrl() {
        String httpPlayUrl;
        NativeServer nativeServer = this.mNativeServer;
        if (nativeServer != null) {
            httpPlayUrl = nativeServer.getHttpPlayUrl();
        } else {
            httpPlayUrl = "";
        }
        NativeServer nativeServer2 = this.mNativeServer;
        LogLevel logLevel = LogLevel.LL_INFO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHttpPlayUrl: ");
        sb.append(httpPlayUrl);
        nativeServer2.logger(logLevel, "LocalServer", StringBuilderCache.release(sb));
        ILocalServerListener iLocalServerListener = this.mListener;
        if (iLocalServerListener != null) {
            iLocalServerListener.onMonitor("VASTCAST_HTTPPLAY_URL", httpPlayUrl);
        }
        return httpPlayUrl;
    }

    public String getHttpUrl() {
        String httpUrl;
        NativeServer nativeServer = this.mNativeServer;
        if (nativeServer != null) {
            httpUrl = nativeServer.getHttpUrl();
        } else {
            httpUrl = "";
        }
        NativeServer nativeServer2 = this.mNativeServer;
        LogLevel logLevel = LogLevel.LL_INFO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHttpFlvAddr: ");
        sb.append(httpUrl);
        nativeServer2.logger(logLevel, "LocalServer", StringBuilderCache.release(sb));
        ILocalServerListener iLocalServerListener = this.mListener;
        if (iLocalServerListener != null) {
            iLocalServerListener.onMonitor("VASTCAST_HTTP_URL", httpUrl);
        }
        return httpUrl;
    }

    public String getRtmpUrl() {
        String rtmpUrl;
        NativeServer nativeServer = this.mNativeServer;
        if (nativeServer != null) {
            rtmpUrl = nativeServer.getRtmpUrl();
        } else {
            rtmpUrl = "";
        }
        NativeServer nativeServer2 = this.mNativeServer;
        LogLevel logLevel = LogLevel.LL_INFO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRtmpAddr: ");
        sb.append(rtmpUrl);
        nativeServer2.logger(logLevel, "LocalServer", StringBuilderCache.release(sb));
        ILocalServerListener iLocalServerListener = this.mListener;
        if (iLocalServerListener != null) {
            iLocalServerListener.onMonitor("VASTCAST_RTMP_URL", rtmpUrl);
        }
        return rtmpUrl;
    }

    public String getWebrtcUrl() {
        String webrtcUrl = this.mNativeServer.getWebrtcUrl();
        NativeServer nativeServer = this.mNativeServer;
        LogLevel logLevel = LogLevel.LL_INFO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getWebrtcUrl: ");
        sb.append(webrtcUrl);
        nativeServer.logger(logLevel, "LocalServer", StringBuilderCache.release(sb));
        ILocalServerListener iLocalServerListener = this.mListener;
        if (iLocalServerListener != null) {
            iLocalServerListener.onMonitor("VASTCAST_WEBRTC_URL", webrtcUrl);
        }
        return webrtcUrl;
    }

    public void stopRecorder() {
        CastMonitor castMonitor;
        this.mNativeServer.logger(LogLevel.LL_INFO, "LocalServer", "stopRecorder");
        NativeServer nativeServer = this.mNativeServer;
        if (nativeServer != null) {
            nativeServer.setRecorderStatus(0);
            this.bStartRecorder = false;
        }
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.removeMediaRecorderCallback(this.mRecorderListener);
            this.mMediaRecorder.stop();
            if (this.mLogger != null && (castMonitor = this.mMonitor) != null) {
                IMediaRecorder.CC.removeMonitorCallback(castMonitor);
                IMediaRecorder.CC.removeLoggerCallback(this.mLogger);
            }
        }
        NativeServer nativeServer2 = this.mNativeServer;
        if (nativeServer2 != null) {
            nativeServer2.setRecorderStatus(0);
            this.bStartRecorder = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startServer$2() {
        this.mNativeServer.logger(LogLevel.LL_INFO, "LocalServer", "startServer");
        this.bEnableNetWorkListener = true;
        if (this.mNativeServer.getHttpUrl() == "") {
            this.mNativeServer.logger(LogLevel.LL_ERROR, "LocalServer", "faild to startServer, wifi is not ready !!! ");
            this.mListener.onError(1, "network is not ready");
            return;
        }
        if (true == this.bStartServer) {
            return;
        }
        this.bStartServer = true;
        NativeServer nativeServer = this.mNativeServer;
        if (nativeServer != null) {
            nativeServer.startServer();
            ILocalServerListener iLocalServerListener = this.mListener;
            if (iLocalServerListener != null) {
                iLocalServerListener.onMonitor("VASTCAST_START_SERVER", "");
            }
        }
    }

    public void startRecorder() {
        NativeServer nativeServer = this.mNativeServer;
        LogLevel logLevel = LogLevel.LL_INFO;
        nativeServer.logger(logLevel, "LocalServer", "startRecoder");
        if (this.mMediaRecorder != null && this.mNativeServer != null) {
            CastLogger castLogger = this.mLogger;
            if (castLogger != null && this.mMonitor != null) {
                IMediaRecorder.CC.addLoggerCallback(castLogger);
                IMediaRecorder.CC.addMonitorCallback(this.mMonitor);
            }
            this.mMediaRecorder.addMediaRecorderCallback(this.mRecorderListener);
            if (this.bNeddRequestProjection) {
                this.mMediaRecorder.requestMediaRecord();
            }
            this.mNativeServer.setRecorderStatus(1);
            this.bStartRecorder = true;
            if (!this.mMediaRecorder.start()) {
                this.mNativeServer.logger(logLevel, "LocalServer", "startRecoder Error");
                this.mNativeServer.setRecorderStatus(0);
                this.bStartRecorder = false;
                ILocalServerListener iLocalServerListener = this.mListener;
                if (iLocalServerListener != null) {
                    iLocalServerListener.onMonitor("VASTCAST_START_RECORDER_FAILED", "");
                }
            }
        }
    }

    public void setIsOverSeas(boolean z) {
        this.bIsOverSeas = z;
    }

    public void setServerListener(ILocalServerListener iLocalServerListener) {
        this.mListener = iLocalServerListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDefaultPort$0(int i) {
        NativeServer nativeServer = this.mNativeServer;
        if (nativeServer != null) {
            nativeServer.setDefaultPort(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setHttpServerDir$1(String str) {
        NativeServer nativeServer = this.mNativeServer;
        if (nativeServer != null) {
            nativeServer.setWebDir(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setServerMode$6(int i) {
        NativeServer nativeServer = this.mNativeServer;
        if (nativeServer != null) {
            nativeServer.setServerMode(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setServerType$7(int i) {
        NativeServer nativeServer = this.mNativeServer;
        if (nativeServer != null) {
            nativeServer.setServerType(i);
        }
    }

    public void setAesKey(String str) {
        this.mNativeServer.setAesKey(str);
    }

    public void setAudioMixScale(int i) {
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.setAudioMixScale(i);
        }
    }

    public void setEnableAudioPlay(boolean z) {
        this.mNativeServer.setEnableAudioPlay(z);
    }

    public void setFps(int i) {
        this.mNativeServer.setFps(i);
    }

    public void setIsSink(boolean z) {
        this.bIsSink = z;
        this.mNativeServer.setIsSink(z);
    }

    public void setRecorderNeedResize(boolean z) {
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.setResizeScreen(z);
        }
    }

    public void setVideoJitterBufferDelay(int i) {
        this.mNativeServer.setVideoJitterBufferDelay(i);
    }

    public void setVideoPacketCallback(VideoPacketCallback videoPacketCallback) {
        this.mNativeServer.setVideoPacketCallback(videoPacketCallback);
    }

    public void setVirtualDisplayFlag(int i) {
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.setVirtualDisplayFlag(i);
        }
    }

    public void setVirtualDisplayName(String str) {
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.setVirtualDisplayName(str);
        }
    }

    public class LocalServerThread extends TransmitHandlerThread {
        public CallbackRunnable _d_p;

        public LocalServerThread() {
            super("LocalServerThread", -16);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDeviceSN$5(String str) {
        NativeServer nativeServer = this.mNativeServer;
        if (nativeServer != null && str != null) {
            nativeServer.setDeviceSN(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setServiceName$4(String str) {
        NativeServer nativeServer = this.mNativeServer;
        if (nativeServer != null && str != null) {
            nativeServer.setServiceName(str);
        }
    }

    public void enableAudioMixScale(boolean z) {
        MediaSetting mediaSetting = this.mSetting;
        if (mediaSetting != null) {
            mediaSetting.getAudioProfile().setEnableAudioMix(z);
        }
    }

    public void setCaptureSource(int i) {
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.setCaptureSource(MediaSetting.VIDEO_SOURCE_TYPE.values()[i]);
        }
    }

    public void setDefaultPort(final int i) {
        this.mLocalServerThreadHandler.post(new Runnable() { // from class: X.1BcS
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$setDefaultPort$0(i);
            }
        });
    }

    public void setDeviceSN(final String str) {
        this.mLocalServerThreadHandler.post(new Runnable() { // from class: X.1BcN
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$setDeviceSN$5(str);
            }
        });
    }

    public void setForceAudioManager(boolean z) {
        this.mSetting.getAudioProfile().setForceAudioManager(true);
    }

    public void setHttpServerDir(final String str) {
        this.mLocalServerThreadHandler.post(new Runnable() { // from class: X.1BcO
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$setHttpServerDir$1(str);
            }
        });
    }

    public void setServerMode(final int i) {
        this.mLocalServerThreadHandler.post(new Runnable() { // from class: X.1BcR
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$setServerMode$6(i);
            }
        });
    }

    public void setServerType(final int i) {
        this.mLocalServerThreadHandler.post(new Runnable() { // from class: X.1BcQ
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$setServerType$7(i);
            }
        });
    }

    public void setServiceName(final String str) {
        this.mLocalServerThreadHandler.post(new Runnable() { // from class: X.1BcM
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$setServiceName$4(str);
            }
        });
    }

    public void enableSetMaxFps(boolean z) {
        MediaSetting mediaSetting = this.mSetting;
        if (mediaSetting != null) {
            mediaSetting.getVideoProfile().enableSetMaxFps(z);
        }
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.enableSetMaxFps(z);
        }
    }

    public void setAudioEnable(boolean z) {
        MediaSetting mediaSetting = this.mSetting;
        if (mediaSetting != null) {
            mediaSetting.getAudioProfile().setEnabled(z);
        }
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.setAudioEnable(z);
        }
    }

    public void startForeService(String str) {
        Intent intent = new Intent(this.mContext, (Class<?>) ConnectionService.class);
        intent.putExtra("com.byted.cast.vcast.server.EXTRA_MY_CUSTOM_STRING", str);
        if (Build.VERSION.SDK_INT >= 26) {
            this.mContext.startForegroundService(intent);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(this.mContext, intent);
        }
    }

    public void setAuthorizationState(int i) {
        NativeServer nativeServer = this.mNativeServer;
        LogLevel logLevel = LogLevel.LL_INFO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAuthorizationState:");
        sb.append(i);
        nativeServer.logger(logLevel, "LocalServer", StringBuilderCache.release(sb));
        NativeServer nativeServer2 = this.mNativeServer;
        if (nativeServer2 != null) {
            nativeServer2.setAuthorizationState(i);
        }
        synchronized (this.vLock) {
            this.bSet = true;
            this.bAuthorization = i;
            this.vLock.notify();
        }
        this.mNativeServer.logger(logLevel, "LocalServer", "setAuthorizationState end");
    }

    public void setMediaProjection(MediaProjection mediaProjection) {
        NativeServer nativeServer = this.mNativeServer;
        LogLevel logLevel = LogLevel.LL_INFO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMediaProjection");
        sb.append(mediaProjection);
        nativeServer.logger(logLevel, "LocalServer", StringBuilderCache.release(sb));
        this.bNeddRequestProjection = false;
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.setMediaProjection(mediaProjection);
        }
    }

    public void setMediaServerStatus(int i) {
        NativeServer nativeServer = this.mNativeServer;
        LogLevel logLevel = LogLevel.LL_INFO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMediaServerStatus:");
        sb.append(i);
        nativeServer.logger(logLevel, "LocalServer", StringBuilderCache.release(sb));
        NativeServer nativeServer2 = this.mNativeServer;
        if (nativeServer2 != null) {
            nativeServer2.setMediaServerStatus(i);
        }
    }

    public LocalServer(ContextManager.CastContext castContext) {
        this.bIsOverSeas = false;
        if (castContext != null) {
            this.mLogger = ContextManager.getLogger(castContext);
            this.mMonitor = ContextManager.getMonitor(castContext);
            this.mConfig = ContextManager.getConfigManager(castContext).getInitConfig();
        }
        this.bIsOverSeas = false;
        LocalServerThread localServerThread = new LocalServerThread();
        this.mLocalServerThread = localServerThread;
        ThreadMethodProxy.start(localServerThread);
        TransmitHandler transmitHandler = new TransmitHandler(localServerThread.getLooper());
        QmiHandler.setName2(transmitHandler, "LocalServer_<init>");
        this.mLocalServerThreadHandler = new HandlerWrapper(transmitHandler);
        NativeServer nativeServer = new NativeServer(this.mNativeServerListener, this.mLogger);
        this.mNativeServer = nativeServer;
        LogLevel logLevel = LogLevel.LL_INFO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalServer bIsOverSeas:");
        sb.append(this.bIsOverSeas);
        nativeServer.logger(logLevel, "LocalServer", StringBuilderCache.release(sb));
    }

    public void setContext(Context context) {
        this.mContext = context;
        try {
            this.filesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null).getPath();
        } catch (Exception e) {
            e.printStackTrace();
            this.filesDir = "/sdcard/Android/data/com.pvr.picocast/files";
        }
        this.mNativeServer.setContext(this.mContext);
        NativeServer.setDir(this.filesDir);
        NativeServer.init_logger(true, LogLevel.LL_VERBOSE, this.filesDir);
        NativeServer nativeServer = this.mNativeServer;
        LogLevel logLevel = LogLevel.LL_INFO;
        nativeServer.logger(logLevel, "LocalServer", "setContext:" + this.mContext + " sdk: " + getVersion());
        if (this.bNetworkWatcher) {
            NetWorkChangeListener netWorkChangeListener = new NetWorkChangeListener(this.mNativeServer);
            this.netWorkChangReceiver = netWorkChangeListener;
            netWorkChangeListener.setNetWorkCallBack(new NetWorkChangeListener.NetWorkCallBack() { // from class: com.byted.cast.vcast.LocalServer.3
                @Override // com.byted.cast.vcast.net.NetWorkChangeListener.NetWorkCallBack
                public void onNetWorkConnected() {
                    NativeServer.setNetWorkState(1);
                    LocalServer localServer = LocalServer.this;
                    if (localServer.bEnableNetWorkListener) {
                        localServer.mNativeServer.startServer();
                    }
                    ILocalServerListener iLocalServerListener = LocalServer.this.mListener;
                    if (iLocalServerListener != null) {
                        iLocalServerListener.onMonitor("VASTCAST_NETWORK_CONNECT", "onNetWorkConnected");
                    }
                }

                @Override // com.byted.cast.vcast.net.NetWorkChangeListener.NetWorkCallBack
                public void onNetWorkDisConnected() {
                    NativeServer.setNetWorkState(0);
                    LocalServer localServer = LocalServer.this;
                    if (localServer.bEnableNetWorkListener) {
                        localServer.mNativeServer.stopServer();
                    }
                    ILocalServerListener iLocalServerListener = LocalServer.this.mListener;
                    if (iLocalServerListener != null) {
                        iLocalServerListener.onMonitor("VASTCAST_NETWORK_DISCONNECT", "onNetWorkDisConnected");
                    }
                }
            });
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.mContext, this.netWorkChangReceiver, intentFilter);
        NativeServer nativeServer2 = this.mNativeServer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerReceiver:");
        sb.append(this.netWorkChangReceiver);
        nativeServer2.logger(logLevel, "LocalServer", StringBuilderCache.release(sb));
        MediaSetting mediaSetting = new MediaSetting(false, false);
        this.mSetting = mediaSetting;
        mediaSetting.setConfig(this.mConfig);
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.byted.cast.capture.ByteMediaRecorder");
            this.mMediaRecorder = (IMediaRecorder) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getInstance", Context.class, MediaSetting.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{this.mContext, this.mSetting});
        } catch (Throwable th) {
            this.mMediaRecorder = null;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("create ByteMediaRecorder fail : ");
            sb2.append(th.toString());
            Logger.e("LocalServer", StringBuilderCache.release(sb2));
        }
    }

    public void kickOutSource(String str, int i) {
        this.mNativeServer.kickOutSource(str, i);
    }

    public void setOutputSurface(String str, Surface surface) {
        this.mNativeServer.setOutputSurface(str, surface);
    }

    public void setResolution(int i, int i2) {
        this.mNativeServer.setResolution(i, i2);
    }

    public void setVirtualDisplayWH(int i, int i2) {
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.setVirtualDisplayWH(i, i2);
        }
    }

    public void setDisplay(int i, int i2, int i3, int i4) {
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.setDisplay(i, i2, i3, i4);
        }
    }

    public void sendData(int i, byte[] bArr, long j, long j2, long j3, long j4) {
        if (!this.bStartRecorder) {
            this.mNativeServer.setRecorderStatus(1);
            this.bStartRecorder = true;
        }
        this.mNativeServer.sendData(i, bArr, j, j2, j3, j4);
    }
}
