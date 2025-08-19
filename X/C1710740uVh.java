package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uVh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710740uVh {
    public final View LIZ;
    public final ViewGroup.LayoutParams LIZIZ;
    public final InterfaceC1710670uVa<? extends C05I4> LIZJ;
    public final InterfaceC1710680uVb LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1710740uVh)) {
            return false;
        }
        C1710740uVh c1710740uVh = (C1710740uVh) obj;
        return Intrinsics.areEqual(this.LIZ, c1710740uVh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1710740uVh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1710740uVh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1710740uVh.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        ViewGroup.LayoutParams layoutParams = this.LIZIZ;
        int iHashCode2 = (iHashCode + (layoutParams == null ? 0 : layoutParams.hashCode())) * 31;
        InterfaceC1710670uVa<? extends C05I4> interfaceC1710670uVa = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (interfaceC1710670uVa == null ? 0 : interfaceC1710670uVa.hashCode())) * 31;
        InterfaceC1710680uVb interfaceC1710680uVb = this.LIZLLL;
        return iHashCode3 + (interfaceC1710680uVb != null ? interfaceC1710680uVb.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CellHolderData(holderView=");
        sb.append(this.LIZ);
        sb.append(", layoutParams=");
        sb.append(this.LIZIZ);
        sb.append(", cellUI=");
        sb.append(this.LIZJ);
        sb.append(", containerHolder=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1710740uVh(View holderView, ViewGroup.LayoutParams layoutParams, InterfaceC1710670uVa<? extends C05I4> interfaceC1710670uVa, InterfaceC1710680uVb interfaceC1710680uVb) {
        Intrinsics.checkNotNullParameter(holderView, "holderView");
        this.LIZ = holderView;
        this.LIZIZ = layoutParams;
        this.LIZJ = interfaceC1710670uVa;
        this.LIZLLL = interfaceC1710680uVb;
    }
}
