package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237441Cax {

    @SerializedName("toast_text_first_line")
    public String LIZ;

    @SerializedName("toast_text_second_line")
    public String LIZIZ;

    @SerializedName("confirm_button_text")
    public String LIZJ;

    @SerializedName("cancel_button_text")
    public String LIZLLL;

    @SerializedName("cover")
    public UrlModel LJ;

    @SerializedName("toast_text_growth")
    public String LJFF;

    @SerializedName("confirm_button_text_growth")
    public String LJI;

    @SerializedName("growth_task_reward_config")
    public C960840b0B LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2237441Cax)) {
            return false;
        }
        C2237441Cax c2237441Cax = (C2237441Cax) obj;
        return Intrinsics.areEqual(this.LIZ, c2237441Cax.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2237441Cax.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2237441Cax.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2237441Cax.LIZLLL) && Intrinsics.areEqual(this.LJ, c2237441Cax.LJ) && Intrinsics.areEqual(this.LJFF, c2237441Cax.LJFF) && Intrinsics.areEqual(this.LJI, c2237441Cax.LJI) && Intrinsics.areEqual(this.LJII, c2237441Cax.LJII);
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
        UrlModel urlModel = this.LJ;
        int iHashCode5 = (iHashCode4 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        C960840b0B c960840b0B = this.LJII;
        return iHashCode7 + (c960840b0B != null ? c960840b0B.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIConfig(text=");
        sb.append(this.LIZ);
        sb.append(", hint=");
        sb.append(this.LIZIZ);
        sb.append(", confirmBtnText=");
        sb.append(this.LIZJ);
        sb.append(", cancelBtnText=");
        sb.append(this.LIZLLL);
        sb.append(", cover=");
        sb.append(this.LJ);
        sb.append(", toastTextGrowth=");
        sb.append(this.LJFF);
        sb.append(", confirmBtnTextGrowth=");
        sb.append(this.LJI);
        sb.append(", growthTaskRewardConfig=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2237441Cax() {
        this(null, null, null, null, null, null, null, null);
    }

    public C2237441Cax(String str, String str2, String str3, String str4, UrlModel urlModel, String str5, String str6, C960840b0B c960840b0B) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = urlModel;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = c960840b0B;
    }
}
