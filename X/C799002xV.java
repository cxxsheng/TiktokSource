package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02xV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C799002xV {

    @SerializedName("enable_follow_status_friends")
    public final boolean LIZ;

    @SerializedName("fans_count_limit_reply_v1_v2")
    public final int LIZIZ;

    @SerializedName("fans_count_limit_reply_v3_v4")
    public final int LIZJ;

    @SerializedName("reply_text_value")
    public final String LIZLLL;

    @SerializedName("reply_icon_style")
    public final int LJ;

    @SerializedName("comment_you_prefix")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C799002xV)) {
            return false;
        }
        C799002xV c799002xV = (C799002xV) obj;
        return this.LIZ == c799002xV.LIZ && this.LIZIZ == c799002xV.LIZIZ && this.LIZJ == c799002xV.LIZJ && Intrinsics.areEqual(this.LIZLLL, c799002xV.LIZLLL) && this.LJ == c799002xV.LJ && Intrinsics.areEqual(this.LJFF, c799002xV.LJFF);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.LJ) * 31;
        String str2 = this.LJFF;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImPrivateMesReplyNotice(followStatusFriends=");
        sb.append(this.LIZ);
        sb.append(", fansCountLimitReplyV1V2=");
        sb.append(this.LIZIZ);
        sb.append(", fansCountLimitReplyV3V4=");
        sb.append(this.LIZJ);
        sb.append(", replyTextValue=");
        sb.append(this.LIZLLL);
        sb.append(", replyIconStyle=");
        sb.append(this.LJ);
        sb.append(", commentYouPrefix=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public C799002xV() {
        this(true, 0, 0, "", 1, "");
    }

    public C799002xV(boolean z, int i, int i2, String str, int i3, String str2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = str;
        this.LJ = i3;
        this.LJFF = str2;
    }
}
