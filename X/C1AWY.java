package X;

import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1AWY, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AWY {
    public static final LruCache<String, C1AWZ> LIZ = new LruCache<>(30);
    public static final LruCache<String, Boolean> LIZIZ = new LruCache<>(30);

    public static C1AWZ LIZ(String str) {
        if (str == null) {
            return null;
        }
        return LIZ.get(str);
    }

    public static void LIZIZ(String str, boolean z, boolean z2, boolean z3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateGoldLikeShowStatus: aid:");
        sb.append(str);
        sb.append(" hasFinish:");
        sb.append(z2);
        C779860Ubl.LIZJ("GoldLikeInteractionCache", StringBuilderCache.release(sb));
        if (str == null) {
            return;
        }
        LIZ.put(str, new C1AWZ(z, z2, z3));
    }
}
