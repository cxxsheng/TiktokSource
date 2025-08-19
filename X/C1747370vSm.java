package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vSm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747370vSm {

    @SerializedName("internal_seconds")
    public final int LIZ;

    @SerializedName("exit_count")
    public final int LIZIZ;

    @SerializedName("exit_seconds")
    public final long LIZJ;

    @SerializedName("intimacy_top_k")
    public final int LIZLLL;

    @SerializedName("bar_title")
    public final String LJ;

    @SerializedName("bar_btn_text")
    public final String LJFF;

    @SerializedName("notice_title")
    public final String LJI;

    @SerializedName("notice_subtitle")
    public final String LJII;

    @SerializedName("notice_btn_text")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1747370vSm)) {
            return false;
        }
        C1747370vSm c1747370vSm = (C1747370vSm) obj;
        return this.LIZ == c1747370vSm.LIZ && this.LIZIZ == c1747370vSm.LIZIZ && this.LIZJ == c1747370vSm.LIZJ && this.LIZLLL == c1747370vSm.LIZLLL && Intrinsics.areEqual(this.LJ, c1747370vSm.LJ) && Intrinsics.areEqual(this.LJFF, c1747370vSm.LJFF) && Intrinsics.areEqual(this.LJI, c1747370vSm.LJI) && Intrinsics.areEqual(this.LJII, c1747370vSm.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1747370vSm.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        int i2 = (((i + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImReplyFriendsPushSettingConfig(internalSeconds=");
        sb.append(this.LIZ);
        sb.append(", exitCount=");
        sb.append(this.LIZIZ);
        sb.append(", exitSeconds=");
        sb.append(this.LIZJ);
        sb.append(", intimacyTopK=");
        sb.append(this.LIZLLL);
        sb.append(", barTitle=");
        sb.append(this.LJ);
        sb.append(", barBtnText=");
        sb.append(this.LJFF);
        sb.append(", noticeTitle=");
        sb.append(this.LJI);
        sb.append(", noticeSubTitle=");
        sb.append(this.LJII);
        sb.append(", noticeBtnText=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LJIIIIZZ;
    }

    public final String LJII() {
        return this.LJII;
    }

    public final String LJIIIIZZ() {
        return this.LJI;
    }

    public C1747370vSm() {
        this(10800, 3, 2592000L, 5, "开启朋友通知，及时查看回复", "开启", "开启朋友通知", "不错过朋友的消息", "开启");
    }

    public C1747370vSm(int i, int i2, long j, int i3, String str, String str2, String str3, String str4, String str5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = i3;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
    }
}
