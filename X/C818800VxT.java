package X;

import O.O;
import android.net.Uri;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.discover.absettings.SearchTarget15CompatExp;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: X.0VxT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818800VxT {
    public static boolean LIZ(String str) {
        if (LIZIZ(str)) {
            Uri uri = Uri.parse(str);
            Set<String> cache = C818910Vxe.LIZ.LJIILJJIL().getCache();
            if (cache.isEmpty()) {
                return C0UXX.LIZ.contains(uri.getHost());
            }
            return cache.contains(uri.getHost());
        }
        return false;
    }

    public static boolean LIZIZ(String str) {
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(https?|http)://[-A-Za-z0-9+&@#/%?=~_|!:,.;]+[-A-Za-z0-9+&@#/%=~_|]");
        if (Build.VERSION.SDK_INT >= 34 && SearchTarget15CompatExp.LIZ()) {
            try {
                return patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(str).find();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.ut.sho108", "islin", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, O.C("check cn char error. url = ", str));
                return false;
            }
        }
        return patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(str).find();
    }
}
