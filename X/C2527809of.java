package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Date;
import java.util.GregorianCalendar;

/* renamed from: X.09of, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2527809of {
    public static final String LIZ(Long l) {
        String strValueOf;
        String strValueOf2;
        if (l == null) {
            return "";
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(new Date(l.longValue()));
        StringBuilder sb = StringBuilderCache.get();
        int i = gregorianCalendar.get(11);
        if (i <= 9) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('0');
            sb2.append(i);
            strValueOf = StringBuilderCache.release(sb2);
        } else {
            strValueOf = String.valueOf(i);
        }
        sb.append(strValueOf);
        sb.append(':');
        int i2 = gregorianCalendar.get(12);
        if (i2 <= 9) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('0');
            sb3.append(i2);
            strValueOf2 = StringBuilderCache.release(sb3);
        } else {
            strValueOf2 = String.valueOf(i2);
        }
        sb.append(strValueOf2);
        return StringBuilderCache.release(sb);
    }
}
