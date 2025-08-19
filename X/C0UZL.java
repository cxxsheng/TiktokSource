package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZL, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UZL {
    public C903140ZOj LIZ;
    public Map<Integer, C0ZP7> LIZIZ;
    public final Lazy LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UZL)) {
            return false;
        }
        C0UZL c0uzl = (C0UZL) obj;
        return Intrinsics.areEqual(this.LIZ, c0uzl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uzl.LIZIZ);
    }

    public final int hashCode() {
        C903140ZOj c903140ZOj = this.LIZ;
        return ((c903140ZOj == null ? 0 : c903140ZOj.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerMultiRenderInfo(multiDisplay=");
        sb.append(this.LIZ);
        sb.append(", multiRenderMap=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<Integer, C0ZP7> LIZ() {
        Map<Integer, C0ZP7> map = this.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Integer, C0ZP7> entry : map.entrySet()) {
            if (entry.getKey().intValue() != 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public C0UZL(Map multiRenderMap) {
        Intrinsics.checkNotNullParameter(multiRenderMap, "multiRenderMap");
        this.LIZ = null;
        this.LIZIZ = multiRenderMap;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(581));
    }
}
