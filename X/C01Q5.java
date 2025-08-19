package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01Q5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01Q5 {
    public static int LIZ(String str) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = 0;
        if (StringsKt__StringsKt.isBlank(str)) {
            return 0;
        }
        try {
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append(str);
                str = StringBuilderCache.release(sb);
            }
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.anc.ut.ecc3", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        }
    }
}
