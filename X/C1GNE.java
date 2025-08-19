package X;

import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.core.fastloader.cache.CacheDataWrap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GNE, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GNE {
    public final LruCache<String, CacheDataWrap> LIZ = new LruCache<>(20);

    public final CacheDataWrap LIZ(String requestKey) {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        CacheDataWrap cacheDataWrap = this.LIZ.get(requestKey);
        Class<?> cls = null;
        if (cacheDataWrap == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchPreloadData getCacheData find key ");
        Object response = cacheDataWrap.getResponse();
        if (response != null) {
            cls = response.getClass();
        }
        sb.append(cls);
        StringBuilderCache.release(sb);
        return cacheDataWrap;
    }
}
