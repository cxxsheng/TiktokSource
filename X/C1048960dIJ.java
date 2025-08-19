package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedLoadMoreListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dIJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048960dIJ implements InterfaceC1039280d2h {
    public final CommentRoot<?> LIZ;
    public final VideoCommentPageParam LIZIZ;
    public final Context LIZJ;
    public final Fragment LIZLLL;
    public final InterfaceC1038370d1E LJ;
    public final InterfaceC1050130dKC LJFF;
    public final C644350P9a LJI;

    @Override // X.InterfaceC1039280d2h
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC1039280d2h
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC1039280d2h
    public final boolean LJ() {
        return true;
    }

    @Override // X.InterfaceC1039280d2h
    public final boolean LJI() {
        return false;
    }

    @Override // X.InterfaceC1039280d2h
    public final VideoCommentPageParam LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1039280d2h
    public final InterfaceC1038370d1E LJFF() {
        return this.LJ;
    }

    @Override // X.InterfaceC1039280d2h
    public final CommentRoot<?> LJIIJJI() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1039280d2h
    public final Context getContext() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1039280d2h
    public final Fragment getFragment() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1039280d2h
    public final boolean LIZIZ(Comment comment) {
        if (comment != null && comment.getReplyToUserName() != null) {
            if (comment.getReplyId() == null || Intrinsics.areEqual(comment.getReplyId(), "0")) {
                if (comment.getReplyToReplyId() != null && !Intrinsics.areEqual(comment.getReplyToReplyId(), "0")) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public C1048960dIJ(CommentRoot commentRoot, VideoCommentPageParam videoCommentPageParam, CommentEmbedLoadMoreListener expandCollapseListener, C644350P9a c644350P9a) {
        Intrinsics.checkNotNullParameter(expandCollapseListener, "expandCollapseListener");
        this.LIZ = commentRoot;
        this.LIZIZ = videoCommentPageParam;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = expandCollapseListener;
        this.LJI = c644350P9a;
    }
}
