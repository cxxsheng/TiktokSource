package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C799410VHk {
    public static final /* synthetic */ int LJI = 0;

    @SerializedName("user_id")
    public final String LIZ;

    @SerializedName("avatar_url")
    public final String LIZIZ;

    @SerializedName("nickname")
    public final String LIZJ;

    @SerializedName("enterprise_user_type")
    public final int LIZLLL;

    @SerializedName("business_identity_name")
    public final String LJ;

    @SerializedName("sec_user_id")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C799410VHk)) {
            return false;
        }
        C799410VHk c799410VHk = (C799410VHk) obj;
        return Intrinsics.areEqual(this.LIZ, c799410VHk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c799410VHk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c799410VHk.LIZJ) && this.LIZLLL == c799410VHk.LIZLLL && Intrinsics.areEqual(this.LJ, c799410VHk.LJ) && Intrinsics.areEqual(this.LJFF, c799410VHk.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LIZLLL) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserInfo(uid=");
        sb.append(this.LIZ);
        sb.append(", avatarUrl=");
        sb.append(this.LIZIZ);
        sb.append(", nickname=");
        sb.append(this.LIZJ);
        sb.append(", enterpriseUserType=");
        sb.append(this.LIZLLL);
        sb.append(", businessIdentityName=");
        sb.append(this.LJ);
        sb.append(", secUid=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C799410VHk() {
        this("", "", "", 0, "", "");
    }

    public C799410VHk(String str, String str2, String str3, int i, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
        this.LJ = str4;
        this.LJFF = str5;
    }
}
