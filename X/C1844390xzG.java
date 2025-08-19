package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xzG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844390xzG {

    @SerializedName("before_invite")
    public String LIZ;

    @SerializedName("inviting")
    public String LIZIZ;

    @SerializedName("invite_successful")
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1844390xzG)) {
            return false;
        }
        C1844390xzG c1844390xzG = (C1844390xzG) obj;
        return Intrinsics.areEqual(this.LIZ, c1844390xzG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1844390xzG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1844390xzG.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InviteListBtnInfo(beforeInvite=");
        sb.append(this.LIZ);
        sb.append(", inviting=");
        sb.append(this.LIZIZ);
        sb.append(", inviteSuccessful=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C1844390xzG() {
        this(null, null, null);
    }

    public C1844390xzG(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
