package X;

import X.InterfaceC1340790kt0;
import X.InterfaceC1341160ktb;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kta, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1341150kta<T extends InterfaceC1340790kt0, MT extends InterfaceC1341160ktb<T>, R> implements InterfaceC1341170ktc<T, MT, R> {
    public MT LIZ;

    @Override // X.InterfaceC1341170ktc
    public final void LIZ(MT data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
    }

    @Override // X.InterfaceC1341170ktc
    public void LIZIZ(boolean z) {
        MT mt = this.LIZ;
        if (mt != null) {
            mt.LIZJ(!z);
        }
    }

    @Override // X.InterfaceC1341170ktc
    public final void LIZJ(T collectData) {
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        MT mt = this.LIZ;
        if (mt != null) {
            mt.LIZJ(collectData.LIZ());
        }
        MT mt2 = this.LIZ;
        if (mt2 != null) {
            mt2.LIZ(collectData.LIZIZ());
        }
    }

    @Override // X.InterfaceC1341170ktc
    public void LIZLLL(boolean z) {
        int i;
        MT mt = this.LIZ;
        if (mt != null) {
            mt.LIZJ(z);
            long jLIZIZ = mt.LIZIZ().LIZIZ();
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            mt.LIZ(jLIZIZ + i);
        }
    }

    @Override // X.InterfaceC1341170ktc
    public void LJ(Object obj, boolean z) {
        MT mt = this.LIZ;
        if (mt != null) {
            mt.LIZJ(z);
        }
    }
}
