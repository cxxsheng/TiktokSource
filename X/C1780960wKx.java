package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wKx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780960wKx {

    @SerializedName("card_type")
    public final Integer LIZ;

    @SerializedName("portrait_config")
    public final C779050UaS LIZIZ;

    @SerializedName("landscape_config")
    public final C779050UaS LIZJ;

    @SerializedName("guide_title")
    public final String LIZLLL;

    @SerializedName("guide_text")
    public final List<String> LJ;

    @SerializedName("guide_button")
    public final String LJFF;

    @SerializedName("scan_hint")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1780960wKx)) {
            return false;
        }
        C1780960wKx c1780960wKx = (C1780960wKx) obj;
        return Intrinsics.areEqual(this.LIZ, c1780960wKx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1780960wKx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1780960wKx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1780960wKx.LIZLLL) && Intrinsics.areEqual(this.LJ, c1780960wKx.LJ) && Intrinsics.areEqual(this.LJFF, c1780960wKx.LJFF) && Intrinsics.areEqual(this.LJI, c1780960wKx.LJI);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C779050UaS c779050UaS = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c779050UaS == null ? 0 : c779050UaS.hashCode())) * 31;
        C779050UaS c779050UaS2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c779050UaS2 == null ? 0 : c779050UaS2.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardConfig(cardType=");
        sb.append(this.LIZ);
        sb.append(", portraitConfig=");
        sb.append(this.LIZIZ);
        sb.append(", landscapeConfig=");
        sb.append(this.LIZJ);
        sb.append(", guideTitle=");
        sb.append(this.LIZLLL);
        sb.append(", guideText=");
        sb.append(this.LJ);
        sb.append(", guideButton=");
        sb.append(this.LJFF);
        sb.append(", scanHint=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final List<String> LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final C779050UaS LJ() {
        return this.LIZJ;
    }

    public final C779050UaS LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LJI;
    }

    public C1780960wKx() {
        this(0, null, null, null, null, null, null);
    }

    public C1780960wKx(Integer num, C779050UaS c779050UaS, C779050UaS c779050UaS2, String str, List<String> list, String str2, String str3) {
        this.LIZ = num;
        this.LIZIZ = c779050UaS;
        this.LIZJ = c779050UaS2;
        this.LIZLLL = str;
        this.LJ = list;
        this.LJFF = str2;
        this.LJI = str3;
    }
}
