package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0wcf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1791940wcf<K, V> {
    public final LinkedHashMap<K, V> LIZ;

    public C1791940wcf() {
        final float f = 0.75f;
        final boolean z = true;
        final int iCeil = ((int) Math.ceil(20 / 0.75f)) + 1;
        this.LIZ = (LinkedHashMap<K, V>) new LinkedHashMap<Object, Object>(iCeil, f, z) { // from class: com.bytedance.ies.android.loki_lynx.core.dynamic.SimpleLruCache$1
            public static final long serialVersionUID = 1;

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<Object, Object> entry) {
                int size = size();
                this.this$0.getClass();
                if (size > 20) {
                    return true;
                }
                return false;
            }
        };
    }
}
