package bytedance.jvm.time.chrono;

import X.C2375201Hrf;
import X.C2375551HsE;
import X.InterfaceC2374931HrE;
import X.InterfaceC2374941HrF;
import X.InterfaceC2375211Hrg;
import X.InterfaceC2375371Hrw;
import bytedance.jvm.time.DateTimeException;
import bytedance.jvm.time.format.DateTimeFormatterBuilder;
import bytedance.jvm.time.format.TextStyle;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ValueRange;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes49.dex */
public final class HijrahEra implements InterfaceC2374931HrE {
    public static final /* synthetic */ HijrahEra[] $VALUES;
    public static final HijrahEra AH;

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

    @Override // X.InterfaceC2374931HrE
    public int getValue() {
        return 1;
    }

    @Override // X.InterfaceC2375081HrT
    public /* bridge */ /* synthetic */ boolean isSupported(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        return C2375551HsE.LIZLLL(this, interfaceC2375211Hrg);
    }

    @Override // X.InterfaceC2375081HrT
    public /* bridge */ /* synthetic */ Object query(InterfaceC2374941HrF interfaceC2374941HrF) {
        return C2375551HsE.LJ(this, interfaceC2374941HrF);
    }

    static {
        HijrahEra hijrahEra = new HijrahEra();
        AH = hijrahEra;
        $VALUES = new HijrahEra[]{hijrahEra};
    }

    public static HijrahEra[] values() {
        return (HijrahEra[]) $VALUES.clone();
    }

    public static HijrahEra valueOf(String str) {
        return (HijrahEra) Enum.valueOf(HijrahEra.class, str);
    }

    @Override // X.InterfaceC2375081HrT
    public ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg == ChronoField.ERA) {
            return ValueRange.of(1L, 1L);
        }
        return C2375201Hrf.LIZJ(this, interfaceC2375211Hrg);
    }

    public static HijrahEra of(int i) {
        if (i == 1) {
            return AH;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid era: ");
        sb.append(i);
        throw new DateTimeException(StringBuilderCache.release(sb));
    }

    public String getDisplayName(TextStyle textStyle, Locale locale) {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.LJ(ChronoField.ERA, textStyle);
        return dateTimeFormatterBuilder.LJIILJJIL(locale).LIZLLL(HijrahChronology.INSTANCE).LIZ(HijrahDate.now());
    }
}
