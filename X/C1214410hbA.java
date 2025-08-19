package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Locale;

/* renamed from: X.0hbA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1214410hbA {
    public static String LIZ() {
        Locale locale = Locale.getDefault();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(locale.getLanguage());
        sb.append("_");
        sb.append(locale.getCountry());
        return StringBuilderCache.release(sb);
    }
}
