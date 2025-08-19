package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.tt.miniapphost.AppbrandHostConstants;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0jK3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280680jK3 {
    public static final Character[] LIZ = {',', ';', '=', ' ', '\t'};
    public static final Character[] LIZIZ = {';'};
    public static final Character[] LIZJ = {',', ';'};
    public static final SimpleDateFormat[] LIZLLL;
    public static final String[] LJ;
    public static final Set<String> LJFF;
    public static final Pattern LJI;

    static {
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd-MMM-yyyy HH:mm:ss zzz", locale);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", locale);
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        LIZLLL = new SimpleDateFormat[]{simpleDateFormat, simpleDateFormat2};
        LJ = new String[]{"EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z"};
        LJFF = SetsKt__SetsKt.setOf((Object[]) new String[]{UGCMonitor.EVENT_COMMENT, "commenturl", "discard", "domain", "expires", "httponly", "max-age", AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "port", "secure", "version"});
        LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    }

    public static boolean LIZ(Uri uri, String domain) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(domain, "domain");
        String host = uri.getHost();
        if (host == null) {
            return false;
        }
        if (Intrinsics.areEqual(host, domain)) {
            return true;
        }
        if (!StringsKt__StringsJVMKt.endsWith$default(host, domain, false, 2, null) || host.charAt((host.length() - domain.length()) - 1) != '.') {
            return false;
        }
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ne.coo.min53", "verasipadd", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppCookieParser", "OpenJDK 17 Exception", e);
        }
        if (LJI.matcher(host).matches()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:221:0x0057, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:195:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ea  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0jK5] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0jK5] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v62, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v64, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v67, types: [long] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZIZ(android.net.Uri r52, java.util.List r53) throws java.lang.NumberFormatException, java.text.ParseException {
        /*
            Method dump skipped, instructions count: 962
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1280680jK3.LIZIZ(android.net.Uri, java.util.List):java.util.List");
    }
}
