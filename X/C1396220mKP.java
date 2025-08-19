package X;

import com.bytedance.als.ui.state.UIEvent;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mKP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396220mKP {
    public final C1396240mKR LIZ;
    public final UIEvent<Unit> LIZIZ;
    public final UIEvent<Unit> LIZJ;
    public final String LIZLLL;
    public final UIEvent<C1396120mKF> LJ;
    public final int LJFF;
    public final int LJI;
    public final UIEvent<Boolean> LJII;
    public final Map<String, C1396120mKF> LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final int LJIIJJI;
    public final UIEvent<Boolean> LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1396220mKP)) {
            return false;
        }
        C1396220mKP c1396220mKP = (C1396220mKP) obj;
        return Intrinsics.areEqual(this.LIZ, c1396220mKP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1396220mKP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1396220mKP.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1396220mKP.LIZLLL) && Intrinsics.areEqual(this.LJ, c1396220mKP.LJ) && this.LJFF == c1396220mKP.LJFF && this.LJI == c1396220mKP.LJI && Intrinsics.areEqual(this.LJII, c1396220mKP.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1396220mKP.LJIIIIZZ) && this.LJIIIZ == c1396220mKP.LJIIIZ && this.LJIIJ == c1396220mKP.LJIIJ && this.LJIIJJI == c1396220mKP.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1396220mKP.LJIIL) && this.LJIILIIL == c1396220mKP.LJIILIIL && this.LJIILJJIL == c1396220mKP.LJIILJJIL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        UIEvent<Unit> uIEvent = this.LIZIZ;
        int iHashCode2 = (iHashCode + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        UIEvent<Unit> uIEvent2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (uIEvent2 == null ? 0 : uIEvent2.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        UIEvent<C1396120mKF> uIEvent3 = this.LJ;
        return ((((((((((((((((((((iHashCode3 + (uIEvent3 != null ? uIEvent3.hashCode() : 0)) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + this.LJIIJJI) * 31) + this.LJIIL.hashCode()) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + (this.LJIILJJIL ? 1231 : 1237);
    }

    public final String toString() {
        return "InfiniBrushStates(surfaceViewParams=" + this.LIZ + ", showEvent=" + this.LIZIZ + ", hideEvent=" + this.LIZJ + ", curSelectPaint=" + this.LIZLLL + ", curSelectPaintData=" + this.LJ + ", WidthProgress=" + this.LJFF + ", curColor=" + this.LJI + ", nleInitFinish=" + this.LJII + ", effects=" + this.LJIIIIZZ + ", canUndo=" + this.LJIIIZ + ", canRedo=" + this.LJIIJ + ", moveProgress=" + this.LJIIJJI + ", showManifer=" + this.LJIIL + ", disableHighLight=" + this.LJIILIIL + ", disableArrow=" + this.LJIILJJIL + ')';
    }

    public static C1396220mKP LIZ(C1396220mKP c1396220mKP, C1396240mKR c1396240mKR, UIEvent uIEvent, UIEvent uIEvent2, String str, UIEvent uIEvent3, int i, int i2, UIEvent uIEvent4, Map map, boolean z, boolean z2, UIEvent uIEvent5, int i3) {
        int i4;
        boolean z3;
        boolean z4;
        UIEvent showManifer = uIEvent5;
        boolean z5 = z2;
        boolean z6 = z;
        Map effects = map;
        UIEvent nleInitFinish = uIEvent4;
        int i5 = i2;
        int i6 = i;
        UIEvent uIEvent6 = uIEvent3;
        String curSelectPaint = str;
        UIEvent uIEvent7 = uIEvent2;
        UIEvent uIEvent8 = uIEvent;
        C1396240mKR surfaceViewParams = c1396240mKR;
        if ((i3 & 1) != 0) {
            surfaceViewParams = c1396220mKP.LIZ;
        }
        if ((i3 & 2) != 0) {
            uIEvent8 = c1396220mKP.LIZIZ;
        }
        if ((i3 & 4) != 0) {
            uIEvent7 = c1396220mKP.LIZJ;
        }
        if ((i3 & 8) != 0) {
            curSelectPaint = c1396220mKP.LIZLLL;
        }
        if ((i3 & 16) != 0) {
            uIEvent6 = c1396220mKP.LJ;
        }
        if ((i3 & 32) != 0) {
            i6 = c1396220mKP.LJFF;
        }
        if ((i3 & 64) != 0) {
            i5 = c1396220mKP.LJI;
        }
        if ((i3 & 128) != 0) {
            nleInitFinish = c1396220mKP.LJII;
        }
        if ((i3 & 256) != 0) {
            effects = c1396220mKP.LJIIIIZZ;
        }
        if ((i3 & 512) != 0) {
            z6 = c1396220mKP.LJIIIZ;
        }
        if ((i3 & 1024) != 0) {
            z5 = c1396220mKP.LJIIJ;
        }
        if ((i3 & 2048) != 0) {
            i4 = c1396220mKP.LJIIJJI;
        } else {
            i4 = 0;
        }
        if ((i3 & 4096) != 0) {
            showManifer = c1396220mKP.LJIIL;
        }
        if ((i3 & 8192) != 0) {
            z3 = c1396220mKP.LJIILIIL;
        } else {
            z3 = false;
        }
        if ((i3 & 16384) != 0) {
            z4 = c1396220mKP.LJIILJJIL;
        } else {
            z4 = false;
        }
        c1396220mKP.getClass();
        Intrinsics.checkNotNullParameter(surfaceViewParams, "surfaceViewParams");
        Intrinsics.checkNotNullParameter(curSelectPaint, "curSelectPaint");
        Intrinsics.checkNotNullParameter(nleInitFinish, "nleInitFinish");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(showManifer, "showManifer");
        return new C1396220mKP(surfaceViewParams, uIEvent8, uIEvent7, curSelectPaint, uIEvent6, i6, i5, nleInitFinish, effects, z6, z5, i4, showManifer, z3, z4);
    }

    public C1396220mKP(C1396240mKR surfaceViewParams, UIEvent<Unit> uIEvent, UIEvent<Unit> uIEvent2, String curSelectPaint, UIEvent<C1396120mKF> uIEvent3, int i, int i2, UIEvent<Boolean> nleInitFinish, Map<String, C1396120mKF> effects, boolean z, boolean z2, int i3, UIEvent<Boolean> showManifer, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(surfaceViewParams, "surfaceViewParams");
        Intrinsics.checkNotNullParameter(curSelectPaint, "curSelectPaint");
        Intrinsics.checkNotNullParameter(nleInitFinish, "nleInitFinish");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(showManifer, "showManifer");
        this.LIZ = surfaceViewParams;
        this.LIZIZ = uIEvent;
        this.LIZJ = uIEvent2;
        this.LIZLLL = curSelectPaint;
        this.LJ = uIEvent3;
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = nleInitFinish;
        this.LJIIIIZZ = effects;
        this.LJIIIZ = z;
        this.LJIIJ = z2;
        this.LJIIJJI = i3;
        this.LJIIL = showManifer;
        this.LJIILIIL = z3;
        this.LJIILJJIL = z4;
    }
}
