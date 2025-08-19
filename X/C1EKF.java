package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EKF, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EKF {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final UIEvent<Boolean> LJIIIIZZ;
    public final UIEvent<Boolean> LJIIIZ;
    public final UIEvent<Unit> LJIIJ;
    public final Integer LJIIJJI;
    public final List<NLETrackSlot> LJIIL;
    public final UIEvent<Unit> LJIILIIL;
    public final boolean LJIILJJIL;
    public final UIEvent<Unit> LJIILL;
    public final int LJIILLIIL;
    public final int LJIIZILJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1EKF)) {
            return false;
        }
        C1EKF c1ekf = (C1EKF) obj;
        return Intrinsics.areEqual(this.LIZ, c1ekf.LIZ) && this.LIZIZ == c1ekf.LIZIZ && this.LIZJ == c1ekf.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1ekf.LIZLLL) && this.LJ == c1ekf.LJ && this.LJFF == c1ekf.LJFF && this.LJI == c1ekf.LJI && this.LJII == c1ekf.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1ekf.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1ekf.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1ekf.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1ekf.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1ekf.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1ekf.LJIILIIL) && this.LJIILJJIL == c1ekf.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c1ekf.LJIILL) && this.LJIILLIIL == c1ekf.LJIILLIIL && this.LJIIZILJ == c1ekf.LJIIZILJ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        UIEvent<Boolean> uIEvent = this.LJIIIIZZ;
        int iHashCode2 = (iHashCode + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        UIEvent<Boolean> uIEvent2 = this.LJIIIZ;
        int iHashCode3 = (iHashCode2 + (uIEvent2 == null ? 0 : uIEvent2.hashCode())) * 31;
        UIEvent<Unit> uIEvent3 = this.LJIIJ;
        int iHashCode4 = (iHashCode3 + (uIEvent3 == null ? 0 : uIEvent3.hashCode())) * 31;
        Integer num = this.LJIIJJI;
        int iHashCode5 = (((iHashCode4 + (num == null ? 0 : num.hashCode())) * 31) + this.LJIIL.hashCode()) * 31;
        UIEvent<Unit> uIEvent4 = this.LJIILIIL;
        int iHashCode6 = (((iHashCode5 + (uIEvent4 == null ? 0 : uIEvent4.hashCode())) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31;
        UIEvent<Unit> uIEvent5 = this.LJIILL;
        return ((((iHashCode6 + (uIEvent5 != null ? uIEvent5.hashCode() : 0)) * 31) + this.LJIILLIIL) * 31) + this.LJIIZILJ;
    }

    public final String toString() {
        return "TrimEditPanelState(editState=" + this.LIZ + ", trimTotalTime=" + this.LIZIZ + ", trimCurTime=" + this.LIZJ + ", playState=" + this.LIZLLL + ", canShowAdd=" + this.LJ + ", canShowTime=" + this.LJFF + ", canShowBack=" + this.LJI + ", canShowEditTip=" + this.LJII + ", animationShowAddEvent=" + this.LJIIIIZZ + ", animationShowConsoleBarEvent=" + this.LJIIIZ + ", onUpdateEvent=" + this.LJIIJ + ", selectIndex=" + this.LJIIJJI + ", nleTrackSlots=" + this.LJIIL + ", resetTrackEvent=" + this.LJIILIIL + ", enableAutoExpand=" + this.LJIILJJIL + ", expandFirstWithoutAnim=" + this.LJIILL + ", adjustTotalTime=" + this.LJIILLIIL + ", adjustCurTime=" + this.LJIIZILJ + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1EKF(String editState, int i, int i2, String playState, boolean z, boolean z2, boolean z3, boolean z4, UIEvent<Boolean> uIEvent, UIEvent<Boolean> uIEvent2, UIEvent<Unit> uIEvent3, Integer num, List<? extends NLETrackSlot> nleTrackSlots, UIEvent<Unit> uIEvent4, boolean z5, UIEvent<Unit> uIEvent5, int i3, int i4) {
        Intrinsics.checkNotNullParameter(editState, "editState");
        Intrinsics.checkNotNullParameter(playState, "playState");
        Intrinsics.checkNotNullParameter(nleTrackSlots, "nleTrackSlots");
        this.LIZ = editState;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = playState;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = z3;
        this.LJII = z4;
        this.LJIIIIZZ = uIEvent;
        this.LJIIIZ = uIEvent2;
        this.LJIIJ = uIEvent3;
        this.LJIIJJI = num;
        this.LJIIL = nleTrackSlots;
        this.LJIILIIL = uIEvent4;
        this.LJIILJJIL = z5;
        this.LJIILL = uIEvent5;
        this.LJIILLIIL = i3;
        this.LJIIZILJ = i4;
    }

    public static C1EKF LIZ(C1EKF c1ekf, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, UIEvent uIEvent, UIEvent uIEvent2, UIEvent uIEvent3, Integer num, List list, UIEvent uIEvent4, boolean z4, UIEvent uIEvent5, int i3, int i4, int i5) {
        boolean z5;
        int i6 = i4;
        int i7 = i3;
        UIEvent uIEvent6 = uIEvent4;
        List nleTrackSlots = list;
        Integer num2 = num;
        UIEvent uIEvent7 = uIEvent3;
        UIEvent uIEvent8 = uIEvent2;
        UIEvent uIEvent9 = uIEvent;
        UIEvent uIEvent10 = uIEvent5;
        boolean z6 = z3;
        boolean z7 = z2;
        boolean z8 = z;
        String playState = str2;
        boolean z9 = z4;
        int i8 = i2;
        int i9 = i;
        String editState = str;
        if ((i5 & 1) != 0) {
            editState = c1ekf.LIZ;
        }
        if ((i5 & 2) != 0) {
            i9 = c1ekf.LIZIZ;
        }
        if ((i5 & 4) != 0) {
            i8 = c1ekf.LIZJ;
        }
        if ((i5 & 8) != 0) {
            playState = c1ekf.LIZLLL;
        }
        if ((i5 & 16) != 0) {
            z5 = c1ekf.LJ;
        } else {
            z5 = false;
        }
        if ((i5 & 32) != 0) {
            z8 = c1ekf.LJFF;
        }
        if ((i5 & 64) != 0) {
            z7 = c1ekf.LJI;
        }
        if ((i5 & 128) != 0) {
            z6 = c1ekf.LJII;
        }
        if ((i5 & 256) != 0) {
            uIEvent9 = c1ekf.LJIIIIZZ;
        }
        if ((i5 & 512) != 0) {
            uIEvent8 = c1ekf.LJIIIZ;
        }
        if ((i5 & 1024) != 0) {
            uIEvent7 = c1ekf.LJIIJ;
        }
        if ((i5 & 2048) != 0) {
            num2 = c1ekf.LJIIJJI;
        }
        if ((i5 & 4096) != 0) {
            nleTrackSlots = c1ekf.LJIIL;
        }
        if ((i5 & 8192) != 0) {
            uIEvent6 = c1ekf.LJIILIIL;
        }
        if ((i5 & 16384) != 0) {
            z9 = c1ekf.LJIILJJIL;
        }
        if ((32768 & i5) != 0) {
            uIEvent10 = c1ekf.LJIILL;
        }
        if ((65536 & i5) != 0) {
            i7 = c1ekf.LJIILLIIL;
        }
        if ((i5 & 131072) != 0) {
            i6 = c1ekf.LJIIZILJ;
        }
        c1ekf.getClass();
        Intrinsics.checkNotNullParameter(editState, "editState");
        Intrinsics.checkNotNullParameter(playState, "playState");
        Intrinsics.checkNotNullParameter(nleTrackSlots, "nleTrackSlots");
        boolean z10 = z8;
        boolean z11 = z7;
        boolean z12 = z6;
        return new C1EKF(editState, i9, i8, playState, z5, z10, z11, z12, uIEvent9, uIEvent8, uIEvent7, num2, nleTrackSlots, uIEvent6, z9, uIEvent10, i7, i6);
    }
}
