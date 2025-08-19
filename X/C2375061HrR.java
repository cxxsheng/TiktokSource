package X;

import bytedance.jvm.time.DateTimeException;
import bytedance.jvm.time.Instant;
import bytedance.jvm.time.LocalDate;
import bytedance.jvm.time.LocalTime;
import bytedance.jvm.time.Period;
import bytedance.jvm.time.ZoneId;
import bytedance.jvm.time.ZoneOffset;
import bytedance.jvm.time.format.ResolverStyle;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
import bytedance.jvm.time.temporal.ValueRange;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.1HrR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2375061HrR implements InterfaceC2375081HrT {
    public ZoneId b;
    public InterfaceC2375281Hrn c;
    public boolean d;
    public ResolverStyle e;
    public InterfaceC2375221Hrh f;
    public LocalTime g;
    public final Map<InterfaceC2375211Hrg, Long> a = new HashMap();
    public Period h = Period.ZERO;

    @Override // X.InterfaceC2375081HrT
    public final /* synthetic */ int get(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        return C2375201Hrf.LIZ(this, interfaceC2375211Hrg);
    }

    @Override // X.InterfaceC2375081HrT
    public final /* synthetic */ ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        return C2375201Hrf.LIZJ(this, interfaceC2375211Hrg);
    }

    public final void LIZIZ() {
        if (((HashMap) this.a).containsKey(ChronoField.INSTANT_SECONDS)) {
            ZoneId zoneId = this.b;
            if (zoneId != null) {
                LIZJ(zoneId);
                return;
            }
            Long l = (Long) ((HashMap) this.a).get(ChronoField.OFFSET_SECONDS);
            if (l == null) {
                return;
            }
            LIZJ(ZoneOffset.ofTotalSeconds(l.intValue()));
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append(this.a);
        sb.append(',');
        sb.append(this.c);
        if (this.b != null) {
            sb.append(',');
            sb.append(this.b);
        }
        if (this.f != null || this.g != null) {
            sb.append(" resolved to ");
            InterfaceC2375221Hrh interfaceC2375221Hrh = this.f;
            if (interfaceC2375221Hrh != null) {
                sb.append(interfaceC2375221Hrh);
                if (this.g != null) {
                    sb.append('T');
                    sb.append(this.g);
                }
            } else {
                sb.append(this.g);
            }
        }
        return sb.toString();
    }

    public final void LJ() {
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        Map<InterfaceC2375211Hrg, Long> map = this.a;
        ChronoField chronoField = ChronoField.CLOCK_HOUR_OF_DAY;
        if (((HashMap) map).containsKey(chronoField)) {
            long jLongValue = ((Long) ((HashMap) this.a).remove(chronoField)).longValue();
            ResolverStyle resolverStyle = this.e;
            if (resolverStyle == ResolverStyle.STRICT || (resolverStyle == ResolverStyle.SMART && jLongValue != 0)) {
                chronoField.checkValidValue(jLongValue);
            }
            ChronoField chronoField2 = ChronoField.HOUR_OF_DAY;
            if (jLongValue == 24) {
                jLongValue = 0;
            }
            LJII(chronoField, chronoField2, Long.valueOf(jLongValue));
        }
        Map<InterfaceC2375211Hrg, Long> map2 = this.a;
        ChronoField chronoField3 = ChronoField.CLOCK_HOUR_OF_AMPM;
        if (((HashMap) map2).containsKey(chronoField3)) {
            long jLongValue2 = ((Long) ((HashMap) this.a).remove(chronoField3)).longValue();
            ResolverStyle resolverStyle2 = this.e;
            if (resolverStyle2 == ResolverStyle.STRICT || (resolverStyle2 == ResolverStyle.SMART && jLongValue2 != 0)) {
                chronoField3.checkValidValue(jLongValue2);
            }
            ChronoField chronoField4 = ChronoField.HOUR_OF_AMPM;
            if (jLongValue2 == 12) {
                jLongValue2 = 0;
            }
            LJII(chronoField3, chronoField4, Long.valueOf(jLongValue2));
        }
        Map<InterfaceC2375211Hrg, Long> map3 = this.a;
        ChronoField chronoField5 = ChronoField.AMPM_OF_DAY;
        if (((HashMap) map3).containsKey(chronoField5)) {
            Map<InterfaceC2375211Hrg, Long> map4 = this.a;
            ChronoField chronoField6 = ChronoField.HOUR_OF_AMPM;
            if (((HashMap) map4).containsKey(chronoField6)) {
                long jLongValue3 = ((Long) ((HashMap) this.a).remove(chronoField5)).longValue();
                long jLongValue4 = ((Long) ((HashMap) this.a).remove(chronoField6)).longValue();
                if (this.e == ResolverStyle.LENIENT) {
                    ChronoField chronoField7 = ChronoField.HOUR_OF_DAY;
                    long j2 = 12;
                    int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(jLongValue3) + Long.numberOfLeadingZeros(~jLongValue3) + Long.numberOfLeadingZeros(j2) + Long.numberOfLeadingZeros(~j2);
                    boolean z4 = false;
                    if (iNumberOfLeadingZeros > 65) {
                        j = jLongValue3 * j2;
                    } else {
                        if (iNumberOfLeadingZeros >= 64) {
                            if (jLongValue3 >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (j2 != Long.MIN_VALUE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z | z2) {
                                long j3 = jLongValue3 * j2;
                                if (jLongValue3 == 0 || j3 / jLongValue3 == j2) {
                                    j = j3;
                                }
                            }
                        }
                        throw new ArithmeticException();
                    }
                    long j4 = j + jLongValue4;
                    if ((jLongValue4 ^ j) < 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((j ^ j4) >= 0) {
                        z4 = true;
                    }
                    if (z3 | z4) {
                        LJII(chronoField5, chronoField7, Long.valueOf(j4));
                    } else {
                        throw new ArithmeticException();
                    }
                } else {
                    chronoField5.checkValidValue(jLongValue3);
                    chronoField6.checkValidValue(jLongValue3);
                    LJII(chronoField5, ChronoField.HOUR_OF_DAY, Long.valueOf((jLongValue3 * 12) + jLongValue4));
                }
            }
        }
        Map<InterfaceC2375211Hrg, Long> map5 = this.a;
        ChronoField chronoField8 = ChronoField.NANO_OF_DAY;
        if (((HashMap) map5).containsKey(chronoField8)) {
            long jLongValue5 = ((Long) ((HashMap) this.a).remove(chronoField8)).longValue();
            if (this.e != ResolverStyle.LENIENT) {
                chronoField8.checkValidValue(jLongValue5);
            }
            LJII(chronoField8, ChronoField.HOUR_OF_DAY, Long.valueOf(jLongValue5 / 3600000000000L));
            LJII(chronoField8, ChronoField.MINUTE_OF_HOUR, Long.valueOf((jLongValue5 / 60000000000L) % 60));
            LJII(chronoField8, ChronoField.SECOND_OF_MINUTE, Long.valueOf((jLongValue5 / 1000000000) % 60));
            LJII(chronoField8, ChronoField.NANO_OF_SECOND, Long.valueOf(jLongValue5 % 1000000000));
        }
        Map<InterfaceC2375211Hrg, Long> map6 = this.a;
        ChronoField chronoField9 = ChronoField.MICRO_OF_DAY;
        if (((HashMap) map6).containsKey(chronoField9)) {
            long jLongValue6 = ((Long) ((HashMap) this.a).remove(chronoField9)).longValue();
            if (this.e != ResolverStyle.LENIENT) {
                chronoField9.checkValidValue(jLongValue6);
            }
            LJII(chronoField9, ChronoField.SECOND_OF_DAY, Long.valueOf(jLongValue6 / 1000000));
            LJII(chronoField9, ChronoField.MICRO_OF_SECOND, Long.valueOf(jLongValue6 % 1000000));
        }
        Map<InterfaceC2375211Hrg, Long> map7 = this.a;
        ChronoField chronoField10 = ChronoField.MILLI_OF_DAY;
        if (((HashMap) map7).containsKey(chronoField10)) {
            long jLongValue7 = ((Long) ((HashMap) this.a).remove(chronoField10)).longValue();
            if (this.e != ResolverStyle.LENIENT) {
                chronoField10.checkValidValue(jLongValue7);
            }
            LJII(chronoField10, ChronoField.SECOND_OF_DAY, Long.valueOf(jLongValue7 / 1000));
            LJII(chronoField10, ChronoField.MILLI_OF_SECOND, Long.valueOf(jLongValue7 % 1000));
        }
        Map<InterfaceC2375211Hrg, Long> map8 = this.a;
        ChronoField chronoField11 = ChronoField.SECOND_OF_DAY;
        if (((HashMap) map8).containsKey(chronoField11)) {
            long jLongValue8 = ((Long) ((HashMap) this.a).remove(chronoField11)).longValue();
            if (this.e != ResolverStyle.LENIENT) {
                chronoField11.checkValidValue(jLongValue8);
            }
            LJII(chronoField11, ChronoField.HOUR_OF_DAY, Long.valueOf(jLongValue8 / 3600));
            LJII(chronoField11, ChronoField.MINUTE_OF_HOUR, Long.valueOf((jLongValue8 / 60) % 60));
            LJII(chronoField11, ChronoField.SECOND_OF_MINUTE, Long.valueOf(jLongValue8 % 60));
        }
        Map<InterfaceC2375211Hrg, Long> map9 = this.a;
        ChronoField chronoField12 = ChronoField.MINUTE_OF_DAY;
        if (((HashMap) map9).containsKey(chronoField12)) {
            long jLongValue9 = ((Long) ((HashMap) this.a).remove(chronoField12)).longValue();
            if (this.e != ResolverStyle.LENIENT) {
                chronoField12.checkValidValue(jLongValue9);
            }
            LJII(chronoField12, ChronoField.HOUR_OF_DAY, Long.valueOf(jLongValue9 / 60));
            LJII(chronoField12, ChronoField.MINUTE_OF_HOUR, Long.valueOf(jLongValue9 % 60));
        }
        Map<InterfaceC2375211Hrg, Long> map10 = this.a;
        ChronoField chronoField13 = ChronoField.NANO_OF_SECOND;
        if (((HashMap) map10).containsKey(chronoField13)) {
            long jLongValue10 = ((Long) ((HashMap) this.a).get(chronoField13)).longValue();
            ResolverStyle resolverStyle3 = this.e;
            ResolverStyle resolverStyle4 = ResolverStyle.LENIENT;
            if (resolverStyle3 != resolverStyle4) {
                chronoField13.checkValidValue(jLongValue10);
            }
            Map<InterfaceC2375211Hrg, Long> map11 = this.a;
            ChronoField chronoField14 = ChronoField.MICRO_OF_SECOND;
            if (((HashMap) map11).containsKey(chronoField14)) {
                long jLongValue11 = ((Long) ((HashMap) this.a).remove(chronoField14)).longValue();
                if (this.e != resolverStyle4) {
                    chronoField14.checkValidValue(jLongValue11);
                }
                jLongValue10 = (jLongValue10 % 1000) + (jLongValue11 * 1000);
                LJII(chronoField14, chronoField13, Long.valueOf(jLongValue10));
            }
            Map<InterfaceC2375211Hrg, Long> map12 = this.a;
            ChronoField chronoField15 = ChronoField.MILLI_OF_SECOND;
            if (((HashMap) map12).containsKey(chronoField15)) {
                long jLongValue12 = ((Long) ((HashMap) this.a).remove(chronoField15)).longValue();
                if (this.e != resolverStyle4) {
                    chronoField15.checkValidValue(jLongValue12);
                }
                LJII(chronoField15, chronoField13, Long.valueOf((jLongValue12 * 1000000) + (jLongValue10 % 1000000)));
            }
        }
        Map<InterfaceC2375211Hrg, Long> map13 = this.a;
        ChronoField chronoField16 = ChronoField.HOUR_OF_DAY;
        if (((HashMap) map13).containsKey(chronoField16)) {
            Map<InterfaceC2375211Hrg, Long> map14 = this.a;
            ChronoField chronoField17 = ChronoField.MINUTE_OF_HOUR;
            if (((HashMap) map14).containsKey(chronoField17)) {
                Map<InterfaceC2375211Hrg, Long> map15 = this.a;
                ChronoField chronoField18 = ChronoField.SECOND_OF_MINUTE;
                if (((HashMap) map15).containsKey(chronoField18) && ((HashMap) this.a).containsKey(chronoField13)) {
                    LIZLLL(((Long) ((HashMap) this.a).remove(chronoField16)).longValue(), ((Long) ((HashMap) this.a).remove(chronoField17)).longValue(), ((Long) ((HashMap) this.a).remove(chronoField18)).longValue(), ((Long) ((HashMap) this.a).remove(chronoField13)).longValue());
                }
            }
        }
    }

    public final void LIZJ(ZoneId zoneId) {
        Map<InterfaceC2375211Hrg, Long> map = this.a;
        ChronoField chronoField = ChronoField.INSTANT_SECONDS;
        LJI(this.c.zonedDateTime(Instant.ofEpochSecond(((Long) ((HashMap) map).remove(chronoField)).longValue()), zoneId).toLocalDate());
        LJII(chronoField, ChronoField.SECOND_OF_DAY, Long.valueOf(r1.toLocalTime().toSecondOfDay()));
    }

    @Override // X.InterfaceC2375081HrT
    public final boolean isSupported(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        InterfaceC2375221Hrh interfaceC2375221Hrh;
        LocalTime localTime;
        if (((HashMap) this.a).containsKey(interfaceC2375211Hrg) || (((interfaceC2375221Hrh = this.f) != null && interfaceC2375221Hrh.isSupported(interfaceC2375211Hrg)) || ((localTime = this.g) != null && localTime.isSupported(interfaceC2375211Hrg)))) {
            return true;
        }
        if (interfaceC2375211Hrg != null && !(interfaceC2375211Hrg instanceof ChronoField) && interfaceC2375211Hrg.isSupportedBy(this)) {
            return true;
        }
        return false;
    }

    public final void LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
        Iterator it = ((HashMap) this.a).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            InterfaceC2375211Hrg interfaceC2375211Hrg = (InterfaceC2375211Hrg) entry.getKey();
            if (interfaceC2375081HrT.isSupported(interfaceC2375211Hrg)) {
                try {
                    long j = interfaceC2375081HrT.getLong(interfaceC2375211Hrg);
                    long jLongValue = ((Long) entry.getValue()).longValue();
                    if (j == jLongValue) {
                        it.remove();
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Conflict found: Field ");
                        sb.append(interfaceC2375211Hrg);
                        sb.append(" ");
                        sb.append(j);
                        sb.append(" differs from ");
                        sb.append(interfaceC2375211Hrg);
                        sb.append(" ");
                        sb.append(jLongValue);
                        sb.append(" derived from ");
                        sb.append(interfaceC2375081HrT);
                        throw new DateTimeException(StringBuilderCache.release(sb));
                    }
                } catch (RuntimeException unused) {
                    continue;
                }
            }
        }
    }

    public final void LJI(InterfaceC2375221Hrh interfaceC2375221Hrh) {
        InterfaceC2375221Hrh interfaceC2375221Hrh2 = this.f;
        if (interfaceC2375221Hrh2 != null) {
            if (interfaceC2375221Hrh != null && !interfaceC2375221Hrh2.equals(interfaceC2375221Hrh)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Conflict found: Fields resolved to two different dates: ");
                sb.append(this.f);
                sb.append(" ");
                sb.append(interfaceC2375221Hrh);
                throw new DateTimeException(StringBuilderCache.release(sb));
            }
            return;
        }
        if (interfaceC2375221Hrh != null) {
            if (this.c.equals(interfaceC2375221Hrh.getChronology())) {
                this.f = interfaceC2375221Hrh;
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ChronoLocalDate must use the effective parsed chronology: ");
            sb2.append(this.c);
            throw new DateTimeException(StringBuilderCache.release(sb2));
        }
    }

    @Override // X.InterfaceC2375081HrT
    public final long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        Objects.requireNonNull(interfaceC2375211Hrg, "field");
        Long l = (Long) ((HashMap) this.a).get(interfaceC2375211Hrg);
        if (l != null) {
            return l.longValue();
        }
        InterfaceC2375221Hrh interfaceC2375221Hrh = this.f;
        if (interfaceC2375221Hrh != null && interfaceC2375221Hrh.isSupported(interfaceC2375211Hrg)) {
            return this.f.getLong(interfaceC2375211Hrg);
        }
        LocalTime localTime = this.g;
        if (localTime != null && localTime.isSupported(interfaceC2375211Hrg)) {
            return this.g.getLong(interfaceC2375211Hrg);
        }
        if (!(interfaceC2375211Hrg instanceof ChronoField)) {
            return interfaceC2375211Hrg.getFrom(this);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unsupported field: ");
        sb.append(interfaceC2375211Hrg);
        throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2375081HrT
    public final <R> R query(InterfaceC2374941HrF<R> interfaceC2374941HrF) {
        if (interfaceC2374941HrF == C2375101HrV.LIZ) {
            return (R) this.b;
        }
        if (interfaceC2374941HrF == C2375101HrV.LIZIZ) {
            return (R) this.c;
        }
        if (interfaceC2374941HrF == C2375101HrV.LJFF) {
            InterfaceC2375221Hrh interfaceC2375221Hrh = this.f;
            if (interfaceC2375221Hrh == null) {
                return null;
            }
            return (R) LocalDate.from(interfaceC2375221Hrh);
        }
        if (interfaceC2374941HrF == C2375101HrV.LJI) {
            return (R) this.g;
        }
        if (interfaceC2374941HrF == C2375101HrV.LIZLLL) {
            Long l = (Long) ((HashMap) this.a).get(ChronoField.OFFSET_SECONDS);
            if (l != null) {
                return (R) ZoneOffset.ofTotalSeconds(l.intValue());
            }
            R r = (R) this.b;
            if (r instanceof ZoneOffset) {
                return r;
            }
            return interfaceC2374941HrF.LIZ(this);
        }
        if (interfaceC2374941HrF == C2375101HrV.LJ) {
            return interfaceC2374941HrF.LIZ(this);
        }
        if (interfaceC2374941HrF == C2375101HrV.LIZJ) {
            return null;
        }
        return interfaceC2374941HrF.LIZ(this);
    }

    public final void LJFF(LocalTime localTime, Period period) {
        LocalTime localTime2 = this.g;
        if (localTime2 != null) {
            if (localTime2.equals(localTime)) {
                if (!this.h.isZero() && !period.isZero() && !this.h.equals(period)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Conflict found: Fields resolved to different excess periods: ");
                    sb.append(this.h);
                    sb.append(" ");
                    sb.append(period);
                    throw new DateTimeException(StringBuilderCache.release(sb));
                }
                this.h = period;
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Conflict found: Fields resolved to different times: ");
            sb2.append(this.g);
            sb2.append(" ");
            sb2.append(localTime);
            throw new DateTimeException(StringBuilderCache.release(sb2));
        }
        this.g = localTime;
        this.h = period;
    }

    public final void LJII(ChronoField chronoField, ChronoField chronoField2, Long l) {
        Long l2 = (Long) ((HashMap) this.a).put(chronoField2, l);
        if (l2 != null && l2.longValue() != l.longValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Conflict found: ");
            sb.append(chronoField2);
            sb.append(" ");
            sb.append(l2);
            sb.append(" differs from ");
            sb.append(chronoField2);
            sb.append(" ");
            sb.append(l);
            sb.append(" while resolving  ");
            sb.append(chronoField);
            throw new DateTimeException(StringBuilderCache.release(sb));
        }
    }

    public final void LIZLLL(long j, long j2, long j3, long j4) {
        long j5;
        long j6;
        boolean z;
        boolean z2;
        long j7;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        long j8 = 0;
        if (this.e == ResolverStyle.LENIENT) {
            int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(3600000000000L) + Long.numberOfLeadingZeros(-3600000000001L);
            if (iNumberOfLeadingZeros > 65) {
                j5 = j * 3600000000000L;
            } else {
                if (iNumberOfLeadingZeros >= 64) {
                    long j9 = j * 3600000000000L;
                    if (j == 0 || j9 / j == 3600000000000L) {
                        j5 = j9;
                    }
                }
                throw new ArithmeticException();
            }
            int iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(j2) + Long.numberOfLeadingZeros(~j2) + Long.numberOfLeadingZeros(60000000000L) + Long.numberOfLeadingZeros(-60000000001L);
            if (iNumberOfLeadingZeros2 > 65) {
                j6 = j2 * 60000000000L;
            } else {
                if (iNumberOfLeadingZeros2 >= 64) {
                    long j10 = j2 * 60000000000L;
                    if (j2 == 0 || j10 / j2 == 60000000000L) {
                        j6 = j10;
                    }
                }
                throw new ArithmeticException();
            }
            long j11 = j5 + j6;
            if ((j6 ^ j5) < 0) {
                z = true;
            } else {
                z = false;
            }
            if ((j5 ^ j11) >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 | z) {
                int iNumberOfLeadingZeros3 = Long.numberOfLeadingZeros(j3) + Long.numberOfLeadingZeros(~j3) + Long.numberOfLeadingZeros(1000000000L) + Long.numberOfLeadingZeros(-1000000001L);
                if (iNumberOfLeadingZeros3 > 65) {
                    j7 = j3 * 1000000000;
                } else {
                    if (iNumberOfLeadingZeros3 >= 64) {
                        long j12 = j3 * 1000000000;
                        if (j3 == 0 || j12 / j3 == 1000000000) {
                            j7 = j12;
                        }
                    }
                    throw new ArithmeticException();
                }
                long j13 = j11 + j7;
                if ((j7 ^ j11) < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((j11 ^ j13) >= 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z3 | z4) {
                    long j14 = j13 + j4;
                    if ((j4 ^ j13) < 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if ((j13 ^ j14) >= 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z5 | z6) {
                        long j15 = j14 / 86400000000000L;
                        if (j14 - (86400000000000L * j15) != 0 && (((j14 ^ 86400000000000L) >> 63) | 1) < 0) {
                            j15--;
                        }
                        int i = (int) j15;
                        long j16 = j14 % 86400000000000L;
                        if (j16 != 0) {
                            if ((((j14 ^ 86400000000000L) >> 63) | 1) <= 0) {
                                j16 += 86400000000000L;
                            }
                            j8 = j16;
                        }
                        LJFF(LocalTime.ofNanoOfDay(j8), Period.ofDays(i));
                        return;
                    }
                    throw new ArithmeticException();
                }
                throw new ArithmeticException();
            }
            throw new ArithmeticException();
        }
        int iCheckValidIntValue = ChronoField.MINUTE_OF_HOUR.checkValidIntValue(j2);
        int iCheckValidIntValue2 = ChronoField.NANO_OF_SECOND.checkValidIntValue(j4);
        if (this.e == ResolverStyle.SMART && j == 24 && iCheckValidIntValue == 0 && j3 == 0 && iCheckValidIntValue2 == 0) {
            LJFF(LocalTime.MIDNIGHT, Period.ofDays(1));
        } else {
            LJFF(LocalTime.of(ChronoField.HOUR_OF_DAY.checkValidIntValue(j), iCheckValidIntValue, ChronoField.SECOND_OF_MINUTE.checkValidIntValue(j3), iCheckValidIntValue2), Period.ZERO);
        }
    }
}
