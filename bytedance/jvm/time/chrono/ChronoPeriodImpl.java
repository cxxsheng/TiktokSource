package bytedance.jvm.time.chrono;

import X.AbstractC2375471Hs6;
import X.C2375101HrV;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375281Hrn;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375381Hrx;
import X.InterfaceC2375401Hrz;
import X.InterfaceC2375501Hs9;
import bytedance.jvm.time.DateTimeException;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ChronoUnit;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
import bytedance.jvm.time.temporal.ValueRange;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes49.dex */
public final class ChronoPeriodImpl implements InterfaceC2375401Hrz, Serializable {
    public static final List<InterfaceC2375501Hs9> SUPPORTED_UNITS;
    public static final long serialVersionUID = 57387258289L;
    public final InterfaceC2375281Hrn chrono;
    public final int days;
    public final int months;
    public final int years;

    @Override // X.InterfaceC2375401Hrz
    public InterfaceC2375281Hrn getChronology() {
        return this.chrono;
    }

    @Override // X.InterfaceC2375381Hrx
    public List<InterfaceC2375501Hs9> getUnits() {
        return SUPPORTED_UNITS;
    }

    public InterfaceC2375401Hrz negated() {
        return multipliedBy(-1);
    }

    public Object writeReplace() {
        return new Ser((byte) 9, this);
    }

    public boolean isNegative() {
        if (this.years >= 0 && this.months >= 0 && this.days >= 0) {
            return false;
        }
        return true;
    }

    public boolean isZero() {
        if (this.years == 0 && this.months == 0 && this.days == 0) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.years + Integer.rotateLeft(this.months, 8)) + Integer.rotateLeft(this.days, 16)) ^ this.chrono.hashCode();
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

    public final long LIZ() {
        ValueRange valueRangeRange = this.chrono.range(ChronoField.MONTH_OF_YEAR);
        if (valueRangeRange.isFixed() && valueRangeRange.isIntValue()) {
            return (valueRangeRange.getMaximum() - valueRangeRange.getMinimum()) + 1;
        }
        return -1L;
    }

    public InterfaceC2375401Hrz normalized() {
        long jLIZ = LIZ();
        if (jLIZ > 0) {
            int i = this.years;
            int i2 = this.months;
            long j = (i * jLIZ) + i2;
            long j2 = j / jLIZ;
            int i3 = (int) (j % jLIZ);
            if (j2 == i && i3 == i2) {
                return this;
            }
            InterfaceC2375281Hrn interfaceC2375281Hrn = this.chrono;
            int i4 = (int) j2;
            if (j2 == i4) {
                return new ChronoPeriodImpl(interfaceC2375281Hrn, i4, i3, this.days);
            }
            throw new ArithmeticException();
        }
        return this;
    }

    public String toString() {
        if (isZero()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getChronology().toString());
            sb.append(" P0D");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getChronology().toString());
        sb2.append(" P");
        int i = this.years;
        if (i != 0) {
            sb2.append(i);
            sb2.append('Y');
        }
        int i2 = this.months;
        if (i2 != 0) {
            sb2.append(i2);
            sb2.append('M');
        }
        int i3 = this.days;
        if (i3 != 0) {
            sb2.append(i3);
            sb2.append('D');
        }
        return sb2.toString();
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static ChronoPeriodImpl readExternal(DataInput dataInput) {
        return new ChronoPeriodImpl(AbstractC2375471Hs6.of(dataInput.readUTF()), dataInput.readInt(), dataInput.readInt(), dataInput.readInt());
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeUTF(this.chrono.getId());
        dataOutput.writeInt(this.years);
        dataOutput.writeInt(this.months);
        dataOutput.writeInt(this.days);
    }

    public final void LIZJ(InterfaceC2375081HrT interfaceC2375081HrT) {
        Objects.requireNonNull(interfaceC2375081HrT, "temporal");
        InterfaceC2375281Hrn interfaceC2375281Hrn = (InterfaceC2375281Hrn) interfaceC2375081HrT.query(C2375101HrV.LIZIZ);
        if (interfaceC2375281Hrn != null && !this.chrono.equals(interfaceC2375281Hrn)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Chronology mismatch, expected: ");
            sb.append(this.chrono.getId());
            sb.append(", actual: ");
            sb.append(interfaceC2375281Hrn.getId());
            throw new DateTimeException(StringBuilderCache.release(sb));
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChronoPeriodImpl)) {
            return false;
        }
        ChronoPeriodImpl chronoPeriodImpl = (ChronoPeriodImpl) obj;
        if (this.years == chronoPeriodImpl.years && this.months == chronoPeriodImpl.months && this.days == chronoPeriodImpl.days && this.chrono.equals(chronoPeriodImpl.chrono)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2375381Hrx
    public long get(InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        int i;
        if (interfaceC2375501Hs9 == ChronoUnit.YEARS) {
            i = this.years;
        } else if (interfaceC2375501Hs9 == ChronoUnit.MONTHS) {
            i = this.months;
        } else if (interfaceC2375501Hs9 == ChronoUnit.DAYS) {
            i = this.days;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unsupported unit: ");
            sb.append(interfaceC2375501Hs9);
            throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
        }
        return i;
    }

    public final ChronoPeriodImpl LIZIZ(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        Objects.requireNonNull(interfaceC2375381Hrx, "amount");
        if (interfaceC2375381Hrx instanceof ChronoPeriodImpl) {
            ChronoPeriodImpl chronoPeriodImpl = (ChronoPeriodImpl) interfaceC2375381Hrx;
            if (this.chrono.equals(chronoPeriodImpl.getChronology())) {
                return chronoPeriodImpl;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Chronology mismatch, expected: ");
            sb.append(this.chrono.getId());
            sb.append(", actual: ");
            sb.append(chronoPeriodImpl.getChronology().getId());
            throw new ClassCastException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Unable to obtain ChronoPeriod from TemporalAmount: ");
        sb2.append(interfaceC2375381Hrx.getClass());
        throw new DateTimeException(StringBuilderCache.release(sb2));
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
            long jLIZ = LIZ();
            if (jLIZ > 0) {
                interfaceC2375371Hrw = interfaceC2375371Hrw.plus((this.years * jLIZ) + this.months, ChronoUnit.MONTHS);
            } else {
                int i2 = this.years;
                if (i2 != 0) {
                    interfaceC2375371Hrw = interfaceC2375371Hrw.plus(i2, ChronoUnit.YEARS);
                }
                interfaceC2375371Hrw = interfaceC2375371Hrw.plus(this.months, ChronoUnit.MONTHS);
            }
        }
        int i3 = this.days;
        if (i3 != 0) {
            return interfaceC2375371Hrw.plus(i3, ChronoUnit.DAYS);
        }
        return interfaceC2375371Hrw;
    }

    public InterfaceC2375401Hrz minus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        ChronoPeriodImpl chronoPeriodImplLIZIZ = LIZIZ(interfaceC2375381Hrx);
        InterfaceC2375281Hrn interfaceC2375281Hrn = this.chrono;
        long j = this.years - chronoPeriodImplLIZIZ.years;
        int i = (int) j;
        if (j == i) {
            long j2 = this.months - chronoPeriodImplLIZIZ.months;
            int i2 = (int) j2;
            if (j2 == i2) {
                long j3 = this.days - chronoPeriodImplLIZIZ.days;
                int i3 = (int) j3;
                if (j3 == i3) {
                    return new ChronoPeriodImpl(interfaceC2375281Hrn, i, i2, i3);
                }
                throw new ArithmeticException();
            }
            throw new ArithmeticException();
        }
        throw new ArithmeticException();
    }

    @Override // X.InterfaceC2375401Hrz
    public InterfaceC2375401Hrz multipliedBy(int i) {
        if (!isZero() && i != 1) {
            InterfaceC2375281Hrn interfaceC2375281Hrn = this.chrono;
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
                        return new ChronoPeriodImpl(interfaceC2375281Hrn, i2, i3, i4);
                    }
                    throw new ArithmeticException();
                }
                throw new ArithmeticException();
            }
            throw new ArithmeticException();
        }
        return this;
    }

    public InterfaceC2375401Hrz plus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        ChronoPeriodImpl chronoPeriodImplLIZIZ = LIZIZ(interfaceC2375381Hrx);
        InterfaceC2375281Hrn interfaceC2375281Hrn = this.chrono;
        long j = this.years + chronoPeriodImplLIZIZ.years;
        int i = (int) j;
        if (j == i) {
            long j2 = this.months + chronoPeriodImplLIZIZ.months;
            int i2 = (int) j2;
            if (j2 == i2) {
                long j3 = this.days + chronoPeriodImplLIZIZ.days;
                int i3 = (int) j3;
                if (j3 == i3) {
                    return new ChronoPeriodImpl(interfaceC2375281Hrn, i, i2, i3);
                }
                throw new ArithmeticException();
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
            long jLIZ = LIZ();
            if (jLIZ > 0) {
                interfaceC2375371Hrw = interfaceC2375371Hrw.minus((this.years * jLIZ) + this.months, ChronoUnit.MONTHS);
            } else {
                int i2 = this.years;
                if (i2 != 0) {
                    interfaceC2375371Hrw = interfaceC2375371Hrw.minus(i2, ChronoUnit.YEARS);
                }
                interfaceC2375371Hrw = interfaceC2375371Hrw.minus(this.months, ChronoUnit.MONTHS);
            }
        }
        int i3 = this.days;
        if (i3 != 0) {
            return interfaceC2375371Hrw.minus(i3, ChronoUnit.DAYS);
        }
        return interfaceC2375371Hrw;
    }

    public ChronoPeriodImpl(InterfaceC2375281Hrn interfaceC2375281Hrn, int i, int i2, int i3) {
        Objects.requireNonNull(interfaceC2375281Hrn, "chrono");
        this.chrono = interfaceC2375281Hrn;
        this.years = i;
        this.months = i2;
        this.days = i3;
    }
}
