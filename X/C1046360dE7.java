package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.comment.experiment.CommentChunkConfig;

@ABKey("comment_chunk_config")
/* renamed from: X.0dE7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046360dE7 {
    public static final CommentChunkConfig LIZ = (CommentChunkConfig) ABManager.getInstance().getValueSafely(true, "comment_chunk_config", 31744, CommentChunkConfig.class, new CommentChunkConfig());

    public static boolean LIZ() {
        Integer secondDataDisplay;
        CommentChunkConfig commentChunkConfig = LIZ;
        if (commentChunkConfig != null && (secondDataDisplay = commentChunkConfig.getSecondDataDisplay()) != null && secondDataDisplay.intValue() == 1) {
            return true;
        }
        return false;
    }
}
