package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheScene;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheStrategy;

/* renamed from: X.0bqf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993380bqf {

    @SerializedName(Scene.SCENE_SERVICE)
    public CacheScene LIZ;

    @SerializedName("cache_strategy")
    public CacheStrategy LIZIZ;

    public final CacheStrategy LIZ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ(CacheScene cacheScene) {
        this.LIZ = cacheScene;
    }

    public final void LIZJ(CacheStrategy cacheStrategy) {
        this.LIZIZ = cacheStrategy;
    }
}
