package bytedance.jvm.time;

import X.C2375101HrV;
import X.C2375201Hrf;
import X.InterfaceC2374941HrF;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375531HsC;
import bytedance.jvm.time.format.DateTimeFormatterBuilder;
import bytedance.jvm.time.format.TextStyle;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ChronoUnit;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
import bytedance.jvm.time.temporal.ValueRange;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Locale;

/* loaded from: classes49.dex */
public enum DayOfWeek implements InterfaceC2375081HrT, InterfaceC2375531HsC {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY;

    public static final DayOfWeek[] ENUMS = values();

    public int getValue() {
        return ordinal() + 1;
    }

    @Override // X.InterfaceC2375531HsC
    public InterfaceC2375371Hrw adjustInto(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        return interfaceC2375371Hrw.with(ChronoField.DAY_OF_WEEK, getValue());
    }

    @Override // X.InterfaceC2375081HrT
    public int get(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg == ChronoField.DAY_OF_WEEK) {
            return getValue();
        }
        return C2375201Hrf.LIZ(this, interfaceC2375211Hrg);
    }

    public DayOfWeek minus(long j) {
        return plus(-(j % 7));
    }

    @Override // X.InterfaceC2375081HrT
    public <R> R query(InterfaceC2374941HrF<R> interfaceC2374941HrF) {
        if (interfaceC2374941HrF == C2375101HrV.LIZJ) {
            return (R) ChronoUnit.DAYS;
        }
        return (R) C2375201Hrf.LIZIZ(this, interfaceC2374941HrF);
    }

    @Override // X.InterfaceC2375081HrT
    public ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg == ChronoField.DAY_OF_WEEK) {
            return interfaceC2375211Hrg.range();
        }
        return C2375201Hrf.LIZJ(this, interfaceC2375211Hrg);
    }

    @Override // X.InterfaceC2375081HrT
    public boolean isSupported(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (interfaceC2375211Hrg == ChronoField.DAY_OF_WEEK) {
                return true;
            }
            return false;
        }
        if (interfaceC2375211Hrg != null && interfaceC2375211Hrg.isSupportedBy(this)) {
            return true;
        }
        return false;
    }

    public DayOfWeek plus(long j) {
        return ENUMS[(ordinal() + (((int) (j % 7)) + 7)) % 7];
    }

    public static DayOfWeek from(InterfaceC2375081HrT interfaceC2375081HrT) {
        if (interfaceC2375081HrT instanceof DayOfWeek) {
            return (DayOfWeek) interfaceC2375081HrT;
        }
        try {
            return of(interfaceC2375081HrT.get(ChronoField.DAY_OF_WEEK));
        } catch (DateTimeException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unable to obtain DayOfWeek from TemporalAccessor: ");
            sb.append(interfaceC2375081HrT);
            sb.append(" of type ");
            sb.append(interfaceC2375081HrT.getClass().getName());
            throw new DateTimeException(StringBuilderCache.release(sb), e);
        }
    }

    public static DayOfWeek of(int i) {
        if (i >= 1 && i <= 7) {
            return ENUMS[i - 1];
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid value for DayOfWeek: ");
        sb.append(i);
        throw new DateTimeException(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2375081HrT
    public long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg == ChronoField.DAY_OF_WEEK) {
            return getValue();
        }
        if (!(interfaceC2375211Hrg instanceof ChronoField)) {
            return interfaceC2375211Hrg.getFrom(this);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unsupported field: ");
        sb.append(interfaceC2375211Hrg);
        throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
    }

    public String getDisplayName(TextStyle textStyle, Locale locale) {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.LJ(ChronoField.DAY_OF_WEEK, textStyle);
        return dateTimeFormatterBuilder.LJIILJJIL(locale).LIZ(this);
    }
}
