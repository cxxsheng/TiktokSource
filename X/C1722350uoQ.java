package X;

import Y.ACallableS15S0210000_34;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uoQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722350uoQ {
    public static void LIZ(boolean z, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (!sessionInfo.isSingleChat()) {
            return;
        }
        IMUser singleChatFromUser = sessionInfo.getSingleChatFromUser();
        if (singleChatFromUser == null) {
            IMLog.i("not find user");
        } else if (singleChatFromUser.getFollowStatus() != 2) {
            IMLog.i("not friend");
        } else {
            ImTask.callInBackground("IMVHBackgroundManager_logDebugInfo", new ACallableS15S0210000_34(singleChatFromUser, z, sessionInfo, 2));
        }
    }
}
