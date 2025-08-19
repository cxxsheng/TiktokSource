package com.bytedance.android.live.broadcast.api.model;

import X.C1419230mvW;
import X.C1444200nZn;
import X.C1470640oGR;
import X.C908080Zd5;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.gson.BooleanTypeAdapter;
import com.bytedance.android.live.gson.FeedItemTypeAdapter;
import com.bytedance.android.live.gson.RoomTypeAdapter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class PreviewSourceParam implements Serializable {
    public static final C1419230mvW Companion = new C1419230mvW();
    public static final GsonBuilder gsonBuilder;
    public static final Gson gsonInstance;

    @SerializedName("action")
    @Expose
    public String action;

    @SerializedName("activity_schema")
    @Expose
    public String activitySchema;

    @SerializedName("camera_model")
    @Expose
    public String cameraModel;

    @SerializedName("camera_name")
    @Expose
    public String cameraName;

    @SerializedName("camera_source")
    @Expose
    public String cameraSource;

    @SerializedName("challenge_id")
    @Expose
    public String challengeId;

    @SerializedName("optional_challenge")
    @Expose
    public Boolean challengeTaskOptional;

    @SerializedName("check_first_chat_group_live")
    @Expose
    public Integer checkFirstChatGroupLive;

    @SerializedName("task_id")
    @Expose
    public String commerceTaskId;

    @SerializedName("connect_status")
    @Expose
    public Integer connectStatus;

    @SerializedName("enable_show_chat_tip")
    @Expose
    public String enableShowChatTip;

    @SerializedName("enter_from")
    @Expose
    public String enterFrom;

    @SerializedName("enter_from_merge")
    @Expose
    public String enterFromMerge;

    @SerializedName("enter_method")
    @Expose
    public String enterMethod;

    @SerializedName("enter_with_paid_live_info")
    @Expose
    public Boolean enterWithPaidLiveInfo;

    @SerializedName("promote_scene_sub")
    @Expose
    public String gamePromoteSceneSub;

    @SerializedName("group_id_list")
    @Expose
    public String groupLiveIdList;

    @SerializedName("guide_params")
    @Expose
    public String guideParam;

    @SerializedName("guide_toolbar_bubble_tip")
    @Expose
    public C1444200nZn guideToolbarBubbleTip;

    @Expose(deserialize = false, serialize = false)
    public boolean hasInit;

    @SerializedName("is_chat_group_live")
    @Expose
    public Integer isChatGroupLive;

    @SerializedName("is_daily_mode")
    @Expose
    public Boolean isDailyMode;

    @SerializedName("is_from_urge_update")
    @Expose
    public Integer isFromUrgeUpdate;

    @SerializedName("is_none_vip_trail_open")
    @Expose
    public Integer isNoneVipTrailOpen;

    @SerializedName("is_replay")
    @Expose
    public Boolean isReplay;

    @SerializedName("is_visibility_try_live")
    @Expose
    public Integer isVisibilityTryLive;

    @SerializedName("first_level_tab_ser")
    @Expose
    public Integer ktvOrderFirstTab;

    @SerializedName("ktv_order_label_name")
    @Expose
    public String ktvOrderLabelName;

    @SerializedName("ktv_type")
    @Expose
    public Integer ktvType;

    @SerializedName("live_game_category")
    @Expose
    public CategoryNode liveGameCategory;

    @SerializedName("live_scene")
    @Expose
    public String liveScene;

    @SerializedName("live_type")
    @Expose
    public String liveType;

    @SerializedName("timor_schema")
    @Expose
    public String miniAppSchema;

    @SerializedName("need_invite")
    @Expose
    public Boolean needInvite;

    @SerializedName("open_paid_live_panel")
    @Expose
    public Boolean openPaidLivePanel;

    @SerializedName("open_panel_type")
    @Expose
    public Integer openPanelType;

    @SerializedName("open_platform")
    @Expose
    public C1470640oGR openPlatform;

    @SerializedName("open_platform_mg")
    @Expose
    public OpenPlatformMgInfoModel openPlatformMg;

    @SerializedName("open_type")
    @Expose
    public String openType;

    @Expose(deserialize = false, serialize = false)
    public String originalRawString = "";

    @SerializedName("owner_id")
    @Expose
    public String ownerId;

    @SerializedName("paid_live_cover_uri")
    @Expose
    public String paidLiveCoverUri;

    @SerializedName("paid_live_img")
    @Expose
    public String paidLiveImg;

    @SerializedName("paid_live_status")
    @Expose
    public Integer paidLiveStatus;

    @SerializedName("paid_live_title")
    @Expose
    public String paidLiveTitle;

    @SerializedName("paid_live_visibility_range")
    @Expose
    public Integer paidLiveVisibilityRange;

    @SerializedName("payload")
    @Expose(serialize = false)
    public String payLoad;
    public final Lazy payLoadArray$delegate;

    @SerializedName("platform_activity_id")
    @Expose
    public String platformActivityId;

    @SerializedName("play_mode")
    @Expose
    public ArrayList<Integer> playMode;

    @SerializedName("previous_page")
    @Expose
    public String previousPage;

    @SerializedName("props_activity_type")
    @Expose
    public Integer propsActivityType;

    @SerializedName("quick_live_source")
    @Expose
    public String quickLiveSource;

    @SerializedName("quick_live_biz_params")
    @Expose
    public String quickStartBizParams;

    @SerializedName("recreate_enable")
    @Expose
    public Boolean recreateEnable;

    @SerializedName(Scene.SCENE_SERVICE)
    @Expose
    public Integer scene;

    @SerializedName("shoot_way")
    @Expose
    public String shootWay;

    @SerializedName("short_touch_params")
    @Expose
    public JsonElement shortTouchParams;

    @SerializedName("live_sticker_id")
    @Expose
    public String stickerId;

    @SerializedName("optional_sticker")
    @Expose
    public Boolean stickerTaskOptional;

    @SerializedName("is_subscribe_live")
    @Expose
    public Integer subscribeLive;

    @SerializedName("ticket_from")
    @Expose
    public String ticketFrom;

    @SerializedName("ticket_from_page")
    @Expose
    public String ticketFromPage;

    @SerializedName("ticket_id")
    @Expose
    public String ticketId;

    @SerializedName("start_preview_title")
    @Expose
    public String title;

    @SerializedName("toast_content")
    @Expose
    public String toastContent;

    @SerializedName("uilayout")
    @Expose
    public Integer uiLayout;

    @SerializedName("upload_time")
    @Expose
    public String uploadTime;

    @SerializedName("use_custom_background_bitmap")
    public Integer userCustomBackground;

    public final String getAction() {
        return this.action;
    }

    public final String getActivitySchema() {
        return this.activitySchema;
    }

    public final String getCameraModel() {
        return this.cameraModel;
    }

    public final String getCameraName() {
        return this.cameraName;
    }

    public final String getCameraSource() {
        return this.cameraSource;
    }

    public final String getChallengeId() {
        return this.challengeId;
    }

    public final Boolean getChallengeTaskOptional() {
        return this.challengeTaskOptional;
    }

    public final Integer getCheckFirstChatGroupLive() {
        return this.checkFirstChatGroupLive;
    }

    public final String getCommerceTaskId() {
        return this.commerceTaskId;
    }

    public final Integer getConnectStatus() {
        return this.connectStatus;
    }

    public final String getEnableShowChatTip() {
        return this.enableShowChatTip;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final Boolean getEnterWithPaidLiveInfo() {
        return this.enterWithPaidLiveInfo;
    }

    public final String getGamePromoteSceneSub() {
        return this.gamePromoteSceneSub;
    }

    public final String getGroupLiveIdList() {
        return this.groupLiveIdList;
    }

    public final String getGuideParam() {
        return this.guideParam;
    }

    public final C1444200nZn getGuideToolbarBubbleTip() {
        return this.guideToolbarBubbleTip;
    }

    public final boolean getHasInit() {
        return this.hasInit;
    }

    public final Integer getKtvOrderFirstTab() {
        return this.ktvOrderFirstTab;
    }

    public final String getKtvOrderLabelName() {
        return this.ktvOrderLabelName;
    }

    public final Integer getKtvType() {
        return this.ktvType;
    }

    public final CategoryNode getLiveGameCategory() {
        return this.liveGameCategory;
    }

    public final String getLiveScene() {
        return this.liveScene;
    }

    public final String getLiveType() {
        return this.liveType;
    }

    public final String getMiniAppSchema() {
        return this.miniAppSchema;
    }

    public final Boolean getNeedInvite() {
        return this.needInvite;
    }

    public final Boolean getOpenPaidLivePanel() {
        return this.openPaidLivePanel;
    }

    public final Integer getOpenPanelType() {
        return this.openPanelType;
    }

    public final C1470640oGR getOpenPlatform() {
        return this.openPlatform;
    }

    public final OpenPlatformMgInfoModel getOpenPlatformMg() {
        return this.openPlatformMg;
    }

    public final String getOpenType() {
        return this.openType;
    }

    public final String getOriginalRawString() {
        return this.originalRawString;
    }

    public final String getOwnerId() {
        return this.ownerId;
    }

    public final String getPaidLiveCoverUri() {
        return this.paidLiveCoverUri;
    }

    public final String getPaidLiveImg() {
        return this.paidLiveImg;
    }

    public final Integer getPaidLiveStatus() {
        return this.paidLiveStatus;
    }

    public final String getPaidLiveTitle() {
        return this.paidLiveTitle;
    }

    public final Integer getPaidLiveVisibilityRange() {
        return this.paidLiveVisibilityRange;
    }

    public final String getPayLoad() {
        return this.payLoad;
    }

    public final String getPlatformActivityId() {
        return this.platformActivityId;
    }

    public final ArrayList<Integer> getPlayMode() {
        return this.playMode;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final Integer getPropsActivityType() {
        return this.propsActivityType;
    }

    public final String getQuickLiveSource() {
        return this.quickLiveSource;
    }

    public final String getQuickStartBizParams() {
        return this.quickStartBizParams;
    }

    public final Boolean getRecreateEnable() {
        return this.recreateEnable;
    }

    public final Integer getScene() {
        return this.scene;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final JsonElement getShortTouchParams() {
        return this.shortTouchParams;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final Boolean getStickerTaskOptional() {
        return this.stickerTaskOptional;
    }

    public final Integer getSubscribeLive() {
        return this.subscribeLive;
    }

    public final String getTicketFrom() {
        return this.ticketFrom;
    }

    public final String getTicketFromPage() {
        return this.ticketFromPage;
    }

    public final String getTicketId() {
        return this.ticketId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getToastContent() {
        return this.toastContent;
    }

    public final Integer getUiLayout() {
        return this.uiLayout;
    }

    public final String getUploadTime() {
        return this.uploadTime;
    }

    public final Integer getUserCustomBackground() {
        return this.userCustomBackground;
    }

    public final Integer isChatGroupLive() {
        return this.isChatGroupLive;
    }

    public final Boolean isDailyMode() {
        return this.isDailyMode;
    }

    public final Integer isFromUrgeUpdate() {
        return this.isFromUrgeUpdate;
    }

    public final Integer isNoneVipTrailOpen() {
        return this.isNoneVipTrailOpen;
    }

    public final Boolean isReplay() {
        return this.isReplay;
    }

    public final Integer isVisibilityTryLive() {
        return this.isVisibilityTryLive;
    }

    public final C908080Zd5 getPayLoadArray() {
        return (C908080Zd5) this.payLoadArray$delegate.getValue();
    }

    /* renamed from: isNoneVipTrailOpen, reason: collision with other method in class */
    public final boolean m290isNoneVipTrailOpen() {
        Integer num = this.isNoneVipTrailOpen;
        if (num != null && num.intValue() == 0) {
            return false;
        }
        return true;
    }

    public final boolean isSubscribeLive() {
        Integer num = this.subscribeLive;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public String toString() {
        String json = GsonProtectorUtils.toJson(gsonInstance, this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public PreviewSourceParam() {
        Boolean bool = Boolean.FALSE;
        this.recreateEnable = bool;
        this.isDailyMode = bool;
        this.payLoadArray$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 9));
        this.quickLiveSource = "";
        this.quickStartBizParams = "";
    }

    public final boolean needSellShareTicket() {
        if (TextUtils.equals(this.action, "add") && !TextUtils.isEmpty(this.ticketId)) {
            if (TextUtils.equals(this.ticketFromPage, "invite_page") || TextUtils.equals(this.ticketFromPage, "sale_manage_page")) {
                return true;
            }
            return false;
        }
        return false;
    }

    static {
        GsonBuilder gsonBuilder2 = new GsonBuilder();
        gsonBuilder2.excludeFieldsWithoutExposeAnnotation();
        gsonBuilder2.setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES);
        gsonBuilder2.registerTypeAdapter(Room.class, new RoomTypeAdapter());
        gsonBuilder2.registerTypeAdapter(FeedItem.class, new FeedItemTypeAdapter());
        Class cls = Boolean.TYPE;
        gsonBuilder2.registerTypeAdapter(cls, new BooleanTypeAdapter());
        gsonBuilder2.registerTypeAdapter(cls, new BooleanTypeAdapter());
        gsonBuilder = gsonBuilder2;
        gsonInstance = gsonBuilder2.create();
    }

    public final Map<String, String> toMap() {
        Object obj;
        Object obj2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            JSONObject jSONObject = new JSONObject(toString());
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!Intrinsics.areEqual(next, "pay_load_array$delegate") && (obj2 = jSONObject.get(next)) != null) {
                    linkedHashMap.put(next, obj2.toString());
                }
            }
            boolean z = true;
            if (!getPayLoadArray().LIZ.isEmpty()) {
                linkedHashMap.put("payload", getPayLoadArray().toString());
            }
            if (this.originalRawString.length() <= 0) {
                z = false;
            }
            if (z) {
                JSONObject jSONObject2 = new JSONObject(this.originalRawString);
                Iterator<String> itKeys2 = jSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    if (!linkedHashMap.containsKey(next2) && (obj = jSONObject2.get(next2)) != null) {
                        linkedHashMap.put(next2, obj.toString());
                        ALogger.w("PreviewSourceParam", "add key:{" + next2 + "}-value:{" + obj + "} to map which is not deserialized");
                    }
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.api.mo.pre163", "tma", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e("PreviewSourceParam", "sourceParam to Map:" + e.getMessage(), e);
        }
        return linkedHashMap;
    }

    public final void setAction(String str) {
        this.action = str;
    }

    public final void setActivitySchema(String str) {
        this.activitySchema = str;
    }

    public final void setCameraModel(String str) {
        this.cameraModel = str;
    }

    public final void setCameraName(String str) {
        this.cameraName = str;
    }

    public final void setCameraSource(String str) {
        this.cameraSource = str;
    }

    public final void setChallengeId(String str) {
        this.challengeId = str;
    }

    public final void setChallengeTaskOptional(Boolean bool) {
        this.challengeTaskOptional = bool;
    }

    public final void setChatGroupLive(Integer num) {
        this.isChatGroupLive = num;
    }

    public final void setCheckFirstChatGroupLive(Integer num) {
        this.checkFirstChatGroupLive = num;
    }

    public final void setCommerceTaskId(String str) {
        this.commerceTaskId = str;
    }

    public final void setConnectStatus(Integer num) {
        this.connectStatus = num;
    }

    public final void setDailyMode(Boolean bool) {
        this.isDailyMode = bool;
    }

    public final void setEnableShowChatTip(String str) {
        this.enableShowChatTip = str;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterFromMerge(String str) {
        this.enterFromMerge = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setEnterWithPaidLiveInfo(Boolean bool) {
        this.enterWithPaidLiveInfo = bool;
    }

    public final void setFromUrgeUpdate(Integer num) {
        this.isFromUrgeUpdate = num;
    }

    public final void setGamePromoteSceneSub(String str) {
        this.gamePromoteSceneSub = str;
    }

    public final void setGroupLiveIdList(String str) {
        this.groupLiveIdList = str;
    }

    public final void setGuideParam(String str) {
        this.guideParam = str;
    }

    public final void setGuideToolbarBubbleTip(C1444200nZn c1444200nZn) {
        this.guideToolbarBubbleTip = c1444200nZn;
    }

    public final void setHasInit(boolean z) {
        this.hasInit = z;
    }

    public final void setKtvOrderFirstTab(Integer num) {
        this.ktvOrderFirstTab = num;
    }

    public final void setKtvOrderLabelName(String str) {
        this.ktvOrderLabelName = str;
    }

    public final void setKtvType(Integer num) {
        this.ktvType = num;
    }

    public final void setLiveGameCategory(CategoryNode categoryNode) {
        this.liveGameCategory = categoryNode;
    }

    public final void setLiveScene(String str) {
        this.liveScene = str;
    }

    public final void setLiveType(String str) {
        this.liveType = str;
    }

    public final void setMiniAppSchema(String str) {
        this.miniAppSchema = str;
    }

    public final void setNeedInvite(Boolean bool) {
        this.needInvite = bool;
    }

    public final void setNoneVipTrailOpen(Integer num) {
        this.isNoneVipTrailOpen = num;
    }

    public final void setOpenPaidLivePanel(Boolean bool) {
        this.openPaidLivePanel = bool;
    }

    public final void setOpenPanelType(Integer num) {
        this.openPanelType = num;
    }

    public final void setOpenPlatform(C1470640oGR c1470640oGR) {
        this.openPlatform = c1470640oGR;
    }

    public final void setOpenPlatformMg(OpenPlatformMgInfoModel openPlatformMgInfoModel) {
        this.openPlatformMg = openPlatformMgInfoModel;
    }

    public final void setOpenType(String str) {
        this.openType = str;
    }

    public final void setOwnerId(String str) {
        this.ownerId = str;
    }

    public final void setPaidLiveCoverUri(String str) {
        this.paidLiveCoverUri = str;
    }

    public final void setPaidLiveImg(String str) {
        this.paidLiveImg = str;
    }

    public final void setPaidLiveStatus(Integer num) {
        this.paidLiveStatus = num;
    }

    public final void setPaidLiveTitle(String str) {
        this.paidLiveTitle = str;
    }

    public final void setPaidLiveVisibilityRange(Integer num) {
        this.paidLiveVisibilityRange = num;
    }

    public final void setPayLoad(String str) {
        this.payLoad = str;
    }

    public final void setPlatformActivityId(String str) {
        this.platformActivityId = str;
    }

    public final void setPlayMode(ArrayList<Integer> arrayList) {
        this.playMode = arrayList;
    }

    public final void setPreviousPage(String str) {
        this.previousPage = str;
    }

    public final void setPropsActivityType(Integer num) {
        this.propsActivityType = num;
    }

    public final void setQuickLiveSource(String str) {
        this.quickLiveSource = str;
    }

    public final void setQuickStartBizParams(String str) {
        this.quickStartBizParams = str;
    }

    public final void setRecreateEnable(Boolean bool) {
        this.recreateEnable = bool;
    }

    public final void setReplay(Boolean bool) {
        this.isReplay = bool;
    }

    public final void setScene(Integer num) {
        this.scene = num;
    }

    public final void setShootWay(String str) {
        this.shootWay = str;
    }

    public final void setShortTouchParams(JsonElement jsonElement) {
        this.shortTouchParams = jsonElement;
    }

    public final void setStickerId(String str) {
        this.stickerId = str;
    }

    public final void setStickerTaskOptional(Boolean bool) {
        this.stickerTaskOptional = bool;
    }

    public final void setSubscribeLive(Integer num) {
        this.subscribeLive = num;
    }

    public final void setTicketFrom(String str) {
        this.ticketFrom = str;
    }

    public final void setTicketFromPage(String str) {
        this.ticketFromPage = str;
    }

    public final void setTicketId(String str) {
        this.ticketId = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setToastContent(String str) {
        this.toastContent = str;
    }

    public final void setUiLayout(Integer num) {
        this.uiLayout = num;
    }

    public final void setUploadTime(String str) {
        this.uploadTime = str;
    }

    public final void setUserCustomBackground(Integer num) {
        this.userCustomBackground = num;
    }

    public final void setVisibilityTryLive(Integer num) {
        this.isVisibilityTryLive = num;
    }

    public final void update(PreviewSourceParam previewSourceParam) {
        Integer num;
        Integer num2;
        String str;
        String str2;
        String str3 = null;
        if (previewSourceParam != null) {
            num = previewSourceParam.isVisibilityTryLive;
        } else {
            num = null;
        }
        this.isVisibilityTryLive = num;
        if (previewSourceParam != null) {
            num2 = previewSourceParam.connectStatus;
        } else {
            num2 = null;
        }
        this.connectStatus = num2;
        if (previewSourceParam != null) {
            str = previewSourceParam.cameraModel;
        } else {
            str = null;
        }
        this.cameraModel = str;
        if (previewSourceParam != null) {
            str2 = previewSourceParam.cameraName;
        } else {
            str2 = null;
        }
        this.cameraName = str2;
        if (previewSourceParam != null) {
            str3 = previewSourceParam.cameraSource;
        }
        this.cameraSource = str3;
    }
}
