package bytedance.jvm.time;

import X.C2375101HrV;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375221Hrh;
import X.InterfaceC2375281Hrn;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375381Hrx;
import X.InterfaceC2375401Hrz;
import X.InterfaceC2375501Hs9;
import bytedance.jvm.time.chrono.IsoChronology;
import bytedance.jvm.time.format.DateTimeParseException;
import bytedance.jvm.time.temporal.ChronoUnit;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes49.dex */
public final class Period implements InterfaceC2375401Hrz, Serializable {
    public static final List<InterfaceC2375501Hs9> SUPPORTED_UNITS;
    public static final long serialVersionUID = -3587258372562876L;
    public final int days;
    public final int months;
    public final int years;
    public static final Period ZERO = new Period(0, 0, 0);
    public static final Pattern PATTERN = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([-+]?)P(?:([-+]?[0-9]+)Y)?(?:([-+]?[0-9]+)M)?(?:([-+]?[0-9]+)W)?(?:([-+]?[0-9]+)D)?", 2);

    @Override // X.InterfaceC2375401Hrz
    public IsoChronology getChronology() {
        return IsoChronology.INSTANCE;
    }

    public int getDays() {
        return this.days;
    }

    public int getMonths() {
        return this.months;
    }

    @Override // X.InterfaceC2375381Hrx
    public List<InterfaceC2375501Hs9> getUnits() {
        return SUPPORTED_UNITS;
    }

    public int getYears() {
        return this.years;
    }

    private Object writeReplace() {
        return new Ser((byte) 14, this);
    }

    public boolean isZero() {
        if (this == ZERO) {
            return true;
        }
        return false;
    }

    public Period negated() {
        return multipliedBy(-1);
    }

    public boolean isNegative() {
        if (this.years >= 0 && this.months >= 0 && this.days >= 0) {
            return false;
        }
        return true;
    }

    public long toTotalMonths() {
        return (this.years * 12) + this.months;
    }

    public int hashCode() {
        return this.years + Integer.rotateLeft(this.months, 8) + Integer.rotateLeft(this.days, 16);
    }

    static {
        int i = 0;
        Object[] objArr = {ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS};
        ArrayList arrayList = new ArrayList(3);
        do {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            i++;
        } while (i < 3);
        SUPPORTED_UNITS = Collections.unmodifiableList(arrayList);
    }

    public Period normalized() {
        long totalMonths = toTotalMonths();
        long j = totalMonths / 12;
        int i = (int) (totalMonths % 12);
        if (j == this.years && i == this.months) {
            return this;
        }
        int i2 = (int) j;
        if (j == i2) {
            return LIZ(i2, i, this.days);
        }
        throw new ArithmeticException();
    }

    public String toString() {
        if (this == ZERO) {
            return "P0D";
        }
        StringBuilder sb = new StringBuilder("P");
        int i = this.years;
        if (i != 0) {
            sb.append(i);
            sb.append('Y');
        }
        int i2 = this.months;
        if (i2 != 0) {
            sb.append(i2);
            sb.append('M');
        }
        int i3 = this.days;
        if (i3 != 0) {
            sb.append(i3);
            sb.append('D');
        }
        return sb.toString();
    }

    public static Period ofDays(int i) {
        return LIZ(0, 0, i);
    }

    public static Period ofMonths(int i) {
        return LIZ(0, i, 0);
    }

    public static Period ofYears(int i) {
        return LIZ(i, 0, 0);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public Period withDays(int i) {
        if (i == this.days) {
            return this;
        }
        return LIZ(this.years, this.months, i);
    }

    public Period withMonths(int i) {
        if (i == this.months) {
            return this;
        }
        return LIZ(this.years, i, this.days);
    }

    public Period withYears(int i) {
        if (i == this.years) {
            return this;
        }
        return LIZ(i, this.months, this.days);
    }

    public void writeExternal(DataOutput dataOutput) {
        dataOutput.writeInt(this.years);
        dataOutput.writeInt(this.months);
        dataOutput.writeInt(this.days);
    }

    public static Period ofWeeks(int i) {
        long j = i * 7;
        int i2 = (int) j;
        if (j == i2) {
            return LIZ(0, 0, i2);
        }
        throw new ArithmeticException();
    }

    public static Period readExternal(DataInput dataInput) {
        return of(dataInput.readInt(), dataInput.readInt(), dataInput.readInt());
    }

    public Period minusDays(long j) {
        if (j == Long.MIN_VALUE) {
            return plusDays(Long.MAX_VALUE).plusDays(1L);
        }
        return plusDays(-j);
    }

    public Period minusMonths(long j) {
        if (j == Long.MIN_VALUE) {
            return plusMonths(Long.MAX_VALUE).plusMonths(1L);
        }
        return plusMonths(-j);
    }

    public Period minusYears(long j) {
        if (j == Long.MIN_VALUE) {
            return plusYears(Long.MAX_VALUE).plusYears(1L);
        }
        return plusYears(-j);
    }

    public final void LIZJ(InterfaceC2375081HrT interfaceC2375081HrT) {
        Objects.requireNonNull(interfaceC2375081HrT, "temporal");
        InterfaceC2375281Hrn interfaceC2375281Hrn = (InterfaceC2375281Hrn) interfaceC2375081HrT.query(C2375101HrV.LIZIZ);
        if (interfaceC2375281Hrn != null && !IsoChronology.INSTANCE.equals(interfaceC2375281Hrn)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Chronology mismatch, expected: ISO, actual: ");
            sb.append(interfaceC2375281Hrn.getId());
            throw new DateTimeException(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC2375381Hrx
    public InterfaceC2375371Hrw addTo(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        LIZJ(interfaceC2375371Hrw);
        if (this.months == 0) {
            int i = this.years;
            if (i != 0) {
                interfaceC2375371Hrw = interfaceC2375371Hrw.plus(i, ChronoUnit.YEARS);
            }
        } else {
            long totalMonths = toTotalMonths();
            if (totalMonths != 0) {
                interfaceC2375371Hrw = interfaceC2375371Hrw.plus(totalMonths, ChronoUnit.MONTHS);
            }
        }
        int i2 = this.days;
        if (i2 != 0) {
            return interfaceC2375371Hrw.plus(i2, ChronoUnit.DAYS);
        }
        return interfaceC2375371Hrw;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Period)) {
            return false;
        }
        Period period = (Period) obj;
        if (this.years == period.years && this.months == period.months && this.days == period.days) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2375381Hrx
    public long get(InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        int days;
        if (interfaceC2375501Hs9 == ChronoUnit.YEARS) {
            days = getYears();
        } else if (interfaceC2375501Hs9 == ChronoUnit.MONTHS) {
            days = getMonths();
        } else if (interfaceC2375501Hs9 == ChronoUnit.DAYS) {
            days = getDays();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unsupported unit: ");
            sb.append(interfaceC2375501Hs9);
            throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
        }
        return days;
    }

    @Override // X.InterfaceC2375401Hrz
    public Period multipliedBy(int i) {
        if (this != ZERO && i != 1) {
            long j = i;
            long j2 = this.years * j;
            int i2 = (int) j2;
            if (j2 == i2) {
                long j3 = this.months * j;
                int i3 = (int) j3;
                if (j3 == i3) {
                    long j4 = this.days * j;
                    int i4 = (int) j4;
                    if (j4 == i4) {
                        return LIZ(i2, i3, i4);
                    }
                    throw new ArithmeticException();
                }
                throw new ArithmeticException();
            }
            throw new ArithmeticException();
        }
        return this;
    }

    public Period plusDays(long j) {
        boolean z;
        if (j == 0) {
            return this;
        }
        int i = this.years;
        int i2 = this.months;
        long j2 = this.days;
        long j3 = j2 + j;
        boolean z2 = true;
        if ((j ^ j2) < 0) {
            z = true;
        } else {
            z = false;
        }
        if ((j2 ^ j3) < 0) {
            z2 = false;
        }
        if (z | z2) {
            int i3 = (int) j3;
            if (j3 == i3) {
                return LIZ(i, i2, i3);
            }
            throw new ArithmeticException();
        }
        throw new ArithmeticException();
    }

    public Period plusMonths(long j) {
        boolean z;
        if (j == 0) {
            return this;
        }
        int i = this.years;
        long j2 = this.months;
        long j3 = j2 + j;
        boolean z2 = true;
        if ((j ^ j2) < 0) {
            z = true;
        } else {
            z = false;
        }
        if ((j2 ^ j3) < 0) {
            z2 = false;
        }
        if (z | z2) {
            int i2 = (int) j3;
            if (j3 == i2) {
                return LIZ(i, i2, this.days);
            }
            throw new ArithmeticException();
        }
        throw new ArithmeticException();
    }

    public Period plusYears(long j) {
        boolean z;
        if (j == 0) {
            return this;
        }
        long j2 = this.years;
        long j3 = j2 + j;
        boolean z2 = true;
        if ((j ^ j2) < 0) {
            z = true;
        } else {
            z = false;
        }
        if ((j2 ^ j3) < 0) {
            z2 = false;
        }
        if (z | z2) {
            int i = (int) j3;
            if (j3 == i) {
                return LIZ(i, this.months, this.days);
            }
            throw new ArithmeticException();
        }
        throw new ArithmeticException();
    }

    @Override // X.InterfaceC2375381Hrx
    public InterfaceC2375371Hrw subtractFrom(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        LIZJ(interfaceC2375371Hrw);
        if (this.months == 0) {
            int i = this.years;
            if (i != 0) {
                interfaceC2375371Hrw = interfaceC2375371Hrw.minus(i, ChronoUnit.YEARS);
            }
        } else {
            long totalMonths = toTotalMonths();
            if (totalMonths != 0) {
                interfaceC2375371Hrw = interfaceC2375371Hrw.minus(totalMonths, ChronoUnit.MONTHS);
            }
        }
        int i2 = this.days;
        if (i2 != 0) {
            return interfaceC2375371Hrw.minus(i2, ChronoUnit.DAYS);
        }
        return interfaceC2375371Hrw;
    }

    public Period minus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        Period periodFrom = from(interfaceC2375381Hrx);
        long j = this.years - periodFrom.years;
        int i = (int) j;
        if (j == i) {
            long j2 = this.months - periodFrom.months;
            int i2 = (int) j2;
            if (j2 == i2) {
                long j3 = this.days - periodFrom.days;
                int i3 = (int) j3;
                if (j3 == i3) {
                    return LIZ(i, i2, i3);
                }
                throw new ArithmeticException();
            }
            throw new ArithmeticException();
        }
        throw new ArithmeticException();
    }

    public Period plus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        Period periodFrom = from(interfaceC2375381Hrx);
        long j = this.years + periodFrom.years;
        int i = (int) j;
        if (j == i) {
            long j2 = this.months + periodFrom.months;
            int i2 = (int) j2;
            if (j2 == i2) {
                long j3 = this.days + periodFrom.days;
                int i3 = (int) j3;
                if (j3 == i3) {
                    return LIZ(i, i2, i3);
                }
                throw new ArithmeticException();
            }
            throw new ArithmeticException();
        }
        throw new ArithmeticException();
    }

    public static Period from(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        if (interfaceC2375381Hrx instanceof Period) {
            return (Period) interfaceC2375381Hrx;
        }
        if ((interfaceC2375381Hrx instanceof InterfaceC2375401Hrz) && !IsoChronology.INSTANCE.equals(((InterfaceC2375401Hrz) interfaceC2375381Hrx).getChronology())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Period requires ISO chronology: ");
            sb.append(interfaceC2375381Hrx);
            throw new DateTimeException(StringBuilderCache.release(sb));
        }
        Objects.requireNonNull(interfaceC2375381Hrx, "amount");
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (InterfaceC2375501Hs9 interfaceC2375501Hs9 : interfaceC2375381Hrx.getUnits()) {
            long j = interfaceC2375381Hrx.get(interfaceC2375501Hs9);
            if (interfaceC2375501Hs9 == ChronoUnit.YEARS) {
                i = (int) j;
                if (j != i) {
                    throw new ArithmeticException();
                }
            } else if (interfaceC2375501Hs9 == ChronoUnit.MONTHS) {
                i2 = (int) j;
                if (j != i2) {
                    throw new ArithmeticException();
                }
            } else if (interfaceC2375501Hs9 == ChronoUnit.DAYS) {
                i3 = (int) j;
                if (j != i3) {
                    throw new ArithmeticException();
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Unit must be Years, Months or Days, but was ");
                sb2.append(interfaceC2375501Hs9);
                throw new DateTimeException(StringBuilderCache.release(sb2));
            }
        }
        return LIZ(i, i2, i3);
    }

    public static Period parse(CharSequence charSequence) {
        Objects.requireNonNull(charSequence, "text");
        Matcher matcher = PATTERN.matcher(charSequence);
        if (matcher.matches()) {
            int i = 1;
            int iStart = matcher.start(1);
            int iEnd = matcher.end(1);
            if (iStart >= 0 && iEnd == iStart + 1 && charSequence.charAt(iStart) == '-') {
                i = -1;
            }
            int iStart2 = matcher.start(2);
            int iEnd2 = matcher.end(2);
            int iStart3 = matcher.start(3);
            int iEnd3 = matcher.end(3);
            int iStart4 = matcher.start(4);
            int iEnd4 = matcher.end(4);
            int iStart5 = matcher.start(5);
            int iEnd5 = matcher.end(5);
            if (iStart2 >= 0 || iStart3 >= 0 || iStart4 >= 0 || iStart5 >= 0) {
                try {
                    int iLIZIZ = LIZIZ(iStart2, iEnd2, i, charSequence);
                    int iLIZIZ2 = LIZIZ(iStart3, iEnd3, i, charSequence);
                    int iLIZIZ3 = LIZIZ(iStart4, iEnd4, i, charSequence);
                    int iLIZIZ4 = LIZIZ(iStart5, iEnd5, i, charSequence);
                    long j = iLIZIZ3 * 7;
                    long j2 = (int) j;
                    if (j == j2) {
                        long j3 = iLIZIZ4 + j2;
                        int i2 = (int) j3;
                        if (j3 == i2) {
                            return LIZ(iLIZIZ, iLIZIZ2, i2);
                        }
                        throw new ArithmeticException();
                    }
                    throw new ArithmeticException();
                } catch (NumberFormatException e) {
                    throw new DateTimeParseException("Text cannot be parsed to a Period", charSequence, 0, e);
                }
            }
        }
        throw new DateTimeParseException("Text cannot be parsed to a Period", charSequence, 0);
    }

    public static Period between(LocalDate localDate, LocalDate localDate2) {
        return localDate.until((InterfaceC2375221Hrh) localDate2);
    }

    public static Period of(int i, int i2, int i3) {
        return LIZ(i, i2, i3);
    }

    public Period(int i, int i2, int i3) {
        this.years = i;
        this.months = i2;
        this.days = i3;
    }

    public static Period LIZ(int i, int i2, int i3) {
        if ((i | i2 | i3) == 0) {
            return ZERO;
        }
        return new Period(i, i2, i3);
    }

    public static int LIZIZ(int i, int i2, int i3, CharSequence charSequence) {
        if (i < 0 || i2 < 0) {
            return 0;
        }
        if (charSequence.charAt(i) == '+') {
            i++;
        }
        long j = Integer.parseInt(charSequence.subSequence(i, i2).toString(), 10) * i3;
        int i4 = (int) j;
        if (j == i4) {
            return i4;
        }
        try {
            throw new ArithmeticException();
        } catch (ArithmeticException e) {
            throw new DateTimeParseException("Text cannot be parsed to a Period", charSequence, 0, e);
        }
    }
}
