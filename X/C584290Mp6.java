package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mp6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C584290Mp6 {

    @SerializedName("pre_bind_page")
    public final Integer LIZ;

    @SerializedName("pre_bind_timing")
    public final Integer LIZIZ;

    @SerializedName("pre_bind_count_resume")
    public final Integer LIZJ;

    @SerializedName("pre_bind_instant_end")
    public final Integer LIZLLL;

    @SerializedName("pre_bind_count_load_more")
    public final Integer LJ;

    @SerializedName("pre_bind_count_user_behavior")
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C584290Mp6)) {
            return false;
        }
        C584290Mp6 c584290Mp6 = (C584290Mp6) obj;
        return Intrinsics.areEqual(this.LIZ, c584290Mp6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c584290Mp6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c584290Mp6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c584290Mp6.LIZLLL) && Intrinsics.areEqual(this.LJ, c584290Mp6.LJ) && Intrinsics.areEqual(this.LJFF, c584290Mp6.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJFF;
        return iHashCode5 + (num6 != null ? num6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallPreBindSetting(preBindPage=");
        sb.append(this.LIZ);
        sb.append(", preBindTiming=");
        sb.append(this.LIZIZ);
        sb.append(", preBindCountResume=");
        sb.append(this.LIZJ);
        sb.append(", preBindInstantEnd=");
        sb.append(this.LIZLLL);
        sb.append(", preBindCountLoadMore=");
        sb.append(this.LJ);
        sb.append(", preBindCountUserBehavior=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LJFF;
    }

    public final Integer LIZLLL() {
        return this.LIZLLL;
    }

    public final Integer LJ() {
        return this.LIZ;
    }

    public final Integer LJFF() {
        return this.LIZIZ;
    }

    public C584290Mp6() {
        this(null, null, null, null, null, null);
    }

    public C584290Mp6(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = num5;
        this.LJFF = num6;
    }
}
