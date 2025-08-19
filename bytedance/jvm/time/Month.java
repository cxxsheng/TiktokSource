package bytedance.jvm.time;

import X.C2375101HrV;
import X.C2375171Hrc;
import X.C2375201Hrf;
import X.C2375571HsG;
import X.InterfaceC2374941HrF;
import X.InterfaceC2375081HrT;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375371Hrw;
import X.InterfaceC2375531HsC;
import bytedance.jvm.time.chrono.IsoChronology;
import bytedance.jvm.time.format.DateTimeFormatterBuilder;
import bytedance.jvm.time.format.TextStyle;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ChronoUnit;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
import bytedance.jvm.time.temporal.ValueRange;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.Locale;

/* loaded from: classes49.dex */
public enum Month implements InterfaceC2375081HrT, InterfaceC2375531HsC {
    JANUARY,
    FEBRUARY,
    MARCH,
    APRIL,
    MAY,
    JUNE,
    JULY,
    AUGUST,
    SEPTEMBER,
    OCTOBER,
    NOVEMBER,
    DECEMBER;

    public static final Month[] ENUMS = values();

    public int getValue() {
        return ordinal() + 1;
    }

    public Month firstMonthOfQuarter() {
        return ENUMS[(ordinal() / 3) * 3];
    }

    public int maxLength() {
        int i = C2375571HsG.LIZ[ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3 && i != 4 && i != 5) {
                return 31;
            }
            return 30;
        }
        return 29;
    }

    public int minLength() {
        int i = C2375571HsG.LIZ[ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3 && i != 4 && i != 5) {
                return 31;
            }
            return 30;
        }
        return 28;
    }

    @Override // X.InterfaceC2375081HrT
    public int get(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg == ChronoField.MONTH_OF_YEAR) {
            return getValue();
        }
        return C2375201Hrf.LIZ(this, interfaceC2375211Hrg);
    }

    public Month minus(long j) {
        return plus(-(j % 12));
    }

    @Override // X.InterfaceC2375081HrT
    public ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg == ChronoField.MONTH_OF_YEAR) {
            return interfaceC2375211Hrg.range();
        }
        return C2375201Hrf.LIZJ(this, interfaceC2375211Hrg);
    }

    @Override // X.InterfaceC2375531HsC
    public InterfaceC2375371Hrw adjustInto(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        if (C2375171Hrc.LIZLLL(interfaceC2375371Hrw).equals(IsoChronology.INSTANCE)) {
            return interfaceC2375371Hrw.with(ChronoField.MONTH_OF_YEAR, getValue());
        }
        throw new DateTimeException("Adjustment only supported on ISO date-time");
    }

    @Override // X.InterfaceC2375081HrT
    public boolean isSupported(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (interfaceC2375211Hrg == ChronoField.MONTH_OF_YEAR) {
                return true;
            }
            return false;
        }
        if (interfaceC2375211Hrg != null && interfaceC2375211Hrg.isSupportedBy(this)) {
            return true;
        }
        return false;
    }

    public Month plus(long j) {
        return ENUMS[(ordinal() + (((int) (j % 12)) + 12)) % 12];
    }

    @Override // X.InterfaceC2375081HrT
    public <R> R query(InterfaceC2374941HrF<R> interfaceC2374941HrF) {
        if (interfaceC2374941HrF == C2375101HrV.LIZIZ) {
            return (R) IsoChronology.INSTANCE;
        }
        if (interfaceC2374941HrF == C2375101HrV.LIZJ) {
            return (R) ChronoUnit.MONTHS;
        }
        return (R) C2375201Hrf.LIZIZ(this, interfaceC2374941HrF);
    }

    public static Month of(int i) {
        if (i >= 1 && i <= 12) {
            return ENUMS[i - 1];
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid value for MonthOfYear: ");
        sb.append(i);
        throw new DateTimeException(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2375081HrT
    public long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg == ChronoField.MONTH_OF_YEAR) {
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

    public int length(boolean z) {
        int i = C2375571HsG.LIZ[ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3 && i != 4 && i != 5) {
                return 31;
            }
            return 30;
        }
        if (z) {
            return 29;
        }
        return 28;
    }

    public static Month from(InterfaceC2375081HrT interfaceC2375081HrT) {
        if (interfaceC2375081HrT instanceof Month) {
            return (Month) interfaceC2375081HrT;
        }
        try {
            if (!IsoChronology.INSTANCE.equals(C2375171Hrc.LIZLLL(interfaceC2375081HrT))) {
                interfaceC2375081HrT = LocalDate.from(interfaceC2375081HrT);
            }
            return of(interfaceC2375081HrT.get(ChronoField.MONTH_OF_YEAR));
        } catch (DateTimeException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unable to obtain Month from TemporalAccessor: ");
            sb.append(interfaceC2375081HrT);
            sb.append(" of type ");
            sb.append(interfaceC2375081HrT.getClass().getName());
            throw new DateTimeException(StringBuilderCache.release(sb), e);
        }
    }

    public int firstDayOfYear(boolean z) {
        switch (C2375571HsG.LIZ[ordinal()]) {
            case 1:
                return 32;
            case 2:
                return (z ? 1 : 0) + 91;
            case 3:
                return (z ? 1 : 0) + 152;
            case 4:
                return (z ? 1 : 0) + 244;
            case 5:
                return (z ? 1 : 0) + 305;
            case 6:
                return 1;
            case 7:
                return (z ? 1 : 0) + 60;
            case 8:
                return (z ? 1 : 0) + BuildConfig.VERSION_CODE;
            case 9:
                return (z ? 1 : 0) + 182;
            case 10:
                return (z ? 1 : 0) + 213;
            case 11:
                return (z ? 1 : 0) + 274;
            default:
                return (z ? 1 : 0) + 335;
        }
    }

    public String getDisplayName(TextStyle textStyle, Locale locale) {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.LJ(ChronoField.MONTH_OF_YEAR, textStyle);
        return dateTimeFormatterBuilder.LJIILJJIL(locale).LIZ(this);
    }
}
