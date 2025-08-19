package X;

import com.bytedance.frameworks.baselib.netx.cache.CachePolicy;
import com.bytedance.ttnet.http.RequestContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jdk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292890jdk extends RequestContext {
    public final Map<Class<?>, Object> LIZ;

    public C1292890jdk() {
        this(null);
    }

    public C1292890jdk(Object obj) {
        this.LIZ = new LinkedHashMap();
    }

    public final void LIZ(Class clazz, CachePolicy cachePolicy) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.LIZ.put(clazz, cachePolicy);
    }
}
