package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NaT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C600700NaT {

    @SerializedName("score_icon")
    public final ECUrlModel LIZ;

    @SerializedName("score_icon_half")
    public final ECUrlModel LIZIZ;

    @SerializedName("score_icon_empty")
    public final ECUrlModel LIZJ;

    @SerializedName("font_color")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C600700NaT)) {
            return false;
        }
        C600700NaT c600700NaT = (C600700NaT) obj;
        return Intrinsics.areEqual(this.LIZ, c600700NaT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c600700NaT.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c600700NaT.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c600700NaT.LIZLLL);
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.LIZ;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        ECUrlModel eCUrlModel2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        ECUrlModel eCUrlModel3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (eCUrlModel3 == null ? 0 : eCUrlModel3.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopScoreInfo(scoreIcon=");
        sb.append(this.LIZ);
        sb.append(", scoreIconHalf=");
        sb.append(this.LIZIZ);
        sb.append(", scoreIconEmpty=");
        sb.append(this.LIZJ);
        sb.append(", fontColor=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final ECUrlModel LIZIZ() {
        return this.LIZ;
    }

    public final ECUrlModel LIZJ() {
        return this.LIZJ;
    }

    public final ECUrlModel LIZLLL() {
        return this.LIZIZ;
    }

    public C600700NaT() {
        this(null, null, null, null);
    }

    public C600700NaT(ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, ECUrlModel eCUrlModel3, String str) {
        this.LIZ = eCUrlModel;
        this.LIZIZ = eCUrlModel2;
        this.LIZJ = eCUrlModel3;
        this.LIZLLL = str;
    }
}
