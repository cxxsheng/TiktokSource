package X;

import android.content.Context;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.commentv3.CommentFragment;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20559615Qh {
    public final Context LIZ;
    public final CommentParams LIZIZ;
    public final C15RP LIZJ;
    public final CommentFragment LIZLLL;
    public final Function1<Number, Integer> LJ;
    public final Function1<Number, Float> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20559615Qh)) {
            return false;
        }
        C20559615Qh c20559615Qh = (C20559615Qh) obj;
        return Intrinsics.areEqual(this.LIZ, c20559615Qh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20559615Qh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20559615Qh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20559615Qh.LIZLLL) && Intrinsics.areEqual(this.LJ, c20559615Qh.LJ) && Intrinsics.areEqual(this.LJFF, c20559615Qh.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        CommentParams commentParams = this.LIZIZ;
        return ((((((((iHashCode + (commentParams == null ? 0 : commentParams.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionContextParams(context=");
        sb.append(this.LIZ);
        sb.append(", commentParams=");
        sb.append(this.LIZIZ);
        sb.append(", viewModel=");
        sb.append(this.LIZJ);
        sb.append(", fragment=");
        sb.append(this.LIZLLL);
        sb.append(", slcDp=");
        sb.append(this.LJ);
        sb.append(", slcSp=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20559615Qh(Context context, CommentParams commentParams, C15RP viewModel, CommentFragment fragment, Function1<? super Number, Integer> slcDp, Function1<? super Number, Float> slcSp) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(slcDp, "slcDp");
        Intrinsics.checkNotNullParameter(slcSp, "slcSp");
        this.LIZ = context;
        this.LIZIZ = commentParams;
        this.LIZJ = viewModel;
        this.LIZLLL = fragment;
        this.LJ = slcDp;
        this.LJFF = slcSp;
    }
}
