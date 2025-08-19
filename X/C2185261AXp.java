package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2185261AXp implements InterfaceC1829040xaV {

    @SerializedName("sec_uid")
    public final String LIZ;

    @SerializedName("nickname")
    public String LIZIZ;

    @SerializedName("avatar")
    public final String LIZJ;

    @SerializedName("is_best")
    public final boolean LIZLLL;

    @SerializedName("amount")
    public final long LJ;

    @SerializedName("recv_time")
    public final long LJFF;

    @SerializedName("reward_amount")
    public final long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2185261AXp)) {
            return false;
        }
        C2185261AXp c2185261AXp = (C2185261AXp) obj;
        return Intrinsics.areEqual(this.LIZ, c2185261AXp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2185261AXp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2185261AXp.LIZJ) && this.LIZLLL == c2185261AXp.LIZLLL && this.LJ == c2185261AXp.LJ && this.LJFF == c2185261AXp.LJFF && this.LJI == c2185261AXp.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        int i = this.LIZLLL ? 1231 : 1237;
        long j = this.LJ;
        int i2 = (((iHashCode3 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJFF;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJI;
        return i3 + ((int) (j3 ^ (j3 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketReceivedUser(secUid=");
        sb.append(this.LIZ);
        sb.append(", nickname=");
        sb.append(this.LIZIZ);
        sb.append(", avatar=");
        sb.append(this.LIZJ);
        sb.append(", isBest=");
        sb.append(this.LIZLLL);
        sb.append(", amount=");
        sb.append(this.LJ);
        sb.append(", receivedTime=");
        sb.append(this.LJFF);
        sb.append(", rewardAmount=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LJFF;
    }

    public final long LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final boolean LJI() {
        return this.LIZLLL;
    }

    public C2185261AXp() {
        this(null, null, null, false, 0L, 0L, 0L);
    }

    public C2185261AXp(String str, String str2, String str3, boolean z, long j, long j2, long j3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = z;
        this.LJ = j;
        this.LJFF = j2;
        this.LJI = j3;
    }
}
