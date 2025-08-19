package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f4p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117480f4p {

    @SerializedName("coin_type")
    public final String LIZ;

    @SerializedName("coin_style")
    public final String LIZIZ;

    @SerializedName("coin_status")
    public final String LIZJ;

    @SerializedName("reward_amount")
    public final String LIZLLL;

    @SerializedName("reward_type")
    public final String LJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJFF;

    @SerializedName("click_target")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1117480f4p)) {
            return false;
        }
        C1117480f4p c1117480f4p = (C1117480f4p) obj;
        return Intrinsics.areEqual(this.LIZ, c1117480f4p.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1117480f4p.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1117480f4p.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1117480f4p.LIZLLL) && Intrinsics.areEqual(this.LJ, c1117480f4p.LJ) && Intrinsics.areEqual(this.LJFF, c1117480f4p.LJFF) && Intrinsics.areEqual(this.LJI, c1117480f4p.LJI);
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
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClientTrace(coinType=");
        sb.append(this.LIZ);
        sb.append(", coinStyle=");
        sb.append(this.LIZIZ);
        sb.append(", coinStatus=");
        sb.append(this.LIZJ);
        sb.append(", rewardAmount=");
        sb.append(this.LIZLLL);
        sb.append(", rewardType=");
        sb.append(this.LJ);
        sb.append(", extra=");
        sb.append(this.LJFF);
        sb.append(", clickTarget=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LJ;
    }

    public C1117480f4p() {
        this(null, null, null, null, null, null, null);
    }

    public C1117480f4p(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
    }
}
