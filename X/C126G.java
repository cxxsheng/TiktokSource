package X;

import android.view.ViewGroup;
import com.bytedance.gamecp.cloudgame_impl.hybrid.CGLynxContainerLevel;
import com.bytedance.gamecp.cloudgame_impl.view.GameViewContainer;

/* renamed from: X.126G, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C126G implements InterfaceC197516129n {
    public final /* synthetic */ AnonymousClass1268 LIZ;
    public final /* synthetic */ C126C LIZIZ;
    public final /* synthetic */ C126H LIZJ;
    public final /* synthetic */ GameViewContainer LIZLLL;

    @Override // X.InterfaceC197516129n
    public final String getTag() {
        return "ATTACH_LYNX_VIEW_LISTENER_TAG";
    }

    @Override // X.InterfaceC197516129n
    public final void onLoadSuccess() {
        AnonymousClass1268 anonymousClass1268 = this.LIZ;
        CGLynxContainerLevel cGLynxContainerLevel = this.LIZIZ.getCgLynxConfig().LJ;
        C126H c126h = this.LIZJ;
        anonymousClass1268.getClass();
        ViewGroup.LayoutParams layoutParamsLJIIJJI = AnonymousClass1268.LJIIJJI(cGLynxContainerLevel, c126h);
        if (layoutParamsLJIIJJI != null) {
            this.LIZIZ.LIZIZ(this.LIZLLL, layoutParamsLJIIJJI);
        }
    }

    @Override // X.InterfaceC197516129n
    public final void LIZIZ(Integer num, String str) throws Throwable {
        if (C197351123e.LIZ[this.LIZIZ.getCgLynxConfig().LJIIIIZZ.ordinal()] == 1) {
            final AnonymousClass1268 anonymousClass1268 = this.LIZ;
            final C126C c126c = this.LIZIZ;
            final GameViewContainer gameViewContainer = this.LIZLLL;
            anonymousClass1268.getClass();
            c126c.LIZIZ(gameViewContainer, new ViewGroup.LayoutParams(-1, -1));
            c126c.LJIIIIZZ(this, new InterfaceC1272504rg() { // from class: X.127q
                @Override // X.InterfaceC1272504rg
                public final void LIZ() {
                    c126c.LIZJ(gameViewContainer);
                }

                @Override // X.InterfaceC1272504rg
                public final void onClose() {
                    C126C c126c2 = c126c;
                    GameViewContainer gameViewContainer2 = gameViewContainer;
                    AnonymousClass1268 anonymousClass12682 = anonymousClass1268;
                    c126c2.LIZJ(gameViewContainer2);
                    anonymousClass12682.LJIILJJIL(c126c2, true);
                }
            });
        }
    }

    public C126G(AnonymousClass1268 anonymousClass1268, C126C c126c, C126H c126h, GameViewContainer gameViewContainer) {
        this.LIZ = anonymousClass1268;
        this.LIZIZ = c126c;
        this.LIZJ = c126h;
        this.LIZLLL = gameViewContainer;
    }
}
