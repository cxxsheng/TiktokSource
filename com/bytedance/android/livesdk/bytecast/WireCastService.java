package com.bytedance.android.livesdk.bytecast;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class WireCastService extends Service {
    public final int a = BalanceExecutionNormalLow.ID;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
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
        if (Build.VERSION.SDK_INT >= 26) {
            String packageName = getPackageName();
            NotificationChannel notificationChannel = new NotificationChannel(packageName, packageName, 0);
            notificationChannel.setLightColor(-16776961);
            notificationChannel.setLockscreenVisibility(0);
            Object systemService = getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
            NotificationCompat.Builder builder = new NotificationCompat.Builder(this, packageName);
            builder.setSmallIcon(R.drawable.__res_0x7f08017b);
            builder.setContentTitle("投屏中");
            try {
                PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(getApplicationContext(), 5, intent, 67108864);
                if (pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity != null) {
                    builder.setContentIntent(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.byt1.wir1", "com_bytedance_android_livesdk_bytecast_WireCastService__onStartCommand$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            }
            builder.setPriority(1);
            builder.setCategory("service");
            Notification notificationBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
            if (Build.VERSION.SDK_INT >= 33 && getApplicationInfo().targetSdkVersion >= 33) {
                startForeground(new Random().nextInt(), notificationBuild, this.a);
            } else {
                startForeground(new Random().nextInt(), notificationBuild);
            }
        } else {
            Notification notificationBuild2 = new Notification.Builder(getApplicationContext()).build();
            Intrinsics.checkNotNullExpressionValue(notificationBuild2, "build(...)");
            startForeground(new Random().nextInt(), notificationBuild2);
        }
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(WireCastService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(WireCastService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(WireCastService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iOnStartCommand;
    }
}
