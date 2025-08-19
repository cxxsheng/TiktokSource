package X;

import com.google.common.collect.CompactHashMap;
import com.google.common.collect.MultimapBuilder;
import com.google.common.collect.Multimaps$CustomListMultimap;
import java.util.Collection;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G6M, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G6M {
    public static final C1G6M LIZ = new C1G6M();
    public static final C185R<String, Object> LIZIZ;

    public static void LIZ(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1G6N] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.1G6Q] */
    static {
        C185E.LIZIZ(8, "expectedKeys");
        final ?? r1 = new C1G6R<Object>() { // from class: X.1G6Q
            public final /* synthetic */ int LIZ = 8;

            @Override // X.C1G6R
            public final <K, V> Map<K, Collection<V>> LIZ() {
                return CompactHashMap.createWithExpectedSize(this.LIZ);
            }
        };
        C185R<String, Object> c185rLIZ = new C1G6S<Object, Object>() { // from class: X.1G6N
            public final <K, V> C185R<K, V> LIZ() {
                return new Multimaps$CustomListMultimap(r1.LIZ(), MultimapBuilder.LinkedListSupplier.instance());
            }
        }.LIZ();
        Intrinsics.checkNotNullExpressionValue(c185rLIZ, "build(...)");
        LIZIZ = c185rLIZ;
    }
}
