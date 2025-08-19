package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XWY, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XWY {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        if (str == null) {
            return false;
        }
        try {
            Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".*\\d+.*");
            Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
            Matcher matcher = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(str);
            Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
            if (!matcher.matches()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.nea123", "hadig3", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
