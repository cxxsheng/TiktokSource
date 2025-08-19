package X;

import com.bytedance.android.sif.loader.SifLoaderBuilder;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q9q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1543430q9q implements InterfaceC1543700qAH {
    public final InterfaceC1544640qBn LIZ;
    public final BulletWebChromeClient LIZIZ;
    public final Map<String, String> LIZJ;
    public final InterfaceC1544340qBJ LIZLLL;
    public final IBulletLifeCycle LJ;
    public final C1548050qHI LJFF;
    public final IBulletLoadLifeCycle LJI;
    public final boolean LJII;
    public final InterfaceC1034020cuD LJIIIIZZ;
    public final InterfaceC1544330qBI LJIIIZ;
    public final AbstractC1553150qPW LJIIJ;
    public final AbstractC1544040qAp LJIIJJI;
    public final InterfaceC1530150poQ LJIIL;

    @Override // X.InterfaceC1543700qAH
    public final void LJ() {
    }

    @Override // X.InterfaceC1543700qAH
    public final void LJFF() {
    }

    @Override // X.InterfaceC1543700qAH
    public final C1548050qHI LIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1543700qAH
    public final InterfaceC1544640qBn LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1543700qAH
    public final IBulletLoadLifeCycle LIZJ() {
        return this.LJI;
    }

    @Override // X.InterfaceC1543700qAH
    public final AbstractC1553150qPW LIZLLL() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC1543700qAH
    public final BulletWebChromeClient LJI() {
        return this.LIZIZ;
    }

    public C1543430q9q(SifLoaderBuilder sifLoaderBuilder, InterfaceC1544640qBn interfaceC1544640qBn, C1543380q9l c1543380q9l) {
        Intrinsics.checkNotNullParameter(sifLoaderBuilder, "sifLoaderBuilder");
        this.LIZ = interfaceC1544640qBn;
        this.LIZIZ = c1543380q9l;
        sifLoaderBuilder.getClass();
        this.LIZJ = (Map) sifLoaderBuilder.LIZLLL.getValue();
        this.LIZLLL = sifLoaderBuilder.LJIIL;
        this.LJ = sifLoaderBuilder.LJ;
        this.LJFF = sifLoaderBuilder.LJII;
        this.LJI = sifLoaderBuilder.LJIIIIZZ;
        this.LJII = sifLoaderBuilder.LJIILIIL;
        this.LJIIIIZZ = sifLoaderBuilder.LJIILJJIL;
        this.LJIIIZ = sifLoaderBuilder.LJIILL;
        this.LJIIJ = sifLoaderBuilder.LJIILLIIL;
        this.LJIIJJI = sifLoaderBuilder.LJIJJ;
        this.LJIIL = sifLoaderBuilder.LJIJI;
    }
}
