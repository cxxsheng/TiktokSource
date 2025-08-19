package com.bytedance.android.livesdk.announce;

import X.AnonymousClass1893;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes39.dex */
public class AnnouncementAnchorGetResponseV2 {

    @SerializedName("available")
    public Boolean LIZ;

    @SerializedName("all_group_list")
    public List<AnnouncementFanGroupInfo> LIZIZ;

    @SerializedName("appointment_list")
    public List<AnnouncementInfo> LIZJ;

    @SerializedName("ban_toast")
    public String LIZLLL;

    @SerializedName("question_url")
    public String LJ;

    @SerializedName("unperformance_detail_url")
    public String LJFF;

    @SerializedName("banned_status")
    public int LJI;

    @SerializedName("ban_type_v2")
    public String LJII;

    @SerializedName("create_page_top_hint")
    public AnonymousClass1893 LJIIIIZZ;

    @SerializedName("show_red_packet")
    public boolean LJIIIZ;

    @SerializedName("red_packets")
    public List<RedPacket> LJIIJ;

    @SerializedName("live_room_appointment_sticker")
    public boolean LJIIJJI;

    public final List<AnnouncementFanGroupInfo> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<AnnouncementInfo> LIZJ() {
        return this.LIZJ;
    }

    public final Boolean LIZLLL() {
        return this.LIZ;
    }

    public String getBanToast() {
        return this.LIZLLL;
    }

    public String getQuestionUrl() {
        return this.LJ;
    }

    public String getUnperFormanceDetailUrl() {
        return this.LJFF;
    }

    public final boolean LIZ() {
        List<RedPacket> list = this.LJIIJ;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    public int getBannedStatus() {
        AnonymousClass1893 anonymousClass1893 = this.LJIIIIZZ;
        if (anonymousClass1893 != null) {
            return anonymousClass1893.LIZLLL;
        }
        return 0;
    }

    public final String LJ() {
        if (LIZ()) {
            return this.LJIIJ.get(0).orderNo;
        }
        return "";
    }

    public final String LJFF() {
        if (LIZ()) {
            return this.LJIIJ.get(0).prompt;
        }
        return "";
    }
}
