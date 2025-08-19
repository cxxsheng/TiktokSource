package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.comment.experiment.CommentReplyPreloadConfig;

@ABKey("comment_preload_reply_comment_config")
/* renamed from: X.0d7d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042340d7d {
    public static final CommentReplyPreloadConfig LIZ = (CommentReplyPreloadConfig) ABManager.getInstance().getValueSafely(true, "comment_preload_reply_comment_config", 31744, CommentReplyPreloadConfig.class, new CommentReplyPreloadConfig());

    public static boolean LIZ() {
        boolean z;
        Integer enablePreload;
        CommentReplyPreloadConfig commentReplyPreloadConfig = LIZ;
        if (commentReplyPreloadConfig != null && (enablePreload = commentReplyPreloadConfig.getEnablePreload()) != null && enablePreload.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }
}
