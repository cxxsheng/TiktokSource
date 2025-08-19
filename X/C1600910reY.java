package X;

import com.bytedance.android.livesdk.interactivity.zdanmaku.attributes.PrivilegeDanmakuType;
import com.bytedance.live.artist.render.RenderEntity;

/* renamed from: X.0reY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600910reY extends C1598820rbB {
    public AbstractC1600940reb LJ;
    public InterfaceC1601320rfD LJI;
    public InterfaceC1601360rfH LJII;
    public float LJIIJ;
    public float LJIIJJI;
    public int LJIIL;
    public boolean LJIILIIL;
    public int[] LJIILJJIL;
    public int LJFF = -1;
    public final float LJIIIIZZ = 6.0f;
    public final int LJIIIZ = 5000;

    public final int LJIIIZ() {
        Object c1600550rdy = new C1600550rdy(0);
        Object objLJ = LIZIZ().LJ(C1600550rdy.class);
        if (objLJ != null) {
            c1600550rdy = objLJ;
        }
        return ((C1600550rdy) c1600550rdy).a;
    }

    public final int LJIIJ() {
        Object c1600560rdz = new C1600560rdz(-1);
        Object objLJ = LIZIZ().LJ(C1600560rdz.class);
        if (objLJ != null) {
            c1600560rdz = objLJ;
        }
        return ((C1600560rdz) c1600560rdz).a;
    }

    public final int LJIIJJI() {
        C1600570re0 c1600570re0 = (C1600570re0) LIZIZ().LJ(C1600570re0.class);
        if (c1600570re0 != null) {
            return c1600570re0.a;
        }
        return 0;
    }

    public final boolean LJIIL() {
        if (LIZIZ().LJ(PrivilegeDanmakuType.class) == PrivilegeDanmakuType.MultiLine) {
            return true;
        }
        return false;
    }

    public final void LJIILIIL(float f, boolean z) {
        C1601380rfJ c1601380rfJ;
        C1601380rfJ c1601380rfJ2;
        if (z) {
            InterfaceC1601320rfD interfaceC1601320rfD = this.LJI;
            if (interfaceC1601320rfD == null || (c1601380rfJ2 = interfaceC1601320rfD.LIZ(f, this)) == null) {
                c1601380rfJ2 = new C1601380rfJ(0.0f);
            }
            RenderEntity renderEntityLIZIZ = LIZIZ();
            C1601370rfI c1601370rfI = new C1601370rfI(c1601380rfJ2.LIZ);
            renderEntityLIZIZ.getClass();
            renderEntityLIZIZ.LIZ(C1601370rfI.class, c1601370rfI);
            LIZLLL(-c1601380rfJ2.LIZ, 0.0f);
            return;
        }
        InterfaceC1601320rfD interfaceC1601320rfD2 = this.LJI;
        if (interfaceC1601320rfD2 == null || (c1601380rfJ = interfaceC1601320rfD2.LIZ(f, this)) == null) {
            c1601380rfJ = new C1601380rfJ(0.0f);
        }
        RenderEntity renderEntityLIZIZ2 = LIZIZ();
        C1601370rfI c1601370rfI2 = new C1601370rfI(c1601380rfJ.LIZ);
        renderEntityLIZIZ2.getClass();
        renderEntityLIZIZ2.LIZ(C1601370rfI.class, c1601370rfI2);
        LIZLLL(c1601380rfJ.LIZ, 0.0f);
    }
}
