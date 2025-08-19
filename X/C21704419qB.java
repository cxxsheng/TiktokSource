package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Locale;

/* renamed from: X.19qB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21704419qB {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;

    static {
        Locale locale = Locale.US;
        String str = String.format(locale, "%04d", 21);
        String str2 = String.format(locale, "%03d", 5);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("062114");
        sb.append(str);
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("114");
        sb2.append(str);
        sb2.append(str2);
        LIZIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("062114");
        sb3.append(str);
        sb3.append("001");
        LIZJ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("062114");
        sb4.append(str);
        sb4.append("999");
        StringBuilderCache.release(sb4);
    }
}
