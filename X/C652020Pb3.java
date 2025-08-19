package X;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pb3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C652020Pb3 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final InterfaceC652080Pb9 LJ;
    public final InterfaceC652040Pb5 LJFF;
    public final InterfaceC658490PlU LJI;
    public final InterfaceC651340PZx LJII;
    public final Function1<ViewGroup, View> LJIIIIZZ;
    public final Function1<ViewGroup, View> LJIIIZ;
    public final InterfaceC650530PWu LJIIJ;
    public final InterfaceC651310PZu LJIIJJI;
    public final boolean LJIIL;

    public C652020Pb3() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C652020Pb3)) {
            return false;
        }
        C652020Pb3 c652020Pb3 = (C652020Pb3) obj;
        return this.LIZ == c652020Pb3.LIZ && this.LIZIZ == c652020Pb3.LIZIZ && this.LIZJ == c652020Pb3.LIZJ && this.LIZLLL == c652020Pb3.LIZLLL && Intrinsics.areEqual(this.LJ, c652020Pb3.LJ) && Intrinsics.areEqual(this.LJFF, c652020Pb3.LJFF) && Intrinsics.areEqual(this.LJI, c652020Pb3.LJI) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.LJII, c652020Pb3.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c652020Pb3.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c652020Pb3.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c652020Pb3.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c652020Pb3.LJIIJJI) && this.LJIIL == c652020Pb3.LJIIL;
    }

    public final int hashCode() {
        int i = (((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        InterfaceC652080Pb9 interfaceC652080Pb9 = this.LJ;
        int iHashCode = (i + (interfaceC652080Pb9 == null ? 0 : interfaceC652080Pb9.hashCode())) * 31;
        InterfaceC652040Pb5 interfaceC652040Pb5 = this.LJFF;
        int iHashCode2 = (iHashCode + (interfaceC652040Pb5 == null ? 0 : interfaceC652040Pb5.hashCode())) * 31;
        InterfaceC658490PlU interfaceC658490PlU = this.LJI;
        int iHashCode3 = (iHashCode2 + (interfaceC658490PlU == null ? 0 : interfaceC658490PlU.hashCode())) * 31 * 31;
        InterfaceC651340PZx interfaceC651340PZx = this.LJII;
        int iHashCode4 = (iHashCode3 + (interfaceC651340PZx == null ? 0 : interfaceC651340PZx.hashCode())) * 31;
        Function1<ViewGroup, View> function1 = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1<ViewGroup, View> function12 = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (function12 == null ? 0 : function12.hashCode())) * 31;
        InterfaceC650530PWu interfaceC650530PWu = this.LJIIJ;
        int iHashCode7 = (iHashCode6 + (interfaceC650530PWu == null ? 0 : interfaceC650530PWu.hashCode())) * 31;
        InterfaceC651310PZu interfaceC651310PZu = this.LJIIJJI;
        return ((iHashCode7 + (interfaceC651310PZu != null ? interfaceC651310PZu.hashCode() : 0)) * 31) + (this.LJIIL ? 1231 : 1237);
    }

    public final String toString() {
        return "TuningPanelConfig(isShowTuningMusicControlArea=" + this.LIZ + ", isShowTuningButtonArea=" + this.LIZIZ + ", isShowTuningEffectArea=" + this.LIZJ + ", isShowTuningVolumeArea=" + this.LIZLLL + ", tuningPanelOuterCallback=" + this.LJ + ", tuningButtonOuterCallback=" + this.LJFF + ", tuningVolumeOuterCallback=" + this.LJI + ", tuningEffectOuterCallback=null, tuningMusicControlOuterCallback=" + this.LJII + ", createCustomEntranceView=" + this.LJIIIIZZ + ", createBottomEntranceView=" + this.LJIIIZ + ", tuningCore=" + this.LJIIJ + ", tuningMusicControl=" + this.LJIIJJI + ", enableFontAdapt=" + this.LJIIL + ')';
    }

    public C652020Pb3(boolean z, InterfaceC652080Pb9 interfaceC652080Pb9, InterfaceC652040Pb5 interfaceC652040Pb5, InterfaceC658490PlU interfaceC658490PlU, C651320PZv c651320PZv, Function1 function1, Function1 function12, InterfaceC650530PWu interfaceC650530PWu, InterfaceC651310PZu interfaceC651310PZu, boolean z2, int i) {
        boolean z3;
        boolean z4;
        if ((i & 1) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i & 2) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        z = (i & 4) != 0 ? true : z;
        boolean z5 = (i & 8) != 0;
        interfaceC652080Pb9 = (i & 16) != 0 ? null : interfaceC652080Pb9;
        interfaceC652040Pb5 = (i & 32) != 0 ? null : interfaceC652040Pb5;
        interfaceC658490PlU = (i & 64) != 0 ? null : interfaceC658490PlU;
        c651320PZv = (i & 256) != 0 ? null : c651320PZv;
        function1 = (i & 512) != 0 ? null : function1;
        function12 = (i & 1024) != 0 ? null : function12;
        InterfaceC651310PZu interfaceC651310PZu2 = (i & 4096) == 0 ? interfaceC651310PZu : null;
        boolean z6 = (i & 8192) == 0 ? z2 : false;
        this.LIZ = z3;
        this.LIZIZ = z4;
        this.LIZJ = z;
        this.LIZLLL = z5;
        this.LJ = interfaceC652080Pb9;
        this.LJFF = interfaceC652040Pb5;
        this.LJI = interfaceC658490PlU;
        this.LJII = c651320PZv;
        this.LJIIIIZZ = function1;
        this.LJIIIZ = function12;
        this.LJIIJ = interfaceC650530PWu;
        this.LJIIJJI = interfaceC651310PZu2;
        this.LJIIL = z6;
    }
}
