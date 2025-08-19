package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.commentv3.base.CommentApiCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Qg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20559515Qg {
    public final CommentApiCenter LIZ;
    public final Fragment LIZIZ;
    public final SlcRenderContext LIZJ;
    public final C20562315Ri LIZLLL;
    public final C15RP LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20559515Qg)) {
            return false;
        }
        C20559515Qg c20559515Qg = (C20559515Qg) obj;
        return Intrinsics.areEqual(this.LIZ, c20559515Qg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20559515Qg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20559515Qg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20559515Qg.LIZLLL) && Intrinsics.areEqual(this.LJ, c20559515Qg.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        SlcRenderContext slcRenderContext = this.LIZJ;
        return ((((iHashCode + (slcRenderContext == null ? 0 : slcRenderContext.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentContext(apiCenter=");
        sb.append(this.LIZ);
        sb.append(", fragment=");
        sb.append(this.LIZIZ);
        sb.append(", slcRenderContext=");
        sb.append(this.LIZJ);
        sb.append(", actionContext=");
        sb.append(this.LIZLLL);
        sb.append(", viewModel=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "number");
        return this.LIZLLL.LIZ.LJ.invoke(number).intValue();
    }

    public C20559515Qg(CommentApiCenter apiCenter, Fragment fragment, SlcRenderContext slcRenderContext, C20562315Ri actionContext, C15RP viewModel) {
        Intrinsics.checkNotNullParameter(apiCenter, "apiCenter");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = apiCenter;
        this.LIZIZ = fragment;
        this.LIZJ = slcRenderContext;
        this.LIZLLL = actionContext;
        this.LJ = viewModel;
    }
}
