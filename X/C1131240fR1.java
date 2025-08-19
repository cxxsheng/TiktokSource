package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fR1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131240fR1 {

    @SerializedName("duration")
    public final long LIZ;

    @SerializedName("lottie_url")
    public final String LIZIZ;

    @SerializedName("text_color")
    public final String LIZJ;

    @SerializedName("counting_text")
    public final String LIZLLL;

    @SerializedName("done_text")
    public final String LJ;

    @SerializedName("done_toast")
    public final String LJFF;

    @SerializedName("disappear_after_done")
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1131240fR1)) {
            return false;
        }
        C1131240fR1 c1131240fR1 = (C1131240fR1) obj;
        return this.LIZ == c1131240fR1.LIZ && Intrinsics.areEqual(this.LIZIZ, c1131240fR1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1131240fR1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1131240fR1.LIZLLL) && Intrinsics.areEqual(this.LJ, c1131240fR1.LJ) && Intrinsics.areEqual(this.LJFF, c1131240fR1.LJFF) && this.LJI == c1131240fR1.LJI;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        return ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdTaskPendantData(duration=");
        sb.append(this.LIZ);
        sb.append(", lottieUrl=");
        sb.append(this.LIZIZ);
        sb.append(", textColor=");
        sb.append(this.LIZJ);
        sb.append(", countingText=");
        sb.append(this.LIZLLL);
        sb.append(", doneText=");
        sb.append(this.LJ);
        sb.append(", doneToast=");
        sb.append(this.LJFF);
        sb.append(", disappearAfterDone=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final long LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public C1131240fR1() {
        this(0L, null, null, null, null, null, false);
    }

    public C1131240fR1(long j, String str, String str2, String str3, String str4, String str5, boolean z) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = z;
    }
}
