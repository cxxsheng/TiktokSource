package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;

/* renamed from: X.0Jgh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C502640Jgh {
    public static Comment LIZ;

    public static String LIZ(CommentVideoModel commentVideoModel) {
        if (commentVideoModel != null) {
            if (TextUtils.isEmpty(commentVideoModel.getFakeId())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(C500380Jd3.LIZ());
                commentVideoModel.setFakeId(StringBuilderCache.release(sb));
            }
            return commentVideoModel.getFakeId();
        }
        return null;
    }
}
