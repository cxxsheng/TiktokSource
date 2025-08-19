package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0unj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721920unj {

    @SerializedName("iu")
    public final UrlModel LIZ;

    @SerializedName("t")
    public final String LIZIZ;

    @SerializedName("tcwb")
    public String LIZJ;

    @SerializedName("tc")
    public String LIZLLL;

    @SerializedName("bbcwb")
    public String LJ;

    @SerializedName("bbc")
    public String LJFF;

    @SerializedName("cde")
    public long LJI;

    @SerializedName("bt")
    public int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1721920unj)) {
            return false;
        }
        C1721920unj c1721920unj = (C1721920unj) obj;
        return Intrinsics.areEqual(this.LIZ, c1721920unj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1721920unj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1721920unj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1721920unj.LIZLLL) && Intrinsics.areEqual(this.LJ, c1721920unj.LJ) && Intrinsics.areEqual(this.LJFF, c1721920unj.LJFF) && this.LJI == c1721920unj.LJI && this.LJII == c1721920unj.LJII;
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        long j = this.LJI;
        return ((iHashCode6 + ((int) (j ^ (j >>> 32)))) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SnapActionBarData(imageUrl=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", textColorWithBg=");
        sb.append(this.LIZJ);
        sb.append(", textColor=");
        sb.append(this.LIZLLL);
        sb.append(", buttonBackgroundColorWithBg=");
        sb.append(this.LJ);
        sb.append(", buttonBackgroundColor=");
        sb.append(this.LJFF);
        sb.append(", countdownEnd=");
        sb.append(this.LJI);
        sb.append(", buttonType=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LJII;
    }

    public final long LIZLLL() {
        return this.LJI;
    }

    public final UrlModel LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    public C1721920unj() {
        this(null, "", "", "", "", "", 0L, 0);
    }

    public C1721920unj(UrlModel urlModel, String str, String str2, String str3, String str4, String str5, long j, int i) {
        this.LIZ = urlModel;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = j;
        this.LJII = i;
    }
}
