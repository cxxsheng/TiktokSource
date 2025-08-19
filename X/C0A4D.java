package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A4D, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A4D {

    @SerializedName("flagship_icon")
    public final ECUrlModel LIZ;

    @SerializedName("flagship_desc")
    public final String LIZIZ;

    @SerializedName("flagship_color")
    public final String LIZJ;

    @SerializedName("flagship_band_icon")
    public final ECUrlModel LIZLLL;

    @SerializedName("flagship_desc_color")
    public final String LJ;

    @SerializedName("flagship_version")
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0A4D)) {
            return false;
        }
        C0A4D c0a4d = (C0A4D) obj;
        return Intrinsics.areEqual(this.LIZ, c0a4d.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0a4d.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0a4d.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0a4d.LIZLLL) && Intrinsics.areEqual(this.LJ, c0a4d.LJ) && Intrinsics.areEqual(this.LJFF, c0a4d.LJFF);
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.LIZ;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJFF;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeFlagshipShopStyle(flagShipIcon=");
        sb.append(this.LIZ);
        sb.append(", flagShipDesc=");
        sb.append(this.LIZIZ);
        sb.append(", flagShipColor=");
        sb.append(this.LIZJ);
        sb.append(", flagShipBackground=");
        sb.append(this.LIZLLL);
        sb.append(", flagShipDescColor=");
        sb.append(this.LJ);
        sb.append(", flagShipVersion=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0A4D() {
        this(null, null, null, null, null, null);
    }

    public C0A4D(ECUrlModel eCUrlModel, String str, String str2, ECUrlModel eCUrlModel2, String str3, Integer num) {
        this.LIZ = eCUrlModel;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = eCUrlModel2;
        this.LJ = str3;
        this.LJFF = num;
    }
}
