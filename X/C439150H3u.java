package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.regex.Matcher;

/* renamed from: X.0H3u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439150H3u {
    public static String LIZ() {
        String strC = "88.88.88";
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^([0-9]{1,2})\\.([0-9]{1,2})\\.([0-9]{1,2})-").matcher("8.87.0-rc.5");
            if (!matcher.find()) {
                return "88.88.88";
            }
            new StringBuilder();
            strC = O.C(matcher.group(1), ".", matcher.group(2), ".", matcher.group(3));
            return strC;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.ut.LuckyCatVersionUtils", "getLuckyCatSdkShortVersionName", "java/lang/Throwable", ProfileManager.VERSION);
            return strC;
        }
    }
}
