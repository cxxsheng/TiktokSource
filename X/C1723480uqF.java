package X;

import android.app.Notification;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.ABIMOfflineHonorNotification;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0uqF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723480uqF extends BaseOfflineNotificationManager {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager
    public final boolean LJI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager
    public final boolean LJIIIIZZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager
    public final boolean LJIIIZ(Message msg, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager
    public final void LJII() {
        Notification notification;
        Bundle bundle;
        String str;
        if (ABIMOfflineHonorNotification.LIZ()) {
            for (StatusBarNotification statusBarNotification : LJ()) {
                if (statusBarNotification != null && (notification = statusBarNotification.getNotification()) != null && (bundle = notification.extras) != null) {
                    String string = bundle.getString("android.title");
                    bundle.getString("android.text");
                    if (string != null && string.length() != 0 && (str = this.LIZLLL) != null && StringsKt__StringsJVMKt.startsWith$default(str, string, false, 2, null)) {
                        LJFF().cancel(statusBarNotification.getId());
                    }
                }
            }
            return;
        }
        if (LJFF() != null) {
            try {
                StatusBarNotification[] activeNotifications = LJFF().getActiveNotifications();
                Intrinsics.checkNotNullExpressionValue(activeNotifications, "getActiveNotifications(...)");
                for (StatusBarNotification statusBarNotification2 : activeNotifications) {
                    CharSequence charSequence = statusBarNotification2.getNotification().tickerText;
                    if (charSequence != null && charSequence.length() > 0) {
                        List listSplit$default = StringsKt__StringsKt.split$default(charSequence, new String[]{" "}, false, 0, 6, (Object) null);
                        if ((!listSplit$default.isEmpty()) && Intrinsics.areEqual(listSplit$default.get(0), this.LIZLLL)) {
                            LJFF().cancel(statusBarNotification2.getId());
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.pus.no.viv3", "rucle", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.LIZLLL("VivoOfflineNotificationManager", "notificationManager.activeNotifications exception", e);
            }
        }
    }
}
