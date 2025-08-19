package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.impl.SerializableHttpCookie;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URI;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* renamed from: X.0jJz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280640jJz implements Cloneable {

    /* renamed from: m, reason: collision with root package name */
    public static final Set<String> f3116m;
    public static final Pattern n;
    public static final Pattern o;
    public static final C1280710jK6 p;
    public static final String[] q;
    public String a;
    public String b;
    public boolean c;
    public String d;
    public long e = -1;
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public boolean j;
    public final String k;
    public int l;

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.im.HttpCookie", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            throw new AssertionError();
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.f);
        sb.append("=");
        sb.append(this.k);
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode;
        String str = this.f;
        Locale locale = Locale.US;
        int iHashCode2 = str.toLowerCase(locale).hashCode();
        String str2 = this.d;
        int iHashCode3 = 0;
        if (str2 == null) {
            iHashCode = 0;
        } else {
            iHashCode = str2.toLowerCase(locale).hashCode();
        }
        int i = iHashCode2 + iHashCode;
        String str3 = this.g;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        }
        return i + iHashCode3;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0jK6] */
    static {
        HashSet hashSet = new HashSet();
        f3116m = hashSet;
        hashSet.add(UGCMonitor.EVENT_COMMENT);
        hashSet.add("commenturl");
        hashSet.add("discard");
        hashSet.add("domain");
        hashSet.add("expires");
        hashSet.add("httponly");
        hashSet.add("max-age");
        hashSet.add(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        hashSet.add("port");
        hashSet.add("secure");
        hashSet.add("version");
        n = null;
        o = null;
        try {
            n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.){3}([01]?\\d\\d?|2[0-4]\\d|25[0-5])", 2);
            o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([0-9a-f]{1,4}:){7}([0-9a-f]){1,4}", 2);
        } catch (PatternSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.im.HttpCookie", "<clinit>", "java/util/regex/PatternSyntaxException", ProfileManager.VERSION);
        }
        p = new ThreadLocal<DateFormat>() { // from class: X.0jK6
            @Override // java.lang.ThreadLocal
            public final DateFormat initialValue() {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                return simpleDateFormat;
            }
        };
        q = new String[]{"EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z"};
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1280640jJz)) {
            return false;
        }
        C1280640jJz c1280640jJz = (C1280640jJz) obj;
        if (this.f.equalsIgnoreCase(c1280640jJz.f)) {
            String str = this.d;
            if (str != null) {
                if (!str.equalsIgnoreCase(c1280640jJz.d)) {
                    return false;
                }
            } else if (c1280640jJz.d != null) {
                return false;
            }
            String str2 = this.g;
            String str3 = c1280640jJz.g;
            if (str2 == null) {
                if (str3 == null) {
                    return true;
                }
                return false;
            }
            if (str2.equals(str3)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0190  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v2, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<X.C1280640jJz> LIZJ(java.lang.String r15) throws java.text.ParseException {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1280640jJz.LIZJ(java.lang.String):java.util.List");
    }

    public static boolean LIZIZ(int i, String str) {
        int iIndexOf = str.indexOf(46, i + 1);
        if (iIndexOf != -1 && iIndexOf < str.length() - 1) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(C1280640jJz c1280640jJz, URI uri) {
        String str = c1280640jJz.h;
        if (str == null) {
            return true;
        }
        return Arrays.asList(str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)).contains(Integer.toString(SerializableHttpCookie.getEffectivePort(uri.getScheme(), uri.getPort())));
    }

    public C1280640jJz(String str, String str2) {
        String strTrim = str.trim();
        if (strTrim.length() != 0 && !strTrim.startsWith("$")) {
            if (!((HashSet) f3116m).contains(strTrim.toLowerCase(Locale.US))) {
                for (int i = 0; i < strTrim.length(); i++) {
                    char cCharAt = strTrim.charAt(i);
                    if (cCharAt >= 0 && cCharAt < 127 && cCharAt != ';' && cCharAt != ',' && (!Character.isWhitespace(cCharAt) || cCharAt == ' ')) {
                    }
                }
                this.f = strTrim;
                this.k = str2;
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid name: ");
        sb.append(str);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
    
        if (X.C1280640jJz.o.matcher(r7).matches() != false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r8, java.lang.String r9) {
        /*
            r3 = 0
            if (r8 == 0) goto L95
            if (r9 == 0) goto L95
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r7 = r9.toLowerCase(r0)
            java.lang.String r5 = r8.toLowerCase(r0)
            boolean r0 = r7.equals(r5)
            r6 = 1
            if (r0 == 0) goto L44
            boolean r0 = LIZIZ(r3, r7)
            if (r0 != 0) goto L34
            java.util.regex.Pattern r0 = X.C1280640jJz.n     // Catch: java.lang.Throwable -> L35
            java.util.regex.Matcher r0 = r0.matcher(r7)     // Catch: java.lang.Throwable -> L35
            boolean r0 = r0.matches()     // Catch: java.lang.Throwable -> L35
            if (r0 != 0) goto L34
            java.util.regex.Pattern r0 = X.C1280640jJz.o     // Catch: java.lang.Throwable -> L35
            java.util.regex.Matcher r0 = r0.matcher(r7)     // Catch: java.lang.Throwable -> L35
            boolean r0 = r0.matches()     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L44
        L34:
            return r6
        L35:
            r8 = move-exception
            java.lang.String r4 = "c.b.fr.bas.n.ht.im.HttpCookie"
            java.lang.String r2 = "isIpAddress"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r4, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r8)
        L44:
            boolean r0 = LIZIZ(r3, r7)
            java.lang.String r4 = ".local"
            if (r0 != 0) goto L51
            boolean r0 = r5.equals(r4)
            return r0
        L51:
            int r1 = r5.length()
            int r0 = r7.length()
            int r0 = r0 + 1
            java.lang.String r2 = "."
            if (r1 != r0) goto L72
            boolean r0 = r5.startsWith(r2)
            if (r0 == 0) goto L72
            boolean r0 = r5.endsWith(r7)
            if (r0 == 0) goto L72
            boolean r0 = LIZIZ(r6, r5)
            if (r0 == 0) goto L72
            return r6
        L72:
            int r1 = r7.length()
            int r0 = r5.length()
            if (r1 <= r0) goto L95
            boolean r0 = r7.endsWith(r5)
            if (r0 == 0) goto L95
            boolean r0 = r5.startsWith(r2)
            if (r0 == 0) goto L8e
            boolean r0 = LIZIZ(r6, r5)
            if (r0 != 0) goto L94
        L8e:
            boolean r0 = r5.equals(r4)
            if (r0 == 0) goto L95
        L94:
            r3 = 1
        L95:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1280640jJz.LIZ(java.lang.String, java.lang.String):boolean");
    }
}
