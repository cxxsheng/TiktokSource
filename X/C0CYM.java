package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYM, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CYM {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("desc")
    public final String LIZJ;

    @SerializedName("cover")
    public final ECUrlModel LIZLLL;

    @SerializedName("sub_title")
    public final String LJ;

    @SerializedName("board_type_info")
    public final C01X7 LJFF;

    @SerializedName("link")
    public final String LJI;

    @SerializedName("type_icon")
    public final ECUrlModel LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CYM)) {
            return false;
        }
        C0CYM c0cym = (C0CYM) obj;
        return Intrinsics.areEqual(this.LIZ, c0cym.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cym.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cym.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0cym.LIZLLL) && Intrinsics.areEqual(this.LJ, c0cym.LJ) && Intrinsics.areEqual(this.LJFF, c0cym.LJFF) && Intrinsics.areEqual(this.LJI, c0cym.LJI) && Intrinsics.areEqual(this.LJII, c0cym.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C01X7 c01x7 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c01x7 == null ? 0 : c01x7.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.LJII;
        return iHashCode7 + (eCUrlModel2 != null ? eCUrlModel2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rank(id=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", desc=");
        sb.append(this.LIZJ);
        sb.append(", cover=");
        sb.append(this.LIZLLL);
        sb.append(", subTitle=");
        sb.append(this.LJ);
        sb.append(", boardTypeInfo=");
        sb.append(this.LJFF);
        sb.append(", link=");
        sb.append(this.LJI);
        sb.append(", typeIcon=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C0CYM() {
        this(null, null, null, null, null, null, null, null);
    }

    public C0CYM(String str, String str2, String str3, ECUrlModel eCUrlModel, String str4, C01X7 c01x7, String str5, ECUrlModel eCUrlModel2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = eCUrlModel;
        this.LJ = str4;
        this.LJFF = c01x7;
        this.LJI = str5;
        this.LJII = eCUrlModel2;
    }
}
