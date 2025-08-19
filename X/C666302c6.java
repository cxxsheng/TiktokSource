package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.regex.PatternSyntaxException;
import kotlin.Pair;

/* renamed from: X.02c6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C666302c6 {
    public final HashMap<String, C785330Uka> LIZ = new HashMap<>();

    public static Pair LIZ(String str, String str2) {
        try {
            return new Pair(Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str, 2).matcher(str2).find()), null);
        } catch (PatternSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.aut.req28", "per1rul", "java/util/regex/PatternSyntaxException", ProfileManager.VERSION);
            return new Pair(Boolean.FALSE, e);
        }
    }
}
