package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.FeatureRankedHashMap;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* renamed from: X.03Rq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C886303Rq implements Map<String, InterfaceC886103Ro>, KMutableMap {
    public static final /* synthetic */ int b = 0;
    public final Map<String, InterfaceC886103Ro> a;

    @Override // java.util.Map
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, InterfaceC886103Ro>> entrySet() {
        return this.a.entrySet();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.a.keySet();
    }

    @Override // java.util.Map
    public final int size() {
        return this.a.size();
    }

    @Override // java.util.Map
    public final Collection<InterfaceC886103Ro> values() {
        return this.a.values();
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends InterfaceC886103Ro> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.a.putAll(from);
    }

    @Override // java.util.Map
    public final boolean containsKey(Object key) {
        if (!(key instanceof String)) {
            return false;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        return this.a.containsKey(key);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object value) {
        if (!(value instanceof InterfaceC886103Ro)) {
            return false;
        }
        Intrinsics.checkNotNullParameter(value, "value");
        return this.a.containsValue(value);
    }

    @Override // java.util.Map
    public final InterfaceC886103Ro get(Object key) {
        if (!(key instanceof String)) {
            return null;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        return this.a.get(key);
    }

    @Override // java.util.Map
    public final InterfaceC886103Ro remove(Object key) {
        if (!(key instanceof String)) {
            return null;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        return this.a.remove(key);
    }

    public C886303Rq(SceneStoreConfig sceneStoreConfig) {
        Map<String, InterfaceC886103Ro> featureRankedHashMap;
        if (sceneStoreConfig == null) {
            featureRankedHashMap = new ConcurrentHashMap<>();
        } else if (sceneStoreConfig.getRankFeature() == null) {
            featureRankedHashMap = new ThreadSafeLinkedHashMap<>(sceneStoreConfig.getSize());
        } else {
            featureRankedHashMap = new FeatureRankedHashMap(sceneStoreConfig);
        }
        this.a = featureRankedHashMap;
    }

    @Override // java.util.Map
    public final InterfaceC886103Ro put(String key, InterfaceC886103Ro value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.a.put(key, value);
    }
}
