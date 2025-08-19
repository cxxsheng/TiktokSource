package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XWO, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XWO {
    public static final Pattern LIZ;

    static {
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[一-龥]");
        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
        LIZ = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
    }

    public static int LIZ(String str) {
        boolean zMatches;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        Intrinsics.checkNotNull(str);
        char[] charArray = str.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        int i = 0;
        for (char c : charArray) {
            if (C0XWP.LIZ()) {
                try {
                    zMatches = LIZ.matcher(String.valueOf(c)).matches();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.h.dis41", "chcha7cn", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "check cn char error.");
                }
            } else {
                zMatches = LIZ.matcher(String.valueOf(c)).matches();
            }
            if (zMatches) {
                i++;
            }
        }
        return i;
    }
}
