package X;

import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;

/* renamed from: X.0d0j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1038060d0j implements InterfaceC961310b0w {
    public final CommentItemViewState LIZ;
    public final CommentRoot<?> LIZIZ;
    public final VideoCommentPageParam LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C1038060d0j() {
        boolean z = false;
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, z, z, z, 63);
    }

    public C1038060d0j(CommentItemViewState commentItemViewState, VideoCommentPageParam videoCommentPageParam, CommentRoot commentRoot, boolean z, boolean z2, boolean z3) {
        this.LIZ = commentItemViewState;
        this.LIZIZ = commentRoot;
        this.LIZJ = videoCommentPageParam;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = z3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1038060d0j(CommentItemViewState commentItemViewState, CommentRoot commentRoot, VideoCommentPageParam videoCommentPageParam, boolean z, boolean z2, boolean z3, int i) {
        boolean z4 = z3;
        boolean z5 = z2;
        boolean z6 = z;
        VideoCommentPageParam videoCommentPageParam2 = videoCommentPageParam;
        CommentRoot commentRoot2 = commentRoot;
        this((i & 1) != 0 ? null : commentItemViewState, (i & 4) != 0 ? null : videoCommentPageParam2, (i & 2) != 0 ? null : commentRoot2, (i & 8) != 0 ? false : z6, (i & 16) != 0 ? false : z5, (i & 32) != 0 ? false : z4);
    }
}
