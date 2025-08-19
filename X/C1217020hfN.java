package X;

import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hfN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217020hfN extends AbstractC383770EuS implements C0ZJF {
    public a0 LIZIZ;
    public InterfaceC872300Y3t LIZJ;
    public int LIZLLL;
    public int LJ;

    @Override // X.C0ZJF
    public final InterfaceC872300Y3t LIZ() {
        return this.LIZJ;
    }

    @Override // X.C0ZJF
    public final int LIZIZ() {
        return this.LJ;
    }

    @Override // X.C0ZJF
    public final a0 getScrollStateManager() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC383770EuS
    public final void LJIIIIZZ() {
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    @Override // X.C0ZJF
    public final void LIZJ(int i) {
        a0 a0Var;
        this.LJ = i;
        if (this.LIZLLL != 2 && (a0Var = this.LIZIZ) != null) {
            a0Var.LJFF();
        }
    }

    @Override // X.C0ZJF
    public final void LJ(int i) {
        this.LIZLLL = i;
        a0 a0Var = this.LIZIZ;
        if (a0Var != null) {
            a0Var.LJFF();
        }
    }

    @Override // X.AbstractC383770EuS
    public final void LJIIJ(C1212290hXk data, InterfaceC1217010hfM interfaceC1217010hfM) {
        a0 scrollStateManager;
        Intrinsics.checkNotNullParameter(data, "data");
        C0ZK2 c0zk2LIZ = null;
        if (interfaceC1217010hfM != null) {
            scrollStateManager = interfaceC1217010hfM.getScrollStateManager();
        } else {
            scrollStateManager = null;
        }
        this.LIZIZ = scrollStateManager;
        if (interfaceC1217010hfM != null) {
            c0zk2LIZ = interfaceC1217010hfM.LIZ();
        }
        this.LIZJ = c0zk2LIZ;
    }
}
