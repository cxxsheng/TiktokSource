package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fJW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1126590fJW {

    @SerializedName("round_id")
    public final String LIZ;

    @SerializedName("title_type")
    public final String LIZIZ;

    @SerializedName("count_down_second")
    public final int LIZJ;

    @SerializedName("pendant")
    public final C1125800fIF LIZLLL;

    @SerializedName("big_bonus_record")
    public final C1126580fJV LJ;

    @SerializedName("redpack_task")
    public final C1126600fJX LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1126590fJW)) {
            return false;
        }
        C1126590fJW c1126590fJW = (C1126590fJW) obj;
        return Intrinsics.areEqual(this.LIZ, c1126590fJW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1126590fJW.LIZIZ) && this.LIZJ == c1126590fJW.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1126590fJW.LIZLLL) && Intrinsics.areEqual(this.LJ, c1126590fJW.LJ) && Intrinsics.areEqual(this.LJFF, c1126590fJW.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31;
        C1125800fIF c1125800fIF = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c1125800fIF == null ? 0 : c1125800fIF.hashCode())) * 31;
        C1126580fJV c1126580fJV = this.LJ;
        int iHashCode4 = (iHashCode3 + (c1126580fJV == null ? 0 : c1126580fJV.hashCode())) * 31;
        C1126600fJX c1126600fJX = this.LJFF;
        return iHashCode4 + (c1126600fJX != null ? c1126600fJX.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BigAwardTaskInfo(taskId=");
        sb.append(this.LIZ);
        sb.append(", titleType=");
        sb.append(this.LIZIZ);
        sb.append(", countDownSecond=");
        sb.append(this.LIZJ);
        sb.append(", pendant=");
        sb.append(this.LIZLLL);
        sb.append(", bigBonusRecord=");
        sb.append(this.LJ);
        sb.append(", bigAwardRedPackTask=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1126600fJX LIZ() {
        return this.LJFF;
    }

    public final C1126580fJV LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final C1125800fIF LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public C1126590fJW() {
        this(null, null, 0, null, null, null);
    }

    public C1126590fJW(String str, String str2, int i, C1125800fIF c1125800fIF, C1126580fJV c1126580fJV, C1126600fJX c1126600fJX) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = c1125800fIF;
        this.LJ = c1126580fJV;
        this.LJFF = c1126600fJX;
    }
}
