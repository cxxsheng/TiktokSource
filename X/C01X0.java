package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01X0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01X0 {

    @SerializedName("anchor_type")
    public int LIZ;

    @SerializedName("queries")
    public List<C781680Ueh> LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01X0)) {
            return false;
        }
        C01X0 c01x0 = (C01X0) obj;
        return this.LIZ == c01x0.LIZ && Intrinsics.areEqual(this.LIZIZ, c01x0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01x0.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<C781680Ueh> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, String> map = this.LIZJ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorQuery(anchorType=");
        sb.append(this.LIZ);
        sb.append(", queries=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01X0() {
        this(0, null, null);
    }

    public C01X0(int i, List<C781680Ueh> list, Map<String, String> map) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = map;
    }
}
