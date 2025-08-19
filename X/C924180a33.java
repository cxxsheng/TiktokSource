package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewRedPacketExp;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a33, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924180a33 {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("key_live_preview_red_packet", 1);
    public static final HashMap<Long, String> LIZIZ = new HashMap<>();

    public static void LIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Keva keva = LIZ;
        long j = keva.getLong("key_live_preview_no_click_times", 0L) + 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addNoClick from ");
        sb.append(source);
        sb.append(", noClickTimes: ");
        sb.append(j);
        C916620Zqr.LIZ(StringBuilderCache.release(sb));
        if (j >= LivePreviewRedPacketExp.LIZ().LJ()) {
            keva.storeLong("key_live_preview_freq_control_time", System.currentTimeMillis());
            keva.storeLong("key_live_preview_no_click_times", 0L);
        } else {
            keva.storeLong("key_live_preview_no_click_times", j);
        }
    }
}
