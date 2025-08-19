package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.0OFO, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OFO {
    public static WeakReference<C0OFP> LIZ;
    public static Set<String> LIZIZ;

    public static void LIZ(String str) {
        if (str != null && str.length() != 0) {
            if (LIZIZ == null) {
                LIZIZ = new LinkedHashSet();
            }
            Set<String> set = LIZIZ;
            if (set != null) {
                set.add(str);
            }
        }
    }

    public static void LIZIZ(C0OFP c0ofp) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoPlayBackPlayController:");
        sb.append(c0ofp);
        C620210OEe.LIZIZ("ReplayVideoManager", StringBuilderCache.release(sb));
        LIZ = new WeakReference<>(c0ofp);
    }
}
