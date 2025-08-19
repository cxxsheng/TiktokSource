package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D6M, reason: invalid class name */
/* loaded from: classes44.dex */
public abstract class C1D6M implements C1D6R {
    public final C1D6I LIZ;
    public final C2254471D5u LIZIZ;

    @Override // X.C1D6R
    public boolean LIZIZ() {
        return false;
    }

    public final C1D6K LIZJ() {
        return this.LIZ.LIZ();
    }

    @Override // X.C1D6R
    public boolean LIZ(C1D6X stateInfo) {
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        return isAvailable();
    }

    public C1D6M(C2254471D5u rConfig) {
        Intrinsics.checkNotNullParameter(rConfig, "rConfig");
        this.LIZIZ = rConfig;
        this.LIZ = new C1D6I(rConfig);
    }
}
