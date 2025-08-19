package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XV2, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XV2 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("light_icon")
    public final String LIZIZ;

    @SerializedName("dark_icon")
    public final String LIZJ;

    @SerializedName("component_id")
    public final String LIZLLL;

    @SerializedName("business_id")
    public final String LJ;

    @SerializedName("schema")
    public final String LJFF;

    @SerializedName("activity_name")
    public final String LJI;

    @SerializedName("delay")
    public final int LJII;

    @SerializedName("amount")
    public final int LJIIIIZZ;

    @SerializedName("caption_type")
    public final String LJIIIZ;

    @SerializedName("backup_toast")
    public final String LJIIJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final HashMap<String, Object> LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XV2)) {
            return false;
        }
        C0XV2 c0xv2 = (C0XV2) obj;
        return Intrinsics.areEqual(this.LIZ, c0xv2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xv2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0xv2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0xv2.LIZLLL) && Intrinsics.areEqual(this.LJ, c0xv2.LJ) && Intrinsics.areEqual(this.LJFF, c0xv2.LJFF) && Intrinsics.areEqual(this.LJI, c0xv2.LJI) && this.LJII == c0xv2.LJII && this.LJIIIIZZ == c0xv2.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c0xv2.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0xv2.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0xv2.LJIIJJI);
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
        int iHashCode7 = (((((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31;
        String str8 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        HashMap<String, Object> map = this.LJIIJJI;
        return iHashCode9 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "Caption(title=" + this.LIZ + ", light_icon=" + this.LIZIZ + ", dark_icon=" + this.LIZJ + ", component_id=" + this.LIZLLL + ", business_id=" + this.LJ + ", schema=" + this.LJFF + ", activityName=" + this.LJI + ", delayMs=" + this.LJII + ", amount=" + this.LJIIIIZZ + ", captionType=" + this.LJIIIZ + ", backUpToast=" + this.LJIIJ + ", extra=" + this.LJIIJJI + ')';
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final int LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZJ() {
        return this.LJIIJ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LJIIIZ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final int LJII() {
        return this.LJII;
    }

    public final HashMap<String, Object> LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final String LJIIIZ() {
        return this.LIZIZ;
    }

    public final String LJIIJ() {
        return this.LJFF;
    }

    public final String LJIIJJI() {
        return this.LIZ;
    }

    public C0XV2() {
        this(null, null, null, null, null, null, null, 0, 0, null, null, null);
    }

    public C0XV2(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2, String str8, String str9, HashMap<String, Object> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = i;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = str8;
        this.LJIIJ = str9;
        this.LJIIJJI = map;
    }
}
