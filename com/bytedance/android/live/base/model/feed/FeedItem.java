package com.bytedance.android.live.base.model.feed;

import X.C04OV;
import X.C0AG1;
import X.C0AH2;
import X.C0APH;
import X.C0B2E;
import X.C264250AHc;
import X.C264270AHe;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.android.live.base.model.ad.AdExtra;
import com.bytedance.android.live.base.model.banner.OperationBanner;
import com.bytedance.android.live.base.model.banner.OperationCard;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.base.model.follow.PlaceHolder;
import com.bytedance.android.live.base.model.follow.ScheduledLiveItem;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.feed.LiveFeedAdParams;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.android.tools.pbadapter.annotation.ProtoField;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@ProtoMessage("webcast.api.feed.FeedItem")
/* loaded from: classes51.dex */
public class FeedItem {

    @SerializedName("ad_extra")
    public AdExtra adExtra;
    public transient JSONObject adJSONObject;

    @SerializedName("ad")
    public String adRawString;

    @SerializedName("appointment")
    public Appointment appointment;

    @SerializedName("banner")
    public C264270AHe bannerContainer;
    public transient List<C264250AHc> banners;

    @SerializedName("camera_type")
    public int cameraType;

    @SerializedName("cate_cell")
    public C0AG1 cateCell;

    @SerializedName("content_category")
    public int contentCategory;

    @SerializedName("data")
    @IgnoreProtoDecode
    public JsonObject data;

    @SerializedName("episode")
    public Episode episode;

    @SerializedName("live_feedback_card")
    public FeedbackCard feedbackCard;
    public transient boolean hasMoreHistoryItems;

    @SerializedName("is_ad")
    public boolean isAd;
    public boolean isHideBucketItem;

    @SerializedName("is_pseudo_living")
    public boolean isPseudoLiving;

    @SerializedName("is_recommend_card")
    public boolean isRecommendCard;
    public transient C0B2E item;

    @SerializedName("item_log_pb")
    public String itemLogPb;

    @SerializedName("item_pitaya_param")
    public String itemPitayaParam;
    public long lastPlayTime;

    @SerializedName("latest_watch_time")
    public long latestWatchTime;
    public transient List<FeedItem> liveHistoryItems;

    @SerializedName("live_reason")
    public String liveReason;

    @SerializedName("live_recommend_info")
    public String liveRecommendInfo;
    public transient String logPb;
    public List<Room> mSkylightList;
    public boolean needLogWhenRemove;
    public transient Object object;

    @SerializedName("operation_banner")
    public OperationBanner operationBanner;

    @SerializedName("operation_card")
    public OperationCard operationCard;

    @SerializedName("paid_live_card")
    public PaidLiveData paidLiveCard;

    @SerializedName("placeholder")
    public PlaceHolder placeHolder;

    @SerializedName("rank_round_banner")
    public C0AH2 rankRoundBanner;
    public transient boolean repeatDisable;
    public C04OV replaceExtra;

    @SerializedName("rid")
    public String resId;

    @ProtoField("data")
    public transient Room room;

    @SerializedName("UserLiveRecord")
    public ScheduledLiveItem scheduledLive;

    @SerializedName("live_source")
    public String supplyType;

    @SerializedName("tabs")
    public List<C0APH> tabs;

    @SerializedName("tags")
    public List<String> tags;

    @SerializedName("type")
    public int type;

    @SerializedName("widget_guide")
    public WidgetGuide widgetGuide;
    public transient String searchReqId = "";
    public transient String searchId = "";
    public long feedFetchCount = -1;
    public transient HistoryStatus historyStatus = HistoryStatus.NORMAL;
    public transient int pullType = -1;

    /* loaded from: classes52.dex */
    public enum HistoryStatus {
        EMPTY,
        NO_LOGIN,
        NO_PERiMISSION,
        NORMAL
    }

    public interface Type {
    }

    public List<Room> getSkylightList() {
        return this.mSkylightList;
    }

    /* renamed from: item, reason: merged with bridge method [inline-methods] */
    public C0B2E m280item() {
        return this.item;
    }

    public String logPb() {
        return this.logPb;
    }

    public String requestId() {
        return this.resId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.item});
    }

    public String toString() {
        C0B2E c0b2e = this.item;
        if (c0b2e == null) {
            return "null";
        }
        return c0b2e.toString();
    }

    public Room getRoom() {
        Room room = this.room;
        if (room != null) {
            return room;
        }
        Room room2 = (Room) GsonProtectorUtils.fromJson(GsonHelper.get(), (JsonElement) this.data, Room.class);
        this.room = room2;
        return room2;
    }

    private void saasInnerFeedDebugLogic() {
        String value = new SettingKey<String>() { // from class: X.0APX
        }.getValue();
        if (!TextUtils.isEmpty(value)) {
            this.adRawString = saasProcessMockValue(value);
        }
        String value2 = new SettingKey<String>() { // from class: X.0APY
        }.getValue();
        if (!TextUtils.isEmpty(value2)) {
            this.itemLogPb = value2;
        }
    }

    public String getFeedbackId() {
        Long l;
        FeedbackCard feedbackCard;
        Long l2;
        Room room = this.room;
        if (room != null && (feedbackCard = room.mFeedbackCard) != null && (l2 = feedbackCard.feedbackId) != null) {
            return l2.toString();
        }
        FeedbackCard feedbackCard2 = this.feedbackCard;
        if (feedbackCard2 != null && (l = feedbackCard2.feedbackId) != null) {
            return l.toString();
        }
        return "";
    }

    public void init() throws JSONException {
        int i = this.type;
        if (i != 1 && i != 2 && i != 4 && i != 27 && i != 5) {
            if (i == 3) {
                try {
                    String str = new String(Base64.decode(this.adRawString, 1));
                    if (!TextUtils.isEmpty(str)) {
                        this.adJSONObject = new JSONObject(str);
                        this.item = (C0B2E) GsonProtectorUtils.fromJson(GsonHelper.get(), str, HotsoonAd.class);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        this.item.getClass();
                        this.adJSONObject.put("subId", jCurrentTimeMillis);
                        return;
                    }
                    return;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ba.mo.f.fee268", "in", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
            return;
        }
        this.item = getRoom();
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public void setSkylightList(List<Room> list) {
        this.mSkylightList = list;
    }

    public void setRoomFrom(FeedItem feedItem) {
        this.data = feedItem.data;
        this.room = feedItem.room;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0B2E c0b2e = this.item;
        C0B2E c0b2e2 = ((FeedItem) obj).item;
        if (c0b2e == c0b2e2 || (c0b2e != null && c0b2e.equals(c0b2e2))) {
            return true;
        }
        return false;
    }

    private String saasProcessMockValue(String str) {
        LiveFeedAdParams liveFeedAdParams = (LiveFeedAdParams) GsonProtectorUtils.fromJson(GsonHelper.get(), str, LiveFeedAdParams.class);
        SecureRandom secureRandom = new SecureRandom();
        String adId = liveFeedAdParams.getAdId();
        if (TextUtils.isEmpty(adId)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mockadid_");
            sb.append(secureRandom.nextInt(1000));
            adId = StringBuilderCache.release(sb);
        }
        String creativeId = liveFeedAdParams.getCreativeId();
        if (TextUtils.isEmpty(creativeId)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mockcid_");
            sb2.append(secureRandom.nextInt(1000));
            creativeId = StringBuilderCache.release(sb2);
        }
        return GsonProtectorUtils.toJson(GsonHelper.get(), new LiveFeedAdParams(adId, creativeId, liveFeedAdParams.getLogExtra(), liveFeedAdParams.getLiveSDKInfoExtra(), liveFeedAdParams.getEcpm(), liveFeedAdParams.getCouponApiParams()));
    }

    public static FeedItem create(int i, C0B2E c0b2e) {
        FeedItem feedItem = new FeedItem();
        feedItem.type = i;
        feedItem.item = c0b2e;
        return feedItem;
    }

    public static FeedItem create(int i, C0B2E c0b2e, String str, String str2) {
        FeedItem feedItem = new FeedItem();
        feedItem.type = i;
        feedItem.item = c0b2e;
        feedItem.logPb = str;
        feedItem.resId = str2;
        return feedItem;
    }
}
