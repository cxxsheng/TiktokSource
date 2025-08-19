package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10B1, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10B1 {

    @SerializedName("room_id")
    public final String LIZ;

    @SerializedName("user_id")
    public final String LIZIZ;

    @SerializedName("request_id")
    public final String LIZJ;

    @SerializedName("icon_url")
    public final String LIZLLL;

    @SerializedName("icon_label")
    public final String LJ;

    @SerializedName("schema")
    public final String LJFF;

    @SerializedName("recommend_reason")
    public final String LJI;

    @SerializedName("name")
    public final String LJII;

    @SerializedName("watch_count")
    public final Integer LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10B1)) {
            return false;
        }
        C10B1 c10b1 = (C10B1) obj;
        return Intrinsics.areEqual(this.LIZ, c10b1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c10b1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c10b1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c10b1.LIZLLL) && Intrinsics.areEqual(this.LJ, c10b1.LJ) && Intrinsics.areEqual(this.LJFF, c10b1.LJFF) && Intrinsics.areEqual(this.LJI, c10b1.LJI) && Intrinsics.areEqual(this.LJII, c10b1.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c10b1.LJIIIIZZ);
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
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.LJIIIIZZ;
        return iHashCode8 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkyLightRoom(roomId=");
        sb.append(this.LIZ);
        sb.append(", userId=");
        sb.append(this.LIZIZ);
        sb.append(", requestId=");
        sb.append(this.LIZJ);
        sb.append(", iconUrl=");
        sb.append(this.LIZLLL);
        sb.append(", iconLabel=");
        sb.append(this.LJ);
        sb.append(", schema=");
        sb.append(this.LJFF);
        sb.append(", recommendReason=");
        sb.append(this.LJI);
        sb.append(", name=");
        sb.append(this.LJII);
        sb.append(", watchCount=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJII;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public final Integer LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public C10B1() {
        this(null, null, null, null, null, null, null, null, 0);
    }

    public C10B1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = num;
    }
}
