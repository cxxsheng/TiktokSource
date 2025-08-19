package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dVQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1057090dVQ {
    public CommentRoot<?> LIZ;
    public VideoCommentPageParam LIZIZ;
    public final FragmentActivity LIZJ;
    public final C1058840dYF LIZLLL;
    public final boolean LJ;

    public C1057090dVQ(CommentRoot<?> commentRoot, VideoCommentPageParam pageParam, FragmentActivity fragmentActivity, C1058840dYF fragment, boolean z) {
        Intrinsics.checkNotNullParameter(pageParam, "pageParam");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = commentRoot;
        this.LIZIZ = pageParam;
        this.LIZJ = fragmentActivity;
        this.LIZLLL = fragment;
        this.LJ = z;
    }
}
