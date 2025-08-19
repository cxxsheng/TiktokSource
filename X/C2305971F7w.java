package X;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.format.AmPmMarker;

/* renamed from: X.1F7w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305971F7w implements C1F78, InterfaceC2305051F4i, C1F7A, C1F45<C2305971F7w> {
    public final C2305961F7v LIZ;
    public final C2305951F7u LIZIZ;
    public final C2305981F7x LIZJ;
    public String LIZLLL;

    public C2305971F7w() {
        this(0);
    }

    @Override // X.InterfaceC2305051F4i
    public final void LIZJ(C442700HHl c442700HHl) {
        this.LIZIZ.LIZJ(c442700HHl);
    }

    @Override // X.InterfaceC2305051F4i
    public final C442700HHl LJIJI() {
        return this.LIZIZ.LJIJI();
    }

    @Override // X.C1F78
    public final Integer LIZ() {
        return this.LIZ.LIZLLL;
    }

    @Override // X.InterfaceC2305051F4i
    public final Integer LJFF() {
        return this.LIZIZ.LIZIZ;
    }

    @Override // X.InterfaceC2305051F4i
    public final AmPmMarker LJI() {
        return this.LIZIZ.LIZJ;
    }

    @Override // X.C1F78
    public final Integer LJII() {
        return this.LIZ.LIZIZ;
    }

    @Override // X.C1F7A
    public final Integer LJIIIIZZ() {
        return this.LIZJ.LIZIZ;
    }

    @Override // X.C1F7A
    public final Integer LJIIJ() {
        return this.LIZJ.LIZLLL;
    }

    @Override // X.C1F7A
    public final Integer LJIILLIIL() {
        return this.LIZJ.LIZJ;
    }

    @Override // X.C1F78
    public final Integer LJIJJ() {
        return this.LIZ.LIZJ;
    }

    @Override // X.InterfaceC2305051F4i
    public final Integer getHour() {
        return this.LIZIZ.LIZ;
    }

    @Override // X.InterfaceC2305051F4i
    public final Integer getMinute() {
        return this.LIZIZ.LIZLLL;
    }

    @Override // X.InterfaceC2305051F4i
    public final Integer getSecond() {
        return this.LIZIZ.LJ;
    }

    @Override // X.C1F78
    public final Integer getYear() {
        return this.LIZ.LIZ;
    }

    @Override // X.C1F7A
    public final Boolean isNegative() {
        return this.LIZJ.LIZ;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = (this.LIZ.hashCode() ^ this.LIZIZ.hashCode()) ^ this.LIZJ.hashCode();
        String str = this.LIZLLL;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode2 ^ iHashCode;
    }

    @Override // X.C1F45
    public final C2305971F7w copy() {
        C2305961F7v c2305961F7vCopy = this.LIZ.copy();
        C2305951F7u c2305951F7uCopy = this.LIZIZ.copy();
        C2305981F7x c2305981F7x = this.LIZJ;
        c2305981F7x.getClass();
        return new C2305971F7w(c2305961F7vCopy, c2305951F7uCopy, new C2305981F7x(c2305981F7x.LIZIZ, c2305981F7x.LIZ, c2305981F7x.LIZJ, c2305981F7x.LIZLLL), this.LIZLLL);
    }

    @Override // X.C1F7A
    public final void LIZIZ(Integer num) {
        this.LIZJ.LIZIZ = num;
    }

    @Override // X.C1F78
    public final void LIZLLL(Integer num) {
        this.LIZ.LIZLLL = num;
    }

    @Override // X.C1F78
    public final void LJ(Integer num) {
        this.LIZ.LIZIZ = num;
    }

    @Override // X.InterfaceC2305051F4i
    public final void LJIIIZ(Integer num) {
        this.LIZIZ.LJ = num;
    }

    @Override // X.C1F78
    public final void LJIIJJI(Integer num) {
        this.LIZ.LIZJ = num;
    }

    @Override // X.C1F7A
    public final void LJIIL(Integer num) {
        this.LIZJ.LIZLLL = num;
    }

    @Override // X.C1F78
    public final void LJIILIIL(Integer num) {
        this.LIZ.LIZ = num;
    }

    @Override // X.C1F7A
    public final void LJIILJJIL(Integer num) {
        this.LIZJ.LIZJ = num;
    }

    @Override // X.InterfaceC2305051F4i
    public final void LJIILL(Integer num) {
        this.LIZIZ.LIZIZ = num;
    }

    @Override // X.InterfaceC2305051F4i
    public final void LJIIZILJ(Integer num) {
        this.LIZIZ.LIZ = num;
    }

    @Override // X.InterfaceC2305051F4i
    public final void LJIJ(AmPmMarker amPmMarker) {
        this.LIZIZ.LIZJ = amPmMarker;
    }

    @Override // X.C1F7A
    public final void LJIJJLI(Boolean bool) {
        this.LIZJ.LIZ = bool;
    }

    @Override // X.InterfaceC2305051F4i
    public final void LJIL(Integer num) {
        this.LIZIZ.LIZLLL = num;
    }

    public /* synthetic */ C2305971F7w(int i) {
        this(new C2305961F7v(null, null, null, null), new C2305951F7u(0), new C2305981F7x(null, null, null, null), null);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2305971F7w) {
            C2305971F7w c2305971F7w = (C2305971F7w) obj;
            if (Intrinsics.areEqual(c2305971F7w.LIZ, this.LIZ) && Intrinsics.areEqual(c2305971F7w.LIZIZ, this.LIZIZ) && Intrinsics.areEqual(c2305971F7w.LIZJ, this.LIZJ) && Intrinsics.areEqual(c2305971F7w.LIZLLL, this.LIZLLL)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C2305971F7w(C2305961F7v date, C2305951F7u time, C2305981F7x offset, String str) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(offset, "offset");
        this.LIZ = date;
        this.LIZIZ = time;
        this.LIZJ = offset;
        this.LIZLLL = str;
    }
}
