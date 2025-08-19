package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZK5, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZK5 {

    @SerializedName("item_data")
    public Map<String, ? extends Object> LIZ;

    @SerializedName("extra_data")
    public Map<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ZK5)) {
            return false;
        }
        C0ZK5 c0zk5 = (C0ZK5) obj;
        return Intrinsics.areEqual(this.LIZ, c0zk5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0zk5.LIZIZ);
    }

    public final int hashCode() {
        Map<String, ? extends Object> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, String> map2 = this.LIZIZ;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InstantItem(itemData=");
        sb.append(this.LIZ);
        sb.append(", extraData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> LIZ() {
        return this.LIZ;
    }

    public C0ZK5() {
        this(null, null);
    }

    public final void LIZIZ(Map<String, String> map) {
        this.LIZIZ = map;
    }

    public final void LIZJ(Map<String, ? extends Object> map) {
        this.LIZ = map;
    }

    public C0ZK5(Map<String, ? extends Object> map, Map<String, String> map2) {
        this.LIZ = map;
        this.LIZIZ = map2;
    }
}
