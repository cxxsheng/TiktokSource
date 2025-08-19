package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R7V, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R7V implements C0R78 {
    public final C0R7W LIZ;

    @Override // X.C0R77
    public final boolean LJFF() {
        return true;
    }

    @Override // X.C0R78
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.C0R78
    public final String LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // X.C0R77
    public final int LIZIZ(int i) {
        return this.LIZ.LIZLLL(i);
    }

    public C0R7V(C0R7U cameraFilterResIdStrategy) {
        Intrinsics.checkNotNullParameter(cameraFilterResIdStrategy, "cameraFilterResIdStrategy");
        this.LIZ = cameraFilterResIdStrategy;
    }

    @Override // X.C0R78
    public final void LIZLLL(String filterResId) {
        Intrinsics.checkNotNullParameter(filterResId, "filterResId");
        this.LIZ.LIZIZ(filterResId);
    }

    @Override // X.C0R77
    public final void LJ(boolean z) {
        C2268221DjV.LIZ().LJIJJLI().setDisableFilter(z);
    }

    @Override // X.C0R77
    public final void LJI(int i, int i2) {
        this.LIZ.setDefaultFilterForCamera(i, i2);
    }
}
