package X;

import androidx.collection.RenamedLruCache;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KiY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529270KiY {
    public static final C529270KiY LIZ = new C529270KiY();
    public static final RenamedLruCache<String, Set<Integer>> LIZIZ = new RenamedLruCache<>(30);

    public final Set<Integer> LIZIZ(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        if (roomId.length() == 0) {
            return SetsKt__SetsKt.emptySet();
        }
        Set<Integer> set = LIZIZ.get(roomId);
        if (set == null) {
            return SetsKt__SetsKt.emptySet();
        }
        return set;
    }

    public final void LIZ(String roomId, Set<Integer> types) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(types, "types");
        if (!types.isEmpty() && roomId.length() != 0) {
            RenamedLruCache<String, Set<Integer>> renamedLruCache = LIZIZ;
            Set<Integer> linkedHashSet = renamedLruCache.get(roomId);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet<>();
            }
            linkedHashSet.addAll(types);
            renamedLruCache.put(roomId, linkedHashSet);
        }
    }
}
