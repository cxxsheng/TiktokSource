package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hgR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217680hgR {

    @SerializedName("show_type")
    public final int LIZ;

    @SerializedName("ecom_intent_type")
    public final int LIZIZ;

    @SerializedName("guide_text")
    public final String LIZJ;

    @SerializedName("guide_show_times")
    public final Integer LIZLLL;

    @SerializedName("guide_show_duration")
    public final Integer LJ;

    @SerializedName("max_show_times_daily")
    public final Integer LJFF;

    @SerializedName("max_sequence_hours_not_click")
    public final Float LJI;

    @SerializedName("max_sequence_show_times_not_click")
    public final Integer LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1217680hgR)) {
            return false;
        }
        C1217680hgR c1217680hgR = (C1217680hgR) obj;
        return this.LIZ == c1217680hgR.LIZ && this.LIZIZ == c1217680hgR.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1217680hgR.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1217680hgR.LIZLLL) && Intrinsics.areEqual(this.LJ, c1217680hgR.LJ) && Intrinsics.areEqual(this.LJFF, c1217680hgR.LJFF) && Intrinsics.areEqual((Object) this.LJI, (Object) c1217680hgR.LJI) && Intrinsics.areEqual(this.LJII, c1217680hgR.LJII);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Float f = this.LJI;
        int iHashCode5 = (iHashCode4 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num4 = this.LJII;
        return iHashCode5 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisualSearchDetailTopBarConfig(showType=");
        sb.append(this.LIZ);
        sb.append(", ecomIntentType=");
        sb.append(this.LIZIZ);
        sb.append(", guideText=");
        sb.append(this.LIZJ);
        sb.append(", guideShowTimes=");
        sb.append(this.LIZLLL);
        sb.append(", guideShowDuration=");
        sb.append(this.LJ);
        sb.append(", maxShowTimesDaily=");
        sb.append(this.LJFF);
        sb.append(", maxSequenceHoursNotClick=");
        sb.append(this.LJI);
        sb.append(", maxSequenceShowTimesNotClick=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final Float LJ() {
        return this.LJI;
    }

    public final Integer LJFF() {
        return this.LJII;
    }

    public final Integer LJI() {
        return this.LJFF;
    }

    public final int LJII() {
        return this.LIZ;
    }

    public C1217680hgR() {
        this(0, 0, null, null, null, null, null, null);
    }

    public C1217680hgR(int i, int i2, String str, Integer num, Integer num2, Integer num3, Float f, Integer num4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = num;
        this.LJ = num2;
        this.LJFF = num3;
        this.LJI = f;
        this.LJII = num4;
    }
}
