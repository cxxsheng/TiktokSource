package X;

import Y.ARunnableS160S0200000_27;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j8R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273480j8R {
    public boolean LIZ;
    public final Set<C1273520j8V> LIZIZ = new LinkedHashSet();
    public final C1273490j8S LIZJ = new InterfaceC1273500j8T() { // from class: X.0j8S
        @Override // X.InterfaceC1273500j8T
        public final void LIZ(C1273520j8V cutter) {
            Intrinsics.checkNotNullParameter(cutter, "cutter");
            if (!this.LIZ.LIZ) {
                return;
            }
            C0ITO.LIZ.LIZ().post(new ARunnableS160S0200000_27(this.LIZ, cutter, 21));
        }
    };
}
