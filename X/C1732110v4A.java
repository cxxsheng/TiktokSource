package X;

import android.util.LruCache;
import android.util.SparseArray;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v4A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1732110v4A {
    public static final LruCache<String, SparseArray<Long>> LIZ = new LruCache<>(10);
    public static final LruCache<String, Integer> LIZIZ = new LruCache<>(10);

    public static SparseArray LIZ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        SparseArray<Long> sparseArray = LIZ.get(conversationId);
        Intrinsics.checkNotNullExpressionValue(sparseArray, "get(...)");
        return sparseArray;
    }

    @JvmStatic
    public static final int LIZIZ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Integer num = LIZIZ.get(conversationId);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @JvmStatic
    public static final void LIZJ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        LruCache<String, SparseArray<Long>> lruCache = LIZ;
        if (lruCache.get(conversationId) == null || LIZIZ.get(conversationId) == null) {
            lruCache.put(conversationId, new SparseArray<>(5));
            LIZIZ.put(conversationId, 0);
        }
    }
}
