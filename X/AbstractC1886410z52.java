package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z52, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1886410z52 implements InterfaceC1886640z5P, InterfaceC1886630z5O {
    public final /* synthetic */ InterfaceC1886630z5O LIZ;

    @Override // X.InterfaceC1886400z51
    public final int LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC1886400z51
    public final int LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC1886400z51
    public final String LJ() {
        return this.LIZ.LJ();
    }

    @Override // X.InterfaceC1886400z51
    public final boolean LJII(String str, String str2) {
        return this.LIZ.LJII(str, str2);
    }

    @Override // X.InterfaceC1886400z51
    public final boolean LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // X.InterfaceC1886630z5O
    public final InterfaceC1886400z51 LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    public abstract InterfaceC974100bLZ LJIIL();

    public abstract InterfaceC974100bLZ LJIILIIL();

    public abstract InterfaceC974100bLZ LJIILJJIL();

    public abstract void LJIILL(String str);

    @Override // X.InterfaceC1886400z51
    public final String getFlag() {
        return this.LIZ.getFlag();
    }

    @Override // X.InterfaceC1886400z51
    public final String getImageUri() {
        return this.LIZ.getImageUri();
    }

    @Override // X.InterfaceC1886630z5O
    public final InterfaceC1886670z5S getQuery() {
        return this.LIZ.getQuery();
    }

    @Override // X.InterfaceC1886400z51
    public final String getServiceId() {
        return this.LIZ.getServiceId();
    }

    public AbstractC1886410z52(InterfaceC1886630z5O proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.LIZ = proxy;
    }
}
