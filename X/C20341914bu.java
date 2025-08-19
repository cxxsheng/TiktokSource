package X;

import com.GlobalProxyLancet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.14bu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20341914bu {
    public static final Pattern LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[ |\t]*([^/^ ^;^,]+/[^ ^;^,]+)", 2);
    public static final Pattern LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[ |\t]*(charset)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);
    public static final Pattern LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[ |\t]*(boundary)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C20341914bu(String str) {
        String strGroup;
        this.LIZ = str;
        if (str != null) {
            Matcher matcher = LIZLLL.matcher(str);
            this.LIZIZ = matcher.find() ? matcher.group(1) : "";
            Matcher matcher2 = LJ.matcher(str);
            if (matcher2.find()) {
                strGroup = matcher2.group(2);
            } else {
                strGroup = null;
            }
            this.LIZJ = strGroup;
        } else {
            this.LIZIZ = "";
            this.LIZJ = "UTF-8";
        }
        if ("multipart/form-data".equalsIgnoreCase(this.LIZIZ)) {
            Matcher matcher3 = LJFF.matcher(str);
            if (matcher3.find()) {
                matcher3.group(2);
            }
        }
    }
}
