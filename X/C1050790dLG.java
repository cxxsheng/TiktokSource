package X;

import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.root.GroupDataAccessor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dLG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050790dLG {
    public static final String LIZIZ(C1051840dMx c1051840dMx) {
        Intrinsics.checkNotNullParameter(c1051840dMx, "<this>");
        return LIZLLL(c1051840dMx).getEnterFrom();
    }

    public static final String LIZJ(C1051840dMx c1051840dMx) {
        Intrinsics.checkNotNullParameter(c1051840dMx, "<this>");
        return LIZLLL(c1051840dMx).getEventType();
    }

    public static final VideoCommentPageParam LIZLLL(C1051840dMx c1051840dMx) {
        Intrinsics.checkNotNullParameter(c1051840dMx, "<this>");
        VideoCommentPageParam value = c1051840dMx.LJII.getValue();
        Intrinsics.checkNotNull(value);
        return value;
    }

    public static final CommentRoot LIZ(Aweme aweme, String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        final C1051360dMB c1051360dMB = new C1051360dMB(groupId, aweme);
        CommentRoot commentRoot = new CommentRoot(groupId, "139");
        commentRoot.setGroupData(c1051360dMB);
        commentRoot.setGroupDataAccessor(new GroupDataAccessor<C1051360dMB>(c1051360dMB) { // from class: X.0dLH
        });
        return commentRoot;
    }
}
