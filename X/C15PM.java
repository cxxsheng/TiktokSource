package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15PM, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15PM implements C15PC {
    public final String LIZ;
    public final View LIZIZ;
    public final C15PA LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15PM)) {
            return false;
        }
        C15PM c15pm = (C15PM) obj;
        return Intrinsics.areEqual(this.LIZ, c15pm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c15pm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c15pm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c15pm.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        View view = this.LIZIZ;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        C15PA c15pa = this.LIZJ;
        return ((iHashCode2 + (c15pa != null ? c15pa.hashCode() : 0)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentTitleState(title=");
        sb.append(this.LIZ);
        sb.append(", rightInjectView=");
        sb.append(this.LIZIZ);
        sb.append(", commentSkuV0=");
        sb.append(this.LIZJ);
        sb.append(", skuSelectDesc=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C15PM(String title, View view, C15PA c15pa, String skuSelectDesc) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(skuSelectDesc, "skuSelectDesc");
        this.LIZ = title;
        this.LIZIZ = view;
        this.LIZJ = c15pa;
        this.LIZLLL = skuSelectDesc;
    }

    public static C15PM LIZ(C15PM c15pm, String title, View view, C15PA c15pa, String skuSelectDesc, int i) {
        if ((i & 1) != 0) {
            title = c15pm.LIZ;
        }
        if ((i & 2) != 0) {
            view = c15pm.LIZIZ;
        }
        if ((i & 4) != 0) {
            c15pa = c15pm.LIZJ;
        }
        if ((i & 8) != 0) {
            skuSelectDesc = c15pm.LIZLLL;
        }
        c15pm.getClass();
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(skuSelectDesc, "skuSelectDesc");
        return new C15PM(title, view, c15pa, skuSelectDesc);
    }
}
