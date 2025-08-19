package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ciK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1026650ciK {

    @SerializedName("item_id")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("text")
    public final String LIZJ;

    @SerializedName("applet_schema")
    public final String LIZLLL;

    @SerializedName("support_tab")
    public final Boolean LJ;

    @SerializedName("support_slide")
    public final Boolean LJFF;

    @SerializedName("tab_style")
    public final C1026660ciL LJI;

    @SerializedName("slide_style")
    public final C1026660ciL LJII;

    @SerializedName("log_extra")
    public final Map<String, String> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1026650ciK)) {
            return false;
        }
        C1026650ciK c1026650ciK = (C1026650ciK) obj;
        return Intrinsics.areEqual(this.LIZ, c1026650ciK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1026650ciK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1026650ciK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1026650ciK.LIZLLL) && Intrinsics.areEqual(this.LJ, c1026650ciK.LJ) && Intrinsics.areEqual(this.LJFF, c1026650ciK.LJFF) && Intrinsics.areEqual(this.LJI, c1026650ciK.LJI) && Intrinsics.areEqual(this.LJII, c1026650ciK.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1026650ciK.LJIIIIZZ);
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
        Boolean bool = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        C1026660ciL c1026660ciL = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1026660ciL == null ? 0 : c1026660ciL.hashCode())) * 31;
        C1026660ciL c1026660ciL2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (c1026660ciL2 == null ? 0 : c1026660ciL2.hashCode())) * 31;
        Map<String, String> map = this.LJIIIIZZ;
        return iHashCode8 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoJumpTab(itemId=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(", appletSchema=");
        sb.append(this.LIZLLL);
        sb.append(", supportTab=");
        sb.append(this.LJ);
        sb.append(", supportSlide=");
        sb.append(this.LJFF);
        sb.append(", tabStyle=");
        sb.append(this.LJI);
        sb.append(", slideStyle=");
        sb.append(this.LJII);
        sb.append(", logExtra=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final Map<String, String> LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final C1026660ciL LIZJ() {
        return this.LJII;
    }

    public final Boolean LIZLLL() {
        return this.LJFF;
    }

    public final Boolean LJ() {
        return this.LJ;
    }

    public final C1026660ciL LJFF() {
        return this.LJI;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public C1026650ciK() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C1026650ciK(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, C1026660ciL c1026660ciL, C1026660ciL c1026660ciL2, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = bool;
        this.LJFF = bool2;
        this.LJI = c1026660ciL;
        this.LJII = c1026660ciL2;
        this.LJIIIIZZ = map;
    }
}
