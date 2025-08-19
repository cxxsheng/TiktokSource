package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11sb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19681011sb {

    @SerializedName("user_id")
    public final String LIZ;

    @SerializedName("user_open_id")
    public final String LIZIZ;

    @SerializedName("nick_name")
    public final String LIZJ;

    @SerializedName("avatar_uri")
    public final String LIZLLL;

    @SerializedName("fans_num")
    public final String LJ;

    @SerializedName("is_follow")
    public final Boolean LJFF;

    @SerializedName("has_cert")
    public final Boolean LJI;

    @SerializedName("background_color")
    public final String LJII;

    @SerializedName("text_color")
    public final String LJIIIIZZ;

    @SerializedName("text_content")
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19681011sb)) {
            return false;
        }
        C19681011sb c19681011sb = (C19681011sb) obj;
        return Intrinsics.areEqual(this.LIZ, c19681011sb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19681011sb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19681011sb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19681011sb.LIZLLL) && Intrinsics.areEqual(this.LJ, c19681011sb.LJ) && Intrinsics.areEqual(this.LJFF, c19681011sb.LJFF) && Intrinsics.areEqual(this.LJI, c19681011sb.LJI) && Intrinsics.areEqual(this.LJII, c19681011sb.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19681011sb.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19681011sb.LJIIIZ);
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
        Boolean bool = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIZ;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameOfficialAccountData(userId=");
        sb.append(this.LIZ);
        sb.append(", userOpenId=");
        sb.append(this.LIZIZ);
        sb.append(", name=");
        sb.append(this.LIZJ);
        sb.append(", avatarUrl=");
        sb.append(this.LIZLLL);
        sb.append(", fansNumber=");
        sb.append(this.LJ);
        sb.append(", isFollow=");
        sb.append(this.LJFF);
        sb.append(", hasCert=");
        sb.append(this.LJI);
        sb.append(", backgroundColor=");
        sb.append(this.LJII);
        sb.append(", textColor=");
        sb.append(this.LJIIIIZZ);
        sb.append(", text=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final Boolean LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LJIIIZ;
    }

    public final String LJI() {
        return this.LJIIIIZZ;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public final String LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final Boolean LJIIIZ() {
        return this.LJFF;
    }

    public C19681011sb() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public C19681011sb(String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, String str6, String str7, String str8) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = bool;
        this.LJI = bool2;
        this.LJII = str6;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = str8;
    }
}
