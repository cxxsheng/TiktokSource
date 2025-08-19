package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TgM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757230TgM {

    @SerializedName("first_tips_content")
    public String LIZ;

    @SerializedName("secondary_tips_content_new_user")
    public String LIZIZ;

    @SerializedName("secondary_tips_content_regular_user")
    public String LIZJ;

    @SerializedName("step_1_progress_percentage")
    public Integer LIZLLL;

    @SerializedName("step_1_update_progress_interval")
    public Float LJ;

    @SerializedName("step_2_progress_percentage")
    public Integer LJFF;

    @SerializedName("step_2_update_progress_interval")
    public Float LJI;

    @SerializedName("step_3_progress_percentage")
    public Integer LJII;

    @SerializedName("step_3_update_progress_interval")
    public Float LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C757230TgM)) {
            return false;
        }
        C757230TgM c757230TgM = (C757230TgM) obj;
        return Intrinsics.areEqual(this.LIZ, c757230TgM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c757230TgM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c757230TgM.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c757230TgM.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c757230TgM.LJ) && Intrinsics.areEqual(this.LJFF, c757230TgM.LJFF) && Intrinsics.areEqual((Object) this.LJI, (Object) c757230TgM.LJI) && Intrinsics.areEqual(this.LJII, c757230TgM.LJII) && Intrinsics.areEqual((Object) this.LJIIIIZZ, (Object) c757230TgM.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.LJ;
        int iHashCode5 = (iHashCode4 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Float f3 = this.LJIIIIZZ;
        return iHashCode8 + (f3 != null ? f3.hashCode() : 0);
    }

    public C757230TgM() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final int LIZ() {
        Integer num = this.LIZLLL;
        if (num != null) {
            return num.intValue();
        }
        return 20;
    }

    public final long LIZIZ() {
        Float f = this.LJ;
        if (f != null) {
            return (long) (f.floatValue() * 1000);
        }
        return 100L;
    }

    public final int LIZJ() {
        int iIntValue;
        int iLIZ = LIZ();
        Integer num = this.LJFF;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 40;
        }
        return iLIZ + iIntValue;
    }

    public final long LIZLLL() {
        Float f = this.LJI;
        if (f != null) {
            return (long) (f.floatValue() * 1000);
        }
        return 100L;
    }

    public final int LJ() {
        int iIntValue;
        int iLIZJ = LIZJ();
        Integer num = this.LJII;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 40;
        }
        return iLIZJ + iIntValue;
    }

    public final long LJFF() {
        Float f = this.LJIIIIZZ;
        if (f != null) {
            return (long) (f.floatValue() * 1000);
        }
        return 400L;
    }

    public final String LJI() {
        String str = this.LIZJ;
        if (str == null) {
            String string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f1104e7);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return str;
    }

    public final String LJII() {
        String str = this.LIZIZ;
        if (str == null) {
            String string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f1104e8);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return str;
    }

    public final String LJIIIIZZ() {
        String str = this.LIZ;
        if (str == null) {
            String string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f1104e9);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return str;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadingInfo(firstTipsContent=");
        sb.append(this.LIZ);
        sb.append(", secondaryTipsContentNewUser=");
        sb.append(this.LIZIZ);
        sb.append(", secondaryTipsContentRegularUser=");
        sb.append(this.LIZJ);
        sb.append(", step1ProgressPercentage=");
        sb.append(this.LIZLLL);
        sb.append(", step1UpdateProgressInterval=");
        sb.append(this.LJ);
        sb.append(", step2ProgressPercentage=");
        sb.append(this.LJFF);
        sb.append(", step2UpdateProgressInterval=");
        sb.append(this.LJI);
        sb.append(", step3ProgressPercentage=");
        sb.append(this.LJII);
        sb.append(", step3UpdateProgressInterval=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C757230TgM(String str, String str2, String str3, Integer num, Float f, Integer num2, Float f2, Integer num3, Float f3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = f;
        this.LJFF = num2;
        this.LJI = f2;
        this.LJII = num3;
        this.LJIIIIZZ = f3;
    }
}
