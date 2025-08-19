package com.bytedance.android.ec.model.playback;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.ec.model.response.ECPromotionCampaign;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes7.dex */
public final class ExplainReplayResponse extends ECApiData {

    @SerializedName("promotion")
    public final ECPromotion a;

    @SerializedName("campaigns")
    public final List<ECPromotionCampaign> b;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final ExplainPlaybackVideoInfo c;

    @SerializedName("video_v2")
    public final ECReplayVideo d;

    @SerializedName("video_mbr")
    public final ECReplayVideo e;

    @SerializedName("bg_pic")
    public final ECUrlModel f;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final ExplainPlaybackExtraData g;

    @SerializedName("room_id")
    public final String h;

    @SerializedName("schema")
    public final String i;

    @SerializedName("live_hint_text")
    public final String j;

    @SerializedName("live_status")
    public final Boolean k;

    @SerializedName("show_product_detail_page")
    public final Integer l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("commentary_tags")
    public final List<ECRitTag> f5319m;

    @SerializedName("room_schema")
    public final String n;

    @SerializedName("server_time")
    public final long o;

    @SerializedName("commentary_type")
    public final int p = -1;

    @SerializedName("author_info")
    public final AuthorInfo q;

    @SerializedName("room_title")
    public final String r;

    @SerializedName("replay_cards")
    public final ReplayCards s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("replay_view_cnt")
    public final String f5320t;

    @SerializedName("replay_view_num")
    public final long u;

    @SerializedName("room_schema_v2")
    public final String v;

    @SerializedName("show_cart")
    public final boolean w;

    public final boolean LIZ() {
        return this.w;
    }

    public final AuthorInfo getAuthorInfo() {
        return this.q;
    }

    public final ECUrlModel getBackgroundPic() {
        return this.f;
    }

    public final List<ECPromotionCampaign> getCampaignList() {
        return this.b;
    }

    public final List<ECRitTag> getCommentaryTags() {
        return this.f5319m;
    }

    public final String getEnterRoomSchema() {
        return this.i;
    }

    public final ExplainPlaybackExtraData getExtra() {
        return this.g;
    }

    public final String getLiveHintText() {
        return this.j;
    }

    public final Boolean getLiveStatus() {
        return this.k;
    }

    public final ECPromotion getPromotion() {
        return this.a;
    }

    public final ReplayCards getReplayCards() {
        return this.s;
    }

    public final String getReplayViewCnt() {
        return this.f5320t;
    }

    public final long getReplayViewNum() {
        return this.u;
    }

    public final String getRoomId() {
        return this.h;
    }

    public final String getRoomSchema() {
        return this.n;
    }

    public final String getRoomSchemaV2() {
        return this.v;
    }

    public final String getRoomTitle() {
        return this.r;
    }

    public final long getServerTime() {
        return this.o;
    }

    public final Integer getShowProductDetailPage() {
        return this.l;
    }

    public final ExplainPlaybackVideoInfo getVideoInfo() {
        return this.c;
    }

    public final ECReplayVideo getVideoInfoV2() {
        return this.d;
    }

    public final ECReplayVideo getVideoMdrInfo() {
        return this.e;
    }
}
