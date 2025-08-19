package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUD, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UUD {

    @SerializedName("msg_date_filter")
    public final Long LIZ;

    @SerializedName("white_msg")
    public final Map<String, List<Integer>> LIZIZ;

    @SerializedName("feed_event_type_black_list")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UUD)) {
            return false;
        }
        C0UUD c0uud = (C0UUD) obj;
        return Intrinsics.areEqual(this.LIZ, c0uud.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uud.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0uud.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Map<String, List<Integer>> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        List<String> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatMsgPublishConfig(msgDateFilter=");
        sb.append(this.LIZ);
        sb.append(", whiteMsg=");
        sb.append(this.LIZIZ);
        sb.append(", blackList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, List<Integer>> LIZ() {
        return this.LIZIZ;
    }

    public C0UUD() {
        this(null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0UUD(Long l, Map<String, ? extends List<Integer>> map, List<String> list) {
        this.LIZ = l;
        this.LIZIZ = map;
        this.LIZJ = list;
    }
}
