package X;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xRR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823420xRR extends C1825310xUU {
    @Override // X.C1825310xUU, X.InterfaceC1825340xUX
    public final InterfaceC1826730xWm<Fragment> LIZIZ(int i, C0RSW requiredDependency, C1825260xUP optionalDependency, RecyclerView.RecycledViewPool viewPool) {
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        Intrinsics.checkNotNullParameter(viewPool, "viewPool");
        C1825180xUH c1825180xUH = new C1825180xUH();
        c1825180xUH.setData(i, requiredDependency, optionalDependency, viewPool);
        return c1825180xUH;
    }
}
