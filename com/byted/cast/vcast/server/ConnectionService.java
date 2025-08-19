package com.byted.cast.vcast.server;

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
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.util.Random;

/* loaded from: classes3.dex */
public class ConnectionService extends Service {
    public String receivedString;

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_byted_cast_vcast_server_ConnectionService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_byted_cast_vcast_server_ConnectionService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_byted_cast_vcast_server_ConnectionService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public static void com_byted_cast_vcast_server_ConnectionService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(ConnectionService connectionService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        connectionService.com_byted_cast_vcast_server_ConnectionService__attachBaseContext$___twin___(context);
    }

    public int com_byted_cast_vcast_server_ConnectionService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        if (intent != null) {
            this.receivedString = intent.getStringExtra("com.byted.cast.vcast.server.EXTRA_MY_CUSTOM_STRING");
        }
        if (Build.VERSION.SDK_INT >= 26) {
            String packageName = getPackageName();
            NotificationChannel notificationChannel = new NotificationChannel(packageName, packageName, 3);
            notificationChannel.setLightColor(-16776961);
            int i3 = 0;
            notificationChannel.setLockscreenVisibility(0);
            ((NotificationManager) getSystemService("notification")).createNotificationChannel(notificationChannel);
            PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = null;
            try {
                pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(this, 0, new Intent(this, (Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.byted.cast.capture.PermissionBridgeActivity")), 67108864);
                i3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(getPackageManager(), getPackageName(), 0).icon;
            } catch (Throwable unused) {
            }
            NotificationCompat.Builder builder = new NotificationCompat.Builder(this, packageName);
            builder.setOngoing(true);
            builder.setContentTitle(this.receivedString);
            builder.setPriority(3);
            builder.setCategory("service");
            if (i3 != 0) {
                builder.setSmallIcon(i3);
            }
            if (pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity != null) {
                builder.setContentIntent(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity);
            }
            Notification notificationBuild = builder.build();
            notificationBuild.flags = 32;
            startForeground(new Random().nextInt(), notificationBuild);
        } else {
            Notification notificationBuild2 = new Notification.Builder(getApplicationContext()).build();
            notificationBuild2.flags = 32;
            startForeground(new Random().nextInt(), notificationBuild2);
        }
        return super.onStartCommand(intent, i, i2);
    }

    public static int com_byted_cast_vcast_server_ConnectionService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(ConnectionService connectionService, Intent intent, int i, int i2) {
        int iCom_byted_cast_vcast_server_ConnectionService__onStartCommand$___twin___ = connectionService.com_byted_cast_vcast_server_ConnectionService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(connectionService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(connectionService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(connectionService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_byted_cast_vcast_server_ConnectionService__onStartCommand$___twin___;
    }
}
