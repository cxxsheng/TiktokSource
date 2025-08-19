package X;

import Y.ARunnableS363S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j7R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272860j7R implements InterfaceC1273140j7t {
    public final C1274430j9y LIZ;

    @Override // X.InterfaceC1273140j7t
    public final int type() {
        return 3;
    }

    @Override // X.InterfaceC1273140j7t
    public final void init() {
        C0ITO.LIZ.LIZ().postDelayed(new ARunnableS363S0100000_27(this, 13), 60000L);
    }

    public C1272860j7R(C1274430j9y config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
    }
}
