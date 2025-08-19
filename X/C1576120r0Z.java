package X;

import com.bytedance.android.livesdk.event.SendSubscribeEmojiEvent;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentBusinessType;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentContentType;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentInputConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r0Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576120r0Z {
    public static final boolean LIZ(CommentFlowContext commentFlowContext) {
        CommentInputConfig commentInputConfig;
        if (commentFlowContext != null && (commentInputConfig = commentFlowContext.LJFF) != null) {
            return commentInputConfig.LJIILJJIL;
        }
        return false;
    }

    public static final boolean LIZIZ(SendSubscribeEmojiEvent emojiEvent) {
        CommentFlowContext commentFlowContext;
        Object commentFlowContext2 = null;
        if (emojiEvent != null) {
            commentFlowContext2 = emojiEvent.getCommentFlowContext();
        }
        if ((commentFlowContext2 instanceof CommentFlowContext) && (commentFlowContext = (CommentFlowContext) commentFlowContext2) != null) {
            CommentContentType contentType = CommentContentType.Image;
            CommentBusinessType businessType = CommentBusinessType.Normal;
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            Intrinsics.checkNotNullParameter(businessType, "businessType");
            Intrinsics.checkNotNullParameter(emojiEvent, "emojiEvent");
            commentFlowContext.LIZJ = CommentFlowContext.State.Send;
            commentFlowContext.LJI = contentType;
            commentFlowContext.LJII = businessType;
            commentFlowContext.LJIIIZ = emojiEvent;
            return commentFlowContext.LIZ();
        }
        return false;
    }
}
