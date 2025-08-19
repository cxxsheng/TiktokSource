package X;

import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeSession;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;

/* renamed from: X.0MZl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574780MZl {
    public static final String LIZ(SessionInfo sessionInfo) {
        if (sessionInfo instanceof ShareMergeSession) {
            return "chat_detail_merge";
        }
        if (sessionInfo != null && sessionInfo.getFromHalfScreen()) {
            return "chat_half";
        }
        return "chat";
    }
}
