package X;

import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0pr3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531780pr3 {
    public static final /* synthetic */ int LIZIZ = 0;
    public C1531790pr4 LIZ;

    public final synchronized void LIZ() {
        Map<String, InterfaceC1531840pr9> mapSnapshot;
        C1531790pr4 c1531790pr4;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1531790pr4 c1531790pr42 = this.LIZ;
        if (c1531790pr42 != null && (mapSnapshot = c1531790pr42.snapshot()) != null) {
            Set<Map.Entry<String, InterfaceC1531840pr9>> setEntrySet = mapSnapshot.entrySet();
            if (setEntrySet != null && (r5 = setEntrySet.iterator()) != null) {
                for (Map.Entry<String, InterfaceC1531840pr9> entry : setEntrySet) {
                    if (entry.getValue().LIZ(jCurrentTimeMillis) && (c1531790pr4 = this.LIZ) != null) {
                        c1531790pr4.remove(entry.getKey());
                    }
                }
            }
            mapSnapshot.clear();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0pr4] */
    public C1531780pr3(final int i) {
        this.LIZ = new LruCache<String, InterfaceC1531840pr9>(i) { // from class: X.0pr4
            @Override // android.util.LruCache
            public final int sizeOf(String str, InterfaceC1531840pr9 interfaceC1531840pr9) {
                InterfaceC1531840pr9 interfaceC1531840pr92 = interfaceC1531840pr9;
                if (interfaceC1531840pr92 != null) {
                    return (int) interfaceC1531840pr92.size();
                }
                return 0;
            }

            @Override // android.util.LruCache
            public final void entryRemoved(boolean z, String str, InterfaceC1531840pr9 interfaceC1531840pr9, InterfaceC1531840pr9 interfaceC1531840pr92) {
                String str2 = str;
                InterfaceC1531840pr9 interfaceC1531840pr93 = interfaceC1531840pr9;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LuckycatImageLruCache entry removed, key = ");
                sb.append(str2);
                sb.append(", currentSize = ");
                sb.append(size());
                sb.append(", maxCacheSize = ");
                sb.append(maxSize());
                StringBuilderCache.release(sb);
                super.entryRemoved(z, str2, interfaceC1531840pr93, interfaceC1531840pr92);
                if (interfaceC1531840pr93 != null) {
                    interfaceC1531840pr93.release();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("LuckycatImageLruCache entry removed, key = ");
                sb2.append(str2);
                sb2.append(", currentSize = ");
                sb2.append(size());
                sb2.append(", maxCacheSize = ");
                sb2.append(maxSize());
                StringBuilderCache.release(sb2);
            }
        };
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckycatImageLruCache init, maxCacheSize = ");
        sb.append(i);
        StringBuilderCache.release(sb);
    }
}
