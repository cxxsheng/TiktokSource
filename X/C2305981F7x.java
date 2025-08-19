package X;

import bytedance.jvm.time.DateTimeException;
import bytedance.jvm.time.ZoneOffset;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.UtcOffset;

/* renamed from: X.1F7x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305981F7x implements C1F7A, C1F45<C2305981F7x> {
    public Boolean LIZ;
    public Integer LIZIZ;
    public Integer LIZJ;
    public Integer LIZLLL;

    @Override // X.C1F7A
    public final Integer LJIIIIZZ() {
        return this.LIZIZ;
    }

    @Override // X.C1F7A
    public final Integer LJIIJ() {
        return this.LIZLLL;
    }

    @Override // X.C1F7A
    public final Integer LJIILLIIL() {
        return this.LIZJ;
    }

    @Override // X.C1F7A
    public final Boolean isNegative() {
        return this.LIZ;
    }

    public C2305981F7x() {
        this(null, null, null, null);
    }

    @Override // X.C1F45
    public final C2305981F7x copy() {
        return new C2305981F7x(this.LIZIZ, this.LIZ, this.LIZJ, this.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        Boolean bool = this.LIZ;
        int iHashCode4 = 0;
        if (bool != null) {
            iHashCode = bool.hashCode();
        } else {
            iHashCode = 0;
        }
        Integer num = this.LIZIZ;
        if (num != null) {
            iHashCode2 = num.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i = iHashCode + iHashCode2;
        Integer num2 = this.LIZJ;
        if (num2 != null) {
            iHashCode3 = num2.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i2 = i + iHashCode3;
        Integer num3 = this.LIZLLL;
        if (num3 != null) {
            iHashCode4 = num3.hashCode();
        }
        return i2 + iHashCode4;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        Boolean bool = this.LIZ;
        if (bool != null) {
            if (bool.booleanValue()) {
                str = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
            } else {
                str = "+";
            }
        } else {
            str = " ";
        }
        sb.append(str);
        Object obj = this.LIZIZ;
        Object obj2 = "??";
        if (obj == null) {
            obj = "??";
        }
        sb.append(obj);
        sb.append(':');
        Object obj3 = this.LIZJ;
        if (obj3 == null) {
            obj3 = "??";
        }
        sb.append(obj3);
        sb.append(':');
        Integer num = this.LIZLLL;
        if (num != null) {
            obj2 = num;
        }
        sb.append(obj2);
        return sb.toString();
    }

    public final UtcOffset LIZ() {
        int i;
        Integer numValueOf;
        Integer numValueOf2;
        int iIntValue;
        if (Intrinsics.areEqual(this.LIZ, Boolean.TRUE)) {
            i = -1;
        } else {
            i = 1;
        }
        Integer num = this.LIZIZ;
        Integer numValueOf3 = null;
        if (num != null) {
            numValueOf = Integer.valueOf(num.intValue() * i);
        } else {
            numValueOf = null;
        }
        Integer num2 = this.LIZJ;
        if (num2 != null) {
            numValueOf2 = Integer.valueOf(num2.intValue() * i);
        } else {
            numValueOf2 = null;
        }
        Integer num3 = this.LIZLLL;
        if (num3 != null) {
            numValueOf3 = Integer.valueOf(num3.intValue() * i);
        }
        Lazy lazy = C1F8N.LIZ;
        int iIntValue2 = 0;
        try {
            if (numValueOf != null) {
                int iIntValue3 = numValueOf.intValue();
                if (numValueOf2 != null) {
                    iIntValue = numValueOf2.intValue();
                } else {
                    iIntValue = 0;
                }
                if (numValueOf3 != null) {
                    iIntValue2 = numValueOf3.intValue();
                }
                ZoneOffset zoneOffsetOfHoursMinutesSeconds = ZoneOffset.ofHoursMinutesSeconds(iIntValue3, iIntValue, iIntValue2);
                Intrinsics.checkNotNullExpressionValue(zoneOffsetOfHoursMinutesSeconds, "ofHoursMinutesSeconds(...)");
                return new UtcOffset(zoneOffsetOfHoursMinutesSeconds);
            }
            if (numValueOf2 != null) {
                int iIntValue4 = numValueOf2.intValue() / 60;
                int iIntValue5 = numValueOf2.intValue() % 60;
                if (numValueOf3 != null) {
                    iIntValue2 = numValueOf3.intValue();
                }
                ZoneOffset zoneOffsetOfHoursMinutesSeconds2 = ZoneOffset.ofHoursMinutesSeconds(iIntValue4, iIntValue5, iIntValue2);
                Intrinsics.checkNotNullExpressionValue(zoneOffsetOfHoursMinutesSeconds2, "ofHoursMinutesSeconds(...)");
                return new UtcOffset(zoneOffsetOfHoursMinutesSeconds2);
            }
            if (numValueOf3 != null) {
                iIntValue2 = numValueOf3.intValue();
            }
            ZoneOffset zoneOffsetOfTotalSeconds = ZoneOffset.ofTotalSeconds(iIntValue2);
            Intrinsics.checkNotNullExpressionValue(zoneOffsetOfTotalSeconds, "ofTotalSeconds(...)");
            return new UtcOffset(zoneOffsetOfTotalSeconds);
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // X.C1F7A
    public final void LIZIZ(Integer num) {
        this.LIZIZ = num;
    }

    @Override // X.C1F7A
    public final void LJIIL(Integer num) {
        this.LIZLLL = num;
    }

    @Override // X.C1F7A
    public final void LJIILJJIL(Integer num) {
        this.LIZJ = num;
    }

    @Override // X.C1F7A
    public final void LJIJJLI(Boolean bool) {
        this.LIZ = bool;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2305981F7x) {
            C2305981F7x c2305981F7x = (C2305981F7x) obj;
            if (Intrinsics.areEqual(this.LIZ, c2305981F7x.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2305981F7x.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2305981F7x.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2305981F7x.LIZLLL)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C2305981F7x(Integer num, Boolean bool, Integer num2, Integer num3) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
    }
}
