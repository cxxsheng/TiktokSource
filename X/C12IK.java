package X;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.12IK, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12IK {
    public static void LIZ(Context context) {
        NotificationManager notificationManager;
        if (Build.VERSION.SDK_INT < 26 || (notificationManager = (NotificationManager) context.getSystemService("notification")) == null) {
            return;
        }
        String string = context.getString(R.string.__res_0x7f115a4c);
        String string2 = context.getString(R.string.__res_0x7f115b38);
        NotificationChannel notificationChannel = new NotificationChannel("miniAppPay", string, 4);
        notificationChannel.setDescription(string2);
        notificationChannel.enableLights(false);
        notificationChannel.enableVibration(false);
        if (((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).getPayEnable()) {
            try {
                notificationManager.createNotificationChannel(notificationChannel);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.no.min44", "in", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.logOrThrow("MiniAppNotificationManager", "init", th);
            }
        }
    }
}
