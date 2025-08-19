package X;

import com.bytedance.jedi.model.guava.cache.Cache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345990Dac<K, V> {
    public final Cache<K, V> LIZ;

    public C345990Dac(Cache<K, V> mRealCache) {
        Intrinsics.checkNotNullParameter(mRealCache, "mRealCache");
        this.LIZ = mRealCache;
    }
}
