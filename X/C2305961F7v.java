package X;

import bytedance.jvm.time.DateTimeException;
import bytedance.jvm.time.DayOfWeek;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.LocalDate;

/* renamed from: X.1F7v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305961F7v implements C1F78, C1F45<C2305961F7v> {
    public Integer LIZ;
    public Integer LIZIZ;
    public Integer LIZJ;
    public Integer LIZLLL;

    @Override // X.C1F78
    public final Integer LIZ() {
        return this.LIZLLL;
    }

    @Override // X.C1F78
    public final Integer LJII() {
        return this.LIZIZ;
    }

    @Override // X.C1F78
    public final Integer LJIJJ() {
        return this.LIZJ;
    }

    @Override // X.C1F78
    public final Integer getYear() {
        return this.LIZ;
    }

    public C2305961F7v() {
        this(null, null, null, null);
    }

    @Override // X.C1F45
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final C2305961F7v copy() {
        return new C2305961F7v(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        Integer num = this.LIZ;
        int iHashCode4 = 0;
        if (num != null) {
            iHashCode = num.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        Integer num2 = this.LIZIZ;
        if (num2 != null) {
            iHashCode2 = num2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = i + (iHashCode2 * 31);
        Integer num3 = this.LIZJ;
        if (num3 != null) {
            iHashCode3 = num3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = i2 + (iHashCode3 * 31);
        Integer num4 = this.LIZLLL;
        if (num4 != null) {
            iHashCode4 = num4.hashCode();
        }
        return i3 + (iHashCode4 * 31);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        Object obj = this.LIZ;
        Object obj2 = "??";
        if (obj == null) {
            obj = "??";
        }
        sb.append(obj);
        sb.append('-');
        Object obj3 = this.LIZIZ;
        if (obj3 == null) {
            obj3 = "??";
        }
        sb.append(obj3);
        sb.append('-');
        Object obj4 = this.LIZJ;
        if (obj4 == null) {
            obj4 = "??";
        }
        sb.append(obj4);
        sb.append(" (day of week is ");
        Integer num = this.LIZLLL;
        if (num != null) {
            obj2 = num;
        }
        sb.append(obj2);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LocalDate LIZJ() {
        Integer num = this.LIZ;
        C2305771F7c.LIZ(num, "year");
        int iIntValue = num.intValue();
        Integer num2 = this.LIZIZ;
        C2305771F7c.LIZ(num2, "monthNumber");
        int iIntValue2 = num2.intValue();
        Integer num3 = this.LIZJ;
        C2305771F7c.LIZ(num3, "dayOfMonth");
        try {
            bytedance.jvm.time.LocalDate localDateOf = bytedance.jvm.time.LocalDate.of(iIntValue, iIntValue2, num3.intValue());
            Intrinsics.checkNotNull(localDateOf);
            LocalDate localDate = new LocalDate(localDateOf);
            Integer num4 = this.LIZLLL;
            if (num4 != null) {
                int iIntValue3 = num4.intValue();
                DayOfWeek dayOfWeek = localDate.a.getDayOfWeek();
                Intrinsics.checkNotNullExpressionValue(dayOfWeek, "getDayOfWeek(...)");
                if (iIntValue3 != dayOfWeek.ordinal() + 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Can not create a LocalDate from the given input: the day of week is ");
                    if (1 <= iIntValue3 && iIntValue3 < 8) {
                        sb.append(C2306561FAd.LIZ.get(iIntValue3 - 1));
                        sb.append(" but the date is ");
                        sb.append(localDate);
                        sb.append(", which is a ");
                        DayOfWeek dayOfWeek2 = localDate.a.getDayOfWeek();
                        Intrinsics.checkNotNullExpressionValue(dayOfWeek2, "getDayOfWeek(...)");
                        sb.append(dayOfWeek2);
                        throw new DateTimeFormatException(StringBuilderCache.release(sb));
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Expected ISO day-of-week number in 1..7, got ");
                    sb2.append(iIntValue3);
                    String strRelease = StringBuilderCache.release(sb2);
                    strRelease.toString();
                    throw new IllegalArgumentException(strRelease);
                }
            }
            return localDate;
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // X.C1F78
    public final void LIZLLL(Integer num) {
        this.LIZLLL = num;
    }

    @Override // X.C1F78
    public final void LJ(Integer num) {
        this.LIZIZ = num;
    }

    @Override // X.C1F78
    public final void LJIIJJI(Integer num) {
        this.LIZJ = num;
    }

    @Override // X.C1F78
    public final void LJIILIIL(Integer num) {
        this.LIZ = num;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2305961F7v) {
            C2305961F7v c2305961F7v = (C2305961F7v) obj;
            if (Intrinsics.areEqual(this.LIZ, c2305961F7v.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2305961F7v.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2305961F7v.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2305961F7v.LIZLLL)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C2305961F7v(Integer num, Integer num2, Integer num3, Integer num4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
    }
}
