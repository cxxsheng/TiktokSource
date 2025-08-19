package com.bytedance.android.livesdk.chatroom.model;

import X.C268400AXb;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.IBannerInRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IBannerInRoomCollection;
import com.bytedance.android.livesdkapi.depend.model.live.IBannerInfo;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import org.json.JSONObject;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes49.dex */
public class BannerInRoomCollection extends FlexModelBase<IBannerInRoomCollection> implements IBannerInRoomCollection {

    @IgnoreProtoFieldCheck
    @SerializedName("activity_interactive")
    public BannerInfo activityInteractive;

    @SerializedName("activity_top_right")
    public BannerInfo activityTopRightBanner;

    @IgnoreProtoFieldCheck
    @SerializedName("activity_vs_bottom_right")
    public BannerInfo activityVSBottomRight;

    @IgnoreProtoFieldCheck
    @SerializedName("activity_vs_interactive")
    public BannerInfo activityVSInteractive;

    @SerializedName("bottom_right")
    public BannerInfo bottomRightBanner;

    @SerializedName("gift_panel")
    public BannerInfo giftPanelBanner;

    @SerializedName("middle")
    public BannerInfo middleBanner;

    @IgnoreProtoFieldCheck
    @SerializedName("retain_consult")
    public BannerInfo retainConsult;

    @SerializedName("live_scene")
    public BannerInfo sceneBanner;

    @SerializedName("top_left")
    public BannerInfo topLeftActivityBanner;

    @SerializedName("top_right")
    public BannerInfo topRightBanner;

    @JsonAdapter(FlexModelJsonAdapter.class)
    /* loaded from: classes27.dex */
    public static final class BannerInfo extends FlexModelBase<IBannerInfo> implements IBannerInfo {

        @SerializedName("animation_image")
        public IImageModel animationImage;

        @SerializedName("banner_list")
        public List<IBannerInRoom> bannerList;

        @SerializedName("collapse")
        public C268400AXb collapseInfo;

        @SerializedName("container_type")
        public int containerType;

        @SerializedName("container_url")
        public String h5Url;

        @SerializedName("container_height")
        public int height;
        public boolean isLoadMessageBanner;
        public JSONObject loadMessageBannerJson;
        public String logId;

        @SerializedName("lynx_container_url")
        public String lynxUrl;

        @SerializedName("token_list")
        public List<String> tokenList;

        @SerializedName("container_width")
        public int width;

        public IImageModel getAnimationImage() {
            return this.animationImage;
        }

        public List<IBannerInRoom> getBannerList() {
            return this.bannerList;
        }

        public String getUrl() {
            return this.h5Url;
        }

        public BannerInfo() {
            super(IBannerInfo.class);
        }

        public boolean isLynxContainerEnabled() {
            if (this.containerType == 1) {
                return true;
            }
            return false;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BannerInfo{h5Url='");
            sb.append(this.h5Url);
            sb.append('\'');
            sb.append(", lynxUrl='");
            sb.append(this.lynxUrl);
            sb.append('\'');
            sb.append(", containerType=");
            sb.append(this.containerType);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public void setBannerList(List<IBannerInRoom> list) {
            this.bannerList = list;
        }

        public void setContainerType(int i) {
            this.containerType = i;
        }

        public void setH5Url(String str) {
            this.h5Url = str;
        }
    }

    public BannerInfo getActivityInteractive() {
        return this.activityInteractive;
    }

    public BannerInfo getActivityTopRightBanner() {
        return this.activityTopRightBanner;
    }

    public BannerInfo getActivityVSBottomRight() {
        return this.activityVSBottomRight;
    }

    public BannerInfo getActivityVSInteractive() {
        return this.activityVSInteractive;
    }

    public BannerInfo getBottomRightBanner() {
        return this.bottomRightBanner;
    }

    public BannerInfo getGiftPanelBanner() {
        return this.giftPanelBanner;
    }

    public BannerInfo getMiddleBanner() {
        return this.middleBanner;
    }

    public BannerInfo getRetainConsult() {
        return this.retainConsult;
    }

    public BannerInfo getSceneBanner() {
        return this.sceneBanner;
    }

    public BannerInfo getTopLeftActivityBanner() {
        return this.topLeftActivityBanner;
    }

    public BannerInfo getTopRightBanner() {
        return this.topRightBanner;
    }

    public BannerInfo getVSBottomRightBanner() {
        return this.activityVSBottomRight;
    }

    public BannerInRoomCollection() {
        super(IBannerInRoomCollection.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BannerInRoomCollection{bottomRightBanner=");
        sb.append(this.bottomRightBanner);
        sb.append(", topRightBanner=");
        sb.append(this.topRightBanner);
        sb.append(", giftPanelBanner=");
        sb.append(this.giftPanelBanner);
        sb.append(", middleBanner=");
        sb.append(this.middleBanner);
        sb.append(", activityTopRightBanner=");
        sb.append(this.activityTopRightBanner);
        sb.append(", topLeftActivityBanner=");
        sb.append(this.topLeftActivityBanner);
        sb.append(", sceneBanner=");
        sb.append(this.sceneBanner);
        sb.append(", activityVSInteractive=");
        sb.append(this.activityVSInteractive);
        sb.append(", activityInteractive=");
        sb.append(this.activityInteractive);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
