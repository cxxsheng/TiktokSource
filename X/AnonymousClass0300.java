package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0300, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0300 {

    @SerializedName("qq_enable")
    public final boolean LIZ;

    @SerializedName("wechat_enable")
    public final boolean LIZIZ;

    @SerializedName("max_participant_count_to_show_top_bar")
    public final int LIZJ;

    @SerializedName("loading_tips_wechat")
    public final String LIZLLL;

    @SerializedName("loading_tips_qq")
    public final String LJ;

    @SerializedName("loading_interval")
    public final int LJFF;

    @SerializedName("group_rename_max_show_count")
    public final int LJI;

    @SerializedName("group_share_max_show_count")
    public final int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0300)) {
            return false;
        }
        AnonymousClass0300 anonymousClass0300 = (AnonymousClass0300) obj;
        return this.LIZ == anonymousClass0300.LIZ && this.LIZIZ == anonymousClass0300.LIZIZ && this.LIZJ == anonymousClass0300.LIZJ && Intrinsics.areEqual(this.LIZLLL, anonymousClass0300.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass0300.LJ) && this.LJFF == anonymousClass0300.LJFF && this.LJI == anonymousClass0300.LJI && this.LJII == anonymousClass0300.LJII;
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return ((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImChatGroupShare(qqEnable=");
        sb.append(this.LIZ);
        sb.append(", wechatEnable=");
        sb.append(this.LIZIZ);
        sb.append(", maxParticipantCountShowTopBar=");
        sb.append(this.LIZJ);
        sb.append(", loadingTipsWeChat=");
        sb.append(this.LIZLLL);
        sb.append(", loadingTipsQQ=");
        sb.append(this.LJ);
        sb.append(", loadingInterval=");
        sb.append(this.LJFF);
        sb.append(", renameShowCount=");
        sb.append(this.LJI);
        sb.append(", inviteShowCount=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJII;
    }

    public AnonymousClass0300() {
        this(false, false, 0, "", "", 0, 5, 5);
    }

    public AnonymousClass0300(boolean z, boolean z2, int i, String str, String str2, int i2, int i3, int i4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = i4;
    }
}
