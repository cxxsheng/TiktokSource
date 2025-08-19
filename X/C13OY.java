package X;

import com.ss.android.ugc.playerkit.model.DashAutoBitrateSet;

/* renamed from: X.13OY, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13OY implements InterfaceC20043313Ns {
    public final /* synthetic */ DashAutoBitrateSet LIZ;

    @Override // X.InterfaceC20043313Ns
    public final String LIZ() {
        return this.LIZ.curveName;
    }

    @Override // X.InterfaceC20043313Ns
    public final double LIZIZ() {
        return this.LIZ.fourthParam;
    }

    @Override // X.InterfaceC20043313Ns
    public final double LIZJ() {
        return this.LIZ.firstParam;
    }

    @Override // X.InterfaceC20043313Ns
    public final double LIZLLL() {
        return this.LIZ.secondParam;
    }

    @Override // X.InterfaceC20043313Ns
    public final double LJ() {
        return this.LIZ.thirdParam;
    }

    @Override // X.InterfaceC20043313Ns
    public final double getMinBitrate() {
        return this.LIZ.minBitrate;
    }

    public C13OY(DashAutoBitrateSet dashAutoBitrateSet) {
        this.LIZ = dashAutoBitrateSet;
    }
}
