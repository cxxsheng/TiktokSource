package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vGD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739580vGD {

    @SerializedName("uri")
    public final String LIZ;

    @SerializedName("sticker_type")
    public final int LIZIZ;

    @SerializedName("display_name")
    public final String LIZJ;

    @SerializedName("format")
    public final String LIZLLL;

    @SerializedName("width")
    public final int LJ;

    @SerializedName("height")
    public final int LJFF;

    @SerializedName("md5")
    public final String LJI;

    @SerializedName("sticker_info_source")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1739580vGD)) {
            return false;
        }
        C1739580vGD c1739580vGD = (C1739580vGD) obj;
        return Intrinsics.areEqual(this.LIZ, c1739580vGD.LIZ) && this.LIZIZ == c1739580vGD.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1739580vGD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1739580vGD.LIZLLL) && this.LJ == c1739580vGD.LJ && this.LJFF == c1739580vGD.LJFF && Intrinsics.areEqual(this.LJI, c1739580vGD.LJI) && Intrinsics.areEqual(this.LJII, c1739580vGD.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJ) * 31) + this.LJFF) * 31;
        String str4 = this.LJI;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmojiUploadItem(uri=");
        sb.append(this.LIZ);
        sb.append(", stickerType=");
        sb.append(this.LIZIZ);
        sb.append(", displayName=");
        sb.append(this.LIZJ);
        sb.append(", format=");
        sb.append(this.LIZLLL);
        sb.append(", width=");
        sb.append(this.LJ);
        sb.append(", height=");
        sb.append(this.LJFF);
        sb.append(", md5=");
        sb.append(this.LJI);
        sb.append(", sticker_info_source=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1739580vGD() {
        this(null, 0, null, null, 0, 0, null, null);
    }

    public C1739580vGD(String str, int i, String str2, String str3, int i2, int i3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = str4;
        this.LJII = str5;
    }
}
