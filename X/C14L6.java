package X;

import com.bytedance.ies.ugc.aweme.hangout.cache.HangoutLaunchReporter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;

/* renamed from: X.14L6, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14L6 {
    public static C14L9 LIZIZ() {
        return HangoutLaunchReporter.LJIL.get("hangout_launch_monitor");
    }

    public static void LIZ() {
        C14L6 c14l6 = HangoutLaunchReporter.LJIJJLI;
        HashMap<String, C14L9> map = HangoutLaunchReporter.LJIL;
        if (map.containsKey("hangout_launch_monitor")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("drop report ");
            sb.append("hangout_launch_monitor");
            C105Y.LIZ(c14l6, StringBuilderCache.release(sb));
            map.remove("hangout_launch_monitor");
        }
    }
}
