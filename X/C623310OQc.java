package X;

import android.util.LruCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C623310OQc {
    public final LruCache<String, Map<String, Long>> LIZ = new LruCache<>(10);

    public final Long LIZ(String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Map<String, Long> map = this.LIZ.get(productId);
        if (map != null) {
            return map.get("operation_start_time");
        }
        return null;
    }
}
