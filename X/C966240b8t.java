package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966240b8t {

    @SerializedName("tab_count_limit")
    public final Integer LIZ;

    @SerializedName("tab_distance_limit")
    public final Integer LIZIZ;

    @SerializedName("tab_leave_time_limit")
    public final Integer LIZJ;

    @SerializedName("black_tab_list")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966240b8t)) {
            return false;
        }
        C966240b8t c966240b8t = (C966240b8t) obj;
        return Intrinsics.areEqual(this.LIZ, c966240b8t.LIZ) && Intrinsics.areEqual(this.LIZIZ, c966240b8t.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c966240b8t.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c966240b8t.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List<String> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabSelectRule(tabCountLimit=");
        sb.append(this.LIZ);
        sb.append(", tabDistanceLimit=");
        sb.append(this.LIZIZ);
        sb.append(", tabLeaveTimeLimit=");
        sb.append(this.LIZJ);
        sb.append(", blackTabList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public C966240b8t() {
        this(-1, 0, -1, null);
    }

    public final boolean LJ() {
        Integer num;
        Integer num2;
        Integer num3 = this.LIZ;
        if (num3 == null || num3.intValue() < 1 || (num = this.LIZIZ) == null || num.intValue() < 0 || (num2 = this.LIZJ) == null || num2.intValue() < 0) {
            return false;
        }
        return true;
    }

    public C966240b8t(Integer num, Integer num2, Integer num3, List<String> list) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = list;
    }
}
