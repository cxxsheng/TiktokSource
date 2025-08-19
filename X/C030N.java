package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.030N, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C030N {

    @SerializedName("portraits_strategy_name")
    public final String LIZ;

    @SerializedName("portraits_type")
    public final int LIZIZ;

    @SerializedName("pass_through_portraits_list")
    public final List<String> LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C030N)) {
            return false;
        }
        C030N c030n = (C030N) obj;
        return Intrinsics.areEqual(this.LIZ, c030n.LIZ) && this.LIZIZ == c030n.LIZIZ && Intrinsics.areEqual(this.LIZJ, c030n.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        List<String> list = this.LIZJ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoStrategyCenterPortraitConfig(name=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", list=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C030N() {
        this("", 2, CollectionsKt__CollectionsKt.emptyList());
    }

    public final boolean LIZLLL() {
        List<String> list;
        String str = this.LIZ;
        if (str == null || str.length() <= 0 || (list = this.LIZJ) == null || !(!list.isEmpty())) {
            return false;
        }
        return true;
    }

    public C030N(String str, int i, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = list;
    }
}
