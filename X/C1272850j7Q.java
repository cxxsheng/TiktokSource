package X;

import Y.ARunnableS363S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j7Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272850j7Q implements InterfaceC1273140j7t {
    public final C1273180j7x LIZ;

    @Override // X.InterfaceC1273140j7t
    public final int type() {
        return 2;
    }

    @Override // X.InterfaceC1273140j7t
    public final void init() {
        C0ITO.LIZ.LIZ().post(new ARunnableS363S0100000_27(this, 12));
    }

    public C1272850j7Q(C1273180j7x config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
    }
}
