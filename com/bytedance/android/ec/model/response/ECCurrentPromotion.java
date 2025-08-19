package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.RitTagTrack;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class ECCurrentPromotion extends ECApiData {

    @SerializedName("campaign")
    public ECPromotionCampaign campaign;

    @SerializedName("commodity_icon")
    public CommodityIcon commodityIconInfo;

    @SerializedName("extend_info")
    public ECPopExtendInfo extendInfo;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Extra extra;

    @SerializedName("extra_param")
    public String extraParam;

    @SerializedName("float_window_info")
    public ECFloatWindowInfo floatWindowInfo;

    @SerializedName("promotion")
    public ECPromotion promotion;

    @SerializedName("promotions")
    public List<ECPromotion> promotions;

    @SerializedName("public_area")
    public ECPublicArea publicArea;

    @SerializedName("replace_related_info")
    public String replaceRelatedInfo;

    @SerializedName("room_info")
    public PopRoomInfo roomInfo;

    @SerializedName("room_type")
    public int roomType;

    @SerializedName("show_priority")
    public long showPriority;

    @SerializedName("skin")
    public ECSkinData skinData;

    @SerializedName("server_time")
    public long serverTime = System.currentTimeMillis() / 1000;

    @SerializedName("logical_clock")
    public long logicalClock = System.currentTimeMillis();

    @SerializedName("show_duration")
    public long showDuration = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("carousel_time")
    public long carouselTime = 0;
    public transient boolean isRetry = false;

    public static class CommodityIcon implements Serializable {

        @SerializedName("background")
        public PopBackground background;

        @SerializedName("bottom_icon")
        public Map<String, String> bottomIcon;

        @SerializedName("bottom_icon_wide")
        public long buttomIconWide;

        @SerializedName("live_room_type")
        public long liveRoomType;

        @SerializedName("product_type")
        public long productType;

        @SerializedName("top_icon")
        public ECUrlModel topIcon;

        @SerializedName("up_desc")
        public String upDesc;

        @SerializedName("up_icon")
        public String upIcon;

        @SerializedName("up_icon_tag_track")
        public RitTagTrack upIconTagTrack;
    }

    public static class ECPublicArea {

        @SerializedName("notice_text")
        public String noticeText;
    }

    public static class Extra {

        @SerializedName("logid")
        public String logid;
    }

    public static class PopBackground implements Serializable {

        @SerializedName("image")
        public String image;

        @SerializedName("tag_track")
        public RitTagTrack tagTrack;
    }

    public List<ECPromotion> getPromotions() {
        List<ECPromotion> list = this.promotions;
        if (list != null && list.size() > 0) {
            return this.promotions;
        }
        if (this.promotion != null) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(this.promotion);
            return linkedList;
        }
        return new ArrayList();
    }
}
