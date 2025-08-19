package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mlx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C582340Mlx {

    @SerializedName("first_lynx_total_count")
    public final Integer LIZ;

    @SerializedName("first_lynx_preload_success_count")
    public final Integer LIZIZ;

    @SerializedName("t_preload_schema_start")
    public final Long LIZJ;

    @SerializedName("t_preload_schema_end")
    public final Long LIZLLL;

    @SerializedName("preload_interrupted")
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C582340Mlx)) {
            return false;
        }
        C582340Mlx c582340Mlx = (C582340Mlx) obj;
        return Intrinsics.areEqual(this.LIZ, c582340Mlx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c582340Mlx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c582340Mlx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c582340Mlx.LIZLLL) && Intrinsics.areEqual(this.LJ, c582340Mlx.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num3 = this.LJ;
        return iHashCode4 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadTemplateBean(totalCount=");
        sb.append(this.LIZ);
        sb.append(", successCount=");
        sb.append(this.LIZIZ);
        sb.append(", startTime=");
        sb.append(this.LIZJ);
        sb.append(", endTime=");
        sb.append(this.LIZLLL);
        sb.append(", interrupted=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public C582340Mlx() {
        this(null, null, null, null, null);
    }

    public static C582340Mlx LIZ(C582340Mlx c582340Mlx, Integer num, Integer num2) {
        Long l = c582340Mlx.LIZJ;
        Long l2 = c582340Mlx.LIZLLL;
        Integer num3 = c582340Mlx.LJ;
        c582340Mlx.getClass();
        return new C582340Mlx(num, num2, l, l2, num3);
    }

    public C582340Mlx(Integer num, Integer num2, Long l, Long l2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = l;
        this.LIZLLL = l2;
        this.LJ = num3;
    }
}
