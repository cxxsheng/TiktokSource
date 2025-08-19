package com.bytedance.alliance.base.component;

import X.C0HTH;
import X.C443700HLh;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.alliance.utils.Utils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;

/* loaded from: classes3.dex */
public class BaseXmFgService extends BaseService {
    public static String f = "";
    public static String g = "";

    @Override // com.bytedance.alliance.base.component.BaseService
    public final void LJ() {
    }

    public final void LJFF() {
        Notification notificationBuild = new Notification.Builder(getApplicationContext(), f).setSmallIcon(getApplicationInfo().icon).build();
        C0HTH.LIZ("BDAlliance", "BaseXmFgService startForeground");
        startForeground(1, notificationBuild);
        C0HTH.LIZ("BDAlliance", "BaseXmFgService stopForeground");
        stopForeground(true);
    }

    @Override // com.bytedance.alliance.base.component.BaseService, android.app.Service
    public final void onCreate() {
        C443700HLh.LIZ.LJIILL(this);
        super.onCreate();
        if (TextUtils.isEmpty(f)) {
            f = getResources().getString(R.string.__res_0x7f118490);
        }
        if (TextUtils.isEmpty(g)) {
            g = getResources().getString(R.string.__res_0x7f118491);
        }
        LJI();
    }

    public final void LJI() {
        NotificationManager notificationManager;
        if (Build.VERSION.SDK_INT < 26 || (notificationManager = (NotificationManager) getSystemService("notification")) == null) {
            return;
        }
        try {
            if (notificationManager.getNotificationChannel(f) == null) {
                NotificationChannel notificationChannel = new NotificationChannel(f, g, 2);
                notificationChannel.setShowBadge(false);
                notificationChannel.enableVibration(false);
                notificationChannel.enableLights(false);
                notificationManager.createNotificationChannel(notificationChannel);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ba.com3.BaseXmFgService", "tryCreateSmpChannel", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZJ("BDAlliance", "BaseXmFgService create channel error", th);
        }
    }

    @Override // com.bytedance.alliance.base.component.BaseService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // com.bytedance.alliance.base.component.BaseService
    public final void LIZ(Intent intent) {
        C0HTH.LIZ("BDAlliance", "BaseXmFgService doXmStartServiceHook");
        if (Utils.LJIILJJIL() && Build.VERSION.SDK_INT >= 26 && intent != null && intent.getBooleanExtra("xm_start_service_hook", false)) {
            try {
                LJI();
                LJFF();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.all.ba.com3.BaseXmFgService", "doXmStartServiceHook", "java/lang/Throwable", ProfileManager.VERSION);
                C0HTH.LIZJ("BDAlliance", "BaseXmFgService doXmStartServiceHook error", th);
            }
        }
    }

    @Override // com.bytedance.alliance.base.component.BaseService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return 2;
    }
}
