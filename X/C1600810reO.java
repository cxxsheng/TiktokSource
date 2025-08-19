package X;

import com.bytedance.android.livesdk.interactivity.zdanmaku.layout.danmakuline.IHeatChangeController;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0reO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600810reO extends AbstractC1600940reb {
    public final IHeatChangeController LJI;
    public final C1601030rek LJII;
    public final Random LJIIIIZZ;
    public final C1600770reK LJIIIZ;

    @Override // X.AbstractC1600940reb
    public final C1601030rek LIZ() {
        return this.LJII;
    }

    @Override // X.AbstractC1600940reb
    public final C1600770reK LIZIZ() {
        return this.LJIIIZ;
    }

    @Override // X.AbstractC1600940reb
    public final boolean LIZJ() {
        if (this.LJ > -6.0f) {
            this.LJ = -6.0f;
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1600940reb
    public final boolean LIZLLL() {
        if (this.LJ < 0.0f) {
            this.LJ = 0.0f;
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1600940reb
    public final boolean LJ() {
        if (this.LIZLLL > 1.0f) {
            this.LIZLLL = 1.0f;
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1600940reb
    public final boolean LJFF() {
        if (this.LIZLLL < 1.5f) {
            this.LIZLLL = 1.5f;
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0rek] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0reK] */
    public C1600810reO(int i, boolean z, boolean z2, IHeatChangeController iHeatChangeController) {
        super(i, z, z2);
        this.LJI = iHeatChangeController;
        this.LJII = new InterfaceC1601320rfD() { // from class: X.0rek
            @Override // X.InterfaceC1601320rfD
            public final C1601380rfJ LIZ(float f, C1600910reY danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                return new C1601380rfJ((-f) * danmaku.LIZLLL);
            }
        };
        this.LJIIIIZZ = new Random();
        this.LJIIIZ = new InterfaceC1601360rfH() { // from class: X.0reK
            @Override // X.InterfaceC1601360rfH
            public final float LIZ(C1600910reY danmakuWithLineDanmaku) {
                IHeatChangeController.DanmakuHeat danmakuHeatLIZ;
                int i2;
                Intrinsics.checkNotNullParameter(danmakuWithLineDanmaku, "danmakuWithLineDanmaku");
                IHeatChangeController iHeatChangeController2 = this.LIZ.LJI;
                if (iHeatChangeController2 == null || (danmakuHeatLIZ = iHeatChangeController2.LIZ()) == null || ((i2 = C1598970rbQ.LIZ[danmakuHeatLIZ.ordinal()]) != 1 && i2 != 2)) {
                    return this.LIZ.LJIIIIZZ.nextInt(6);
                }
                return this.LIZ.LJ;
            }
        };
    }
}
