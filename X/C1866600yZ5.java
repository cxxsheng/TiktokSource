package X;

import androidx.collection.RenamedLruCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;
import com.google.common.cache.CacheBuilder;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yZ5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1866600yZ5 {
    public static final C1866600yZ5 LIZ = new C1866600yZ5();
    public static final ConcurrentMap<String, WeakReference<CloseableReference<CloseableImage>>> LIZIZ;

    static {
        int i = C00F2.LIZ;
        new RenamedLruCache(i);
        CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
        cacheBuilderNewBuilder.maximumSize(i);
        ConcurrentMap<String, WeakReference<CloseableReference<CloseableImage>>> concurrentMapAsMap = cacheBuilderNewBuilder.build().asMap();
        Intrinsics.checkNotNullExpressionValue(concurrentMapAsMap, "asMap(...)");
        LIZIZ = concurrentMapAsMap;
    }
}
