package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fhe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141550fhe {

    @SerializedName("activity_token")
    public final String LIZ;

    @SerializedName("share_scene")
    public final String LIZIZ;

    @SerializedName("item_id")
    public final String LIZJ;

    @SerializedName("author_id")
    public final String LIZLLL;

    @SerializedName("round_id")
    public final String LJ;

    @SerializedName("game_type")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1141550fhe)) {
            return false;
        }
        C1141550fhe c1141550fhe = (C1141550fhe) obj;
        return Intrinsics.areEqual(this.LIZ, c1141550fhe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1141550fhe.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1141550fhe.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1141550fhe.LIZLLL) && Intrinsics.areEqual(this.LJ, c1141550fhe.LJ) && Intrinsics.areEqual(this.LJFF, c1141550fhe.LJFF);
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
        sb.append("ShareOutExtraParams(token=");
        sb.append(this.LIZ);
        sb.append(", shareScene=");
        sb.append(this.LIZIZ);
        sb.append(", videoId=");
        sb.append(this.LIZJ);
        sb.append(", videoAuthorId=");
        sb.append(this.LIZLLL);
        sb.append(", roundId=");
        sb.append(this.LJ);
        sb.append(", gameType=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public C1141550fhe() {
        this(null, null, null, null, null, null);
    }

    public C1141550fhe(String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
