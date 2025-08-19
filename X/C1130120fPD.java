package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fPD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1130120fPD {

    @SerializedName("wallet_icon")
    public final String LIZ;

    @SerializedName("reward_desc")
    public final String LIZIZ;

    @SerializedName("reward_type")
    public final Integer LIZJ;

    @SerializedName("reward_amount")
    public Long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1130120fPD)) {
            return false;
        }
        C1130120fPD c1130120fPD = (C1130120fPD) obj;
        return Intrinsics.areEqual(this.LIZ, c1130120fPD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1130120fPD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1130120fPD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1130120fPD.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LIZLLL;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RewardInfo(walletIcon=");
        sb.append(this.LIZ);
        sb.append(", rewardDesc=");
        sb.append(this.LIZIZ);
        sb.append(", rewardType=");
        sb.append(this.LIZJ);
        sb.append(", rewardAmount=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C1130120fPD() {
        this(null, null, null, null);
    }

    public final void LJ(Long l) {
        this.LIZLLL = l;
    }

    public C1130120fPD(String str, String str2, Integer num, Long l) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = l;
    }
}
