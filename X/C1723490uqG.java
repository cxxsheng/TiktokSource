package X;

import android.service.notification.StatusBarNotification;
import com.ss.android.ugc.aweme.im.abtest.ABIMOfflineHonorNotification;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uqG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723490uqG extends BaseOfflineNotificationManager {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager
    public final void LIZIZ(int i) {
        String strValueOf = String.valueOf(i);
        int iLJIIJ = LJIIJ(strValueOf);
        LJFF().cancel(i);
        LJFF().cancel(strValueOf, iLJIIJ);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager
    public final int LIZLLL(long j) {
        if (j <= 2147483647L && j >= 0) {
            return (int) j;
        }
        return C1761110vow.LIZ(j);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager
    public final void LIZ(long j) {
        if (!ABIMOfflineHonorNotification.LIZ()) {
            super.LIZ(j);
            return;
        }
        int i = (int) (j & 2147483647L);
        if (i == 0) {
            i = 1;
        }
        String strValueOf = String.valueOf(i);
        int iLJIIJ = LJIIJ(strValueOf);
        LJFF().cancel(i);
        LJFF().cancel(strValueOf, iLJIIJ);
    }

    public final int LJIIJ(String str) {
        for (StatusBarNotification statusBarNotification : LJ()) {
            if (statusBarNotification != null && Intrinsics.areEqual(statusBarNotification.getTag(), str)) {
                return statusBarNotification.getId();
            }
        }
        return -1;
    }
}
