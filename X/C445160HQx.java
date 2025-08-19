package X;

import android.content.Context;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.regex.Matcher;

/* renamed from: X.0HQx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445160HQx {
    public static int LIZ(Context context, String str) {
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([^\\:\\/]+)").matcher(str);
            String str2 = "";
            String str3 = "";
            int i = 0;
            String str4 = "";
            while (matcher.find() && i < 3) {
                String strGroup = matcher.group(1);
                i++;
                if (i == 1) {
                    str2 = strGroup;
                } else if (i == 2) {
                    str3 = strGroup;
                } else {
                    str4 = strGroup;
                }
            }
            Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(str2);
            return resourcesForApplication.getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesForApplication, str4, str3, str2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.w.ut.RsUtils", "getDimensionPixelSize", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return -1;
        }
    }
}
