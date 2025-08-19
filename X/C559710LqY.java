package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LqY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559710LqY {
    public static final boolean LIZ(Message msg, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        boolean z = C192200hp.LIZ;
        if (!C192200hp.LIZ) {
            return false;
        }
        if (baseContent == null) {
            return true;
        }
        if (!(baseContent instanceof CommentShareContent) || ((CommentShareContent) baseContent).isCommentValid(msg)) {
            return false;
        }
        return true;
    }
}
