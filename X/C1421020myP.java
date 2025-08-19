package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0myP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421020myP {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("text")
    public final String LIZJ;

    @SerializedName("left_button_text")
    public final String LIZLLL;

    @SerializedName("left_button_text_color")
    public final String LJ;

    @SerializedName("right_button_text")
    public final String LJFF;

    @SerializedName("right_button_text_color")
    public final String LJI;

    @SerializedName("corner_radius")
    public final Float LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1421020myP)) {
            return false;
        }
        C1421020myP c1421020myP = (C1421020myP) obj;
        return Intrinsics.areEqual(this.LIZ, c1421020myP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1421020myP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1421020myP.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1421020myP.LIZLLL) && Intrinsics.areEqual(this.LJ, c1421020myP.LJ) && Intrinsics.areEqual(this.LJFF, c1421020myP.LJFF) && Intrinsics.areEqual(this.LJI, c1421020myP.LJI) && Intrinsics.areEqual((Object) this.LJII, (Object) c1421020myP.LJII);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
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
        Float f = this.LJII;
        return iHashCode7 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(type=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(", leftButtonText=");
        sb.append(this.LIZLLL);
        sb.append(", leftButtonTextColor=");
        sb.append(this.LJ);
        sb.append(", rightButtonText=");
        sb.append(this.LJFF);
        sb.append(", rightButtonTextColor=");
        sb.append(this.LJI);
        sb.append(", cornerRadius=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public C1421020myP(String type, String str, String str2, String str3, String str4, String str5, String str6, Float f) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = f;
    }
}
