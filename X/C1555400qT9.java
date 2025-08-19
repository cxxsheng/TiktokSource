package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0qT9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555400qT9 {
    public static final ConcurrentHashMap<String, AbstractC1561450qcu> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, AtomicInteger> LIZIZ = new ConcurrentHashMap<>();
    public static final HashMap<String, String> LIZJ = new HashMap<>();

    public static void LIZIZ(String str) {
        String lastPathSegment;
        if (str != null && str.length() != 0) {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                lastPathSegment = null;
            } else {
                lastPathSegment = uri.getLastPathSegment();
            }
            HashMap<String, String> map = LIZJ;
            if (map != null) {
                TypeIntrinsics.asMutableMap(map).remove(lastPathSegment);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
        }
    }

    public static void LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap<String, AtomicInteger> concurrentHashMap = LIZIZ;
        AtomicInteger atomicInteger = concurrentHashMap.get(key);
        if (atomicInteger != null) {
            int iDecrementAndGet = atomicInteger.decrementAndGet();
            if (iDecrementAndGet == 0) {
                LIZ.remove(key);
                concurrentHashMap.remove(key);
            } else {
                AbstractC1561450qcu abstractC1561450qcu = LIZ.get(key);
                if (abstractC1561450qcu != null) {
                    abstractC1561450qcu.LIZ.poll();
                }
            }
            C1561240qcZ.LIZ("MemCache", "{" + key + "}.clear() ref count " + iDecrementAndGet);
            return;
        }
        LIZ.remove(key);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('{');
        sb.append(key);
        sb.append("}.clear() ref count null");
        C1561240qcZ.LIZ("MemCache", StringBuilderCache.release(sb));
    }

    public static void LIZJ(String key, C1561440qct manifest) {
        AtomicInteger atomicIntegerPutIfAbsent;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        ConcurrentHashMap<String, AbstractC1561450qcu> concurrentHashMap = LIZ;
        AbstractC1561450qcu abstractC1561450qcu = concurrentHashMap.get(key);
        manifest.getClass();
        if (abstractC1561450qcu != null) {
            manifest.LIZ.addAll(abstractC1561450qcu.LIZ);
        }
        concurrentHashMap.put(key, manifest);
        ConcurrentHashMap<String, AtomicInteger> concurrentHashMap2 = LIZIZ;
        AtomicInteger atomicInteger = concurrentHashMap2.get(key);
        if (atomicInteger == null && (atomicIntegerPutIfAbsent = concurrentHashMap2.putIfAbsent(key, (atomicInteger = new AtomicInteger(0)))) != null) {
            atomicInteger = atomicIntegerPutIfAbsent;
        }
        C1561240qcZ.LIZ("MemCache", "{" + key + "}.put() -> ref count " + atomicInteger.incrementAndGet());
    }
}
