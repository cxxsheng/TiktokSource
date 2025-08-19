package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06aI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1674306aI {
    public final long LIZ;
    public final String LIZIZ;
    public final View LIZJ;
    public final ViewGroup LIZLLL;
    public final Function1<Boolean, Unit> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1674306aI)) {
            return false;
        }
        C1674306aI c1674306aI = (C1674306aI) obj;
        return this.LIZ == c1674306aI.LIZ && Intrinsics.areEqual(this.LIZIZ, c1674306aI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1674306aI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1674306aI.LIZLLL) && Intrinsics.areEqual(this.LJ, c1674306aI.LJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        ViewGroup viewGroup = this.LIZLLL;
        int iHashCode2 = (iHashCode + (viewGroup == null ? 0 : viewGroup.hashCode())) * 31;
        Function1<Boolean, Unit> function1 = this.LJ;
        return iHashCode2 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabInfo(id=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", view=");
        sb.append(this.LIZJ);
        sb.append(", parent=");
        sb.append(this.LIZLLL);
        sb.append(", listener=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1674306aI(long j, String title, View view, ViewGroup viewGroup, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = j;
        this.LIZIZ = title;
        this.LIZJ = view;
        this.LIZLLL = viewGroup;
        this.LJ = function1;
    }
}
