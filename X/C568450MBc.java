package X;

import android.view.View;
import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MBc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568450MBc<DATA> {
    public final DATA LIZ;
    public final List<DATA> LIZIZ;
    public final int LIZJ;
    public final MaterialSelectedState LIZLLL;
    public final InterfaceC546960LQl LJ;
    public final Function1<DATA, View> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C568450MBc)) {
            return false;
        }
        C568450MBc c568450MBc = (C568450MBc) obj;
        return Intrinsics.areEqual(this.LIZ, c568450MBc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c568450MBc.LIZIZ) && this.LIZJ == c568450MBc.LIZJ && this.LIZLLL == c568450MBc.LIZLLL && Intrinsics.areEqual(this.LJ, c568450MBc.LJ) && Intrinsics.areEqual(this.LJFF, c568450MBc.LJFF);
    }

    public final int hashCode() {
        DATA data = this.LIZ;
        int iHashCode = (((((((data == null ? 0 : data.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31;
        InterfaceC546960LQl interfaceC546960LQl = this.LJ;
        int iHashCode2 = (iHashCode + (interfaceC546960LQl == null ? 0 : interfaceC546960LQl.hashCode())) * 31;
        Function1<DATA, View> function1 = this.LJFF;
        return iHashCode2 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewEntranceParam(data=");
        sb.append(this.LIZ);
        sb.append(", list=");
        sb.append(this.LIZIZ);
        sb.append(", selectionIndex=");
        sb.append(this.LIZJ);
        sb.append(", state=");
        sb.append(this.LIZLLL);
        sb.append(", enterFrom=");
        sb.append(this.LJ);
        sb.append(", transViewProvider=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C568450MBc(DATA data, List<? extends DATA> list, int i, MaterialSelectedState state, InterfaceC546960LQl interfaceC546960LQl, Function1<? super DATA, ? extends View> function1) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = data;
        this.LIZIZ = list;
        this.LIZJ = i;
        this.LIZLLL = state;
        this.LJ = interfaceC546960LQl;
        this.LJFF = function1;
    }
}
