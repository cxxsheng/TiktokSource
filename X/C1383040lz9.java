package X;

import android.util.LruCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lz9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1383040lz9 {
    public static final <K, V> boolean LIZ(LruCache<K, V> lruCache, K k) {
        Intrinsics.checkNotNullParameter(lruCache, "<this>");
        if (lruCache.get(k) != null) {
            return true;
        }
        return false;
    }

    public static final <K, V> void LIZIZ(LruCache<K, V> lruCache, K k, V v) {
        Intrinsics.checkNotNullParameter(lruCache, "<this>");
        lruCache.put(k, v);
    }
}
