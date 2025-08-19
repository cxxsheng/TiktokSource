package X;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.notification.AbsNotificationItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11cS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19580911cS extends AbsNotificationItem {
    public final String LIZ;
    public final boolean LIZIZ;
    public boolean LIZJ;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031 A[RETURN] */
    /* JADX WARN: Type inference failed for: r0v42, types: [T, android.content.Intent] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.app.Notification LIZ() {
        /*
            Method dump skipped, instructions count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19580911cS.LIZ():android.app.Notification");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19580911cS(int i, String lastVersion) {
        super(i, AppContextManager.INSTANCE.getStringAppName());
        Intrinsics.checkNotNullParameter(lastVersion, "lastVersion");
        this.LIZ = lastVersion;
        this.LIZIZ = false;
    }

    @Override // com.ss.android.socialbase.downloader.notification.AbsNotificationItem
    public final void updateNotification(BaseException baseException, boolean z) {
        try {
            if (this.LIZJ) {
                return;
            }
            Notification notificationLIZ = LIZ();
            this.notification = notificationLIZ;
            notify(notificationLIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.awe45", "unot2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static PendingIntent LIZIZ(Context context, int i, Intent intent, int i2, boolean z) {
        if (z) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, i, intent, i2 | 67108864);
        }
        return PendingIntent.getService(context, i, intent, i2 | 67108864);
    }
}
