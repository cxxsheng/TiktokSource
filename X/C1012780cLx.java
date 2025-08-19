package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cLx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1012780cLx implements InterfaceC1012810cM0 {
    public Boolean LIZ;
    public Boolean LIZIZ;

    @Override // X.InterfaceC1012810cM0
    public final boolean LIZ() {
        Boolean bool = this.LIZ;
        if (bool == null) {
            synchronized (this) {
                if (this.LIZ == null) {
                    this.LIZ = Boolean.valueOf(C1006140cBF.LJIILLIIL());
                }
                bool = this.LIZ;
            }
        }
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    @Override // X.InterfaceC1012810cM0
    public final boolean LIZIZ() {
        Boolean bool = this.LIZIZ;
        if (bool == null) {
            synchronized (this) {
                if (this.LIZIZ == null) {
                    this.LIZIZ = Boolean.valueOf(C1012790cLy.LIZ.LIZIZ());
                }
                bool = this.LIZIZ;
            }
        }
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }
}
