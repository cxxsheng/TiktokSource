package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bmN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990720bmN {

    @SerializedName("frequency")
    public final C990730bmO LIZ;

    @SerializedName("max_guide_times")
    public final int LIZIZ;

    @SerializedName("guide_text")
    public final String LIZJ;

    @SerializedName("full_btn_name")
    public final String LIZLLL;

    @SerializedName("dual_btn_name")
    public final String LJ;

    @SerializedName("confirm_text")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C990720bmN)) {
            return false;
        }
        C990720bmN c990720bmN = (C990720bmN) obj;
        return Intrinsics.areEqual(this.LIZ, c990720bmN.LIZ) && this.LIZIZ == c990720bmN.LIZIZ && Intrinsics.areEqual(this.LIZJ, c990720bmN.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c990720bmN.LIZLLL) && Intrinsics.areEqual(this.LJ, c990720bmN.LJ) && Intrinsics.areEqual(this.LJFF, c990720bmN.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FullSwitchGuideRule(frequency=");
        sb.append(this.LIZ);
        sb.append(", maxGuideTimes=");
        sb.append(this.LIZIZ);
        sb.append(", guideText=");
        sb.append(this.LIZJ);
        sb.append(", fullBtnName=");
        sb.append(this.LIZLLL);
        sb.append(", dualBtnName=");
        sb.append(this.LJ);
        sb.append(", confirmText=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final C990730bmO LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public C990720bmN() {
        this(new C990730bmO(0, 0), 0, null, null, null, null);
    }

    public C990720bmN(C990730bmO frequency, int i, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        this.LIZ = frequency;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
    }
}
