package X;

import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.radar.StartFailed;

/* renamed from: X.13aL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20077413aL implements InterfaceC20104213ef {
    public final ISimPlayer LIZ;
    public InterfaceC20091213cZ LIZIZ;
    public OnPreRenderListener LIZJ;

    @Override // X.InterfaceC20104213ef
    public final void LIZIZ(InterfaceC20091213cZ interfaceC20091213cZ) {
    }

    @Override // X.InterfaceC20104213ef
    public final void LJI() {
    }

    @Override // X.InterfaceC20104213ef
    public final void pause() {
        this.LIZ.pause();
    }

    @Override // X.InterfaceC20104213ef
    public final void resume() {
        this.LIZ.resume();
    }

    @Override // X.InterfaceC20104213ef
    public final void LIZJ(OnPreRenderListener onPreRenderListener) {
        this.LIZJ = onPreRenderListener;
    }

    @Override // X.InterfaceC20104213ef
    public final void LIZLLL(InterfaceC20091213cZ interfaceC20091213cZ) {
        this.LIZIZ = interfaceC20091213cZ;
    }

    public C20077413aL(ISimPlayer iSimPlayer) {
        this.LIZ = iSimPlayer;
    }

    @Override // X.InterfaceC20104213ef
    public final void LJ(InterfaceC20091213cZ interfaceC20091213cZ) {
        SimRadar.keyScan("SurfaceBinder", "changePlayerHost", interfaceC20091213cZ);
        InterfaceC20091213cZ interfaceC20091213cZ2 = this.LIZIZ;
        if (interfaceC20091213cZ2 != null) {
            this.LIZ.setSurface(interfaceC20091213cZ2.getSurface(), true);
        }
    }

    @Override // X.InterfaceC20104213ef
    public final void LJFF(C20104513ei c20104513ei) {
        SimRadar.errorScan("SurfaceBinder", "preRender", new StartFailed("Empty method!!!"), new Object[0]);
        SimRadar.analyzer().getClass();
        C13XM.LIZIZ("SF-PreRenderEmpty");
    }

    @Override // X.InterfaceC20104213ef
    public final void LIZ(InterfaceC20076613aD interfaceC20076613aD) {
        InterfaceC20091213cZ interfaceC20091213cZ = this.LIZIZ;
        if (interfaceC20091213cZ != null) {
            this.LIZ.setSurface(interfaceC20091213cZ.getSurface());
            if (this.LIZIZ.getSurface() == null) {
                SimRadar.errorScan("SurfaceBinder", "play", new StartFailed("SurfaceBinder is null."), new Object[0]);
                C13XM c13xmAnalyzer = SimRadar.analyzer();
                interfaceC20076613aD.getKey();
                c13xmAnalyzer.getClass();
                C13XM.LIZIZ("SF-SurfaceBinderNull");
            } else {
                SimRadar.keyScan("SurfaceBinder", "play", interfaceC20076613aD.LIZIZ());
            }
        } else {
            SimRadar.errorScan("SurfaceBinder", "play", new StartFailed("PlayerHost is null."), new Object[0]);
            C13XM c13xmAnalyzer2 = SimRadar.analyzer();
            interfaceC20076613aD.getKey();
            c13xmAnalyzer2.getClass();
            C13XM.LIZIZ("SF-PlayHostNull");
        }
        if (this.LIZJ != null && interfaceC20076613aD.LJ() != null && interfaceC20076613aD.LJ().LIZ == null) {
            interfaceC20076613aD.LJ().LIZ = this.LIZJ;
        }
        this.LIZ.prepare(C13ZU.LIZ(interfaceC20076613aD, null));
    }
}
