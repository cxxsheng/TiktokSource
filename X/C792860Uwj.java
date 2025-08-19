package X;

import Y.AObjectS185S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uwj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C792860Uwj implements InterfaceC790980Uth {
    public final C2309591FLu LIZ;
    public final AObjectS185S0100000_50 LIZIZ;

    @Override // X.InterfaceC790980Uth
    public final void onClear() {
        C1FM2.LIZIZ.removeObserver(this.LIZIZ);
    }

    public C792860Uwj(C2309591FLu config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        AObjectS185S0100000_50 aObjectS185S0100000_50 = new AObjectS185S0100000_50(this, 11);
        this.LIZIZ = aObjectS185S0100000_50;
        C1FM2.LIZIZ.observeForever(aObjectS185S0100000_50, false);
    }
}
