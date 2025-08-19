package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.01Ml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C363201Ml {
    public static final int LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = 0;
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.mul100.lin43.mul101", "tcolint3", "java/lang/Exception", ProfileManager.VERSION);
            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        }
    }
}
