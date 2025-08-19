package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nyy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615890Nyy {

    @SerializedName("main_title")
    public final String LIZ;

    @SerializedName("header_icon")
    public final ECUrlModel LIZIZ;

    @SerializedName("item_img")
    public final List<ECUrlModel> LIZJ;

    @SerializedName("sub_title")
    public final String LIZLLL;

    @SerializedName("schema")
    public final String LJ;

    @SerializedName("bubble_type")
    public final Integer LJFF;

    @SerializedName("guide_bubble_text")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C615890Nyy)) {
            return false;
        }
        C615890Nyy c615890Nyy = (C615890Nyy) obj;
        return Intrinsics.areEqual(this.LIZ, c615890Nyy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c615890Nyy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c615890Nyy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c615890Nyy.LIZLLL) && Intrinsics.areEqual(this.LJ, c615890Nyy.LJ) && Intrinsics.areEqual(this.LJFF, c615890Nyy.LJFF) && Intrinsics.areEqual(this.LJI, c615890Nyy.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        List<ECUrlModel> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJI;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowBubbleDTO(mainTitle=");
        sb.append(this.LIZ);
        sb.append(", headerIcon=");
        sb.append(this.LIZIZ);
        sb.append(", itemImgs=");
        sb.append(this.LIZJ);
        sb.append(", subTitle=");
        sb.append(this.LIZLLL);
        sb.append(", schema=");
        sb.append(this.LJ);
        sb.append(", bubbleType=");
        sb.append(this.LJFF);
        sb.append(", guideBubbleText=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final ECUrlModel LIZJ() {
        return this.LIZIZ;
    }

    public final List<ECUrlModel> LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public C615890Nyy() {
        this(null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C615890Nyy(String str, ECUrlModel eCUrlModel, List<? extends ECUrlModel> list, String str2, String str3, Integer num, String str4) {
        this.LIZ = str;
        this.LIZIZ = eCUrlModel;
        this.LIZJ = list;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = num;
        this.LJI = str4;
    }
}
