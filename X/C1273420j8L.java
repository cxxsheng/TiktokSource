package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j8L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273420j8L extends C1273460j8P {
    public String LIZIZ;
    public String LIZJ;
    public final InterfaceC1273430j8M LIZLLL;

    public final void LIZ(boolean z) {
        if (z) {
            System.currentTimeMillis();
        } else {
            System.currentTimeMillis();
        }
        this.LIZ = z;
        if (z) {
            InterfaceC1273430j8M interfaceC1273430j8M = this.LIZLLL;
            if (interfaceC1273430j8M != null) {
                interfaceC1273430j8M.t(this.LIZIZ, this.LIZJ);
                return;
            }
            return;
        }
        InterfaceC1273430j8M interfaceC1273430j8M2 = this.LIZLLL;
        if (interfaceC1273430j8M2 == null) {
            return;
        }
        interfaceC1273430j8M2.s(this.LIZIZ, this.LIZJ);
    }

    public C1273420j8L(String fullName, String simpleName, InterfaceC1273430j8M interfaceC1273430j8M) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(simpleName, "simpleName");
        this.LIZIZ = fullName;
        this.LIZJ = simpleName;
        this.LIZLLL = interfaceC1273430j8M;
    }
}
