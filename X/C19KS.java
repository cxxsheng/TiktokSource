package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19KS, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19KS {

    @SerializedName("game_double_anchor_list")
    public final String LIZ;

    @SerializedName("game_user_type")
    public final String LIZIZ;

    @SerializedName("game_icon_url")
    public final String LIZJ;

    @SerializedName("game_double_anchor_type")
    public final String LIZLLL;

    @SerializedName("ad_title")
    public final String LJ;

    @SerializedName("ad_title_type")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19KS)) {
            return false;
        }
        C19KS c19ks = (C19KS) obj;
        return Intrinsics.areEqual(this.LIZ, c19ks.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19ks.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19ks.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19ks.LIZLLL) && Intrinsics.areEqual(this.LJ, c19ks.LJ) && Intrinsics.areEqual(this.LJFF, c19ks.LJFF);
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
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MinigameAnchorInfoExtra(doubleInfo=");
        sb.append(this.LIZ);
        sb.append(", userType=");
        sb.append(this.LIZIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZJ);
        sb.append(", doubleInfoType=");
        sb.append(this.LIZLLL);
        sb.append(", adTitle=");
        sb.append(this.LJ);
        sb.append(", adTitleType=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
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

    public C19KS() {
        this("", "", "", "", null, null);
    }

    public C19KS(String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
