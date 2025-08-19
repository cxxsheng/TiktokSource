package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08a8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2182908a8 {

    @SerializedName("voType")
    public final Integer LIZ;

    @SerializedName("type1VO")
    public final C2183108aA LIZIZ;

    @SerializedName("type2VO")
    public final C2181908Zy LIZJ;

    @SerializedName("type3VO")
    public final C2181508Zu LIZLLL;

    @SerializedName("type4VO")
    public final C2181708Zw LJ;

    @SerializedName("type5VO")
    public final C2182308a2 LJFF;

    @SerializedName("type6VO")
    public final C2183008a9 LJI;

    @SerializedName("type7VO")
    public final C2181308Zs LJII;

    @SerializedName("type8VO")
    public final C2182108a0 LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2182908a8)) {
            return false;
        }
        C2182908a8 c2182908a8 = (C2182908a8) obj;
        return Intrinsics.areEqual(this.LIZ, c2182908a8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2182908a8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2182908a8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2182908a8.LIZLLL) && Intrinsics.areEqual(this.LJ, c2182908a8.LJ) && Intrinsics.areEqual(this.LJFF, c2182908a8.LJFF) && Intrinsics.areEqual(this.LJI, c2182908a8.LJI) && Intrinsics.areEqual(this.LJII, c2182908a8.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2182908a8.LJIIIIZZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C2183108aA c2183108aA = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c2183108aA == null ? 0 : c2183108aA.hashCode())) * 31;
        C2181908Zy c2181908Zy = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c2181908Zy == null ? 0 : c2181908Zy.hashCode())) * 31;
        C2181508Zu c2181508Zu = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c2181508Zu == null ? 0 : c2181508Zu.hashCode())) * 31;
        C2181708Zw c2181708Zw = this.LJ;
        int iHashCode5 = (iHashCode4 + (c2181708Zw == null ? 0 : c2181708Zw.hashCode())) * 31;
        C2182308a2 c2182308a2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c2182308a2 == null ? 0 : c2182308a2.hashCode())) * 31;
        C2183008a9 c2183008a9 = this.LJI;
        int iHashCode7 = (iHashCode6 + (c2183008a9 == null ? 0 : c2183008a9.hashCode())) * 31;
        C2181308Zs c2181308Zs = this.LJII;
        int iHashCode8 = (iHashCode7 + (c2181308Zs == null ? 0 : c2181308Zs.hashCode())) * 31;
        C2182108a0 c2182108a0 = this.LJIIIIZZ;
        return iHashCode8 + (c2182108a0 != null ? c2182108a0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleCommonContentData(voType=");
        sb.append(this.LIZ);
        sb.append(", type1VO=");
        sb.append(this.LIZIZ);
        sb.append(", type2VO=");
        sb.append(this.LIZJ);
        sb.append(", type3VO=");
        sb.append(this.LIZLLL);
        sb.append(", type4VO=");
        sb.append(this.LJ);
        sb.append(", type5VO=");
        sb.append(this.LJFF);
        sb.append(", type6VO=");
        sb.append(this.LJI);
        sb.append(", type7VO=");
        sb.append(this.LJII);
        sb.append(", type8VO=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2183108aA LIZ() {
        return this.LIZIZ;
    }

    public final C2181908Zy LIZIZ() {
        return this.LIZJ;
    }

    public final C2181508Zu LIZJ() {
        return this.LIZLLL;
    }

    public final C2181708Zw LIZLLL() {
        return this.LJ;
    }

    public final C2182308a2 LJ() {
        return this.LJFF;
    }

    public final C2183008a9 LJFF() {
        return this.LJI;
    }

    public final C2181308Zs LJI() {
        return this.LJII;
    }

    public final C2182108a0 LJII() {
        return this.LJIIIIZZ;
    }

    public final Integer LJIIIIZZ() {
        return this.LIZ;
    }

    public C2182908a8() {
        this(0, null, null, null, null, null, null, null, null);
    }

    public C2182908a8(Integer num, C2183108aA c2183108aA, C2181908Zy c2181908Zy, C2181508Zu c2181508Zu, C2181708Zw c2181708Zw, C2182308a2 c2182308a2, C2183008a9 c2183008a9, C2181308Zs c2181308Zs, C2182108a0 c2182108a0) {
        this.LIZ = num;
        this.LIZIZ = c2183108aA;
        this.LIZJ = c2181908Zy;
        this.LIZLLL = c2181508Zu;
        this.LJ = c2181708Zw;
        this.LJFF = c2182308a2;
        this.LJI = c2183008a9;
        this.LJII = c2181308Zs;
        this.LJIIIIZZ = c2182108a0;
    }
}
