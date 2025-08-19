package com.bytedance.android.live.broadcast.floatview;

import X.C1631590sS2;
import Y.AConsumerS98S0100000_10;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS535S0200000_10;
import kotlin.jvm.internal.ALambdaS894S0100000_10;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class VideoFloatWindowService extends Service {
    public static final /* synthetic */ int e = 0;
    public NotificationManager a;
    public Notification b;
    public Disposable c;
    public boolean d;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        NewBroadcastMonitor.LJIIL(NewBroadcastMonitor.SERVICE.SERVICE_VIDEO_FLOAT_WINDOW_CHANGE, "service_destroy");
        ALogger.i("VideoFloatWindowService", "onDestroy");
        LIZIZ();
    }

    public final void LIZ() {
        Disposable disposable;
        Disposable disposable2 = this.c;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.c) != null) {
            disposable.dispose();
        }
        this.d = false;
        this.c = C1631590sS2.LIZIZ(3L, 3L, TimeUnit.SECONDS).subscribeOn(Schedulers.computation()).subscribe(new AConsumerS98S0100000_10((Function1) new ALambdaS899S0100000_15(this, 8), 0), new AConsumerS98S0100000_10((Function1) new ALambdaS894S0100000_10(this, 4), 0));
    }

    public final void LIZIZ() {
        ALogger.i("VideoFloatWindowService", "hideNotification");
        NewBroadcastMonitor.LJIIL(NewBroadcastMonitor.SERVICE.SERVICE_VIDEO_FLOAT_WINDOW_CHANGE, "service_hide_notify");
        try {
            Disposable disposable = this.c;
            if (disposable != null) {
                disposable.dispose();
            }
            this.d = true;
            startForeground(R.id.o2l, new NotificationCompat.Builder(this, "BroadcastVideoFloatWindow.notification").build());
            stopForeground(true);
            NotificationManagerCompat.from(this).cancel(R.id.o2l);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.flo2.vid74", "hinot2", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        NewBroadcastMonitor.LJIIL(NewBroadcastMonitor.SERVICE.SERVICE_VIDEO_FLOAT_WINDOW_CHANGE, "service_create");
        ALogger.i("VideoFloatWindowService", "onCreate");
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        this.a = (NotificationManager) systemService;
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("BroadcastVideoFloatWindow.notification", "开播状态通知", 3);
            notificationChannel.setDescription("开播中,持续采集相机麦克风数据");
            notificationChannel.enableVibration(false);
            notificationChannel.setLockscreenVisibility(1);
            NotificationManager notificationManager = this.a;
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }
        startForeground(R.id.o2l, new NotificationCompat.Builder(this, "BroadcastVideoFloatWindow.notification").build());
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS535S0200000_10(this, intent, 0));
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(VideoFloatWindowService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(VideoFloatWindowService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(VideoFloatWindowService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return 2;
    }
}
