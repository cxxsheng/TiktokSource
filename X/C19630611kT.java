package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11kT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19630611kT {

    @SerializedName("float_type")
    public final String LIZ;

    @SerializedName("progress_text_color")
    public final String LIZIZ;

    @SerializedName("progress_color")
    public final String LIZJ;

    @SerializedName("immediately_play_title")
    public final String LIZLLL;

    @SerializedName("download_while_play_title")
    public final String LJ;

    @SerializedName("map_play_small_button_text")
    public final String LJFF;

    @SerializedName("map_play_big_button_text")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19630611kT)) {
            return false;
        }
        C19630611kT c19630611kT = (C19630611kT) obj;
        return Intrinsics.areEqual(this.LIZ, c19630611kT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19630611kT.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19630611kT.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19630611kT.LIZLLL) && Intrinsics.areEqual(this.LJ, c19630611kT.LJ) && Intrinsics.areEqual(this.LJFF, c19630611kT.LJFF) && Intrinsics.areEqual(this.LJI, c19630611kT.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDownloadUIStyle(floatType=");
        sb.append(this.LIZ);
        sb.append(", progressTextColor=");
        sb.append(this.LIZIZ);
        sb.append(", progressColor=");
        sb.append(this.LIZJ);
        sb.append(", immediatelyPlayText=");
        sb.append(this.LIZLLL);
        sb.append(", downloadWhilePlayText=");
        sb.append(this.LJ);
        sb.append(", smallButtonText=");
        sb.append(this.LJFF);
        sb.append(", bigButtonText=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public C19630611kT() {
        this(null, null, null, null, null, null, null);
    }

    public C19630611kT(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
    }
}
