package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tan, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675460tan {

    @SerializedName("enable_guidance")
    public final boolean LIZ;

    @SerializedName("play_complete_threshold")
    public final int LIZIZ;

    @SerializedName("text_plan")
    public final String LIZJ;

    @SerializedName("judge_by_usage_count")
    public final boolean LIZLLL;

    @SerializedName("usage_count_threshold")
    public final int LJ;

    @SerializedName("music_length_threshold")
    public final int LJFF;

    @SerializedName("show_internal_hours")
    public final int LJI;

    @SerializedName("next_to_record")
    public final boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1675460tan)) {
            return false;
        }
        C1675460tan c1675460tan = (C1675460tan) obj;
        return this.LIZ == c1675460tan.LIZ && this.LIZIZ == c1675460tan.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1675460tan.LIZJ) && this.LIZLLL == c1675460tan.LIZLLL && this.LJ == c1675460tan.LJ && this.LJFF == c1675460tan.LJFF && this.LJI == c1675460tan.LJI && this.LJII == c1675460tan.LJII;
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return ((((((((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicGuidanceConfig(enableGuidance=");
        sb.append(this.LIZ);
        sb.append(", playCompleteThreshold=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(", judgeByUsageCount=");
        sb.append(this.LIZLLL);
        sb.append(", usageCountThreshold=");
        sb.append(this.LJ);
        sb.append(", musicLengthThreshold=");
        sb.append(this.LJFF);
        sb.append(", internalHours=");
        sb.append(this.LJI);
        sb.append(", nextToRecord=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LJ;
    }

    public C1675460tan() {
        this(false, 1, "", false, 0, 0, 0, false);
    }

    public C1675460tan(boolean z, int i, String str, boolean z2, int i2, int i3, int i4, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = z2;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = i4;
        this.LJII = z3;
    }
}
