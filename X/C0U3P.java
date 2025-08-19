package X;

import com.bytedance.als.ui.state.UIEvent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.FloatManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U3P, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U3P {
    public final FloatManager LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final int LJI;
    public final boolean LJII;
    public final UIEvent<C760160Tl5> LJIIIIZZ;
    public final UIEvent<Integer> LJIIIZ;
    public final UIEvent<C759900Tkf> LJIIJ;
    public final UIEvent<Boolean> LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0U3P)) {
            return false;
        }
        C0U3P c0u3p = (C0U3P) obj;
        return Intrinsics.areEqual(this.LIZ, c0u3p.LIZ) && this.LIZIZ == c0u3p.LIZIZ && this.LIZJ == c0u3p.LIZJ && this.LIZLLL == c0u3p.LIZLLL && this.LJ == c0u3p.LJ && this.LJFF == c0u3p.LJFF && this.LJI == c0u3p.LJI && this.LJII == c0u3p.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c0u3p.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0u3p.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0u3p.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0u3p.LJIIJJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        UIEvent<C760160Tl5> uIEvent = this.LJIIIIZZ;
        int iHashCode2 = (iHashCode + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        UIEvent<Integer> uIEvent2 = this.LJIIIZ;
        int iHashCode3 = (iHashCode2 + (uIEvent2 == null ? 0 : uIEvent2.hashCode())) * 31;
        UIEvent<C759900Tkf> uIEvent3 = this.LJIIJ;
        int iHashCode4 = (iHashCode3 + (uIEvent3 == null ? 0 : uIEvent3.hashCode())) * 31;
        UIEvent<Boolean> uIEvent4 = this.LJIIJJI;
        return iHashCode4 + (uIEvent4 != null ? uIEvent4.hashCode() : 0);
    }

    public final String toString() {
        return "ImagesPublishCoverStates(floatManager=" + this.LIZ + ", disableAddImages=" + this.LIZIZ + ", disableDeleteImages=" + this.LIZJ + ", enableDrag=" + this.LIZLLL + ", enableChooseCover=" + this.LJ + ", enableChooseCoverBtn=" + this.LJFF + ", minImageCnt=" + this.LJI + ", isBigCover=" + this.LJII + ", setCoverData=" + this.LJIIIIZZ + ", scrollToPosition=" + this.LJIIIZ + ", updateItemCoverPath=" + this.LJIIJ + ", expandOrReduceContainer=" + this.LJIIJJI + ')';
    }

    public static C0U3P LIZ(C0U3P c0u3p, boolean z, UIEvent uIEvent, UIEvent uIEvent2, UIEvent uIEvent3, UIEvent uIEvent4, int i) {
        FloatManager floatManager;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i2;
        boolean z6;
        UIEvent uIEvent5 = uIEvent4;
        UIEvent uIEvent6 = uIEvent3;
        UIEvent uIEvent7 = uIEvent2;
        UIEvent uIEvent8 = uIEvent;
        boolean z7 = z;
        if ((i & 1) != 0) {
            floatManager = c0u3p.LIZ;
        } else {
            floatManager = null;
        }
        if ((i & 2) != 0) {
            z2 = c0u3p.LIZIZ;
        } else {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z3 = c0u3p.LIZJ;
        } else {
            z3 = false;
        }
        if ((i & 8) != 0) {
            z7 = c0u3p.LIZLLL;
        }
        if ((i & 16) != 0) {
            z4 = c0u3p.LJ;
        } else {
            z4 = false;
        }
        if ((i & 32) != 0) {
            z5 = c0u3p.LJFF;
        } else {
            z5 = false;
        }
        if ((i & 64) != 0) {
            i2 = c0u3p.LJI;
        } else {
            i2 = 0;
        }
        if ((i & 128) != 0) {
            z6 = c0u3p.LJII;
        } else {
            z6 = false;
        }
        if ((i & 256) != 0) {
            uIEvent8 = c0u3p.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            uIEvent7 = c0u3p.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            uIEvent6 = c0u3p.LJIIJ;
        }
        if ((i & 2048) != 0) {
            uIEvent5 = c0u3p.LJIIJJI;
        }
        c0u3p.getClass();
        Intrinsics.checkNotNullParameter(floatManager, "floatManager");
        return new C0U3P(floatManager, z2, z3, z7, z4, z5, i2, z6, uIEvent8, uIEvent7, uIEvent6, uIEvent5);
    }

    public C0U3P(FloatManager floatManager, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, boolean z6, UIEvent<C760160Tl5> uIEvent, UIEvent<Integer> uIEvent2, UIEvent<C759900Tkf> uIEvent3, UIEvent<Boolean> uIEvent4) {
        Intrinsics.checkNotNullParameter(floatManager, "floatManager");
        this.LIZ = floatManager;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = z5;
        this.LJI = i;
        this.LJII = z6;
        this.LJIIIIZZ = uIEvent;
        this.LJIIIZ = uIEvent2;
        this.LJIIJ = uIEvent3;
        this.LJIIJJI = uIEvent4;
    }
}
