package X;

import android.util.LruCache;
import com.bytedance.im.core.model.cache.CacheUseDatas;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.02kw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C721102kw<K, V> implements InterfaceC1866510yYw<K, V> {
    public final LruCache<K, V> LIZ;
    public final CacheUseDatas<K> LIZIZ = new CacheUseDatas<>();

    @Override // X.InterfaceC1866510yYw
    public final Map<String, String> LIZ() {
        return this.LIZIZ.LIZIZ();
    }

    @Override // X.InterfaceC1866510yYw
    public final int size() {
        return this.LIZ.size();
    }

    @Override // X.InterfaceC1866510yYw
    public final void clear() {
        this.LIZ.evictAll();
        this.LIZIZ.LIZ.clear();
    }

    @Override // X.InterfaceC1866510yYw
    public final Set<K> keySet() {
        Map<K, V> mapSnapshot = this.LIZ.snapshot();
        if (mapSnapshot != null) {
            return mapSnapshot.keySet();
        }
        return null;
    }

    @Override // X.InterfaceC1866510yYw
    public final boolean containsKey(K k) {
        if (this.LIZ.get(k) != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1866510yYw
    public final V get(K k) {
        if (k == null) {
            return null;
        }
        this.LIZIZ.LIZ(k);
        return this.LIZ.get(k);
    }

    public C721102kw(int i) {
        this.LIZ = new LruCache<>(i);
    }

    @Override // X.InterfaceC1866510yYw
    public final V remove(K k) {
        if (k == null) {
            return null;
        }
        TypeIntrinsics.asMutableMap(this.LIZIZ.LIZ).remove(k);
        return this.LIZ.remove(k);
    }

    @Override // X.InterfaceC1866510yYw
    public final V put(K k, V v) {
        this.LIZIZ.LIZJ(k);
        return this.LIZ.put(k, v);
    }
}
