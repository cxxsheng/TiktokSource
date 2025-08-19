package bytedance.jvm.time.chrono;

import X.C2374961HrH;
import X.C2375201Hrf;
import X.C2375551HsE;
import X.InterfaceC2374931HrE;
import X.InterfaceC2374941HrF;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375221Hrh;
import X.InterfaceC2375371Hrw;
import bytedance.jvm.time.DateTimeException;
import bytedance.jvm.time.LocalDate;
import bytedance.jvm.time.format.DateTimeFormatterBuilder;
import bytedance.jvm.time.format.TextStyle;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ValueRange;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;

/* loaded from: classes49.dex */
public final class JapaneseEra implements InterfaceC2374931HrE, Serializable {
    public static final JapaneseEra HEISEI;
    public static final JapaneseEra[] KNOWN_ERAS;
    public static final JapaneseEra MEIJI;
    public static final int N_ERA_CONSTANTS;
    public static final JapaneseEra REIWA;
    public static final JapaneseEra SHOWA;
    public static final JapaneseEra TAISHO;
    public static final long serialVersionUID = 1466499369062886794L;
    public final transient int a;
    public final transient LocalDate b;
    public final transient String c;
    public final transient String d;

    @Override // X.InterfaceC2375531HsC
    public /* bridge */ /* synthetic */ InterfaceC2375371Hrw adjustInto(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        return C2375551HsE.LIZ(this, interfaceC2375371Hrw);
    }

    @Override // X.InterfaceC2375081HrT
    public /* bridge */ /* synthetic */ int get(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        return C2375551HsE.LIZIZ(this, interfaceC2375211Hrg);
    }

    @Override // X.InterfaceC2375081HrT
    public /* bridge */ /* synthetic */ long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        return C2375551HsE.LIZJ(this, interfaceC2375211Hrg);
    }

    @Override // X.InterfaceC2375081HrT
    public /* bridge */ /* synthetic */ boolean isSupported(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        return C2375551HsE.LIZLLL(this, interfaceC2375211Hrg);
    }

    @Override // X.InterfaceC2375081HrT
    public /* bridge */ /* synthetic */ Object query(InterfaceC2374941HrF interfaceC2374941HrF) {
        return C2375551HsE.LJ(this, interfaceC2374941HrF);
    }

    public String getAbbreviation() {
        return this.d;
    }

    public String getName() {
        return this.c;
    }

    public LocalDate getSince() {
        return this.b;
    }

    @Override // X.InterfaceC2374931HrE
    public int getValue() {
        return this.a;
    }

    public static JapaneseEra getCurrentEra() {
        return KNOWN_ERAS[r1.length - 1];
    }

    private Object writeReplace() {
        return new Ser((byte) 5, this);
    }

    public String toString() {
        return getName();
    }

    public static JapaneseEra[] values() {
        JapaneseEra[] japaneseEraArr = KNOWN_ERAS;
        return (JapaneseEra[]) Arrays.copyOf(japaneseEraArr, japaneseEraArr.length);
    }

    public JapaneseEra next() {
        if (this == getCurrentEra()) {
            return null;
        }
        return of(this.a + 1);
    }

    public static long shortestYearsOfEra() {
        int year = (999999999 - getCurrentEra().b.getYear()) + 1;
        int year2 = KNOWN_ERAS[0].b.getYear();
        int i = 1;
        while (true) {
            JapaneseEra[] japaneseEraArr = KNOWN_ERAS;
            if (i < japaneseEraArr.length) {
                JapaneseEra japaneseEra = japaneseEraArr[i];
                year = Math.min(year, (japaneseEra.b.getYear() - year2) + 1);
                year2 = japaneseEra.b.getYear();
                i++;
            } else {
                return year;
            }
        }
    }

    static {
        JapaneseEra japaneseEra = new JapaneseEra(-1, LocalDate.of(1868, 1, 1), "Meiji", "M");
        MEIJI = japaneseEra;
        JapaneseEra japaneseEra2 = new JapaneseEra(0, LocalDate.of(1912, 7, 30), "Taisho", "T");
        TAISHO = japaneseEra2;
        JapaneseEra japaneseEra3 = new JapaneseEra(1, LocalDate.of(1926, 12, 25), "Showa", "S");
        SHOWA = japaneseEra3;
        JapaneseEra japaneseEra4 = new JapaneseEra(2, LocalDate.of(1989, 1, 8), "Heisei", "H");
        HEISEI = japaneseEra4;
        JapaneseEra japaneseEra5 = new JapaneseEra(3, LocalDate.of(2019, 5, 1), "Reiwa", "R");
        REIWA = japaneseEra5;
        int value = japaneseEra5.getValue() + 2;
        N_ERA_CONSTANTS = value;
        JapaneseEra[] japaneseEraArr = new JapaneseEra[value];
        KNOWN_ERAS = japaneseEraArr;
        japaneseEraArr[0] = japaneseEra;
        japaneseEraArr[1] = japaneseEra2;
        japaneseEraArr[2] = japaneseEra3;
        japaneseEraArr[3] = japaneseEra4;
        japaneseEraArr[4] = japaneseEra5;
    }

    public static long shortestDaysOfYear() {
        long smallestMaximum = ChronoField.DAY_OF_YEAR.range().getSmallestMaximum();
        for (JapaneseEra japaneseEra : KNOWN_ERAS) {
            smallestMaximum = Math.min(smallestMaximum, (japaneseEra.b.lengthOfYear() - japaneseEra.b.getDayOfYear()) + 1);
            if (japaneseEra.next() != null) {
                smallestMaximum = Math.min(smallestMaximum, japaneseEra.next().b.getDayOfYear() - 1);
            }
        }
        return smallestMaximum;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(getValue());
    }

    public static JapaneseEra readExternal(DataInput dataInput) {
        return of(dataInput.readByte());
    }

    @Override // X.InterfaceC2375081HrT
    public ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        ChronoField chronoField = ChronoField.ERA;
        if (interfaceC2375211Hrg == chronoField) {
            return JapaneseChronology.INSTANCE.range(chronoField);
        }
        return C2375201Hrf.LIZJ(this, interfaceC2375211Hrg);
    }

    public static JapaneseEra from(LocalDate localDate) {
        if (!localDate.isBefore(JapaneseDate.MEIJI_6_ISODATE)) {
            for (int length = KNOWN_ERAS.length - 1; length >= 0; length--) {
                JapaneseEra japaneseEra = KNOWN_ERAS[length];
                if (localDate.compareTo((InterfaceC2375221Hrh) japaneseEra.b) >= 0) {
                    return japaneseEra;
                }
            }
            return null;
        }
        throw new DateTimeException("JapaneseDate before Meiji 6 are not supported");
    }

    public static JapaneseEra of(int i) {
        int i2 = (i + 2) - 1;
        if (i2 >= 0) {
            JapaneseEra[] japaneseEraArr = KNOWN_ERAS;
            if (i2 < japaneseEraArr.length) {
                return japaneseEraArr[i2];
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid era: ");
        sb.append(i);
        throw new DateTimeException(StringBuilderCache.release(sb));
    }

    public static JapaneseEra valueOf(String str) {
        Objects.requireNonNull(str, "japaneseEra");
        for (JapaneseEra japaneseEra : KNOWN_ERAS) {
            if (japaneseEra.getName().equals(str)) {
                return japaneseEra;
            }
        }
        throw new IllegalArgumentException("japaneseEra is invalid");
    }

    public String getDisplayName(TextStyle textStyle, Locale locale) {
        LocalDate localDate;
        if (getValue() > N_ERA_CONSTANTS - 2) {
            Objects.requireNonNull(locale, "locale");
            if (textStyle.asNormal() == TextStyle.NARROW) {
                return getAbbreviation();
            }
            return getName();
        }
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.LJ(ChronoField.ERA, textStyle);
        C2374961HrH c2374961HrHLIZLLL = dateTimeFormatterBuilder.LJIILJJIL(locale).LIZLLL(JapaneseChronology.INSTANCE);
        if (this == MEIJI) {
            localDate = JapaneseDate.MEIJI_6_ISODATE;
        } else {
            localDate = this.b;
        }
        return c2374961HrHLIZLLL.LIZ(localDate);
    }

    public JapaneseEra(int i, LocalDate localDate, String str, String str2) {
        this.a = i;
        this.b = localDate;
        this.c = str;
        this.d = str2;
    }
}
