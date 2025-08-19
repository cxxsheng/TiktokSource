package X;

import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VVX, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VVX {
    public static C0VVW LIZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        String uid = user.getUid();
        if (uid == null) {
            uid = "0";
        }
        String nickname = user.getNickname();
        String str = "";
        if (nickname == null) {
            nickname = "";
        }
        String secUid = user.getSecUid();
        if (secUid == null) {
            secUid = "";
        }
        String shortId = user.getShortId();
        if (shortId == null) {
            shortId = "";
        }
        String nickname2 = user.getNickname();
        if (nickname2 != null) {
            str = nickname2;
        }
        return new C0VVW(uid, nickname, secUid, shortId, str, user.getUserMode(), user.getUserPeriod(), user.isShowImageBubble(), user.getWxTag());
    }
}
