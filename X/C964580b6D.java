package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964580b6D {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("try_enable_time")
    public final Integer LIZIZ;

    @SerializedName("enable_any_scene")
    public final Boolean LIZJ;

    @SerializedName("wait_time")
    public final Long LIZLLL;

    @SerializedName("handler_list")
    public final List<String> LJ;

    @SerializedName("hot_switch_apply")
    public final Boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964580b6D)) {
            return false;
        }
        C964580b6D c964580b6D = (C964580b6D) obj;
        return Intrinsics.areEqual(this.LIZ, c964580b6D.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964580b6D.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964580b6D.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c964580b6D.LIZLLL) && Intrinsics.areEqual(this.LJ, c964580b6D.LJ) && Intrinsics.areEqual(this.LJFF, c964580b6D.LJFF);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        List<String> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool3 = this.LJFF;
        return iHashCode5 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HpHomeDataProcessOptConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", tryEnableTime=");
        sb.append(this.LIZIZ);
        sb.append(", enableAnyScene=");
        sb.append(this.LIZJ);
        sb.append(", waitTime=");
        sb.append(this.LIZLLL);
        sb.append(", handlerList=");
        sb.append(this.LJ);
        sb.append(", hotSwitchApply=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LJ;
    }

    public final Boolean LIZLLL() {
        return this.LJFF;
    }

    public final Integer LJ() {
        return this.LIZIZ;
    }

    public final Long LJFF() {
        return this.LIZLLL;
    }

    public C964580b6D() {
        this(null, null, null, null, null, null);
    }

    public C964580b6D(Boolean bool, Integer num, Boolean bool2, Long l, List<String> list, Boolean bool3) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = bool2;
        this.LIZLLL = l;
        this.LJ = list;
        this.LJFF = bool3;
    }
}
