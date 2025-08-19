package X;

import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UeH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781420UeH {
    public final HashMap<GiftConfigKey, Object> LIZ = new HashMap<>();
    public final ConcurrentHashMap<Class<?>, C0UDR> LIZIZ = new ConcurrentHashMap<>();

    public final <T extends C0UDR> T LIZLLL(Class<T> clazz) {
        C0UDR c0udrPutIfAbsent;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ConcurrentHashMap<Class<?>, C0UDR> concurrentHashMap = this.LIZIZ;
        T tNewInstance = concurrentHashMap.get(clazz);
        if (tNewInstance == null && (c0udrPutIfAbsent = concurrentHashMap.putIfAbsent(clazz, (tNewInstance = clazz.newInstance()))) != null) {
            tNewInstance = c0udrPutIfAbsent;
        }
        Intrinsics.checkNotNull(tNewInstance, "null cannot be cast to non-null type T of com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigStore.getStrategy");
        return (T) tNewInstance;
    }

    public final void LIZ(Class clazz, C0UDR strategy) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.LIZIZ.put(clazz, strategy);
    }

    public final void LIZIZ(GiftConfigKey key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.put(key, obj);
    }

    public final <V> V LIZJ(GiftConfigKey key, V v) {
        Intrinsics.checkNotNullParameter(key, "key");
        V v2 = (V) this.LIZ.get(key);
        if (v2 != null) {
            return v2;
        }
        return v;
    }
}
