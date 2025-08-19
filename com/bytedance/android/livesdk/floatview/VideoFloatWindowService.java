package com.bytedance.android.livesdk.floatview;

import X.C1456650nts;
import X.C442650HHg;
import X.C454590HlO;
import X.C460100HuH;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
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
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class VideoFloatWindowService extends Service {
    public static final C454590HlO Companion = new C454590HlO();
    public static boolean isStarted;
    public static boolean isStoped;
    public NotificationManager mNotificationManager;

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_bytedance_android_livesdk_floatview_VideoFloatWindowService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_bytedance_android_livesdk_floatview_VideoFloatWindowService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_bytedance_android_livesdk_floatview_VideoFloatWindowService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        isStarted = false;
        isStoped = false;
        hideNotification();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        this.mNotificationManager = (NotificationManager) systemService;
        startForeground(1000, buildNotification(this));
    }

    private final void hideNotification() {
        try {
            startForeground(1000, new NotificationCompat.Builder(this, "VideoFloatWindowService.notification").build());
            stopForeground(true);
            NotificationManagerCompat.from(this).cancel(1000);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.flo2.vid74", "hinot2", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("VideoFloatWindowService", th.toString());
        }
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
    }

    private final String getResString(int i) {
        try {
            String string = getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.flo2.vid74", "getResString", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            String string2 = C442650HHg.LIZ().getString(i);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
    }

    private final Notification buildNotification(Context context) {
        NotificationCompat.Builder builder;
        int iAppIcon;
        NotificationManager notificationManager;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26 && ((notificationManager = this.mNotificationManager) == null || notificationManager.getNotificationChannel("VideoFloatWindowService.notification") == null)) {
            NotificationChannel notificationChannel = new NotificationChannel("VideoFloatWindowService.notification", getResString(R.string.__res_0x7f119720), 3);
            notificationChannel.enableVibration(false);
            notificationChannel.setSound(null, null);
            NotificationManager notificationManager2 = this.mNotificationManager;
            if (notificationManager2 != null) {
                notificationManager2.createNotificationChannel(notificationChannel);
            }
        }
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        Intent intentLIZ = C1456650nts.LIZ(context, packageName);
        if (intentLIZ == null) {
            return null;
        }
        PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, 0, intentLIZ, 201326592);
        if (i >= 26) {
            builder = new NotificationCompat.Builder(context, "VideoFloatWindowService.notification");
        } else {
            builder = new NotificationCompat.Builder(context);
        }
        C460100HuH c460100HuH = new C460100HuH();
        c460100HuH.LIZIZ = NotificationCompat.Builder.limitCharSequenceLength(getResString(R.string.__res_0x7f119722));
        c460100HuH.LJ = NotificationCompat.Builder.limitCharSequenceLength(getResString(R.string.__res_0x7f119721));
        builder.setContentTitle(getResString(R.string.__res_0x7f119722));
        builder.setContentText(getResString(R.string.__res_0x7f119721));
        if (ServiceManager.getService(IHostContext.class) != null) {
            iAppIcon = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).appIcon();
        } else {
            iAppIcon = R.drawable.__res_0x7f08017b;
        }
        builder.setSmallIcon(iAppIcon);
        builder.setOngoing(true);
        builder.setWhen(System.currentTimeMillis());
        builder.setContentIntent(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity);
        NotificationCompat.Builder builder2 = builder;
        builder2.setCategory("service");
        builder2.setOnlyAlertOnce(true);
        builder2.setAutoCancel(true);
        builder2.setStyle(c460100HuH);
        builder2.setSound(null);
        builder.setVisibility(1);
        return builder.build();
    }

    public static void com_bytedance_android_livesdk_floatview_VideoFloatWindowService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(VideoFloatWindowService videoFloatWindowService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        videoFloatWindowService.com_bytedance_android_livesdk_floatview_VideoFloatWindowService__attachBaseContext$___twin___(context);
    }

    public int com_bytedance_android_livesdk_floatview_VideoFloatWindowService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        startForeground(1000, buildNotification(this));
        if (C442650HHg.LIZ() != null) {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, AFLambdaS320S0000000_22.get$arr$(489));
        }
        super.onStartCommand(intent, i, i2);
        isStarted = true;
        if (isStoped) {
            Companion.getClass();
            C454590HlO.LIZ();
            isStoped = false;
            return 2;
        }
        return 2;
    }

    public static int com_bytedance_android_livesdk_floatview_VideoFloatWindowService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(VideoFloatWindowService videoFloatWindowService, Intent intent, int i, int i2) {
        int iCom_bytedance_android_livesdk_floatview_VideoFloatWindowService__onStartCommand$___twin___ = videoFloatWindowService.com_bytedance_android_livesdk_floatview_VideoFloatWindowService__onStartCommand$___twin___(intent, i, i2);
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
        return iCom_bytedance_android_livesdk_floatview_VideoFloatWindowService__onStartCommand$___twin___;
    }
}
