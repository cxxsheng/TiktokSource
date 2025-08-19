package bytedance.jvm.time;

import X.C2374961HrH;
import X.C2375101HrV;
import X.C2375201Hrf;
import X.C2375311Hrq;
import X.InterfaceC2374941HrF;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375381Hrx;
import X.InterfaceC2375501Hs9;
import X.InterfaceC2375531HsC;
import bytedance.jvm.time.Instant;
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
import java.util.Objects;

/* loaded from: classes49.dex */
public final class Instant implements InterfaceC2375371Hrw, InterfaceC2375531HsC, Comparable<Instant>, Serializable {
    public static final long serialVersionUID = -665713676816604388L;
    public final int nanos;
    public final long seconds;
    public static final Instant EPOCH = new Instant(0, 0);
    public static final Instant MIN = ofEpochSecond(-31557014167219200L, 0);
    public static final Instant MAX = ofEpochSecond(31556889864403199L, 999999999);

    public long getEpochSecond() {
        return this.seconds;
    }

    public int getNano() {
        return this.nanos;
    }

    private Object writeReplace() {
        return new Ser((byte) 2, this);
    }

    public String toString() {
        return C2374961HrH.LJIILIIL.LIZ(this);
    }

    public int hashCode() {
        long j = this.seconds;
        return ((int) (j ^ (j >>> 32))) + (this.nanos * 51);
    }

    public static Instant now() {
        return Clock.systemUTC().instant();
    }

    public long toEpochMilli() {
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        long j2;
        boolean z7;
        boolean z8;
        long j3 = this.seconds;
        if (j3 < 0 && this.nanos > 0) {
            long j4 = j3 + 1;
            long j5 = 1000;
            int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j4) + Long.numberOfLeadingZeros(~j4) + Long.numberOfLeadingZeros(j5) + Long.numberOfLeadingZeros(~j5);
            if (iNumberOfLeadingZeros > 65) {
                j2 = j4 * j5;
            } else {
                if (iNumberOfLeadingZeros >= 64) {
                    if (j4 >= 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (j5 != Long.MIN_VALUE) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6 | z5) {
                        long j6 = j4 * j5;
                        if (j4 == 0 || j6 / j4 == j5) {
                            j2 = j6;
                        }
                    }
                }
                throw new ArithmeticException();
            }
            long j7 = (this.nanos / 1000000) - 1000;
            long j8 = j2 + j7;
            if ((j7 ^ j2) < 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            if ((j2 ^ j8) >= 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (z7 | z8) {
                return j8;
            }
            throw new ArithmeticException();
        }
        long j9 = 1000;
        int iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(j3) + Long.numberOfLeadingZeros(~j3) + Long.numberOfLeadingZeros(j9) + Long.numberOfLeadingZeros(~j9);
        if (iNumberOfLeadingZeros2 > 65) {
            j = j3 * j9;
        } else {
            if (iNumberOfLeadingZeros2 >= 64) {
                if (j3 >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (j9 != Long.MIN_VALUE) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 | z) {
                    long j10 = j3 * j9;
                    if (j3 == 0 || j10 / j3 == j9) {
                        j = j10;
                    }
                }
            }
            throw new ArithmeticException();
        }
        long j11 = this.nanos / 1000000;
        long j12 = j + j11;
        if ((j11 ^ j) < 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((j ^ j12) >= 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z3 | z4) {
            return j12;
        }
        throw new ArithmeticException();
    }

    public static Instant ofEpochSecond(long j) {
        return LIZIZ(0, j);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public OffsetDateTime atOffset(ZoneOffset zoneOffset) {
        return OffsetDateTime.ofInstant(this, zoneOffset);
    }

    public ZonedDateTime atZone(ZoneId zoneId) {
        return ZonedDateTime.ofInstant(this, zoneId);
    }

    public Instant plusNanos(long j) {
        return LIZLLL(0L, j);
    }

    public Instant plusSeconds(long j) {
        return LIZLLL(j, 0L);
    }

    @Override // X.InterfaceC2375081HrT
    public ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        return C2375201Hrf.LIZJ(this, interfaceC2375211Hrg);
    }

    public static Instant now(Clock clock) {
        Objects.requireNonNull(clock, "clock");
        return clock.instant();
    }

    public static Instant parse(CharSequence charSequence) {
        return (Instant) C2374961HrH.LJIILIIL.LIZIZ(charSequence, new InterfaceC2374941HrF() { // from class: X.1HsA
            @Override // X.InterfaceC2374941HrF
            public final Object LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
                return Instant.from(interfaceC2375081HrT);
            }
        });
    }

    public static Instant readExternal(DataInput dataInput) {
        return ofEpochSecond(dataInput.readLong(), dataInput.readInt());
    }

    public boolean isAfter(Instant instant) {
        if (compareTo(instant) > 0) {
            return true;
        }
        return false;
    }

    public boolean isBefore(Instant instant) {
        if (compareTo(instant) < 0) {
            return true;
        }
        return false;
    }

    public Instant plusMillis(long j) {
        return LIZLLL(j / 1000, (j % 1000) * 1000000);
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeLong(this.seconds);
        dataOutput.writeInt(this.nanos);
    }

    @Override // X.InterfaceC2375531HsC
    public InterfaceC2375371Hrw adjustInto(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        return interfaceC2375371Hrw.with(ChronoField.INSTANT_SECONDS, this.seconds).with(ChronoField.NANO_OF_SECOND, this.nanos);
    }

    @Override // java.lang.Comparable
    public int compareTo(Instant instant) {
        int iCompare = Long.compare(this.seconds, instant.seconds);
        if (iCompare != 0) {
            return iCompare;
        }
        return this.nanos - instant.nanos;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Instant)) {
            return false;
        }
        Instant instant = (Instant) obj;
        if (this.seconds == instant.seconds && this.nanos == instant.nanos) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2375371Hrw
    public boolean isSupported(InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            if (interfaceC2375501Hs9.isTimeBased() || interfaceC2375501Hs9 == ChronoUnit.DAYS) {
                return true;
            }
            return false;
        }
        if (interfaceC2375501Hs9 != null && interfaceC2375501Hs9.isSupportedBy(this)) {
            return true;
        }
        return false;
    }

    public Instant minusMillis(long j) {
        if (j == Long.MIN_VALUE) {
            return plusMillis(Long.MAX_VALUE).plusMillis(1L);
        }
        return plusMillis(-j);
    }

    public Instant minusNanos(long j) {
        if (j == Long.MIN_VALUE) {
            return plusNanos(Long.MAX_VALUE).plusNanos(1L);
        }
        return plusNanos(-j);
    }

    public Instant minusSeconds(long j) {
        if (j == Long.MIN_VALUE) {
            return plusSeconds(Long.MAX_VALUE).plusSeconds(1L);
        }
        return plusSeconds(-j);
    }

    public Instant plus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return (Instant) interfaceC2375381Hrx.addTo(this);
    }

    @Override // X.InterfaceC2375371Hrw
    public Instant with(InterfaceC2375531HsC interfaceC2375531HsC) {
        return (Instant) interfaceC2375531HsC.adjustInto(this);
    }

    public static Instant ofEpochMilli(long j) {
        long j2 = 1000;
        long j3 = j / j2;
        long j4 = 0;
        if (j - (j2 * j3) != 0 && (((j ^ j2) >> 63) | 1) < 0) {
            j3--;
        }
        long j5 = j % j2;
        if (j5 != 0) {
            if ((((j ^ j2) >> 63) | 1) <= 0) {
                j5 += j2;
            }
            j4 = j5;
        }
        return LIZIZ(((int) j4) * 1000000, j3);
    }

    public final long LJ(Instant instant) {
        boolean z;
        long j = instant.seconds;
        long j2 = this.seconds;
        long j3 = j - j2;
        boolean z2 = true;
        if ((j2 ^ j) >= 0) {
            z = true;
        } else {
            z = false;
        }
        if ((j ^ j3) < 0) {
            z2 = false;
        }
        if (z | z2) {
            long j4 = instant.nanos - this.nanos;
            if (j3 > 0) {
                if (j4 < 0) {
                    return j3 - 1;
                }
                return j3;
            }
            if (j3 >= 0 || j4 <= 0) {
                return j3;
            }
            return j3 + 1;
        }
        throw new ArithmeticException();
    }

    @Override // X.InterfaceC2375081HrT
    public boolean isSupported(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (interfaceC2375211Hrg == ChronoField.INSTANT_SECONDS || interfaceC2375211Hrg == ChronoField.NANO_OF_SECOND || interfaceC2375211Hrg == ChronoField.MICRO_OF_SECOND || interfaceC2375211Hrg == ChronoField.MILLI_OF_SECOND) {
                return true;
            }
            return false;
        }
        if (interfaceC2375211Hrg != null && interfaceC2375211Hrg.isSupportedBy(this)) {
            return true;
        }
        return false;
    }

    public Instant minus(InterfaceC2375381Hrx interfaceC2375381Hrx) {
        return (Instant) interfaceC2375381Hrx.subtractFrom(this);
    }

    @Override // X.InterfaceC2375081HrT
    public <R> R query(InterfaceC2374941HrF<R> interfaceC2374941HrF) {
        if (interfaceC2374941HrF == C2375101HrV.LIZJ) {
            return (R) ChronoUnit.NANOS;
        }
        if (interfaceC2374941HrF != C2375101HrV.LIZIZ && interfaceC2374941HrF != C2375101HrV.LIZ && interfaceC2374941HrF != C2375101HrV.LJ && interfaceC2374941HrF != C2375101HrV.LIZLLL && interfaceC2374941HrF != C2375101HrV.LJFF && interfaceC2374941HrF != C2375101HrV.LJI) {
            return interfaceC2374941HrF.LIZ(this);
        }
        return null;
    }

    public static Instant from(InterfaceC2375081HrT interfaceC2375081HrT) {
        if (interfaceC2375081HrT instanceof Instant) {
            return (Instant) interfaceC2375081HrT;
        }
        Objects.requireNonNull(interfaceC2375081HrT, "temporal");
        try {
            return ofEpochSecond(interfaceC2375081HrT.getLong(ChronoField.INSTANT_SECONDS), interfaceC2375081HrT.get(ChronoField.NANO_OF_SECOND));
        } catch (DateTimeException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unable to obtain Instant from TemporalAccessor: ");
            sb.append(interfaceC2375081HrT);
            sb.append(" of type ");
            sb.append(interfaceC2375081HrT.getClass().getName());
            throw new DateTimeException(StringBuilderCache.release(sb), e);
        }
    }

    public final long LIZJ(Instant instant) {
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        long j2 = instant.seconds;
        long j3 = this.seconds;
        long j4 = j2 - j3;
        boolean z4 = false;
        if ((j3 ^ j2) >= 0) {
            z = true;
        } else {
            z = false;
        }
        if ((j2 ^ j4) >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 | z) {
            int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j4) + Long.numberOfLeadingZeros(~j4) + Long.numberOfLeadingZeros(1000000000L) + Long.numberOfLeadingZeros(-1000000001L);
            if (iNumberOfLeadingZeros > 65) {
                j = j4 * 1000000000;
            } else {
                if (iNumberOfLeadingZeros >= 64) {
                    long j5 = j4 * 1000000000;
                    if (j4 == 0 || j5 / j4 == 1000000000) {
                        j = j5;
                    }
                }
                throw new ArithmeticException();
            }
            long j6 = instant.nanos - this.nanos;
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
        throw new ArithmeticException();
    }

    @Override // X.InterfaceC2375081HrT
    public int get(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            int i = C2375311Hrq.LIZ[((ChronoField) interfaceC2375211Hrg).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            ChronoField.INSTANT_SECONDS.checkValidIntValue(this.seconds);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unsupported field: ");
                        sb.append(interfaceC2375211Hrg);
                        throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
                    }
                    return this.nanos / 1000000;
                }
                return this.nanos / 1000;
            }
            return this.nanos;
        }
        return range(interfaceC2375211Hrg).checkValidIntValue(interfaceC2375211Hrg.getFrom(this), interfaceC2375211Hrg);
    }

    @Override // X.InterfaceC2375081HrT
    public long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        int i;
        if (interfaceC2375211Hrg instanceof ChronoField) {
            int i2 = C2375311Hrq.LIZ[((ChronoField) interfaceC2375211Hrg).ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            return this.seconds;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unsupported field: ");
                        sb.append(interfaceC2375211Hrg);
                        throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
                    }
                    i = this.nanos / 1000000;
                } else {
                    i = this.nanos / 1000;
                }
            } else {
                i = this.nanos;
            }
            return i;
        }
        return interfaceC2375211Hrg.getFrom(this);
    }

    public Instant truncatedTo(InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (interfaceC2375501Hs9 == ChronoUnit.NANOS) {
            return this;
        }
        Duration duration = interfaceC2375501Hs9.getDuration();
        if (duration.getSeconds() <= 86400) {
            long nanos = duration.toNanos();
            if (86400000000000L % nanos == 0) {
                long j = ((this.seconds % 86400) * 1000000000) + this.nanos;
                long j2 = j / nanos;
                if (j - (nanos * j2) != 0 && (((j ^ nanos) >> 63) | 1) < 0) {
                    j2--;
                }
                Long.signum(j2);
                return plusNanos((j2 * nanos) - j);
            }
            throw new UnsupportedTemporalTypeException("Unit must divide into a standard day without remainder");
        }
        throw new UnsupportedTemporalTypeException("Unit is too large to be used for truncation");
    }

    public Instant(long j, int i) {
        this.seconds = j;
        this.nanos = i;
    }

    @Override // X.InterfaceC2375371Hrw
    public Instant minus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        if (j == Long.MIN_VALUE) {
            return plus(Long.MAX_VALUE, interfaceC2375501Hs9).plus(1L, interfaceC2375501Hs9);
        }
        return plus(-j, interfaceC2375501Hs9);
    }

    public static Instant LIZIZ(int i, long j) {
        if ((i | j) == 0) {
            return EPOCH;
        }
        if (j >= -31557014167219200L && j <= 31556889864403199L) {
            return new Instant(j, i);
        }
        throw new DateTimeException("Instant exceeds minimum or maximum instant");
    }

    public static Instant ofEpochSecond(long j, long j2) {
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

    public final Instant LIZLLL(long j, long j2) {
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
                return ofEpochSecond(j6, this.nanos + (j2 % 1000000000));
            }
            throw new ArithmeticException();
        }
        throw new ArithmeticException();
    }

    @Override // X.InterfaceC2375371Hrw
    public Instant with(InterfaceC2375211Hrg interfaceC2375211Hrg, long j) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) interfaceC2375211Hrg;
            chronoField.checkValidValue(j);
            int i = C2375311Hrq.LIZ[chronoField.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            if (j != this.seconds) {
                                return LIZIZ(this.nanos, j);
                            }
                            return this;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unsupported field: ");
                        sb.append(interfaceC2375211Hrg);
                        throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
                    }
                    int i2 = ((int) j) * 1000000;
                    if (i2 != this.nanos) {
                        return LIZIZ(i2, this.seconds);
                    }
                    return this;
                }
                int i3 = ((int) j) * 1000;
                if (i3 != this.nanos) {
                    return LIZIZ(i3, this.seconds);
                }
                return this;
            }
            if (j != this.nanos) {
                return LIZIZ((int) j, this.seconds);
            }
            return this;
        }
        return (Instant) interfaceC2375211Hrg.adjustInto(this, j);
    }

    @Override // X.InterfaceC2375371Hrw
    public long until(InterfaceC2375371Hrw interfaceC2375371Hrw, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        boolean z;
        Instant instantFrom = from(interfaceC2375371Hrw);
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            switch (C2375311Hrq.LIZIZ[((ChronoUnit) interfaceC2375501Hs9).ordinal()]) {
                case 1:
                    return LIZJ(instantFrom);
                case 2:
                    return LIZJ(instantFrom) / 1000;
                case 3:
                    long epochMilli = instantFrom.toEpochMilli();
                    long epochMilli2 = toEpochMilli();
                    long j = epochMilli - epochMilli2;
                    boolean z2 = true;
                    if ((epochMilli2 ^ epochMilli) >= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ((epochMilli ^ j) < 0) {
                        z2 = false;
                    }
                    if (z | z2) {
                        return j;
                    }
                    throw new ArithmeticException();
                case 4:
                    return LJ(instantFrom);
                case 5:
                    return LJ(instantFrom) / 60;
                case 6:
                    return LJ(instantFrom) / 3600;
                case 7:
                    return LJ(instantFrom) / 43200;
                case 8:
                    return LJ(instantFrom) / 86400;
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported unit: ");
                    sb.append(interfaceC2375501Hs9);
                    throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
            }
        }
        return interfaceC2375501Hs9.between(this, instantFrom);
    }

    @Override // X.InterfaceC2375371Hrw
    public Instant plus(long j, InterfaceC2375501Hs9 interfaceC2375501Hs9) {
        boolean z;
        long j2;
        boolean z2;
        long j3;
        boolean z3;
        long j4;
        boolean z4;
        long j5;
        if (interfaceC2375501Hs9 instanceof ChronoUnit) {
            boolean z5 = false;
            switch (C2375311Hrq.LIZIZ[((ChronoUnit) interfaceC2375501Hs9).ordinal()]) {
                case 1:
                    return plusNanos(j);
                case 2:
                    return LIZLLL(j / 1000000, (j % 1000000) * 1000);
                case 3:
                    return plusMillis(j);
                case 4:
                    return plusSeconds(j);
                case 5:
                    long j6 = 60;
                    int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j6) + Long.numberOfLeadingZeros(~j6);
                    if (iNumberOfLeadingZeros > 65) {
                        j2 = j * j6;
                    } else {
                        if (iNumberOfLeadingZeros >= 64) {
                            if (j >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (j6 != Long.MIN_VALUE) {
                                z5 = true;
                            }
                            if (z5 | z) {
                                long j7 = j * j6;
                                if (j == 0 || j7 / j == j6) {
                                    j2 = j7;
                                }
                            }
                        }
                        throw new ArithmeticException();
                    }
                    return plusSeconds(j2);
                case 6:
                    long j8 = 3600;
                    int iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j8) + Long.numberOfLeadingZeros(~j8);
                    if (iNumberOfLeadingZeros2 > 65) {
                        j3 = j * j8;
                    } else {
                        if (iNumberOfLeadingZeros2 >= 64) {
                            if (j >= 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (j8 != Long.MIN_VALUE) {
                                z5 = true;
                            }
                            if (z5 | z2) {
                                long j9 = j * j8;
                                if (j == 0 || j9 / j == j8) {
                                    j3 = j9;
                                }
                            }
                        }
                        throw new ArithmeticException();
                    }
                    return plusSeconds(j3);
                case 7:
                    long j10 = 43200;
                    int iNumberOfLeadingZeros3 = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j10) + Long.numberOfLeadingZeros(~j10);
                    if (iNumberOfLeadingZeros3 > 65) {
                        j4 = j * j10;
                    } else {
                        if (iNumberOfLeadingZeros3 >= 64) {
                            if (j >= 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (j10 != Long.MIN_VALUE) {
                                z5 = true;
                            }
                            if (z5 | z3) {
                                long j11 = j * j10;
                                if (j == 0 || j11 / j == j10) {
                                    j4 = j11;
                                }
                            }
                        }
                        throw new ArithmeticException();
                    }
                    return plusSeconds(j4);
                case 8:
                    long j12 = 86400;
                    int iNumberOfLeadingZeros4 = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j12) + Long.numberOfLeadingZeros(~j12);
                    if (iNumberOfLeadingZeros4 > 65) {
                        j5 = j * j12;
                    } else {
                        if (iNumberOfLeadingZeros4 >= 64) {
                            if (j >= 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (j12 != Long.MIN_VALUE) {
                                z5 = true;
                            }
                            if (z5 | z4) {
                                long j13 = j * j12;
                                if (j == 0 || j13 / j == j12) {
                                    j5 = j13;
                                }
                            }
                        }
                        throw new ArithmeticException();
                    }
                    return plusSeconds(j5);
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported unit: ");
                    sb.append(interfaceC2375501Hs9);
                    throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
            }
        }
        return (Instant) interfaceC2375501Hs9.addTo(this, j);
    }
}
