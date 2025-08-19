package X;

import Y.ACallableS17S0100100_34;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager;
import com.ss.android.ugc.aweme.im.thread.ImTask;

/* renamed from: X.0up4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722750up4 extends BaseOfflineNotificationManager {
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager
    public final void LIZ(long j) {
        ImTask.callInBackground("OtherOfflineNotificationManager_clear", new ACallableS17S0100100_34(this, j, 0));
    }
}
