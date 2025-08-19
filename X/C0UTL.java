package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTL, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTL {

    @SerializedName("total")
    public final int LIZ;

    @SerializedName("per_conversation")
    public final int LIZIZ;

    @SerializedName("notice_text")
    public final String LIZJ;

    @SerializedName("notice_highlight_text")
    public final String LIZLLL;

    @SerializedName("notice_highlight_link")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UTL)) {
            return false;
        }
        C0UTL c0utl = (C0UTL) obj;
        return this.LIZ == c0utl.LIZ && this.LIZIZ == c0utl.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0utl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0utl.LIZLLL) && Intrinsics.areEqual(this.LJ, c0utl.LJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PetSpaceInviteNoticeConfig(total=");
        sb.append(this.LIZ);
        sb.append(", perConversation=");
        sb.append(this.LIZIZ);
        sb.append(", noticeText=");
        sb.append(this.LIZJ);
        sb.append(", noticeHighlightText=");
        sb.append(this.LIZLLL);
        sb.append(", noticeHighlightLink=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public C0UTL() {
        this(3, 1, "邀请群友开启精灵空间，3 人接受即可开启", "去邀请", "aweme://im/dynamic_router?schema_sub_scene=pet_space_or_invite&need_page_config_scene=streak_group_notice&enter_from=chat&enter_method=notice&default_schema=aweme%3A%2F%2Fhunter_popup%2F%3Fchannel%3Dim_flame_reactlynx%26bundle%3Dreact_popup_fire_achievement%2Ftemplate.js%26surl%3Dhttps%253A%252F%252Flf-dy-sourcecdn-tos.bytegecko.com%252Fobj%252Fbyte-gurd-source%252Fies%252Fim%252Fresource%252Fim_flame_reactlynx%252Freact_popup_fire_achievement%252Ftemplate.js%26enable_canvas%3D1%26enable_canvas_optimize%3D1%26is_adjust_pan%3D0%26group%3D-1%26disable_share%3D1%26share_group%3D0%26fps_type%3Dcontainer_open%26block_back_press%3D1%26need_biz_data_scene%3Dstreak%26storage_keys%3Dim-pet-elf-banner%26dynamic%3D1%26ab_params%3Dpet_elf_game_settings%252Cim_page_collection%252Cim_fe_flame_achievement%252Cim_flame_not_show_in_b_account%252Cim_streak_switch_change_position%252Cim_fire_config%252Cim_fe_flame_relation%252Cpet_elf_duoshan_guide_clusive%26enable_dynamic_v8%3D1%26use_ktx2_transcoder%3D1%26bullet_storage_keys%3Dim-flame-CONVERSATION_SHORT_ID%2Cim-fe-flame-storage%26need_im_data%3D1");
    }

    public C0UTL(int i, int i2, String str, String str2, String str3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
