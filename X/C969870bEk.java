package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969870bEk {

    @SerializedName("white_list")
    public List<Integer> LIZ;

    @SerializedName("max_width")
    public Integer LIZIZ;

    @SerializedName("default_max_width")
    public Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969870bEk)) {
            return false;
        }
        C969870bEk c969870bEk = (C969870bEk) obj;
        return Intrinsics.areEqual(this.LIZ, c969870bEk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c969870bEk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c969870bEk.LIZJ);
    }

    public final int hashCode() {
        List<Integer> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleMaxWidthWhitListConfig(whiteList=");
        sb.append(this.LIZ);
        sb.append(", maxWidth=");
        sb.append(this.LIZIZ);
        sb.append(", defaultMaxWidth=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final List<Integer> LIZJ() {
        return this.LIZ;
    }

    public C969870bEk() {
        this(null, 112, 74);
    }

    public C969870bEk(List<Integer> list, Integer num, Integer num2) {
        this.LIZ = list;
        this.LIZIZ = num;
        this.LIZJ = num2;
    }
}
