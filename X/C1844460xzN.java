package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xzN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844460xzN {

    @SerializedName("group_info")
    public final C0A8T LIZ;

    @SerializedName("sub_title")
    public final String LIZIZ;

    @SerializedName("inviter_nick_name")
    public final String LIZJ;

    @SerializedName("inviter_uid")
    public final String LIZLLL;

    @SerializedName("ticket")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1844460xzN)) {
            return false;
        }
        C1844460xzN c1844460xzN = (C1844460xzN) obj;
        return Intrinsics.areEqual(this.LIZ, c1844460xzN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1844460xzN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1844460xzN.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1844460xzN.LIZLLL) && Intrinsics.areEqual(this.LJ, c1844460xzN.LJ);
    }

    public final int hashCode() {
        C0A8T c0a8t = this.LIZ;
        int iHashCode = (c0a8t == null ? 0 : c0a8t.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupShareInfo(groupInfo=");
        sb.append(this.LIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZIZ);
        sb.append(", inviterNickName=");
        sb.append(this.LIZJ);
        sb.append(", inviterUid=");
        sb.append(this.LIZLLL);
        sb.append(", ticket=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0A8T LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public C1844460xzN() {
        this(null, null, null, null, null);
    }

    public C1844460xzN(C0A8T c0a8t, String str, String str2, String str3, String str4) {
        this.LIZ = c0a8t;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
