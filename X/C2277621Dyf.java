package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dyf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2277621Dyf implements InterfaceC2277611Dye {
    public final /* synthetic */ InterfaceC2277611Dye LIZ;
    public final String LIZIZ;

    @Override // X.InterfaceC2277611Dye
    public final void LIZ(InterfaceC1322340kPF interfaceC1322340kPF) {
        this.LIZ.LIZ(interfaceC1322340kPF);
    }

    @Override // X.InterfaceC2277611Dye
    public final void LIZIZ(C1E01 c1e01) {
        this.LIZ.LIZIZ(c1e01);
    }

    @Override // X.InterfaceC2277611Dye
    public final void LIZJ(String str) {
        this.LIZ.LIZJ(str);
    }

    @Override // X.InterfaceC2277611Dye
    public final void LIZLLL() {
        this.LIZ.LIZLLL();
    }

    @Override // X.InterfaceC2277611Dye
    public final boolean LJ(C2277641Dyh c2277641Dyh, int i) {
        return this.LIZ.LJ(c2277641Dyh, i);
    }

    @Override // X.InterfaceC2277611Dye
    public final void LJFF(C2277671Dyk logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.LIZ.LJFF(logger);
    }

    @Override // X.InterfaceC2277611Dye
    public final void LJI(InterfaceC2278951E1y viewImpl) {
        Intrinsics.checkNotNullParameter(viewImpl, "viewImpl");
        this.LIZ.LJI(viewImpl);
    }

    @Override // X.InterfaceC2277611Dye
    public final void LJIIIIZZ(C2277641Dyh c2277641Dyh) {
        this.LIZ.LJIIIIZZ(c2277641Dyh);
    }

    @Override // X.InterfaceC2277611Dye
    public final void LJIIIZ(int i) {
        this.LIZ.LJIIIZ(i);
    }

    @Override // X.InterfaceC2277611Dye
    public final void LJIIJ(float f) {
        this.LIZ.LJIIJ(f);
    }

    @Override // X.InterfaceC2277611Dye
    public final void changeBGMVolume(float f) {
        this.LIZ.changeBGMVolume(f);
    }

    @Override // X.InterfaceC2277611Dye
    public final void dismissVolatileComponent() {
        this.LIZ.dismissVolatileComponent();
    }

    @Override // X.InterfaceC2277611Dye
    public final void pause() {
        this.LIZ.pause();
    }

    @Override // X.InterfaceC2277611Dye
    public final void resume() {
        this.LIZ.resume();
    }

    @Override // X.InterfaceC2277611Dye
    public final void LJII(C2277581Dyb playerContent, int i) {
        Intrinsics.checkNotNullParameter(playerContent, "playerContent");
        C1322350kPG.LIZIZ("BorrowedPlayerWrapper", "new data not allowed");
    }

    public C2277621Dyf(String id, InterfaceC2277611Dye origin) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = origin;
        this.LIZIZ = id;
    }
}
