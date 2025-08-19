package X;

import com.bytedance.als.ui.state.UIEvent;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mKQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396230mKQ {
    public final Map<String, C1396120mKF> LIZ;
    public final UIEvent<Boolean> LIZIZ;
    public final C1396240mKR LIZJ;
    public final String LIZLLL;
    public final C1396120mKF LJ;
    public final int LJFF;
    public final int LJI;
    public final boolean LJII;
    public final int LJIIIIZZ;
    public final float LJIIIZ;
    public final UIEvent<Unit> LJIIJ;
    public final UIEvent<Unit> LJIIJJI;
    public final UIEvent<Unit> LJIIL;
    public final UIEvent<Unit> LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1396230mKQ)) {
            return false;
        }
        C1396230mKQ c1396230mKQ = (C1396230mKQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1396230mKQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1396230mKQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1396230mKQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1396230mKQ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1396230mKQ.LJ) && this.LJFF == c1396230mKQ.LJFF && this.LJI == c1396230mKQ.LJI && this.LJII == c1396230mKQ.LJII && this.LJIIIIZZ == c1396230mKQ.LJIIIIZZ && Float.compare(this.LJIIIZ, c1396230mKQ.LJIIIZ) == 0 && Intrinsics.areEqual(this.LJIIJ, c1396230mKQ.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1396230mKQ.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1396230mKQ.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1396230mKQ.LJIILIIL);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        C1396120mKF c1396120mKF = this.LJ;
        int iHashCode2 = (((((((((((iHashCode + (c1396120mKF == null ? 0 : c1396120mKF.hashCode())) * 31) + this.LJFF) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ) * 31) + Float.floatToIntBits(this.LJIIIZ)) * 31;
        UIEvent<Unit> uIEvent = this.LJIIJ;
        int iHashCode3 = (iHashCode2 + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        UIEvent<Unit> uIEvent2 = this.LJIIJJI;
        int iHashCode4 = (iHashCode3 + (uIEvent2 == null ? 0 : uIEvent2.hashCode())) * 31;
        UIEvent<Unit> uIEvent3 = this.LJIIL;
        int iHashCode5 = (iHashCode4 + (uIEvent3 == null ? 0 : uIEvent3.hashCode())) * 31;
        UIEvent<Unit> uIEvent4 = this.LJIILIIL;
        return iHashCode5 + (uIEvent4 != null ? uIEvent4.hashCode() : 0);
    }

    public final String toString() {
        return "BrushSceneState(effects=" + this.LIZ + ", nleInitFinish=" + this.LIZIZ + ", surfaceViewParams=" + this.LIZJ + ", curSelectPaint=" + this.LIZLLL + ", curSelectPaintData=" + this.LJ + ", WidthProgress=" + this.LJFF + ", curColor=" + this.LJI + ", canUndo=" + this.LJII + ", moveProgress=" + this.LJIIIIZZ + ", scale=" + this.LJIIIZ + ", showEvent=" + this.LJIIJ + ", hideEvent=" + this.LJIIJJI + ", onDownEvent=" + this.LJIIL + ", onUpEvent=" + this.LJIILIIL + ')';
    }

    public C1396230mKQ(Map<String, C1396120mKF> effects, UIEvent<Boolean> nleInitFinish, C1396240mKR surfaceViewParams, String curSelectPaint, C1396120mKF c1396120mKF, int i, int i2, boolean z, int i3, float f, UIEvent<Unit> uIEvent, UIEvent<Unit> uIEvent2, UIEvent<Unit> uIEvent3, UIEvent<Unit> uIEvent4) {
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(nleInitFinish, "nleInitFinish");
        Intrinsics.checkNotNullParameter(surfaceViewParams, "surfaceViewParams");
        Intrinsics.checkNotNullParameter(curSelectPaint, "curSelectPaint");
        this.LIZ = effects;
        this.LIZIZ = nleInitFinish;
        this.LIZJ = surfaceViewParams;
        this.LIZLLL = curSelectPaint;
        this.LJ = c1396120mKF;
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = z;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = f;
        this.LJIIJ = uIEvent;
        this.LJIIJJI = uIEvent2;
        this.LJIIL = uIEvent3;
        this.LJIILIIL = uIEvent4;
    }

    public static C1396230mKQ LIZ(C1396230mKQ c1396230mKQ, Map map, UIEvent uIEvent, C1396240mKR c1396240mKR, String str, C1396120mKF c1396120mKF, int i, int i2, boolean z, int i3, float f, UIEvent uIEvent2, UIEvent uIEvent3, UIEvent uIEvent4, UIEvent uIEvent5, int i4) {
        UIEvent uIEvent6 = uIEvent5;
        UIEvent uIEvent7 = uIEvent4;
        UIEvent uIEvent8 = uIEvent3;
        UIEvent uIEvent9 = uIEvent2;
        float f2 = f;
        int i5 = i3;
        boolean z2 = z;
        int i6 = i2;
        int i7 = i;
        C1396120mKF c1396120mKF2 = c1396120mKF;
        String curSelectPaint = str;
        C1396240mKR surfaceViewParams = c1396240mKR;
        UIEvent nleInitFinish = uIEvent;
        Map effects = map;
        if ((i4 & 1) != 0) {
            effects = c1396230mKQ.LIZ;
        }
        if ((i4 & 2) != 0) {
            nleInitFinish = c1396230mKQ.LIZIZ;
        }
        if ((i4 & 4) != 0) {
            surfaceViewParams = c1396230mKQ.LIZJ;
        }
        if ((i4 & 8) != 0) {
            curSelectPaint = c1396230mKQ.LIZLLL;
        }
        if ((i4 & 16) != 0) {
            c1396120mKF2 = c1396230mKQ.LJ;
        }
        if ((i4 & 32) != 0) {
            i7 = c1396230mKQ.LJFF;
        }
        if ((i4 & 64) != 0) {
            i6 = c1396230mKQ.LJI;
        }
        if ((i4 & 128) != 0) {
            z2 = c1396230mKQ.LJII;
        }
        if ((i4 & 256) != 0) {
            i5 = c1396230mKQ.LJIIIIZZ;
        }
        if ((i4 & 512) != 0) {
            f2 = c1396230mKQ.LJIIIZ;
        }
        if ((i4 & 1024) != 0) {
            uIEvent9 = c1396230mKQ.LJIIJ;
        }
        if ((i4 & 2048) != 0) {
            uIEvent8 = c1396230mKQ.LJIIJJI;
        }
        if ((i4 & 4096) != 0) {
            uIEvent7 = c1396230mKQ.LJIIL;
        }
        if ((i4 & 8192) != 0) {
            uIEvent6 = c1396230mKQ.LJIILIIL;
        }
        c1396230mKQ.getClass();
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(nleInitFinish, "nleInitFinish");
        Intrinsics.checkNotNullParameter(surfaceViewParams, "surfaceViewParams");
        Intrinsics.checkNotNullParameter(curSelectPaint, "curSelectPaint");
        C1396120mKF c1396120mKF3 = c1396120mKF2;
        return new C1396230mKQ(effects, nleInitFinish, surfaceViewParams, curSelectPaint, c1396120mKF3, i7, i6, z2, i5, f2, uIEvent9, uIEvent8, uIEvent7, uIEvent6);
    }
}
