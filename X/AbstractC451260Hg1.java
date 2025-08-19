package X;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.push.notification.IPushNotification;
import com.bytedance.android.service.manager.push.notification.NotificationBody;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.push.PushBody;
import com.bytedance.push.PushImpl;
import com.bytedance.push.notification.AsyncImageDownloadWrapper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* renamed from: X.0Hg1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC451260Hg1 {
    public final AsyncImageDownloadWrapper LIZ;

    public AbstractC451260Hg1(InterfaceC448900HcD interfaceC448900HcD, AsyncImageDownloadWrapper asyncImageDownloadWrapper) {
        this.LIZ = asyncImageDownloadWrapper;
    }

    public final void LIZ(Context context, Intent intent, PushBody pushBody) {
        int iLIZIZ;
        if (!TextUtils.isEmpty(pushBody.l)) {
            this.LIZ.downloadImage(new C451280Hg3(Uri.parse(pushBody.l)));
        }
        NotificationBody notificationBodyLIZ = pushBody.LIZ();
        if (Build.VERSION.SDK_INT < 26) {
            try {
                String strLIZLLL = C449390Hd0.LIZLLL(context, notificationBodyLIZ.channelId);
                if (new File(strLIZLLL).exists()) {
                    notificationBodyLIZ.sound = C449390Hd0.LJ(context, strLIZLLL);
                } else {
                    C447790HaQ c447790HaQLIZJ = C0HZ3.LJIJJLI.LIZJ();
                    if (c447790HaQLIZJ != null && (iLIZIZ = C449390Hd0.LIZIZ(notificationBodyLIZ.channelId, null, c447790HaQLIZJ.LJJIIJ)) != -1) {
                        notificationBodyLIZ.sound = C449390Hd0.LIZJ(iLIZIZ, context);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.no.AbsPushReceiveHandler", "snot2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        IPushNotification iPushNotificationBuildNotification = PushServiceManager.get().getIPushNotificationService().buildNotification(context, intent, notificationBodyLIZ, (Notification) null);
        if (iPushNotificationBuildNotification != null) {
            PushImpl pushImpl = C447300HZd.LIZ;
            long j = notificationBodyLIZ.id;
            pushImpl.getClass();
            PendingIntent notificationDeleteIntent = PushServiceManager.get().getIPushNotificationService().getNotificationDeleteIntent(j, null);
            if (notificationDeleteIntent != null) {
                iPushNotificationBuildNotification.getNotification().deleteIntent = notificationDeleteIntent;
            }
            iPushNotificationBuildNotification.show();
        }
    }
}
