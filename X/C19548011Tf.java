package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Tf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19548011Tf {

    @SerializedName("os_version")
    public final String LIZ;

    @SerializedName("min_os_version")
    public final String LIZIZ;

    @SerializedName("hm_os_version")
    public final String LIZJ;

    @SerializedName("rom_name")
    public final String LIZLLL;

    @SerializedName("rom_version")
    public final String LJ;

    @SerializedName(Constants.PHONE_BRAND)
    public final String LJFF;

    @SerializedName("device_model")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19548011Tf)) {
            return false;
        }
        C19548011Tf c19548011Tf = (C19548011Tf) obj;
        return Intrinsics.areEqual(this.LIZ, c19548011Tf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19548011Tf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19548011Tf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19548011Tf.LIZLLL) && Intrinsics.areEqual(this.LJ, c19548011Tf.LJ) && Intrinsics.areEqual(this.LJFF, c19548011Tf.LJFF) && Intrinsics.areEqual(this.LJI, c19548011Tf.LJI);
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
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomInstallDeviceConfig(osVerson=");
        sb.append(this.LIZ);
        sb.append(", minOSVersion=");
        sb.append(this.LIZIZ);
        sb.append(", hmOSVersion=");
        sb.append(this.LIZJ);
        sb.append(", romName=");
        sb.append(this.LIZLLL);
        sb.append(", romVersion=");
        sb.append(this.LJ);
        sb.append(", brandName=");
        sb.append(this.LJFF);
        sb.append(", deviceModel=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LJ;
    }

    public C19548011Tf() {
        this("", "", "", "", "", "", "");
    }

    public C19548011Tf(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
    }
}
