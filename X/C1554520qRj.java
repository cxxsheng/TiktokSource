package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qRj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554520qRj {
    public static final /* synthetic */ int LJIIL = 0;
    public final C1558850qYi LIZ;
    public final C1554320qRP LIZIZ;
    public final C1554600qRr LIZJ;
    public final C1554530qRk LIZLLL;
    public final C1554560qRn LJ;
    public final C1554360qRT LJFF;
    public final C1554550qRm LJI;
    public final C1554540qRl LJII;
    public final C1554570qRo LJIIIIZZ;
    public ContextProviderFactory LJIIIZ;
    public C1564600qhz LJIIJ;
    public final C1554140qR7 LJIIJJI;

    public C1554520qRj() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1554520qRj)) {
            return false;
        }
        C1554520qRj c1554520qRj = (C1554520qRj) obj;
        return Intrinsics.areEqual(this.LIZ, c1554520qRj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1554520qRj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1554520qRj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1554520qRj.LIZLLL) && Intrinsics.areEqual(this.LJ, c1554520qRj.LJ) && Intrinsics.areEqual(this.LJFF, c1554520qRj.LJFF) && Intrinsics.areEqual(this.LJI, c1554520qRj.LJI) && Intrinsics.areEqual(this.LJII, c1554520qRj.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1554520qRj.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1554520qRj.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1554520qRj.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        ContextProviderFactory contextProviderFactory = this.LJIIIZ;
        int iHashCode2 = (iHashCode + (contextProviderFactory == null ? 0 : contextProviderFactory.hashCode())) * 31;
        C1564600qhz c1564600qhz = this.LJIIJ;
        return iHashCode2 + (c1564600qhz != null ? c1564600qhz.hashCode() : 0);
    }

    public final String toString() {
        return "AdRouterParams(commonData=" + this.LIZ + ", webUrlData=" + this.LIZIZ + ", openUrlData=" + this.LIZJ + ", miniAppData=" + this.LIZLLL + ", logData=" + this.LJ + ", downloadData=" + this.LJFF + ", lightPageData=" + this.LJI + ", wechatData=" + this.LJII + ", lynxData=" + this.LJIIIIZZ + ", contextProviderFactory=" + this.LJIIIZ + ", watchdog=" + this.LJIIJ + ')';
    }

    public C1554520qRj(int i) {
        C1558850qYi c1558850qYi = new C1558850qYi(null);
        C1554320qRP c1554320qRP = new C1554320qRP(null);
        C1554600qRr c1554600qRr = new C1554600qRr(null);
        C1554530qRk c1554530qRk = new C1554530qRk(0);
        C1554560qRn c1554560qRn = new C1554560qRn(0);
        C1554360qRT c1554360qRT = new C1554360qRT(0);
        C1554550qRm c1554550qRm = new C1554550qRm(0);
        C1554540qRl c1554540qRl = new C1554540qRl(null);
        C1554570qRo c1554570qRo = new C1554570qRo();
        this.LIZ = c1558850qYi;
        this.LIZIZ = c1554320qRP;
        this.LIZJ = c1554600qRr;
        this.LIZLLL = c1554530qRk;
        this.LJ = c1554560qRn;
        this.LJFF = c1554360qRT;
        this.LJI = c1554550qRm;
        this.LJII = c1554540qRl;
        this.LJIIIIZZ = c1554570qRo;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = new C1554140qR7();
    }
}
