package X;

import com.GlobalProxyLancet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.1FyT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2328461FyT {
    public static final Pattern LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[\\\\&]");
    public static final Pattern LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\\\[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]|&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);
    public static final Pattern LIZJ;
    public static final C2328471FyU LIZLLL;

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(%[a-fA-F0-9]{0,2}|[^:/?#@!$&'()*+,;=a-zA-Z0-9\\-._~])");
        LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[ \t\r\n]+");
        LIZLLL = new C2328471FyU();
    }

    public static String LIZ(String str) {
        if (LIZ.matcher(str).find()) {
            Pattern pattern = LIZIZ;
            C2328471FyU c2328471FyU = LIZLLL;
            Matcher matcher = pattern.matcher(str);
            if (matcher.find()) {
                StringBuilder sb = new StringBuilder(str.length() + 16);
                int iEnd = 0;
                do {
                    sb.append((CharSequence) str, iEnd, matcher.start());
                    c2328471FyU.LIZ(matcher.group(), sb);
                    iEnd = matcher.end();
                } while (matcher.find());
                if (iEnd != str.length()) {
                    sb.append((CharSequence) str, iEnd, str.length());
                }
                return sb.toString();
            }
            return str;
        }
        return str;
    }
}
