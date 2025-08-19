package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GUS, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GUS {
    public static boolean LIZ(AwemeDraft draft) {
        String redPacketId;
        Intrinsics.checkNotNullParameter(draft, "draft");
        if (draft.LLJJJJ()) {
            if (!draft.LLILLL()) {
                RedPacketInfo redPacketInfoLJLLILLLL = draft.LJLLILLLL();
                if (redPacketInfoLJLLILLLL != null && (redPacketId = redPacketInfoLJLLILLLL.getRedPacketId()) != null && redPacketId.length() != 0) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }
}
