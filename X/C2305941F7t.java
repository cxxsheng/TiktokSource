package X;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.format.AmPmMarker;

/* renamed from: X.1F7t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305941F7t implements C1F78, InterfaceC2305051F4i, C1F45<C2305941F7t> {
    public final C2305961F7v LIZ;
    public final C2305951F7u LIZIZ;

    public C2305941F7t() {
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

    @Override // X.C1F45
    public final C2305941F7t copy() {
        return new C2305941F7t(this.LIZ.copy(), this.LIZIZ.copy());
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

    @Override // X.C1F78
    public final void LJIILIIL(Integer num) {
        this.LIZ.LIZ = num;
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

    @Override // X.InterfaceC2305051F4i
    public final void LJIL(Integer num) {
        this.LIZIZ.LIZLLL = num;
    }

    public /* synthetic */ C2305941F7t(int i) {
        this(new C2305961F7v(null, null, null, null), new C2305951F7u(0));
    }

    public C2305941F7t(C2305961F7v date, C2305951F7u time) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        this.LIZ = date;
        this.LIZIZ = time;
    }
}
