package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11kW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19630911kW {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("open_schema")
    public final String LIZJ;

    @SerializedName("map_id")
    public final String LIZLLL;

    @SerializedName("map_name")
    public final String LJ;

    @SerializedName("cg_gameid")
    public final String LJFF;

    @SerializedName("button_title")
    public final String LJI;

    @SerializedName("button_subtitle")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19630911kW)) {
            return false;
        }
        C19630911kW c19630911kW = (C19630911kW) obj;
        return Intrinsics.areEqual(this.LIZ, c19630911kW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19630911kW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19630911kW.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19630911kW.LIZLLL) && Intrinsics.areEqual(this.LJ, c19630911kW.LJ) && Intrinsics.areEqual(this.LJFF, c19630911kW.LJFF) && Intrinsics.areEqual(this.LJI, c19630911kW.LJI) && Intrinsics.areEqual(this.LJII, c19630911kW.LJII);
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
        sb.append("CloudPlayButtonData(cloudGameId=");
        sb.append(this.LIZ);
        sb.append(", cloudGameName=");
        sb.append(this.LIZIZ);
        sb.append(", openSchema=");
        sb.append(this.LIZJ);
        sb.append(", mapId=");
        sb.append(this.LIZLLL);
        sb.append(", mapName=");
        sb.append(this.LJ);
        sb.append(", cgGameId=");
        sb.append(this.LJFF);
        sb.append(", buttonTitle=");
        sb.append(this.LJI);
        sb.append(", buttonSubtitle=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LJ;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    public C19630911kW() {
        this("", "", "", "", "", "", "", "");
    }

    public C19630911kW(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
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
