package X;

import com.bytedance.android.ec.hybrid.card.api.ECKitViewCacheParams;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N9c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593410N9c {
    public final ConcurrentHashMap<String, CopyOnWriteArrayList<ECKitViewCacheParams>> LIZ = new ConcurrentHashMap<>();

    public final ECKitViewCacheParams LIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        CopyOnWriteArrayList<ECKitViewCacheParams> copyOnWriteArrayList = this.LIZ.get(schema);
        if (copyOnWriteArrayList == null || !(!copyOnWriteArrayList.isEmpty())) {
            return null;
        }
        return copyOnWriteArrayList.remove(0);
    }

    public final void LIZIZ(String schema, ECKitViewCacheParams cache) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(cache, "cache");
        CopyOnWriteArrayList<ECKitViewCacheParams> copyOnWriteArrayList = this.LIZ.get(schema);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.LIZ.put(schema, copyOnWriteArrayList);
        }
        copyOnWriteArrayList.add(cache);
    }
}
