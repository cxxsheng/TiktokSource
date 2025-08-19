package X;

import com.bytedance.jedi.model.guava.cache.Cache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346010Dae<K, V> {
    public final Cache<K, List<V>> LIZ;

    public C346010Dae(Cache<K, List<V>> mRealCache) {
        Intrinsics.checkNotNullParameter(mRealCache, "mRealCache");
        this.LIZ = mRealCache;
    }
}
