package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uT4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709110uT4 {

    @SerializedName("chat_tips")
    public final int LIZ;

    @SerializedName("recommend_acb")
    public final int LIZIZ;

    @SerializedName("msg_feedback")
    public final int LIZJ;

    @SerializedName("topic_recommend")
    public final int LIZLLL;

    @SerializedName("ui_identify")
    public final int LJ;

    @SerializedName("msg_loading")
    public final int LJFF;

    @SerializedName("streaming_output")
    public final int LJI;

    @SerializedName("ai_tag")
    public final int LJII;

    @SerializedName("filter_share")
    public final int LJIIIIZZ;

    @SerializedName("agreement_discription")
    public final String LJIIIZ;

    @SerializedName("agreement_detail_text")
    public final String LJIIJ;

    @SerializedName("emotion_agreement_detail_text")
    public final String LJIIJJI;

    @SerializedName("agreement_detail_link")
    public final String LJIIL;

    @SerializedName("emotion_agreement_detail_link")
    public final String LJIILIIL;

    @SerializedName("agreement_accept_text")
    public final String LJIILJJIL;

    @SerializedName("agreement_accept_icon")
    public final String LJIILL;

    @SerializedName("input_box_bottom_tips")
    public final String LJIILLIIL;

    @SerializedName("input_box_bottom_tips_always_open")
    public final boolean LJIIZILJ;

    @SerializedName("force_quest_im_communication_msic")
    public final boolean LJIJ;

    @SerializedName("disposable_misc_requst")
    public final boolean LJIJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1709110uT4)) {
            return false;
        }
        C1709110uT4 c1709110uT4 = (C1709110uT4) obj;
        return this.LIZ == c1709110uT4.LIZ && this.LIZIZ == c1709110uT4.LIZIZ && this.LIZJ == c1709110uT4.LIZJ && this.LIZLLL == c1709110uT4.LIZLLL && this.LJ == c1709110uT4.LJ && this.LJFF == c1709110uT4.LJFF && this.LJI == c1709110uT4.LJI && this.LJII == c1709110uT4.LJII && this.LJIIIIZZ == c1709110uT4.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1709110uT4.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1709110uT4.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1709110uT4.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1709110uT4.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1709110uT4.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1709110uT4.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1709110uT4.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1709110uT4.LJIILLIIL) && this.LJIIZILJ == c1709110uT4.LJIIZILJ && this.LJIJ == c1709110uT4.LJIJ && this.LJIJI == c1709110uT4.LJIJI;
    }

    public final int hashCode() {
        int i = ((((((((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31;
        String str = this.LJIIIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIJJI;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIILIIL;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIILJJIL;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIILL;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIILLIIL;
        return ((((((iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31) + (this.LJIJ ? 1231 : 1237)) * 31) + (this.LJIJI ? 1231 : 1237);
    }

    public final String toString() {
        return "AIChatFoundationSettingConfig(chatTips=" + this.LIZ + ", recommendAcb=" + this.LIZIZ + ", msgFeedBack=" + this.LIZJ + ", topicRecommend=" + this.LIZLLL + ", uiIdentify=" + this.LJ + ", msgLoading=" + this.LJFF + ", streamingOutput=" + this.LJI + ", aiTag=" + this.LJII + ", filterShare=" + this.LJIIIIZZ + ", agreement_discription=" + this.LJIIIZ + ", agreement_detail_text=" + this.LJIIJ + ", emotion_agreement_detail_text=" + this.LJIIJJI + ", agreement_detail_link=" + this.LJIIL + ", emotion_agreement_detail_link=" + this.LJIILIIL + ", agreement_accept_text=" + this.LJIILJJIL + ", agreement_accept_icon=" + this.LJIILL + ", input_box_bottom_tips=" + this.LJIILLIIL + ", input_box_bottom_tips_always_open=" + this.LJIIZILJ + ", force_quest_im_communication_msic=" + this.LJIJ + ", disposable_misc_requst=" + this.LJIJI + ')';
    }

    public final String LIZ() {
        return this.LJIILL;
    }

    public final String LIZIZ() {
        return this.LJIILJJIL;
    }

    public final String LIZJ() {
        return this.LJIIL;
    }

    public final String LIZLLL() {
        return this.LJIIJ;
    }

    public final String LJ() {
        return this.LJIIIZ;
    }

    public final int LJFF() {
        return this.LJII;
    }

    public final boolean LJI() {
        return this.LJIJI;
    }

    public final String LJII() {
        return this.LJIILIIL;
    }

    public final String LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final int LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIIJ() {
        return this.LJIJ;
    }

    public final String LJIIJJI() {
        return this.LJIILLIIL;
    }

    public final int LJIIL() {
        return this.LIZJ;
    }

    public final int LJIILIIL() {
        return this.LJFF;
    }

    public final int LJIILJJIL() {
        return this.LIZLLL;
    }

    public C1709110uT4() {
        this(1, 0, 1, 1, 1, 1, 0, 1, 1, "所有对话由智能模型生成，内容仅供参考。开始聊天前，请阅读并同意$0$", "《Al 聊天使用须知》", "《抖音心晴AI 聊天使用须知》", "aweme://webview?url=https://lf9-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/im/ai-chat.html", "aweme://lynxview/?enable_prefetch=1&enable_canvas=1&enable_canvas_optimize=1&url=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Femotion_care_fe%2Femotion_care_fe%2Fpages%2Fxiaoan-psychological-area%2Fmood-agreement%2Ftemplate%2Ftemplate.js&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Femotion_care_fe%2Femotion_care_fe%2Fpages%2Fxiaoan-psychological-area%2Fmood-agreement%2Ftemplate%2Ftemplate.js&channel=emotion_care_fe&bundle=/pages/xiaoan-psychological-area/mood-agreement/template/template.js&hide_nav_bar=true&should_full_screen=1&use_gecko_first=1", "开始聊天", "https://p3.douyinpic.com/aweme-client-static-resource/ic_im_ai_chat_logo.png~tplv-obj.image", "所有对话由 AI 生成，输出信息仅作参考", true, false, true);
    }

    public C1709110uT4(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, boolean z2, boolean z3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
        this.LJII = i8;
        this.LJIIIIZZ = i9;
        this.LJIIIZ = str;
        this.LJIIJ = str2;
        this.LJIIJJI = str3;
        this.LJIIL = str4;
        this.LJIILIIL = str5;
        this.LJIILJJIL = str6;
        this.LJIILL = str7;
        this.LJIILLIIL = str8;
        this.LJIIZILJ = z;
        this.LJIJ = z2;
        this.LJIJI = z3;
    }
}
