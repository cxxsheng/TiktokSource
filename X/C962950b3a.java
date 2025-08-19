package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0b3a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962950b3a {
    public static int LIZ(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.shadow.pro16.BaseCachedShadowProcessor$Companion", "toColor", "java/lang/Exception", ProfileManager.VERSION);
            return i;
        }
    }
}
