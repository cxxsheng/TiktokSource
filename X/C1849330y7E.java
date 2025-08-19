package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y7E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849330y7E {

    @SerializedName("open_msg_nofity_task")
    public final Boolean LIZ;

    @SerializedName("feed_send_pop_task")
    public final Boolean LIZIZ;

    @SerializedName("feed_snack_bar_tips")
    public final String LIZJ;

    @SerializedName("feed_snack_bar_toast_tips")
    public final String LIZLLL;

    @SerializedName("max_show_count")
    public final Integer LJ;

    @SerializedName("open_sys_toast_interval")
    public final Integer LJFF;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJI;

    @SerializedName("confirm_text")
    public final String LJII;

    @SerializedName("cancel_text")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1849330y7E)) {
            return false;
        }
        C1849330y7E c1849330y7E = (C1849330y7E) obj;
        return Intrinsics.areEqual(this.LIZ, c1849330y7E.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1849330y7E.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1849330y7E.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1849330y7E.LIZLLL) && Intrinsics.areEqual(this.LJ, c1849330y7E.LJ) && Intrinsics.areEqual(this.LJFF, c1849330y7E.LJFF) && Intrinsics.areEqual(this.LJI, c1849330y7E.LJI) && Intrinsics.areEqual(this.LJII, c1849330y7E.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1849330y7E.LJIIIIZZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveChatTaskConfig(pushTask=");
        sb.append(this.LIZ);
        sb.append(", feedTask=");
        sb.append(this.LIZIZ);
        sb.append(", feedTaskBarDes=");
        sb.append(this.LIZJ);
        sb.append(", feedTaskToastDes=");
        sb.append(this.LIZLLL);
        sb.append(", showCount=");
        sb.append(this.LJ);
        sb.append(", openSysToastInterval=");
        sb.append(this.LJFF);
        sb.append(", pushTitle=");
        sb.append(this.LJI);
        sb.append(", confirmDes=");
        sb.append(this.LJII);
        sb.append(", cancelDes=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public C1849330y7E() {
        this(Boolean.TRUE, Boolean.TRUE, "捎句话", "获得分享奖励", 3, 600, "开启聊天通知，及时收到对方消息", "开启得现金", "暂不");
    }

    public C1849330y7E(Boolean bool, Boolean bool2, String str, String str2, Integer num, Integer num2, String str3, String str4, String str5) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = num;
        this.LJFF = num2;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
    }
}
