package X;

import com.bytedance.live.livelink.kmp.impl.core.instance.LiveLinkService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0P25, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P25 implements C0P35 {
    public final ConcurrentHashMap<String, Object> LIZ = new ConcurrentHashMap<>();

    public final void LIZJ() {
        this.LIZ.clear();
    }

    public C0P25(LiveLinkService liveLinkService) {
    }

    @Override // X.C0P35
    public final <T> T LIZIZ(String key, KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t2 = (T) this.LIZ.get(key);
        if (kClass != null && !kClass.isInstance(t2)) {
            return null;
        }
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.bytedance.live.livelink.kmp.impl.base.params.ParamsManager.get");
        return t2;
    }

    @Override // X.C0P35
    public final Object LIZ(Object updateValue, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(updateValue, "updateValue");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update ");
        sb.append(key);
        sb.append(" with ");
        sb.append(updateValue);
        C0P9S.LIZJ("ParamsManager", StringBuilderCache.release(sb));
        return this.LIZ.put(key, updateValue);
    }
}
