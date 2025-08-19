package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lvq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C562990Lvq {

    @SerializedName("group_member_list_ai_title")
    public final String LIZ;

    @SerializedName("avatar_ai_identity_icon")
    public final String LIZIZ;

    @SerializedName("ai_protocol_page")
    public final String LIZJ;

    @SerializedName("ai_count_limit")
    public final int LIZLLL;

    @SerializedName("group_loading_expire_time")
    public final int LJ;

    @SerializedName("group_assistant_loading_expire_time")
    public final int LJFF;

    @SerializedName("format_single_loading_expire_time")
    public final int LJI;

    @SerializedName("private_mount_loading_expire_time")
    public final int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C562990Lvq)) {
            return false;
        }
        C562990Lvq c562990Lvq = (C562990Lvq) obj;
        return Intrinsics.areEqual(this.LIZ, c562990Lvq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c562990Lvq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c562990Lvq.LIZJ) && this.LIZLLL == c562990Lvq.LIZLLL && this.LJ == c562990Lvq.LJ && this.LJFF == c562990Lvq.LJFF && this.LJI == c562990Lvq.LJI && this.LJII == c562990Lvq.LJII;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((((((((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiConfig(groupMemberListAiTitle=");
        sb.append(this.LIZ);
        sb.append(", avatarAiIdentityIcon=");
        sb.append(this.LIZIZ);
        sb.append(", aiProtocolPageSchema=");
        sb.append(this.LIZJ);
        sb.append(", groupBotsLimit=");
        sb.append(this.LIZLLL);
        sb.append(", groupLoadingExpireTime=");
        sb.append(this.LJ);
        sb.append(", groupAssistantLoadingExpireTime=");
        sb.append(this.LJFF);
        sb.append(", formatSingleLoadingExpireTime=");
        sb.append(this.LJI);
        sb.append(", privateMountLoadingExpireTime=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LJI;
    }

    public final int LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final int LJII() {
        return this.LJII;
    }

    public C562990Lvq() {
        this(null, null, null, 5, 25, 30, 25, 25);
    }

    public C562990Lvq(String str, String str2, String str3, int i, int i2, int i3, int i4, int i5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = i4;
        this.LJII = i5;
    }
}
