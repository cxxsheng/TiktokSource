package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;

/* renamed from: X.0d4v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040660d4v implements InterfaceC1039280d2h {
    public final BaseCommentAdapter<ICommentItem> LIZ;
    public final Context LIZIZ;
    public final Fragment LIZJ;

    @Override // X.InterfaceC1039280d2h
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.InterfaceC1039280d2h
    public final boolean LIZLLL() {
        return true;
    }

    @Override // X.InterfaceC1039280d2h
    public final boolean LJ() {
        return false;
    }

    @Override // X.InterfaceC1039280d2h
    public final boolean LJI() {
        return true;
    }

    @Override // X.InterfaceC1039280d2h
    public final Context getContext() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1039280d2h
    public final Fragment getFragment() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1039280d2h
    public final VideoCommentPageParam LIZ() {
        BaseCommentAdapter<ICommentItem> baseCommentAdapter = this.LIZ;
        if (baseCommentAdapter != null) {
            return baseCommentAdapter.LLLZIL();
        }
        return null;
    }

    @Override // X.InterfaceC1039280d2h
    public final CommentRoot<?> LJIIJJI() {
        BaseCommentAdapter<ICommentItem> baseCommentAdapter = this.LIZ;
        if (baseCommentAdapter != null) {
            return baseCommentAdapter.LLLZ();
        }
        return null;
    }

    @Override // X.InterfaceC1039280d2h
    public final InterfaceC1038370d1E LJFF() {
        C1043750d9u c1043750d9u;
        LifecycleOwner lifecycleOwner = null;
        if (C1044770dBY.LIZ) {
            C1041130d5g c1041130d5g = InterfaceC1044830dBe.K2;
            BaseCommentAdapter<ICommentItem> baseCommentAdapter = this.LIZ;
            if (baseCommentAdapter != null) {
                lifecycleOwner = baseCommentAdapter.F;
            }
            c1041130d5g.getClass();
            return C1041130d5g.LIZ(lifecycleOwner);
        }
        BaseCommentAdapter<ICommentItem> baseCommentAdapter2 = this.LIZ;
        if (baseCommentAdapter2 == null || (c1043750d9u = baseCommentAdapter2.G) == null) {
            return null;
        }
        return c1043750d9u.F;
    }

    @Override // X.InterfaceC1039280d2h
    public final boolean LIZIZ(Comment comment) {
        if (comment != null) {
            return C1042140d7J.LJIJJ(comment);
        }
        return false;
    }

    public C1040660d4v(BaseCommentAdapter<ICommentItem> baseCommentAdapter, Context context, Fragment fragment) {
        this.LIZ = baseCommentAdapter;
        this.LIZIZ = context;
        this.LIZJ = fragment;
    }
}
