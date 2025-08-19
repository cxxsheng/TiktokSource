package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YvK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893910YvK {
    public Throwable LIZ;
    public final Map<String, String> LIZIZ = new HashMap();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Extra(map=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((HashMap) this.LIZIZ).put(key, value);
    }
}
