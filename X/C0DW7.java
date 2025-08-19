package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DW7, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DW7<VH> {
    public final Function1<ViewGroup, VH> LIZ;
    public final Function1<Integer, Boolean> LIZIZ;
    public final int LIZJ;
    public final Function2<Integer, RecyclerView, Unit> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DW7)) {
            return false;
        }
        C0DW7 c0dw7 = (C0DW7) obj;
        return Intrinsics.areEqual(this.LIZ, c0dw7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0dw7.LIZIZ) && this.LIZJ == c0dw7.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0dw7.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        Function2<Integer, RecyclerView, Unit> function2 = this.LIZLLL;
        return iHashCode + (function2 == null ? 0 : function2.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HolderCreator(factory=");
        sb.append(this.LIZ);
        sb.append(", typeMatcher=");
        sb.append(this.LIZIZ);
        sb.append(", viewType=");
        sb.append(this.LIZJ);
        sb.append(", onAttachedToRecyclerView=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0DW7(Function1<? super ViewGroup, ? extends VH> factory, Function1<? super Integer, Boolean> typeMatcher, int i, Function2<? super Integer, ? super RecyclerView, Unit> function2) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(typeMatcher, "typeMatcher");
        this.LIZ = factory;
        this.LIZIZ = typeMatcher;
        this.LIZJ = i;
        this.LIZLLL = function2;
    }
}
