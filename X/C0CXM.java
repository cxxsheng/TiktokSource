package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXM, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CXM {

    @SerializedName("white")
    public final Map<String, Object> LIZ;

    @SerializedName("black")
    public final List<String> LIZIZ;

    @SerializedName("need_recommend_info")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CXM)) {
            return false;
        }
        C0CXM c0cxm = (C0CXM) obj;
        return Intrinsics.areEqual(this.LIZ, c0cxm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cxm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cxm.LIZJ);
    }

    public final int hashCode() {
        Map<String, Object> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallDrainageOptInnerConfig(whiteMap=");
        sb.append(this.LIZ);
        sb.append(", blackList=");
        sb.append(this.LIZIZ);
        sb.append(", isNeedRecommend=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, Object> LIZIZ() {
        return this.LIZ;
    }

    public C0CXM() {
        this(null, null, null);
    }

    public C0CXM(Map<String, Object> map, List<String> list, Integer num) {
        this.LIZ = map;
        this.LIZIZ = list;
        this.LIZJ = num;
    }
}
