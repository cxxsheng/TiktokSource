package X;

import bytedance.jvm.time.DateTimeException;
import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
import bytedance.jvm.time.temporal.ValueRange;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Objects;

/* renamed from: X.1Hrf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final /* synthetic */ class C2375201Hrf {
    public static Object LIZIZ(InterfaceC2375081HrT interfaceC2375081HrT, InterfaceC2374941HrF interfaceC2374941HrF) {
        if (interfaceC2374941HrF != C2375101HrV.LIZ && interfaceC2374941HrF != C2375101HrV.LIZIZ && interfaceC2374941HrF != C2375101HrV.LIZJ) {
            return interfaceC2374941HrF.LIZ(interfaceC2375081HrT);
        }
        return null;
    }

    public static ValueRange LIZJ(InterfaceC2375081HrT interfaceC2375081HrT, InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (interfaceC2375081HrT.isSupported(interfaceC2375211Hrg)) {
                return interfaceC2375211Hrg.range();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unsupported field: ");
            sb.append(interfaceC2375211Hrg);
            throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
        }
        Objects.requireNonNull(interfaceC2375211Hrg, "field");
        return interfaceC2375211Hrg.rangeRefinedBy(interfaceC2375081HrT);
    }

    public static int LIZ(InterfaceC2375081HrT interfaceC2375081HrT, InterfaceC2375211Hrg interfaceC2375211Hrg) {
        ValueRange valueRangeRange = interfaceC2375081HrT.range(interfaceC2375211Hrg);
        if (valueRangeRange.isIntValue()) {
            long j = interfaceC2375081HrT.getLong(interfaceC2375211Hrg);
            if (valueRangeRange.isValidValue(j)) {
                return (int) j;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid value for ");
            sb.append(interfaceC2375211Hrg);
            sb.append(" (valid values ");
            sb.append(valueRangeRange);
            sb.append("): ");
            sb.append(j);
            throw new DateTimeException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Invalid field ");
        sb2.append(interfaceC2375211Hrg);
        sb2.append(" for get() method, use getLong() instead");
        throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb2));
    }
}
