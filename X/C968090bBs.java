package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968090bBs {

    @SerializedName("media_type")
    public final Integer LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("card_id")
    public final String LIZJ;

    @SerializedName("deeplink")
    public final String LIZLLL;

    @SerializedName("h5")
    public final String LJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJFF;

    @SerializedName("desc")
    public final String LJI;

    @SerializedName("backgroud_pic")
    public final String LJII;

    @SerializedName("status")
    public final Integer LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968090bBs)) {
            return false;
        }
        C968090bBs c968090bBs = (C968090bBs) obj;
        return Intrinsics.areEqual(this.LIZ, c968090bBs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968090bBs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968090bBs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c968090bBs.LIZLLL) && Intrinsics.areEqual(this.LJ, c968090bBs.LJ) && Intrinsics.areEqual(this.LJFF, c968090bBs.LJFF) && Intrinsics.areEqual(this.LJI, c968090bBs.LJI) && Intrinsics.areEqual(this.LJII, c968090bBs.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c968090bBs.LJIIIIZZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        return iHashCode8 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Activity(mediaType=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", cardId=");
        sb.append(this.LIZJ);
        sb.append(", deeplink=");
        sb.append(this.LIZLLL);
        sb.append(", h5=");
        sb.append(this.LJ);
        sb.append(", title=");
        sb.append(this.LJFF);
        sb.append(", desc=");
        sb.append(this.LJI);
        sb.append(", backgroundPic=");
        sb.append(this.LJII);
        sb.append(", status=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public C968090bBs() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C968090bBs(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = num2;
    }
}
