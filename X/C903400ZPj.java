package X;

import com.bytedance.android.gamecp.hybrid_impl.lynx.HybridCardRecyclePool;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903400ZPj {
    public static final Map<String, HybridCardRecyclePool> LIZ = new LinkedHashMap();

    public static HybridCardRecyclePool LIZ(String str, String str2, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (Intrinsics.areEqual(source, "PREVIEW")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('-');
            sb.append(str2);
            sb.append('-');
            sb.append(source);
            source = StringBuilderCache.release(sb);
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
        Object hybridCardRecyclePool = linkedHashMap.get(source);
        if (hybridCardRecyclePool == null) {
            hybridCardRecyclePool = new HybridCardRecyclePool();
            linkedHashMap.put(source, hybridCardRecyclePool);
        }
        return (HybridCardRecyclePool) hybridCardRecyclePool;
    }
}
