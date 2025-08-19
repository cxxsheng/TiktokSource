package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.0iX3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1250300iX3 {
    public static final Pattern LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
    public static final Pattern LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");
    public final String LIZ;
    public final String LIZIZ;

    public final String toString() {
        return this.LIZ;
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C1250300iX3) && ((C1250300iX3) obj).LIZ.equals(this.LIZ)) {
            return true;
        }
        return false;
    }

    public static C1250300iX3 LIZ(String str) {
        String strGroup;
        Matcher matcher = LIZJ.matcher(str);
        if (!matcher.lookingAt()) {
            return null;
        }
        String strGroup2 = matcher.group(1);
        Locale locale = Locale.US;
        strGroup2.toLowerCase(locale);
        matcher.group(2).toLowerCase(locale);
        Matcher matcher2 = LIZLLL.matcher(str);
        String str2 = null;
        for (int iEnd = matcher.end(); iEnd < str.length(); iEnd = matcher2.end()) {
            matcher2.region(iEnd, str.length());
            if (!matcher2.lookingAt()) {
                return null;
            }
            String strGroup3 = matcher2.group(1);
            if (strGroup3 != null && strGroup3.equalsIgnoreCase("charset")) {
                if (matcher2.group(2) != null) {
                    strGroup = matcher2.group(2);
                } else {
                    strGroup = matcher2.group(3);
                }
                if (str2 != null && !strGroup.equalsIgnoreCase(str2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Multiple different charsets: ");
                    sb.append(str);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                str2 = strGroup;
            }
        }
        return new C1250300iX3(str, str2);
    }

    public C1250300iX3(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
