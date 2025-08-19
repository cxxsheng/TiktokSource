package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC329380Cov implements InterfaceC329310Coo {
    public final String LIZ;
    public final InterfaceC329490Cp6 LIZIZ;
    public final Boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public Long LJFF;
    public boolean LJI;

    @Override // X.InterfaceC329310Coo
    public boolean LJ() {
        return false;
    }

    @Override // X.InterfaceC329310Coo
    public boolean LJFF(boolean z) {
        return false;
    }

    @Override // X.InterfaceC329310Coo
    public Boolean LJII(Boolean bool, boolean z) {
        return null;
    }

    @Override // X.InterfaceC329310Coo
    public boolean LJIIIZ() {
        return false;
    }

    @Override // X.InterfaceC329310Coo
    public Long LIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC329310Coo
    public final boolean LIZJ() {
        return this.LJ;
    }

    @Override // X.InterfaceC329310Coo
    public boolean LIZLLL() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC329310Coo
    public final Boolean LJIIIIZZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC329310Coo
    public final String getScene() {
        return this.LIZ;
    }

    public void LJIIJJI(Long l) {
        this.LJFF = l;
    }

    public void LJIIJ(boolean z, boolean z2) {
        this.LIZIZ.LIZLLL(this, z, z2);
        if (z2) {
            this.LJI = true;
        }
    }

    @Override // X.InterfaceC329310Coo
    public final void LJI(AbstractC329380Cov state, boolean z) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (Intrinsics.areEqual(state, this) && z) {
            LJIIJJI(Long.valueOf(System.currentTimeMillis()));
        }
    }

    public AbstractC329380Cov(String scene, InterfaceC329490Cp6 manager, Boolean bool, boolean z, int i) {
        bool = (i & 4) != 0 ? null : bool;
        z = (i & 16) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LIZ = scene;
        this.LIZIZ = manager;
        this.LIZJ = bool;
        this.LIZLLL = false;
        this.LJ = z;
    }
}
