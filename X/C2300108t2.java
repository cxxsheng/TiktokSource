package X;

import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.resolution.LandscapeResolutionFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08t2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2300108t2 implements InterfaceC2302008tL {
    public final InterfaceC2300608t7 LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final LandscapeResolutionFragment LIZLLL;

    @Override // X.InterfaceC2302008tL
    public final C2302208tN getFragment() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC2302008tL
    public final InterfaceC2302308tO getProxy() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2302008tL
    public final String getTag() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2302008tL
    public final int getType() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2302008tL
    public final void onHidden() {
        C2302108tM.LIZ(this);
    }

    @Override // X.InterfaceC2302008tL
    public final void onHide() {
        C2302108tM.LIZIZ(this);
    }

    @Override // X.InterfaceC2302008tL
    public final void onShow() {
        C2302108tM.LIZJ(this);
    }

    public C2300108t2(C2279908pm proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.LIZ = proxy;
        this.LIZIZ = 1;
        this.LIZJ = "resolution_panel";
        this.LIZLLL = new LandscapeResolutionFragment();
    }
}
