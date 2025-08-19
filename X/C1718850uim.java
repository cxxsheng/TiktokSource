package X;

import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uim, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718850uim {
    public static boolean LIZ(SessionInfo sessionInfo) {
        SingleSessionInfo singleSessionInfo;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        IMUser fromUser = null;
        if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null) {
            fromUser = singleSessionInfo.getFromUser();
        }
        if (IMUserExtKt.LJ(fromUser)) {
            return false;
        }
        return true;
    }
}
