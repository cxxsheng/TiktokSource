package X;

import bytedance.io.BdFile;
import bytedance.io.exception.IllegalPathException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.io.File;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0L1E, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L1E {
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mutableMapOf(new Pair("txt", "text/*"), new Pair("csv", "text/*"), new Pair("xla", "application/vnd.ms-excel"), new Pair("xlc", "application/vnd.ms-excel"), new Pair("xlm", "application/vnd.ms-excel"), new Pair("xls", "application/vnd.ms-excel"), new Pair("xlsx", "application/vnd.ms-excel"), new Pair("xlt", "application/vnd.ms-excel"), new Pair("xlw", "application/vnd.ms-excel"));

    public static BdFile LIZ(String str, String str2) {
        boolean z;
        boolean z2;
        String secUid = AccountProxyService.userService().getCurUser().getSecUid();
        try {
            StringBuilder sb = StringBuilderCache.get();
            boolean z3 = false;
            if (secUid != null && secUid.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                secUid = "default";
            }
            sb.append(secUid);
            String str3 = File.separator;
            sb.append(str3);
            if (str != null && str.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                str = "enterprise_download";
            }
            sb.append(str);
            sb.append(str3);
            if (str2 == null || str2.length() == 0) {
                z3 = true;
            }
            if (z3) {
                str2 = "download";
            }
            sb.append(str2);
            BdFile bdFile = new BdFile("y+2T0e/qfIqkZDbYHfFiN/8XI5L6pbEB5d+bZ2FLxi1E6LD99U2nJP3Ye36baTAhFJZQ5bDZj6hMMUVcLbZpqTHvyMo=", StringBuilderCache.release(sb));
            if (!bdFile.exists()) {
                bdFile.mkdirs();
                return bdFile;
            }
            return bdFile;
        } catch (IllegalPathException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.dow6.dow74", "gdowdir2", "bytedance/io/exception/IllegalPathException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
