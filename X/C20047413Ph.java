package X;

import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;

/* renamed from: X.13Ph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20047413Ph implements InterfaceC1777920wG3<C13OG> {
    public final /* synthetic */ SimVideoUrlModel LIZ;
    public final /* synthetic */ C13OM LIZIZ;
    public final /* synthetic */ boolean LIZJ;
    public final /* synthetic */ boolean LIZLLL;
    public final /* synthetic */ boolean LJ = true;
    public final /* synthetic */ ManualResolution LJFF;

    @Override // X.InterfaceC1777920wG3
    public final C13OG get() {
        C13OA c13oa = new C13OA();
        c13oa.LIZ = this.LIZ;
        c13oa.LIZLLL = this.LIZIZ;
        c13oa.LIZIZ = this.LIZJ;
        c13oa.LIZJ = this.LIZLLL;
        c13oa.LJIIIIZZ = this.LJ;
        c13oa.LJI = this.LJFF;
        c13oa.LJII = 1;
        return SimPlayerConfigCenter.instance().playerConfig().createVideoUrlProcessor().LIZJ(c13oa);
    }

    public C20047413Ph(SimVideoUrlModel simVideoUrlModel, C13R3 c13r3, boolean z, boolean z2, boolean z3, ManualResolution manualResolution) {
        this.LIZ = simVideoUrlModel;
        this.LIZIZ = c13r3;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJFF = manualResolution;
    }
}
