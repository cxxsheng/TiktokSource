package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0goL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1184140goL extends AbstractC383730EuO implements InterfaceC1181610gkG {
    public C881690Ybc LIZIZ;
    public InterfaceC872300Y3t LIZJ;
    public int LIZLLL;
    public int LJ;

    @Override // X.InterfaceC1181610gkG
    public final int LIZIZ() {
        return this.LJ;
    }

    @Override // X.AbstractC383730EuO
    public final void LIZ() {
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    @Override // X.AbstractC383730EuO
    public final void LIZLLL(C1212270hXi data, InterfaceC1184130goK interfaceC1184130goK, C881690Ybc c881690Ybc) {
        C1182550glm c1182550glmLIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZIZ = c881690Ybc;
        if (interfaceC1184130goK != null) {
            c1182550glmLIZ = interfaceC1184130goK.LIZ();
        } else {
            c1182550glmLIZ = null;
        }
        this.LIZJ = c1182550glmLIZ;
    }
}
