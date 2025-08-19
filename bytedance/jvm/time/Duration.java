package bytedance.jvm.time;

import X.C2375351Hru;
import X.C2375361Hrv;
import X.C2375391Hry;
import X.C970680bG3;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375381Hrx;
import X.InterfaceC2375501Hs9;
import bytedance.jvm.time.format.DateTimeParseException;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ChronoUnit;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;

/* loaded from: classes49.dex */
public final class Duration implements InterfaceC2375381Hrx, Comparable<Duration>, Serializable {
    public static final long serialVersionUID = 3078945930695997490L;
    public final int nanos;
    public final long seconds;
    public static final Duration ZERO = new Duration(0, 0);
    public static final BigInteger BI_NANOS_PER_SECOND = BigInteger.valueOf(1000000000);

    public int getNano() {
        return this.nanos;
    }

    public long getSeconds() {
        return this.seconds;
    }

    @Override // X.InterfaceC2375381Hrx
    public List<InterfaceC2375501Hs9> getUnits() {
        return C2375361Hrv.LIZ;
    }

    public int toNanosPart() {
        return this.nanos;
    }

    public long toSeconds() {
        return this.seconds;
    }

    private Object writeReplace() {
        return new Ser((byte) 1, this);
    }

    public Duration negated() {
        return multipliedBy(-1L);
    }

    public long toDays() {
        return this.seconds / 86400;
    }

    public long toDaysPart() {
        return this.seconds / 86400;
    }

    public long toHours() {
        return this.seconds / 3600;
    }

    public int toMillisPart() {
        return this.nanos / 1000000;
    }

    public long toMinutes() {
        return this.seconds / 60;
    }

    public int toSecondsPart() {
        return (int) (this.seconds % 60);
    }

    public Duration abs() {
        if (isNegative()) {
            return negated();
        }
        return this;
    }

    public int hashCode() {
        long j = this.seconds;
        return ((int) (j ^ (j >>> 32))) + (this.nanos * 51);
    }

    public boolean isNegative() {
        if (this.seconds < 0) {
            return true;
        }
        return false;
    }

    public boolean isZero() {
        if ((this.seconds | this.nanos) == 0) {
            return true;
        }
        return false;
    }

    public int toHoursPart() {
        return (int) (toHours() % 24);
    }

    public int toMinutesPart() {
        return (int) (toMinutes() % 60);
    }

    public final BigDecimal LJFF() {
        return BigDecimal.valueOf(this.seconds).add(BigDecimal.valueOf(this.nanos, 9));
    }

    public long toMillis() {
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        long j2 = this.seconds;
        long j3 = this.nanos;
        if (j2 < 0) {
            j2++;
            j3 -= 1000000000;
        }
        long j4 = 1000;
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j2) + Long.numberOfLeadingZeros(~j2) + Long.numberOfLeadingZeros(j4) + Long.numberOfLeadingZeros(~j4);
        boolean z4 = false;
        if (iNumberOfLeadingZeros > 65) {
            j = j2 * j4;
        } else {
            if (iNumberOfLeadingZeros >= 64) {
                if (j2 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (j4 != Long.MIN_VALUE) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z | z2) {
                    long j5 = j2 * j4;
                    if (j2 == 0 || j5 / j2 == j4) {
                        j = j5;
                    }
                }
            }
            throw new ArithmeticException();
        }
        long j6 = j3 / 1000000;
        long j7 = j + j6;
        if ((j6 ^ j) < 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((j ^ j7) >= 0) {
            z4 = true;
        }
        if (z3 | z4) {
            return j7;
        }
        throw new ArithmeticException();
    }

    public long toNanos() {
        long j;
        boolean z;
        long j2 = this.seconds;
        long j3 = this.nanos;
        if (j2 < 0) {
            j2++;
            j3 -= 1000000000;
        }
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j2) + Long.numberOfLeadingZeros(~j2) + Long.numberOfLeadingZeros(1000000000L) + Long.numberOfLeadingZeros(-1000000001L);
        boolean z2 = false;
        if (iNumberOfLeadingZeros > 65) {
            j = j2 * 1000000000;
        } else {
            if (iNumberOfLeadingZeros >= 64) {
                long j4 = j2 * 1000000000;
                if (j2 == 0 || j4 / j2 == 1000000000) {
                    j = j4;
                }
            }
            throw new ArithmeticException();
        }
        long j5 = j + j3;
        if ((j3 ^ j) < 0) {
            z = true;
        } else {
            z = false;
        }
        if ((j ^ j5) >= 0) {
            z2 = true;
        }
        if (z | z2) {
            return j5;
        }
        throw new ArithmeticException();
    }

    public String toString() {
        if (this == ZERO) {
            return "PT0S";
        }
        long j = this.seconds;
        if (j < 0 && this.nanos > 0) {
            j++;
        }
        long j2 = j / 3600;
        int i = (int) ((j % 3600) / 60);
        int i2 = (int) (j % 60);
        StringBuilder sb = new StringBuilder(24);
        sb.append("PT");
        if (j2 != 0) {
            sb.append(j2);
            sb.append('H');
        }
        if (i != 0) {
            sb.append(i);
            sb.append('M');
        }
        if (i2 == 0 && this.nanos == 0 && sb.length() > 2) {
            return sb.toString();
        }
        if (this.seconds < 0 && this.nanos > 0 && i2 == 0) {
            sb.append("-0");
        } else {
            sb.append(i2);
        }
        if (this.nanos > 0) {
            int length = sb.length();
            if (this.seconds < 0) {
                sb.append(2000000000 - this.nanos);
            } else {
                sb.append(this.nanos + 1000000000);
            }
            while (sb.charAt(sb.length() - 1) == '0') {
                sb.setLength(sb.length() - 1);
            }
            sb.setCharAt(length, '.');
        }
        sb.append('S');
        return sb.toString();
    }

    public static Duration ofSeconds(long j) {
        return LIZIZ(0, j);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public Duration plusNanos(long j) {
        return LJ(0L, j);
    }

    public Duration plusSeconds(long j) {
        return LJ(j, 0L);
    }

    public Duration withSeconds(long j) {
        return LIZIZ(this.nanos, j);
    }

    public static Duration readExternal(DataInput dataInput) {
        return ofSeconds(dataInput.readLong(), dataInput.readInt());
    }

    public Duration plus(Duration duration) {
        return LJ(duration.getSeconds(), duration.getNano());
    }

    public Duration plusMillis(long j) {
        return LJ(j / 1000, (j % 1000) * 1000000);
    }

    public Duration withNanos(int i) {
        ChronoField.NANO_OF_SECOND.checkValidIntValue(i);
        return LIZIZ(i, this.seconds);
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeLong(this.seconds);
        dataOutput.writeInt(this.nanos);
    }

    public static Duration ofMillis(long j) {
        long j2 = j / 1000;
        int i = (int) (j % 1000);
        if (i < 0) {
            i += 1000;
            j2--;
        }
        return LIZIZ(i * 1000000, j2);
    }

    public static Duration ofNanos(long j) {
        long j2 = j / 1000000000;
        int i = (int) (j % 1000000000);
        if (i < 0) {
            i = (int) (i + 1000000000);
            j2--;
        }
        return LIZIZ(i, j2);
    }

    @Override // X.InterfaceC2375381Hrx
    public InterfaceC2375371Hrw addTo(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        long j = this.seconds;
        if (j != 0) {
            interfaceC2375371Hrw = interfaceC2375371Hrw.plus(j, ChronoUnit.SECONDS);
        }
        int i = this.nanos;
        if (i != 0) {
            return interfaceC2375371Hrw.plus(i, ChronoUnit.NANOS);
        }
        return interfaceC2375371Hrw;
    }

    @Override // java.lang.Comparable
    public int compareTo(Duration duration) {
        int iCompare = Long.compare(this.seconds, duration.seconds);
        if (iCompare != 0) {
            return iCompare;
        }
        return this.nanos - duration.nanos;
    }

    public long dividedBy(Duration duration) {
        Objects.requireNonNull(duration, "divisor");
        return LJFF().divideToIntegralValue(duration.LJFF()).longValueExact();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Duration)) {
            return false;
        }
        Duration duration = (Duration) obj;
        if (this.seconds == duration.seconds && this.nanos == duration.nanos) {
            return true;
        }
        return false;
    }

    public Duration minusDays(long j) {
        if (j == Long.MIN_VALUE) {
            return plusDays(Long.MAX_VALUE).plusDays(1L);
        }
        return plusDays(-j);
    }

    public Duration minusHours(long j) {
        if (j == Long.MIN_VALUE) {
            return plusHours(Long.MAX_VALUE).plusHours(1L);
        }
        return plusHours(-j);
    }

    public Duration minusMillis(long j) {
        if (j == Long.MIN_VALUE) {
            return plusMillis(Long.MAX_VALUE).plusMillis(1L);
        }
        return plusMillis(-j);
    }

    public Duration minusMinutes(long j) {
        if (j == Long.MIN_VALUE) {
            return plusMinutes(Long.MAX_VALUE).plusMinutes(1L);
        }
        return plusMinutes(-j);
    }

    public Duration minusNanos(long j) {
        if (j == Long.MIN_VALUE) {
            return plusNanos(Long.MAX_VALUE).plusNanos(1L);
        }
        return plusNanos(-j);
    }

    public Duration minusSeconds(long j) {
        if (j == Long.MIN_VALUE) {
            return plusSeconds(Long.MAX_VALUE).plusSeconds(1L);
        }
        return plusSeconds(-j);
    }

    @Override // X.InterfaceC2375381Hrx
    public InterfaceC2375371Hrw subtractFrom(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        long j = this.seconds;
        if (j != 0) {
            interfaceC2375371Hrw = interfaceC2375371Hrw.minus(j, ChronoUnit.SECONDS);
        }
        int i = this.nanos;
        if (i != 0) {
            return interfaceC2375371Hrw.minus(i, ChronoUnit.NANOS);
        }
        return interfaceC2375371Hrw;
    }

    public static Duration from(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        Objects.requireNonNull(interfaceC2375381Hrx, "amount");
        Duration durationPlus = ZERO;
        for (InterfaceC2375501Hs9 interfaceC2375501Hs9 : interfaceC2375381Hrx.getUnits()) {
            durationPlus = durationPlus.plus(interfaceC2375381Hrx.get(interfaceC2375501Hs9), interfaceC2375501Hs9);
        }
        return durationPlus;
    }

    public Duration dividedBy(long j) {
        if (j != 0) {
            if (j == 1) {
                return this;
            }
            return LIZJ(LJFF().divide(BigDecimal.valueOf(j), RoundingMode.DOWN));
        }
        throw new ArithmeticException("Cannot divide by zero");
    }

    @Override // X.InterfaceC2375381Hrx
    public long get(InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (interfaceC2375501Hs9 == ChronoUnit.SECONDS) {
            return this.seconds;
        }
        if (interfaceC2375501Hs9 == ChronoUnit.NANOS) {
            return this.nanos;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unsupported unit: ");
        sb.append(interfaceC2375501Hs9);
        throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
    }

    public Duration minus(Duration duration) {
        long seconds = duration.getSeconds();
        int nano = duration.getNano();
        if (seconds == Long.MIN_VALUE) {
            return LJ(Long.MAX_VALUE, -nano).LJ(1L, 0L);
        }
        return LJ(-seconds, -nano);
    }

    public Duration multipliedBy(long j) {
        if (j == 0) {
            return ZERO;
        }
        if (j == 1) {
            return this;
        }
        return LIZJ(LJFF().multiply(BigDecimal.valueOf(j)));
    }

    public static Duration LIZJ(BigDecimal bigDecimal) {
        BigInteger bigIntegerExact = bigDecimal.movePointRight(9).toBigIntegerExact();
        BigInteger[] bigIntegerArrDivideAndRemainder = bigIntegerExact.divideAndRemainder(BI_NANOS_PER_SECOND);
        if (bigIntegerArrDivideAndRemainder[0].bitLength() <= 63) {
            return ofSeconds(bigIntegerArrDivideAndRemainder[0].longValue(), bigIntegerArrDivideAndRemainder[1].intValue());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Exceeds capacity of Duration: ");
        sb.append(bigIntegerExact);
        throw new ArithmeticException(StringBuilderCache.release(sb));
    }

    public static Duration ofDays(long j) {
        boolean z;
        long j2;
        long j3 = 86400;
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j3) + Long.numberOfLeadingZeros(~j3);
        if (iNumberOfLeadingZeros > 65) {
            j2 = j * j3;
        } else {
            if (iNumberOfLeadingZeros >= 64) {
                boolean z2 = true;
                if (j >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (j3 == Long.MIN_VALUE) {
                    z2 = false;
                }
                if (z2 | z) {
                    long j4 = j * j3;
                    if (j == 0 || j4 / j == j3) {
                        j2 = j4;
                    }
                }
            }
            throw new ArithmeticException();
        }
        return LIZIZ(0, j2);
    }

    public static Duration ofHours(long j) {
        boolean z;
        long j2;
        long j3 = 3600;
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j3) + Long.numberOfLeadingZeros(~j3);
        if (iNumberOfLeadingZeros > 65) {
            j2 = j * j3;
        } else {
            if (iNumberOfLeadingZeros >= 64) {
                boolean z2 = true;
                if (j >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (j3 == Long.MIN_VALUE) {
                    z2 = false;
                }
                if (z2 | z) {
                    long j4 = j * j3;
                    if (j == 0 || j4 / j == j3) {
                        j2 = j4;
                    }
                }
            }
            throw new ArithmeticException();
        }
        return LIZIZ(0, j2);
    }

    public static Duration ofMinutes(long j) {
        boolean z;
        long j2;
        long j3 = 60;
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j3) + Long.numberOfLeadingZeros(~j3);
        if (iNumberOfLeadingZeros > 65) {
            j2 = j * j3;
        } else {
            if (iNumberOfLeadingZeros >= 64) {
                boolean z2 = true;
                if (j >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (j3 == Long.MIN_VALUE) {
                    z2 = false;
                }
                if (z2 | z) {
                    long j4 = j * j3;
                    if (j == 0 || j4 / j == j3) {
                        j2 = j4;
                    }
                }
            }
            throw new ArithmeticException();
        }
        return LIZIZ(0, j2);
    }

    public Duration plusDays(long j) {
        boolean z;
        long j2;
        long j3 = 86400;
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j3) + Long.numberOfLeadingZeros(~j3);
        if (iNumberOfLeadingZeros > 65) {
            j2 = j * j3;
        } else {
            if (iNumberOfLeadingZeros >= 64) {
                boolean z2 = true;
                if (j >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (j3 == Long.MIN_VALUE) {
                    z2 = false;
                }
                if (z2 | z) {
                    long j4 = j * j3;
                    if (j == 0 || j4 / j == j3) {
                        j2 = j4;
                    }
                }
            }
            throw new ArithmeticException();
        }
        return LJ(j2, 0L);
    }

    public Duration plusHours(long j) {
        boolean z;
        long j2;
        long j3 = 3600;
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j3) + Long.numberOfLeadingZeros(~j3);
        if (iNumberOfLeadingZeros > 65) {
            j2 = j * j3;
        } else {
            if (iNumberOfLeadingZeros >= 64) {
                boolean z2 = true;
                if (j >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (j3 == Long.MIN_VALUE) {
                    z2 = false;
                }
                if (z2 | z) {
                    long j4 = j * j3;
                    if (j == 0 || j4 / j == j3) {
                        j2 = j4;
                    }
                }
            }
            throw new ArithmeticException();
        }
        return LJ(j2, 0L);
    }

    public Duration plusMinutes(long j) {
        boolean z;
        long j2;
        long j3 = 60;
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j3) + Long.numberOfLeadingZeros(~j3);
        if (iNumberOfLeadingZeros > 65) {
            j2 = j * j3;
        } else {
            if (iNumberOfLeadingZeros >= 64) {
                boolean z2 = true;
                if (j >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (j3 == Long.MIN_VALUE) {
                    z2 = false;
                }
                if (z2 | z) {
                    long j4 = j * j3;
                    if (j == 0 || j4 / j == j3) {
                        j2 = j4;
                    }
                }
            }
            throw new ArithmeticException();
        }
        return LJ(j2, 0L);
    }

    public Duration truncatedTo(InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        Objects.requireNonNull(interfaceC2375501Hs9, "unit");
        if (interfaceC2375501Hs9 == ChronoUnit.SECONDS) {
            long j = this.seconds;
            if (j >= 0 || this.nanos == 0) {
                return new Duration(j, 0);
            }
        }
        if (interfaceC2375501Hs9 == ChronoUnit.NANOS) {
            return this;
        }
        Duration duration = interfaceC2375501Hs9.getDuration();
        if (duration.getSeconds() <= 86400) {
            long nanos = duration.toNanos();
            if (86400000000000L % nanos == 0) {
                long j2 = ((this.seconds % 86400) * 1000000000) + this.nanos;
                return plusNanos(((j2 / nanos) * nanos) - j2);
            }
            throw new UnsupportedTemporalTypeException("Unit must divide into a standard day without remainder");
        }
        throw new UnsupportedTemporalTypeException("Unit is too large to be used for truncation");
    }

    public static Duration parse(CharSequence charSequence) throws Throwable {
        boolean z;
        int i;
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i3;
        Objects.requireNonNull(charSequence, "text");
        Matcher matcher = C2375391Hry.LIZ.matcher(charSequence);
        if (matcher.matches()) {
            int iStart = matcher.start(3);
            int iEnd = matcher.end(3);
            boolean z7 = true;
            if (iStart < 0 || iEnd != iStart + 1 || charSequence.charAt(iStart) != 'T') {
                int iStart2 = matcher.start(1);
                int iEnd2 = matcher.end(1);
                if (iStart2 >= 0 && iEnd2 == iStart2 + 1 && charSequence.charAt(iStart2) == '-') {
                    z = true;
                } else {
                    z = false;
                }
                int iStart3 = matcher.start(2);
                int iEnd3 = matcher.end(2);
                int iStart4 = matcher.start(4);
                int iEnd4 = matcher.end(4);
                int iStart5 = matcher.start(5);
                int iEnd5 = matcher.end(5);
                int iStart6 = matcher.start(6);
                int iEnd6 = matcher.end(6);
                int iStart7 = matcher.start(7);
                int iEnd7 = matcher.end(7);
                if (iStart3 >= 0 || iStart4 >= 0 || iStart5 >= 0 || iStart6 >= 0) {
                    long jLIZLLL = LIZLLL(iStart3, iEnd3, 86400, charSequence, "days");
                    long jLIZLLL2 = LIZLLL(iStart4, iEnd4, 3600, charSequence, "hours");
                    long jLIZLLL3 = LIZLLL(iStart5, iEnd5, 60, charSequence, "minutes");
                    long jLIZLLL4 = LIZLLL(iStart6, iEnd6, 1, charSequence, "seconds");
                    if (iStart6 >= 0 && charSequence.charAt(iStart6) == '-') {
                        i = -1;
                    } else {
                        i = 1;
                    }
                    if (iStart7 >= 0 && iEnd7 >= 0 && (i3 = iEnd7 - iStart7) != 0) {
                        try {
                            int i4 = Integer.parseInt(charSequence.subSequence(iStart7, iEnd7).toString(), 10);
                            for (i3 = iEnd7 - iStart7; i3 < 9; i3++) {
                                i4 *= 10;
                            }
                            i2 = i4 * i;
                        } catch (ArithmeticException | NumberFormatException e) {
                            throw new DateTimeParseException("Text cannot be parsed to a Duration: fraction", charSequence, 0).initCause(e);
                        }
                    } else {
                        i2 = 0;
                    }
                    long j = jLIZLLL3 + jLIZLLL4;
                    if ((jLIZLLL4 ^ jLIZLLL3) < 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((jLIZLLL3 ^ j) >= 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    try {
                        if (z2 | z3) {
                            long j2 = jLIZLLL2 + j;
                            if ((j ^ jLIZLLL2) < 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if ((jLIZLLL2 ^ j2) >= 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z4 | z5) {
                                long j3 = jLIZLLL + j2;
                                if ((j2 ^ jLIZLLL) < 0) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if ((jLIZLLL ^ j3) < 0) {
                                    z7 = false;
                                }
                                if (z7 | z6) {
                                    if (z) {
                                        return ofSeconds(j3, i2).negated();
                                    }
                                    return ofSeconds(j3, i2);
                                }
                                throw new ArithmeticException();
                            }
                            throw new ArithmeticException();
                        }
                        throw new ArithmeticException();
                    } catch (ArithmeticException e2) {
                        throw new DateTimeParseException("Text cannot be parsed to a Duration: overflow", charSequence, 0).initCause(e2);
                    }
                }
            }
        }
        throw new DateTimeParseException("Text cannot be parsed to a Duration", charSequence, 0);
    }

    public Duration(long j, int i) {
        this.seconds = j;
        this.nanos = i;
    }

    public static Duration of(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        return ZERO.plus(j, interfaceC2375501Hs9);
    }

    public static Duration LIZIZ(int i, long j) {
        if ((i | j) == 0) {
            return ZERO;
        }
        return new Duration(j, i);
    }

    public Duration minus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (j == Long.MIN_VALUE) {
            return plus(Long.MAX_VALUE, interfaceC2375501Hs9).plus(1L, interfaceC2375501Hs9);
        }
        return plus(-j, interfaceC2375501Hs9);
    }

    public static Duration between(InterfaceC2375371Hrw interfaceC2375371Hrw, InterfaceC2375371Hrw interfaceC2375371Hrw2) {
        try {
            return ofNanos(interfaceC2375371Hrw.until(interfaceC2375371Hrw2, ChronoUnit.NANOS));
        } catch (DateTimeException | ArithmeticException unused) {
            long jUntil = interfaceC2375371Hrw.until(interfaceC2375371Hrw2, ChronoUnit.SECONDS);
            long j = 0;
            try {
                ChronoField chronoField = ChronoField.NANO_OF_SECOND;
                long j2 = interfaceC2375371Hrw2.getLong(chronoField) - interfaceC2375371Hrw.getLong(chronoField);
                if (jUntil > 0) {
                    if (j2 < 0) {
                        jUntil++;
                    }
                } else if (jUntil < 0 && j2 > 0) {
                    jUntil--;
                }
                j = j2;
            } catch (DateTimeException unused2) {
            }
            return ofSeconds(jUntil, j);
        }
    }

    public static Duration ofSeconds(long j, long j2) {
        boolean z;
        long j3 = j2 / 1000000000;
        long j4 = 0;
        if (j2 - (1000000000 * j3) != 0 && (((j2 ^ 1000000000) >> 63) | 1) < 0) {
            j3--;
        }
        long j5 = j + j3;
        boolean z2 = true;
        if ((j3 ^ j) < 0) {
            z = true;
        } else {
            z = false;
        }
        if ((j ^ j5) < 0) {
            z2 = false;
        }
        if (z | z2) {
            long j6 = j2 % 1000000000;
            if (j6 != 0) {
                if ((((j2 ^ 1000000000) >> 63) | 1) <= 0) {
                    j6 += 1000000000;
                }
                j4 = j6;
            }
            return LIZIZ((int) j4, j5);
        }
        throw new ArithmeticException();
    }

    public final Duration LJ(long j, long j2) {
        boolean z;
        boolean z2;
        boolean z3;
        if ((j | j2) == 0) {
            return this;
        }
        long j3 = this.seconds;
        long j4 = j3 + j;
        boolean z4 = false;
        if ((j ^ j3) < 0) {
            z = true;
        } else {
            z = false;
        }
        if ((j3 ^ j4) >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z | z2) {
            long j5 = j2 / 1000000000;
            long j6 = j4 + j5;
            if ((j5 ^ j4) < 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((j4 ^ j6) >= 0) {
                z4 = true;
            }
            if (z3 | z4) {
                return ofSeconds(j6, this.nanos + (j2 % 1000000000));
            }
            throw new ArithmeticException();
        }
        throw new ArithmeticException();
    }

    public Duration plus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        boolean z;
        long j2;
        boolean z2;
        long j3;
        Objects.requireNonNull(interfaceC2375501Hs9, "unit");
        boolean z3 = false;
        if (interfaceC2375501Hs9 == ChronoUnit.DAYS) {
            long j4 = 86400;
            int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j4) + Long.numberOfLeadingZeros(~j4);
            if (iNumberOfLeadingZeros > 65) {
                j3 = j * j4;
            } else {
                if (iNumberOfLeadingZeros >= 64) {
                    if (j >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j4 != Long.MIN_VALUE) {
                        z3 = true;
                    }
                    if (z3 | z2) {
                        long j5 = j * j4;
                        if (j == 0 || j5 / j == j4) {
                            j3 = j5;
                        }
                    }
                }
                throw new ArithmeticException();
            }
            return LJ(j3, 0L);
        }
        if (!interfaceC2375501Hs9.isDurationEstimated()) {
            if (j == 0) {
                return this;
            }
            if (interfaceC2375501Hs9 instanceof ChronoUnit) {
                int i = C2375351Hru.LIZ[((ChronoUnit) interfaceC2375501Hs9).ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                long j6 = interfaceC2375501Hs9.getDuration().seconds;
                                int iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(j6) + Long.numberOfLeadingZeros(~j6) + Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j);
                                if (iNumberOfLeadingZeros2 > 65) {
                                    j2 = j6 * j;
                                } else {
                                    if (iNumberOfLeadingZeros2 >= 64) {
                                        if (j6 >= 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (j != Long.MIN_VALUE) {
                                            z3 = true;
                                        }
                                        if (z3 | z) {
                                            long j7 = j6 * j;
                                            if (j6 == 0 || j7 / j6 == j) {
                                                j2 = j7;
                                            }
                                        }
                                    }
                                    throw new ArithmeticException();
                                }
                                return plusSeconds(j2);
                            }
                            return plusSeconds(j);
                        }
                        return plusMillis(j);
                    }
                    return plusSeconds((j / 1000000000) * 1000).plusNanos((j % 1000000000) * 1000);
                }
                return plusNanos(j);
            }
            return plusSeconds(interfaceC2375501Hs9.getDuration().multipliedBy(j).getSeconds()).plusNanos(r3.getNano());
        }
        throw new UnsupportedTemporalTypeException("Unit must not have an estimated duration");
    }

    public static long LIZLLL(int i, int i2, int i3, CharSequence charSequence, String str) throws Throwable {
        if (i >= 0 && i2 >= 0) {
            try {
                return C970680bG3.LIZ(i3, Long.parseLong(charSequence.subSequence(i, i2).toString(), 10));
            } catch (ArithmeticException | NumberFormatException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Text cannot be parsed to a Duration: ");
                sb.append(str);
                throw new DateTimeParseException(StringBuilderCache.release(sb), charSequence, 0).initCause(e);
            }
        }
        return 0L;
    }
}
