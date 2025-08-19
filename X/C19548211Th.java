package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Th, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19548211Th {

    @SerializedName("os_version")
    public final String LIZ;

    @SerializedName("min_os_version")
    public final String LIZIZ;

    @SerializedName("max_os_version")
    public final String LIZJ;

    @SerializedName("hm_os_version")
    public final String LIZLLL;

    @SerializedName("rom_name")
    public final String LJ;

    @SerializedName("rom_version")
    public final String LJFF;

    @SerializedName(Constants.PHONE_BRAND)
    public final String LJI;

    @SerializedName("device_model")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19548211Th)) {
            return false;
        }
        C19548211Th c19548211Th = (C19548211Th) obj;
        return Intrinsics.areEqual(this.LIZ, c19548211Th.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19548211Th.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19548211Th.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19548211Th.LIZLLL) && Intrinsics.areEqual(this.LJ, c19548211Th.LJ) && Intrinsics.areEqual(this.LJFF, c19548211Th.LJFF) && Intrinsics.areEqual(this.LJI, c19548211Th.LJI) && Intrinsics.areEqual(this.LJII, c19548211Th.LJII);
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
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LunaCustomInstallDeviceConfig(osVerson=");
        sb.append(this.LIZ);
        sb.append(", minOSVersion=");
        sb.append(this.LIZIZ);
        sb.append(", maxOSVersion=");
        sb.append(this.LIZJ);
        sb.append(", hmOSVersion=");
        sb.append(this.LIZLLL);
        sb.append(", romName=");
        sb.append(this.LJ);
        sb.append(", romVersion=");
        sb.append(this.LJFF);
        sb.append(", brandName=");
        sb.append(this.LJI);
        sb.append(", deviceModel=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final String LJI() {
        return this.LJ;
    }

    public final String LJII() {
        return this.LJFF;
    }

    public C19548211Th() {
        this("", "", "", "", "", "", "", "");
    }

    public C19548211Th(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
    }
}
