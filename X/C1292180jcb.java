package X;

import androidx.collection.RenamedLruCache;
import com.bytedance.frameworks.baselib.netx.cache.CachePolicy;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedOutput;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jcb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292180jcb extends AbstractC1292190jcc<MutableRequest, SsResponse<?>> {
    public final RenamedLruCache<String, RenamedLruCache<String, C972650bJE>> LIZLLL = new RenamedLruCache<>(16);
    public final String LJ = "MemoryCache";

    public final String LIZJ(Object obj) {
        MutableRequest getPendingKey = (MutableRequest) obj;
        Intrinsics.checkNotNullParameter(getPendingKey, "$this$getPendingKey");
        if (C1292210jce.LIZIZ(getPendingKey, 20)) {
            return this.LIZJ;
        }
        String strLIZIZ = LIZIZ(getPendingKey);
        if (strLIZIZ != null) {
            return strLIZIZ;
        }
        return this.LIZIZ;
    }

    public static String LIZIZ(MutableRequest getCacheKey) {
        String strMd5Stub;
        Intrinsics.checkNotNullParameter(getCacheKey, "$this$getCacheKey");
        if (C03S9.LIZIZ(getCacheKey)) {
            String str = getCacheKey.LIZIZ.LJIIIIZZ;
            Intrinsics.checkNotNullExpressionValue(str, "mutableUrl.originUrl");
            return str;
        }
        if (C03S9.LIZJ(getCacheKey)) {
            StringBuilder sb = StringBuilderCache.get();
            String str2 = getCacheKey.LIZIZ.LJIIIIZZ;
            Intrinsics.checkNotNullExpressionValue(str2, "mutableUrl.originUrl");
            sb.append(str2);
            sb.append("m:post ");
            TypedOutput typedOutputLIZ = getCacheKey.LIZLLL.LIZ();
            if (typedOutputLIZ == null || (strMd5Stub = typedOutputLIZ.md5Stub()) == null) {
                strMd5Stub = "";
            }
            sb.append(strMd5Stub);
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public final SsResponse LIZLLL(Object obj) {
        String strLIZ;
        C972650bJE c972650bJE;
        MutableRequest loadCache = (MutableRequest) obj;
        Intrinsics.checkNotNullParameter(loadCache, "$this$loadCache");
        String strLIZIZ = LIZIZ(loadCache);
        if (strLIZIZ != null) {
            CachePolicy cachePolicyLIZ = C1292210jce.LIZ(loadCache);
            if (cachePolicyLIZ == null || (strLIZ = cachePolicyLIZ.LIZLLL) == null) {
                strLIZ = C03S9.LIZ(loadCache);
            }
            synchronized (this.LIZLLL) {
                RenamedLruCache<String, C972650bJE> renamedLruCache = this.LIZLLL.get(strLIZ);
                if (renamedLruCache != null) {
                    c972650bJE = renamedLruCache.get(strLIZIZ);
                } else {
                    c972650bJE = null;
                }
            }
            if (c972650bJE != null) {
                if (System.currentTimeMillis() > c972650bJE.LIZ) {
                    synchronized (this.LIZLLL) {
                        RenamedLruCache<String, C972650bJE> renamedLruCache2 = this.LIZLLL.get(strLIZ);
                        if (renamedLruCache2 != null) {
                            renamedLruCache2.remove(strLIZIZ);
                        }
                    }
                } else {
                    if (C1292210jce.LIZIZ(loadCache, 16)) {
                        c972650bJE.LIZ = System.currentTimeMillis() + c972650bJE.LIZIZ;
                    }
                    SsResponse<?> markFromCache = c972650bJE.LIZJ;
                    Intrinsics.checkNotNullParameter(markFromCache, "$this$markFromCache");
                    C1289050jXY.LIZ(markFromCache, "is_from_cache", Boolean.TRUE);
                    C1289050jXY.LIZ(markFromCache, "from_cache_type", "Memory");
                    return c972650bJE.LIZJ;
                }
            }
        }
        return null;
    }

    public final void LJ(MutableRequest putCache, SsResponse response) {
        CachePolicy cachePolicyLIZ;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(putCache, "$this$putCache");
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.isSuccessful() && (cachePolicyLIZ = C1292210jce.LIZ(putCache)) != null && (strLIZIZ = LIZIZ(putCache)) != null) {
            String strLIZ = cachePolicyLIZ.LIZLLL;
            if (strLIZ == null) {
                strLIZ = C03S9.LIZ(putCache);
            }
            synchronized (this.LIZLLL) {
                RenamedLruCache<String, C972650bJE> renamedLruCache = this.LIZLLL.get(strLIZ);
                if (renamedLruCache == null) {
                    renamedLruCache = new RenamedLruCache<>(cachePolicyLIZ.LIZ);
                    this.LIZLLL.put(strLIZ, renamedLruCache);
                }
                C972650bJE c972650bJE = renamedLruCache.get(strLIZIZ);
                if (c972650bJE != null) {
                    c972650bJE.LIZJ = response;
                    c972650bJE.LIZIZ = cachePolicyLIZ.LIZIZ;
                    c972650bJE.LIZ = System.currentTimeMillis() + c972650bJE.LIZIZ;
                } else {
                    renamedLruCache.put(strLIZIZ, new C972650bJE(cachePolicyLIZ.LIZIZ, response));
                }
            }
            C1289050jXY.LIZ(response, "is_fresh_cache", Boolean.TRUE);
        }
    }
}
