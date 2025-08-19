package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.regex.Pattern;

/* renamed from: X.0GuR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C434720GuR {
    public static final Pattern LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)$");
    public static final Pattern LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(?:[0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}$");
    public static final Pattern LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)::((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)$");

    public static boolean LIZIZ(String str) {
        try {
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.httpdns.uti.IPAddressUtils", "isIpv6StdAddress", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
        }
        if (LIZIZ.matcher(str).matches()) {
            return true;
        }
        try {
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.fr.bas.n.ht.ok3.im.httpdns.uti.IPAddressUtils", "isIpv6HexCompressedAddress", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
        }
        if (!LIZJ.matcher(str).matches()) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(String str) {
        int i;
        int iIndexOf;
        int i2;
        int iIndexOf2;
        if (str == null) {
            return false;
        }
        try {
            if (str.length() < 7 || str.length() > 15 || str.equals("")) {
                return false;
            }
            if (!LIZ.matcher(str).matches()) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.ok3.im.httpdns.uti.IPAddressUtils", "isValidIpv4", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                int iIndexOf3 = str.indexOf(46);
                if (iIndexOf3 == -1 || str.charAt(0) == '-' || Integer.parseInt(str.substring(0, iIndexOf3)) > 255 || (iIndexOf = str.indexOf(46, (i = iIndexOf3 + 1))) == -1 || str.charAt(i) == '-' || Integer.parseInt(str.substring(i, iIndexOf)) > 255 || (iIndexOf2 = str.indexOf(46, (i2 = iIndexOf + 1))) == -1 || str.charAt(i2) == '-' || Integer.parseInt(str.substring(i2, iIndexOf2)) > 255) {
                    return false;
                }
                int i3 = iIndexOf2 + 1;
                if (str.charAt(i3) == '-' || Integer.parseInt(str.substring(i3, str.length())) > 255) {
                    return false;
                }
                if (str.charAt(str.length() - 1) == '.') {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.httpdns.uti.IPAddressUtils", "isValidIpv4", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
    }
}
