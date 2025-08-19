package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0IIl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468440IIl {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(int i) {
        return (int) ((i * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static int LIZIZ(int i, String str) {
        if (str != null && str.length() != 0) {
            try {
                i = C468430IIk.LIZ(str);
                return i;
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.mix1.loa5.ut.ViewUtils", "pacolsaf", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid color string: ");
                sb.append(str);
                BdpLogger.e("ViewUtils", StringBuilderCache.release(sb), e);
                return i;
            }
        }
        return i;
    }
}
