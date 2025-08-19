package X;

import java.lang.ref.SoftReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0iRh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246980iRh {
    public static final C617350O3e LIZ;
    public static final Map<String, InterfaceC1247000iRj> LIZIZ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0O3e, java.lang.Object] */
    static {
        ?? r1 = new InterfaceC1247000iRj() { // from class: X.0O3e
            public final ConcurrentHashMap<String, Pair<Boolean, SoftReference<?>>> LIZ = new ConcurrentHashMap<>();

            @Override // X.InterfaceC1247000iRj
            public final void clear() {
                this.LIZ.clear();
            }

            @Override // X.InterfaceC1247000iRj
            public final Object get(String str) {
                SoftReference<?> second;
                Pair<Boolean, SoftReference<?>> pair = this.LIZ.get(str);
                if (pair != null && (second = pair.getSecond()) != null) {
                    return second.get();
                }
                return null;
            }

            @Override // X.InterfaceC1247000iRj
            public final boolean LIZ(String str) {
                Pair<Boolean, SoftReference<?>> pair = this.LIZ.get(str);
                if (pair == null) {
                    return false;
                }
                boolean zBooleanValue = pair.getFirst().booleanValue();
                SoftReference<?> second = pair.getSecond();
                if (!zBooleanValue && second.get() == null) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1247000iRj
            public final void put(String str, Object obj) {
                boolean z;
                ConcurrentHashMap<String, Pair<Boolean, SoftReference<?>>> concurrentHashMap = this.LIZ;
                if (obj == null) {
                    z = true;
                } else {
                    z = false;
                }
                concurrentHashMap.put(str, new Pair<>(Boolean.valueOf(z), new SoftReference(obj)));
            }
        };
        LIZ = r1;
        LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("map", r1), TuplesKt.to("empty", new InterfaceC1247000iRj() { // from class: X.0iRn
            @Override // X.InterfaceC1247000iRj
            public final boolean LIZ(String str) {
                return true;
            }

            @Override // X.InterfaceC1247000iRj
            public final void clear() {
            }

            @Override // X.InterfaceC1247000iRj
            public final Object get(String str) {
                return null;
            }

            @Override // X.InterfaceC1247000iRj
            public final void put(String str, Object obj) {
            }
        }));
    }
}
