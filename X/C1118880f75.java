package X;

import android.util.LruCache;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0f75, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118880f75 {
    public static boolean LIZIZ;
    public static final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"single_v1", "single_v2", "multi_v1", "multi_v2", "multi_v3", "multi_v4"});
    public static final LruCache<String, Boolean> LIZJ = new LruCache<>(10);

    public static void LIZ(String str, boolean z) {
        if (str == null) {
            return;
        }
        LIZJ.put(str, Boolean.valueOf(z));
    }
}
