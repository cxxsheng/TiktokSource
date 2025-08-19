package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01MJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01MJ {
    public final Map<String, Object> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01MJ) && Intrinsics.areEqual(this.LIZ, ((C01MJ) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, Object> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PDPRecommendGoodsScrollParams(slideParams=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01MJ(Map<String, ? extends Object> map) {
        this.LIZ = map;
    }
}
