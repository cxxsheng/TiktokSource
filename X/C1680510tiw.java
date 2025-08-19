package X;

import com.ss.ugc.aweme.QaUserInfo;
import com.ss.ugc.aweme.QuestionStickerStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tiw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1680510tiw {
    public static final boolean LIZ(QuestionStickerStruct struct, String uid) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (struct.questionReviewStatus != 1) {
            QaUserInfo qaUserInfo = struct.questionAuthorInfo;
            String str = null;
            if (qaUserInfo != null && qaUserInfo.uid != null) {
                int i = struct.questionReviewStatus;
                if (i == 0 || i == 3) {
                    QaUserInfo qaUserInfo2 = struct.questionAuthorInfo;
                    if (qaUserInfo2 != null) {
                        str = qaUserInfo2.uid;
                    }
                    if (!Intrinsics.areEqual(String.valueOf(str), uid)) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
        }
        return true;
    }
}
