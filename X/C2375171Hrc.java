package X;

import bytedance.jvm.time.ZoneOffset;
import bytedance.jvm.time.chrono.IsoChronology;
import bytedance.jvm.time.format.DateTimeFormatterBuilder;
import bytedance.jvm.time.format.TextStyle;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
import bytedance.jvm.time.temporal.ValueRange;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Locale;
import java.util.Objects;

/* renamed from: X.1Hrc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final /* synthetic */ class C2375171Hrc {
    public static InterfaceC2375281Hrn LIZLLL(InterfaceC2375081HrT interfaceC2375081HrT) {
        Objects.requireNonNull(interfaceC2375081HrT, "temporal");
        InterfaceC2375281Hrn interfaceC2375281Hrn = (InterfaceC2375281Hrn) interfaceC2375081HrT.query(C2375101HrV.LIZIZ);
        IsoChronology isoChronology = IsoChronology.INSTANCE;
        if (interfaceC2375281Hrn == null) {
            Objects.requireNonNull(isoChronology, "defaultObj");
            return isoChronology;
        }
        return interfaceC2375281Hrn;
    }

    public static String LIZJ(final InterfaceC2375281Hrn interfaceC2375281Hrn, final TextStyle textStyle, Locale locale) {
        InterfaceC2375081HrT interfaceC2375081HrT = new InterfaceC2375081HrT() { // from class: X.1Hrb
            @Override // X.InterfaceC2375081HrT
            public final /* synthetic */ int get(InterfaceC2375211Hrg interfaceC2375211Hrg) {
                return C2375201Hrf.LIZ(this, interfaceC2375211Hrg);
            }

            @Override // X.InterfaceC2375081HrT
            public final boolean isSupported(InterfaceC2375211Hrg interfaceC2375211Hrg) {
                return false;
            }

            @Override // X.InterfaceC2375081HrT
            public final /* synthetic */ ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
                return C2375201Hrf.LIZJ(this, interfaceC2375211Hrg);
            }

            @Override // X.InterfaceC2375081HrT
            public final <R> R query(InterfaceC2374941HrF<R> interfaceC2374941HrF) {
                if (interfaceC2374941HrF == C2375101HrV.LIZIZ) {
                    return (R) interfaceC2375281Hrn;
                }
                return (R) C2375201Hrf.LIZIZ(this, interfaceC2374941HrF);
            }

            @Override // X.InterfaceC2375081HrT
            public final long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unsupported field: ");
                sb.append(interfaceC2375211Hrg);
                throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
            }
        };
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        Objects.requireNonNull(textStyle, "textStyle");
        dateTimeFormatterBuilder.LIZIZ(new InterfaceC2374831Hr4(textStyle) { // from class: X.1HrD
            public final TextStyle a;

            {
                this.a = textStyle;
            }

            @Override // X.InterfaceC2374831Hr4
            public final boolean format(C2375041HrP c2375041HrP, StringBuilder sb) {
                InterfaceC2375281Hrn interfaceC2375281Hrn2 = (InterfaceC2375281Hrn) c2375041HrP.LIZIZ(C2375101HrV.LIZIZ);
                if (interfaceC2375281Hrn2 == null) {
                    return false;
                }
                if (this.a == null) {
                    sb.append(interfaceC2375281Hrn2.getId());
                    return true;
                }
                sb.append(interfaceC2375281Hrn2.getId());
                return true;
            }

            @Override // X.InterfaceC2374831Hr4
            public final int parse(C2374881Hr9 c2374881Hr9, CharSequence charSequence, int i) {
                String id;
                if (i >= 0 && i <= charSequence.length()) {
                    InterfaceC2375281Hrn interfaceC2375281Hrn2 = null;
                    int i2 = -1;
                    for (InterfaceC2375281Hrn interfaceC2375281Hrn3 : AbstractC2375471Hs6.getAvailableChronologies()) {
                        if (this.a == null) {
                            id = interfaceC2375281Hrn3.getId();
                        } else {
                            id = interfaceC2375281Hrn3.getId();
                        }
                        int length = id.length();
                        if (length > i2 && c2374881Hr9.LJI(charSequence, i, id, 0, length)) {
                            interfaceC2375281Hrn2 = interfaceC2375281Hrn3;
                            i2 = length;
                        }
                    }
                    if (interfaceC2375281Hrn2 == null) {
                        return ~i;
                    }
                    c2374881Hr9.LIZJ().c = interfaceC2375281Hrn2;
                    return i + i2;
                }
                throw new IndexOutOfBoundsException();
            }
        });
        return dateTimeFormatterBuilder.LJIILJJIL(locale).LIZ(interfaceC2375081HrT);
    }

    public static long LIZ(InterfaceC2375281Hrn interfaceC2375281Hrn, int i, int i2, int i3, int i4, int i5, int i6, ZoneOffset zoneOffset) {
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        Objects.requireNonNull(zoneOffset, "zoneOffset");
        ChronoField.HOUR_OF_DAY.checkValidValue(i4);
        ChronoField.MINUTE_OF_HOUR.checkValidValue(i5);
        ChronoField.SECOND_OF_MINUTE.checkValidValue(i6);
        long epochDay = interfaceC2375281Hrn.date(i, i2, i3).toEpochDay();
        long j2 = 86400;
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(epochDay) + Long.numberOfLeadingZeros(~epochDay) + Long.numberOfLeadingZeros(j2) + Long.numberOfLeadingZeros(~j2);
        boolean z4 = false;
        if (iNumberOfLeadingZeros > 65) {
            j = epochDay * j2;
        } else {
            if (iNumberOfLeadingZeros >= 64) {
                if (epochDay >= 0) {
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
                    long j3 = epochDay * j2;
                    if (epochDay == 0 || j3 / epochDay == j2) {
                        j = j3;
                    }
                }
            }
            throw new ArithmeticException();
        }
        long totalSeconds = ((((i4 * 60) + i5) * 60) + i6) - zoneOffset.getTotalSeconds();
        long j4 = j + totalSeconds;
        if ((totalSeconds ^ j) < 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((j ^ j4) >= 0) {
            z4 = true;
        }
        if (z3 | z4) {
            return j4;
        }
        throw new ArithmeticException();
    }

    public static long LIZIZ(InterfaceC2375281Hrn interfaceC2375281Hrn, InterfaceC2374931HrE interfaceC2374931HrE, int i, int i2, int i3, int i4, int i5, int i6, ZoneOffset zoneOffset) {
        Objects.requireNonNull(interfaceC2374931HrE, "era");
        return interfaceC2375281Hrn.epochSecond(interfaceC2375281Hrn.prolepticYear(interfaceC2374931HrE, i), i2, i3, i4, i5, i6, zoneOffset);
    }
}
