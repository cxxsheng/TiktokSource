package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ITB, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ITB {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("push_guide_notice_title_old")
    public final String LIZIZ;

    @SerializedName("push_guide_notice_content_old")
    public final String LIZJ;

    @SerializedName("push_guide_notice_content_open")
    public final String LIZLLL;

    @SerializedName("push_guide_notice_text_new")
    public final String LJ;

    @SerializedName("push_guide_notice_content_open")
    public final String LJFF;

    @SerializedName("people_suggestion")
    public final String LJI;

    @SerializedName("people_double_follow")
    public final String LJII;

    @SerializedName("share_panel_dialog")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1ITB)) {
            return false;
        }
        C1ITB c1itb = (C1ITB) obj;
        return this.LIZ == c1itb.LIZ && Intrinsics.areEqual(this.LIZIZ, c1itb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1itb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1itb.LIZLLL) && Intrinsics.areEqual(this.LJ, c1itb.LJ) && Intrinsics.areEqual(this.LJFF, c1itb.LJFF) && Intrinsics.areEqual(this.LJI, c1itb.LJI) && Intrinsics.areEqual(this.LJII, c1itb.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1itb.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIIZZ;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImPushGuideNoticeTextConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", pushGuideNoticeTitleOld=");
        sb.append(this.LIZIZ);
        sb.append(", pushGuideNoticeContentOld=");
        sb.append(this.LIZJ);
        sb.append(", pushGuideNoticeOpenOld=");
        sb.append(this.LIZLLL);
        sb.append(", pushGuideNoticeTextNew=");
        sb.append(this.LJ);
        sb.append(", pushGuideNoticeOpenNew=");
        sb.append(this.LJFF);
        sb.append(", peopleSuggestion=");
        sb.append(this.LJI);
        sb.append(", peolpleDoubleFollow=");
        sb.append(this.LJII);
        sb.append(", sharePanelDialog=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LJ;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public final String LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public C1ITB() {
        this(true, "开启消息通知", "及时接收对方消息", "开启", "开启消息通知，及时接收对方消息", "去开启", "可能认识的人", "互关的人", "你与互相关注的人可在分享栏和聊天页查看对方近期在线状态，可在「设置」-「隐私设置」中关闭自己的在线状态。");
    }

    public C1ITB(boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = str8;
    }
}
