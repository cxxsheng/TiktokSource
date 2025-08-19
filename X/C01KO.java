package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01KO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01KO {

    @SerializedName("msg_map")
    public final Map<Integer, List<Integer>> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01KO) && Intrinsics.areEqual(this.LIZ, ((C01KO) obj).LIZ);
    }

    public final int hashCode() {
        Map<Integer, List<Integer>> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMDeleteNotFloatAndHintConfig(msgMap=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<Integer, List<Integer>> LIZ() {
        return this.LIZ;
    }

    public C01KO() {
        this(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(1, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{233, 232}))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C01KO(Map<Integer, ? extends List<Integer>> map) {
        this.LIZ = map;
    }
}
