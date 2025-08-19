package X;

import bytedance.jvm.time.DateTimeException;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.format.AmPmMarker;

/* renamed from: X.1F7u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305951F7u implements InterfaceC2305051F4i, C1F45<C2305951F7u> {
    public Integer LIZ;
    public Integer LIZIZ;
    public AmPmMarker LIZJ;
    public Integer LIZLLL;
    public Integer LJ;
    public Integer LJFF;

    public C2305951F7u() {
        this(0);
    }

    @Override // X.InterfaceC2305051F4i
    public final Integer LJFF() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2305051F4i
    public final AmPmMarker LJI() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2305051F4i
    public final Integer getHour() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2305051F4i
    public final Integer getMinute() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC2305051F4i
    public final Integer getSecond() {
        return this.LJ;
    }

    @Override // X.C1F45
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final C2305951F7u copy() {
        return new C2305951F7u(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF);
    }

    @Override // X.InterfaceC2305051F4i
    public final C442700HHl LJIJI() {
        Integer num = this.LJFF;
        if (num != null) {
            return new C442700HHl(num.intValue(), 9);
        }
        return null;
    }

    public final int hashCode() {
        int iIntValue;
        int iIntValue2;
        int iHashCode;
        int iIntValue3;
        int iIntValue4;
        Integer num = this.LIZ;
        int iIntValue5 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i = iIntValue * 31;
        Integer num2 = this.LIZIZ;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        int i2 = i + (iIntValue2 * 31);
        AmPmMarker amPmMarker = this.LIZJ;
        if (amPmMarker != null) {
            iHashCode = amPmMarker.hashCode();
        } else {
            iHashCode = 0;
        }
        int i3 = i2 + (iHashCode * 31);
        Integer num3 = this.LIZLLL;
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = 0;
        }
        int i4 = i3 + (iIntValue3 * 31);
        Integer num4 = this.LJ;
        if (num4 != null) {
            iIntValue4 = num4.intValue();
        } else {
            iIntValue4 = 0;
        }
        int i5 = i4 + (iIntValue4 * 31);
        Integer num5 = this.LJFF;
        if (num5 != null) {
            iIntValue5 = num5.intValue();
        }
        return i5 + iIntValue5;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            r4 = this;
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.Integer r0 = r4.LIZ
            java.lang.String r2 = "??"
            if (r0 != 0) goto Lc
            r0 = r2
        Lc:
            r3.append(r0)
            r1 = 58
            r3.append(r1)
            java.lang.Integer r0 = r4.LIZLLL
            if (r0 != 0) goto L19
            r0 = r2
        L19:
            r3.append(r0)
            r3.append(r1)
            java.lang.Integer r0 = r4.LJ
            if (r0 == 0) goto L24
            r2 = r0
        L24:
            r3.append(r2)
            r0 = 46
            r3.append(r0)
            java.lang.Integer r0 = r4.LJFF
            if (r0 == 0) goto L46
            int r0 = r0.intValue()
            java.lang.String r2 = java.lang.String.valueOf(r0)
            int r0 = r2.length()
            int r1 = 9 - r0
            r0 = 48
            java.lang.String r0 = kotlin.text.StringsKt.padStart(r2, r1, r0)
            if (r0 != 0) goto L48
        L46:
            java.lang.String r0 = "???"
        L48:
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2305951F7u.toString():java.lang.String");
    }

    public final LocalTime LIZIZ() {
        int iIntValue;
        int iIntValue2;
        boolean z;
        boolean z2;
        int iIntValue3;
        Integer num = this.LIZ;
        int i = 12;
        int iIntValue4 = 0;
        if (num != null) {
            iIntValue = num.intValue();
            Integer num2 = this.LIZIZ;
            if (num2 != null && ((iIntValue + 11) % 12) + 1 != (iIntValue3 = num2.intValue())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Inconsistent hour and hour-of-am-pm: hour is ");
                sb.append(iIntValue);
                sb.append(", but hour-of-am-pm is ");
                sb.append(iIntValue3);
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
            AmPmMarker amPmMarker = this.LIZJ;
            if (amPmMarker != null) {
                if (amPmMarker == AmPmMarker.PM) {
                    z = true;
                } else {
                    z = false;
                }
                if (iIntValue >= 12) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z != z2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Inconsistent hour and the AM/PM marker: hour is ");
                    sb2.append(iIntValue);
                    sb2.append(", but the AM/PM marker is ");
                    sb2.append(amPmMarker);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    strRelease2.toString();
                    throw new IllegalArgumentException(strRelease2);
                }
            }
        } else {
            Integer num3 = this.LIZIZ;
            if (num3 != null) {
                int iIntValue5 = num3.intValue();
                AmPmMarker amPmMarker2 = this.LIZJ;
                if (amPmMarker2 != null) {
                    if (iIntValue5 == 12) {
                        iIntValue5 = 0;
                    }
                    if (amPmMarker2 != AmPmMarker.PM) {
                        i = 0;
                    }
                    Integer numValueOf = Integer.valueOf(iIntValue5 + i);
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    }
                }
            }
            throw new DateTimeFormatException("Incomplete time: missing hour");
        }
        Integer num4 = this.LIZLLL;
        C2305771F7c.LIZ(num4, "minute");
        int iIntValue6 = num4.intValue();
        Integer num5 = this.LJ;
        if (num5 != null) {
            iIntValue2 = num5.intValue();
        } else {
            iIntValue2 = 0;
        }
        Integer num6 = this.LJFF;
        if (num6 != null) {
            iIntValue4 = num6.intValue();
        }
        try {
            bytedance.jvm.time.LocalTime localTimeOf = bytedance.jvm.time.LocalTime.of(iIntValue, iIntValue6, iIntValue2, iIntValue4);
            Intrinsics.checkNotNull(localTimeOf);
            return new LocalTime(localTimeOf);
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // X.InterfaceC2305051F4i
    public final void LJIIIZ(Integer num) {
        this.LJ = num;
    }

    @Override // X.InterfaceC2305051F4i
    public final void LJIILL(Integer num) {
        this.LIZIZ = num;
    }

    @Override // X.InterfaceC2305051F4i
    public final void LJIIZILJ(Integer num) {
        this.LIZ = num;
    }

    @Override // X.InterfaceC2305051F4i
    public final void LJIJ(AmPmMarker amPmMarker) {
        this.LIZJ = amPmMarker;
    }

    @Override // X.InterfaceC2305051F4i
    public final void LJIL(Integer num) {
        this.LIZLLL = num;
    }

    public /* synthetic */ C2305951F7u(int i) {
        this(null, null, null, null, null, null);
    }

    @Override // X.InterfaceC2305051F4i
    public final void LIZJ(C442700HHl c442700HHl) {
        Integer numValueOf;
        if (c442700HHl != null) {
            numValueOf = Integer.valueOf(c442700HHl.LIZIZ(9));
        } else {
            numValueOf = null;
        }
        this.LJFF = numValueOf;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2305951F7u) {
            C2305951F7u c2305951F7u = (C2305951F7u) obj;
            if (Intrinsics.areEqual(this.LIZ, c2305951F7u.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2305951F7u.LIZIZ) && this.LIZJ == c2305951F7u.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2305951F7u.LIZLLL) && Intrinsics.areEqual(this.LJ, c2305951F7u.LJ) && Intrinsics.areEqual(this.LJFF, c2305951F7u.LJFF)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C2305951F7u(Integer num, Integer num2, AmPmMarker amPmMarker, Integer num3, Integer num4, Integer num5) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = amPmMarker;
        this.LIZLLL = num3;
        this.LJ = num4;
        this.LJFF = num5;
    }
}
