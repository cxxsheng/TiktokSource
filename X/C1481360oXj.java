package X;

import Y.AConsumerS117S0100000_30;
import Y.AConsumerS122S1100000_30;
import Y.AConsumerS187S0000000_30;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.record.ILiveRecordController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.livestreamv2.recorder.IRecorderManager;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.lang.reflect.Field;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0oXj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1481360oXj implements ILiveRecordController {
    public final Context LIZ;
    public final IRecorderManager LIZIZ;
    public IRecorderManager.Config LIZJ;
    public final InterfaceC639450Ovs LIZLLL;
    public ILiveRecordController.IRecorderListener LJ;
    public int LJFF;
    public Disposable LJI;
    public C1481370oXk LJII;

    @Override // com.bytedance.android.livesdk.record.ILiveRecordController
    public final ILiveRecordController.Config getDefaultConfig() {
        ILiveRecordController.Config config = new ILiveRecordController.Config();
        IRecorderManager.Config config2 = this.LIZJ;
        if (config2 == null) {
            return config;
        }
        config.havaVideo = config2.havaVideo;
        config.videoWidth = config2.videoWidth;
        config.videoHeight = config2.videoHeight;
        config.videoBitrate = config2.videoBitrate;
        config.videoFps = config2.videoFps;
        config.videoProfileHigh = config2.videoProfileHigh;
        config.haveAudio = config2.haveAudio;
        config.audioSample = config2.audioSample;
        config.audioChannel = config2.audioChannel;
        config.audioBitrate = config2.audioBitrate;
        config.useMediaMuxer = config2.useMediaMuxer;
        config.type = 1;
        return config;
    }

    @Override // com.bytedance.android.livesdk.record.ILiveRecordController
    public final void stopRecord() {
        Disposable disposable = this.LJI;
        if (disposable != null && !disposable.isDisposed()) {
            this.LJI.dispose();
        }
        IRecorderManager iRecorderManager = this.LIZIZ;
        if (iRecorderManager != null) {
            iRecorderManager.stop();
        }
        C1481370oXk c1481370oXk = this.LJII;
        if (c1481370oXk != null) {
            if (c1481370oXk.LIZLLL.get()) {
                AbstractBinderC454560HlL abstractBinderC454560HlL = c1481370oXk.LIZJ;
                if (abstractBinderC454560HlL != null) {
                    abstractBinderC454560HlL.stopRecord();
                }
                Context context = c1481370oXk.LIZ;
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(context, ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getRecordServiceName()));
                c1481370oXk.LIZ.unbindService((ServiceConnection) c1481370oXk.LJ.getValue());
                c1481370oXk.LIZ.stopService(intent);
                c1481370oXk.LIZLLL.set(false);
            }
            this.LJII = null;
        }
    }

    @Override // com.bytedance.android.livesdk.record.ILiveRecordController
    public final void setRecordListener(ILiveRecordController.IRecorderListener iRecorderListener) {
        this.LJ = iRecorderListener;
    }

    @Override // com.bytedance.android.livesdk.record.ILiveRecordController
    public final void setConfig(ILiveRecordController.Config config) {
        if (this.LIZJ == null) {
            this.LIZJ = new IRecorderManager.Config();
        }
        IRecorderManager.Config config2 = this.LIZJ;
        config2.havaVideo = config.havaVideo;
        config2.videoWidth = config.videoWidth;
        config2.videoHeight = config.videoHeight;
        config2.videoBitrate = config.videoBitrate;
        config2.videoFps = config.videoFps;
        config2.videoProfileHigh = config.videoProfileHigh;
        config2.haveAudio = config.haveAudio;
        config2.audioSample = config.audioSample;
        config2.audioChannel = config.audioChannel;
        config2.audioBitrate = config.audioBitrate;
        config2.useMediaMuxer = config.useMediaMuxer;
        this.LJFF = config.type;
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.0oXm] */
    @Override // com.bytedance.android.livesdk.record.ILiveRecordController
    public final void startRecord(final String str) {
        long jLIZIZ;
        if (this.LIZJ != null && !TextUtils.isEmpty(str) && this.LIZIZ != null) {
            if (!str.toLowerCase().endsWith(".mp4")) {
                File file = new File(str);
                if (!file.exists()) {
                    file.mkdirs();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("/record_");
                sb.append(this.LIZJ.videoWidth);
                sb.append("x");
                sb.append(this.LIZJ.videoHeight);
                sb.append("@");
                sb.append(this.LIZJ.videoFps);
                sb.append("fps.mp4");
                str = StringBuilderCache.release(sb);
            }
            ILiveRecordController.IRecorderListener iRecorderListener = this.LJ;
            if (iRecorderListener != null) {
                iRecorderListener.onStartRecorder();
            }
            String recordServiceName = ((IHostApp) ServiceManager.getService(IHostApp.class)).getRecordServiceName();
            C1962607fh value = C1962507fg.LIZ.getValue();
            if (Build.VERSION.SDK_INT >= value.LIZJ()) {
                jLIZIZ = value.LIZIZ();
            } else {
                jLIZIZ = 500;
            }
            if (StringUtils.isEmpty(recordServiceName)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("no service live record 2nd delay time = ");
                sb2.append(jLIZIZ);
                ALogger.i("LiveRecordController", StringBuilderCache.release(sb2));
                if (jLIZIZ <= 0) {
                    try {
                        this.LIZIZ.start(str, new C1481410oXo(this), this.LIZJ, this.LJFF);
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.rec.liv169", "strec", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("LiveRecordController", "live record 2nd delay time error.");
                        LIZ(-100, new Exception(e.getMessage()));
                        return;
                    }
                }
                this.LJI = Observable.just(1).delay(jLIZIZ, TimeUnit.MILLISECONDS).subscribe(new AConsumerS122S1100000_30(this, str, 2), new AConsumerS117S0100000_30(this, 576));
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("in service live record 2nd delay time = ");
            sb3.append(jLIZIZ);
            ALogger.i("LiveRecordController", StringBuilderCache.release(sb3));
            C1481370oXk c1481370oXk = new C1481370oXk(this.LIZ, new Function0() { // from class: X.0oXm
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    final C1481360oXj c1481360oXj = this.a;
                    c1481360oXj.LIZIZ.start(str, new IRecorderManager.IRecorderListener() { // from class: X.0oXn
                        @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager.IRecorderListener
                        public final void onRecorderStarted() {
                            ILiveRecordController.IRecorderListener iRecorderListener2 = c1481360oXj.LJ;
                            if (iRecorderListener2 != null) {
                                iRecorderListener2.onRecorderStarted();
                            }
                        }

                        @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager.IRecorderListener
                        public final void onRecorderStoped(String str2) {
                            ILiveRecordController.IRecorderListener iRecorderListener2 = c1481360oXj.LJ;
                            if (iRecorderListener2 != null) {
                                iRecorderListener2.onRecorderStoped(str2);
                            }
                        }

                        @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager.IRecorderListener
                        public final void onRecorderError(int i, Exception exc) {
                            c1481360oXj.LIZ(i, exc);
                        }
                    }, c1481360oXj.LIZJ, c1481360oXj.LJFF);
                    return Unit.INSTANCE;
                }
            });
            this.LJII = c1481370oXk;
            if (jLIZIZ <= 0) {
                try {
                    c1481370oXk.LIZ();
                    return;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.rec.liv169", "strec", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("LiveRecordController", "live record 2nd delay time error_in_service.");
                    LIZ(-100, new Exception(e2.getMessage()));
                    return;
                }
            }
            this.LJI = Observable.just(c1481370oXk).delay(jLIZIZ, TimeUnit.MILLISECONDS).subscribe(new AConsumerS187S0000000_30(8), new AConsumerS117S0100000_30(this, 577));
            return;
        }
        LIZ(-1, new NullPointerException("Config or Path or RecorderManager must not be allowed to be null!"));
    }

    public final void LIZ(int i, Exception exc) {
        ILiveRecordController.IRecorderListener iRecorderListener = this.LJ;
        if (iRecorderListener != null) {
            iRecorderListener.onRecorderError(i, exc);
        }
    }

    public C1481360oXj(Intent intent, Context context, InterfaceC639450Ovs interfaceC639450Ovs) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        IRecorderManager.Config config;
        this.LIZLLL = interfaceC639450Ovs;
        IRecorderManager recorderMgr = interfaceC639450Ovs.getRecorderMgr();
        this.LIZIZ = recorderMgr;
        try {
            Field declaredField = recorderMgr.getClass().getDeclaredField("mScreenIntent");
            declaredField.setAccessible(true);
            declaredField.set(recorderMgr, intent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rec.liv169", "conint2", "java/lang/Exception", ProfileManager.VERSION);
        }
        IRecorderManager iRecorderManager = this.LIZIZ;
        if (iRecorderManager == null) {
            config = null;
        } else {
            config = iRecorderManager.getConfig();
        }
        this.LIZJ = config;
        this.LIZ = context;
    }
}
