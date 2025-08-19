package X;

import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NNL, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NNL {
    public static final ConcurrentHashMap<String, StoreTabConfig> LIZ = new ConcurrentHashMap<>();
    public static final AtomicInteger LIZIZ = new AtomicInteger(0);

    public static StoreTabConfig LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZ.get(key);
    }

    public static void LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZ.remove(key);
    }

    public static String LIZIZ(StoreTabConfig tabConfig) {
        Intrinsics.checkNotNullParameter(tabConfig, "tabConfig");
        String strValueOf = String.valueOf(LIZIZ.getAndIncrement());
        LIZ.put(strValueOf, tabConfig);
        return strValueOf;
    }
}
