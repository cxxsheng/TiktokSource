package X;

import com.bytedance.frameworks.baselib.netx.cache.CachePolicy;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292210jce {
    public static final CachePolicy LIZ(MutableRequest cachePolicy) {
        Intrinsics.checkNotNullParameter(cachePolicy, "$this$cachePolicy");
        Object obj = cachePolicy.LJIIIIZZ;
        Object obj2 = null;
        if (!(obj instanceof C1292890jdk)) {
            obj = null;
        }
        C1292890jdk c1292890jdk = (C1292890jdk) obj;
        if (c1292890jdk == null) {
            return null;
        }
        Object obj3 = c1292890jdk.LIZ.get(CachePolicy.class);
        if (obj3 instanceof CachePolicy) {
            obj2 = obj3;
        }
        return (CachePolicy) obj2;
    }

    public static final boolean LIZIZ(MutableRequest matchCachePolicy, int i) {
        Intrinsics.checkNotNullParameter(matchCachePolicy, "$this$matchCachePolicy");
        CachePolicy cachePolicyLIZ = LIZ(matchCachePolicy);
        if (cachePolicyLIZ == null || (cachePolicyLIZ.LIZJ & i) <= 0) {
            return false;
        }
        return true;
    }
}
