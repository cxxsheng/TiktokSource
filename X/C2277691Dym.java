package X;

import com.bytedance.android.format.player.ConvContentPlayer;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2277691Dym implements InterfaceC2277611Dye {
    public final ConvContentPlayer LIZ;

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
    public final void LJIIIIZZ(C2277641Dyh c2277641Dyh) {
        this.LIZ.LJIIIIZZ(c2277641Dyh);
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
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call pause on ");
        sb.append(this.LIZ);
        C1322350kPG.LIZIZ("ConvContentPlayer", StringBuilderCache.release(sb));
        this.LIZ.pause();
    }

    @Override // X.InterfaceC2277611Dye
    public final void resume() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call resume on ");
        sb.append(this.LIZ);
        C1322350kPG.LIZIZ("ConvContentPlayer", StringBuilderCache.release(sb));
        this.LIZ.resume();
    }

    @Override // X.InterfaceC2277611Dye
    public final void LIZ(InterfaceC1322340kPF interfaceC1322340kPF) {
        this.LIZ.LJIIJ = interfaceC1322340kPF;
    }

    public C2277691Dym(ConvContentPlayer origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = origin;
    }

    @Override // X.InterfaceC2277611Dye
    public final void LJFF(C2277671Dyk logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        ConvContentPlayer convContentPlayer = this.LIZ;
        convContentPlayer.getClass();
        convContentPlayer.getClass();
    }

    @Override // X.InterfaceC2277611Dye
    public final void LIZIZ(C1E01 c1e01) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call unbindView on ");
        sb.append(this.LIZ);
        C1322350kPG.LIZIZ("ConvContentPlayer", StringBuilderCache.release(sb));
        this.LIZ.LIZIZ(c1e01);
    }

    @Override // X.InterfaceC2277611Dye
    public final void LJIIIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call switchScene on ");
        sb.append(this.LIZ);
        C1322350kPG.LIZIZ("ConvContentPlayer", StringBuilderCache.release(sb));
        this.LIZ.LJIIIZ(i);
    }

    @Override // X.InterfaceC2277611Dye
    public final void LJI(InterfaceC2278951E1y viewImpl) {
        Intrinsics.checkNotNullParameter(viewImpl, "viewImpl");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call bindView on ");
        sb.append(this.LIZ);
        C1322350kPG.LIZIZ("ConvContentPlayer", StringBuilderCache.release(sb));
        this.LIZ.LJI(viewImpl);
    }

    @Override // X.InterfaceC2277611Dye
    public final void LJII(C2277581Dyb playerContent, int i) {
        Intrinsics.checkNotNullParameter(playerContent, "playerContent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call initState on ");
        sb.append(this.LIZ);
        C1322350kPG.LIZIZ("ConvContentPlayer", StringBuilderCache.release(sb));
        this.LIZ.LJII(playerContent, i);
    }
}
