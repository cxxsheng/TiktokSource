package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;

/* renamed from: X.0d4t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040640d4t implements InterfaceC1039280d2h {
    public final InterfaceC1041790d6k LIZ;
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
        InterfaceC1041790d6k interfaceC1041790d6k = this.LIZ;
        if (interfaceC1041790d6k != null) {
            return interfaceC1041790d6k.LIZ();
        }
        return null;
    }

    @Override // X.InterfaceC1039280d2h
    public final CommentRoot<?> LJIIJJI() {
        InterfaceC1041790d6k interfaceC1041790d6k = this.LIZ;
        if (interfaceC1041790d6k != null) {
            return interfaceC1041790d6k.LJIIJJI();
        }
        return null;
    }

    @Override // X.InterfaceC1039280d2h
    public final InterfaceC1038370d1E LJFF() {
        C1043750d9u c1043750d9uLJFF;
        LifecycleOwner lifecycleOwnerLIZIZ = null;
        if (C1044770dBY.LIZ) {
            C1041130d5g c1041130d5g = InterfaceC1044830dBe.K2;
            InterfaceC1041790d6k interfaceC1041790d6k = this.LIZ;
            if (interfaceC1041790d6k != null) {
                lifecycleOwnerLIZIZ = interfaceC1041790d6k.LIZIZ();
            }
            c1041130d5g.getClass();
            return C1041130d5g.LIZ(lifecycleOwnerLIZIZ);
        }
        InterfaceC1041790d6k interfaceC1041790d6k2 = this.LIZ;
        if (interfaceC1041790d6k2 == null || (c1043750d9uLJFF = interfaceC1041790d6k2.LJFF()) == null) {
            return null;
        }
        return c1043750d9uLJFF.F;
    }

    @Override // X.InterfaceC1039280d2h
    public final boolean LIZIZ(Comment comment) {
        if (comment != null) {
            return C1042140d7J.LJIJJ(comment);
        }
        return false;
    }

    public C1040640d4t(InterfaceC1041790d6k interfaceC1041790d6k, Context context, Fragment fragment) {
        this.LIZ = interfaceC1041790d6k;
        this.LIZIZ = context;
        this.LIZJ = fragment;
    }
}
