package X;

import android.util.LruCache;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pqq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531650pqq {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C1531710pqw LIZ;

    public final synchronized void LIZIZ() {
        C1531710pqw c1531710pqw = this.LIZ;
        if (c1531710pqw != null) {
            c1531710pqw.evictAll();
        }
    }

    public final synchronized void LIZJ() {
        Map<String, InterfaceC1531730pqy> mapSnapshot;
        C1531710pqw c1531710pqw;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1531710pqw c1531710pqw2 = this.LIZ;
        if (c1531710pqw2 != null && (mapSnapshot = c1531710pqw2.snapshot()) != null) {
            Set<Map.Entry<String, InterfaceC1531730pqy>> setEntrySet = mapSnapshot.entrySet();
            if (setEntrySet != null && (r5 = setEntrySet.iterator()) != null) {
                for (Map.Entry<String, InterfaceC1531730pqy> entry : setEntrySet) {
                    if (entry.getValue().LIZ(jCurrentTimeMillis) && (c1531710pqw = this.LIZ) != null) {
                        c1531710pqw.remove(entry.getKey());
                    }
                }
            }
            mapSnapshot.clear();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0pqw] */
    public C1531650pqq(final int i) {
        this.LIZ = new LruCache<String, InterfaceC1531730pqy>(i) { // from class: X.0pqw
            @Override // android.util.LruCache
            public final int sizeOf(String str, InterfaceC1531730pqy interfaceC1531730pqy) {
                InterfaceC1531730pqy interfaceC1531730pqy2 = interfaceC1531730pqy;
                if (interfaceC1531730pqy2 != null) {
                    return (int) interfaceC1531730pqy2.size();
                }
                return 0;
            }

            @Override // android.util.LruCache
            public final void entryRemoved(boolean z, String str, InterfaceC1531730pqy interfaceC1531730pqy, InterfaceC1531730pqy interfaceC1531730pqy2) {
                InterfaceC1531730pqy interfaceC1531730pqy3 = interfaceC1531730pqy;
                super.entryRemoved(z, str, interfaceC1531730pqy3, interfaceC1531730pqy2);
                if (interfaceC1531730pqy3 != null) {
                    interfaceC1531730pqy3.release();
                }
            }
        };
    }

    public final InterfaceC1531730pqy LIZ(String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        C1531710pqw c1531710pqw = this.LIZ;
        if (c1531710pqw != null) {
            return c1531710pqw.get(cacheKey);
        }
        return null;
    }
}
