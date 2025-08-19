package X;

import android.app.Notification;
import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.push.notification.NotificationBody;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HgW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451570HgW implements InterfaceC451420HgH {
    public final boolean LIZ;

    /* JADX WARN: Removed duplicated region for block: B:125:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x065d  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x07c2  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x07d9  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x08b9  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x08ed  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0acd  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x01b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0230  */
    /* JADX WARN: Type inference failed for: r1v105, types: [X.0HgD] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.notification.model.PushNotification LIZIZ(android.content.Context r31, android.content.Intent r32, android.app.Notification.Builder r33, com.bytedance.android.service.manager.push.notification.NotificationBody r34, boolean r35, int r36, java.lang.String r37) throws org.json.JSONException, java.net.URISyntaxException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 2787
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C451570HgW.LIZIZ(android.content.Context, android.content.Intent, android.app.Notification$Builder, com.bytedance.android.service.manager.push.notification.NotificationBody, boolean, int, java.lang.String):com.bytedance.notification.model.PushNotification");
    }

    public C451570HgW() {
        boolean z;
        if (((PushOnlineSettings) C0HTK.LIZ(PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication, PushOnlineSettings.class)).LJIL() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.LIZ = z;
    }

    public final void LIZ(Context context, Notification notification, NotificationBody notificationBody) {
        if (notification == null) {
            return;
        }
        if (notificationBody.useSound) {
            notification.defaults |= 1;
        }
        if (notificationBody.useVibrator) {
            try {
                int ringerMode = ((AudioManager) context.getSystemService("audio")).getRingerMode();
                if (ringerMode == 1 || ringerMode == 2) {
                    notification.defaults |= 2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.no.supporter.im.NotificationStyleServiceImpl", "addSoundAndVibrator", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        Uri uri = notificationBody.sound;
        if (uri != null) {
            notification.sound = uri;
        }
    }
}
