package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt___MapsKt;

/* renamed from: X.0bAp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967440bAp {
    public boolean LIZ;
    public final Map<String, String> LIZIZ;

    public C967440bAp() {
        this(null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckResult(success=");
        sb.append(this.LIZ);
        sb.append(", param=");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(MapsKt___MapsKt.toList(this.LIZIZ), null, "[", "]", 0, null, null, 57, null));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C967440bAp(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = true;
        this.LIZIZ = linkedHashMap;
    }
}
