package com.bytedance.android.livesdk.dslservice.slice.cache;

import android.util.LruCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;

/* loaded from: classes47.dex */
public abstract class AbsCacheMap<Key, Value> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50((AbsCacheMap) this, 66));

    public final LruCache<Key, Value> LIZIZ() {
        return (LruCache) this.LIZ.getValue();
    }

    public final Value LIZ(Key key) {
        return LIZIZ().get(key);
    }
}
