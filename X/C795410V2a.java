package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V2a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795410V2a {

    @SerializedName("last_sec_user_id")
    public final String LIZ;

    @SerializedName("d_ticket")
    public final String LIZIZ;

    @SerializedName("last_login_way")
    public final int LIZJ;

    @SerializedName("last_login_time")
    public final long LIZLLL;

    @SerializedName("last_login_platform")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C795410V2a)) {
            return false;
        }
        C795410V2a c795410V2a = (C795410V2a) obj;
        return Intrinsics.areEqual(this.LIZ, c795410V2a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c795410V2a.LIZIZ) && this.LIZJ == c795410V2a.LIZJ && this.LIZLLL == c795410V2a.LIZLLL && Intrinsics.areEqual(this.LJ, c795410V2a.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31;
        long j = this.LIZLLL;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.LJ;
        return i + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrustUserRequestModel(secUid=");
        sb.append(this.LIZ);
        sb.append(", dTicket=");
        sb.append(this.LIZIZ);
        sb.append(", serverMethod=");
        sb.append(this.LIZJ);
        sb.append(", lastLoginTime=");
        sb.append(this.LIZLLL);
        sb.append(", lastThirdPartyPlatform=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public C795410V2a() {
        this(null, null, -1, 0L, "");
    }

    public C795410V2a(String str, String str2, int i, long j, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = j;
        this.LJ = str3;
    }
}
