package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.083H, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C083H {

    @SerializedName("kps")
    public final List<List<String>> LIZ;

    @SerializedName("scores")
    public final List<List<Double>> LIZIZ;

    @SerializedName("sent_ids")
    public final List<List<Integer>> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C083H)) {
            return false;
        }
        C083H c083h = (C083H) obj;
        return Intrinsics.areEqual(this.LIZ, c083h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c083h.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c083h.LIZJ);
    }

    public final int hashCode() {
        List<List<String>> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<List<Double>> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<List<Integer>> list3 = this.LIZJ;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PicConf(kps=");
        sb.append(this.LIZ);
        sb.append(", scores=");
        sb.append(this.LIZIZ);
        sb.append(", sent_ids=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<List<String>> LIZ() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C083H(List<? extends List<String>> list, List<? extends List<Double>> list2, List<? extends List<Integer>> list3) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
    }
}
