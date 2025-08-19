package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675430tak {

    @SerializedName("enable_guidance")
    public final Boolean LIZ;

    @SerializedName("play_threshold")
    public final Float LIZIZ;

    @SerializedName("text_plan")
    public final String LIZJ;

    @SerializedName("is_low_publish_activeness")
    public final Boolean LIZLLL;

    @SerializedName("is_50+")
    public final Boolean LJ;

    @SerializedName("every_day_count")
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1675430tak)) {
            return false;
        }
        C1675430tak c1675430tak = (C1675430tak) obj;
        return Intrinsics.areEqual(this.LIZ, c1675430tak.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c1675430tak.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1675430tak.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1675430tak.LIZLLL) && Intrinsics.areEqual(this.LJ, c1675430tak.LJ) && Intrinsics.areEqual(this.LJFF, c1675430tak.LJFF);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Float f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num = this.LJFF;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicNewGuidanceConfig(enableGuidance=");
        sb.append(this.LIZ);
        sb.append(", playThreshold=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(", isLowPublishActiveness=");
        sb.append(this.LIZLLL);
        sb.append(", isOver50=");
        sb.append(this.LJ);
        sb.append(", everyDayCount=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LJFF;
    }

    public final Float LIZJ() {
        return this.LIZIZ;
    }

    public final Boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final Boolean LJ() {
        return this.LJ;
    }

    public C1675430tak() {
        this(Boolean.FALSE, Float.valueOf(0.0f), "", Boolean.FALSE, Boolean.FALSE, 0);
    }

    public C1675430tak(Boolean bool, Float f, String str, Boolean bool2, Boolean bool3, Integer num) {
        this.LIZ = bool;
        this.LIZIZ = f;
        this.LIZJ = str;
        this.LIZLLL = bool2;
        this.LJ = bool3;
        this.LJFF = num;
    }
}
