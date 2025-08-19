package com.bytedance.android.livesdk.gift.model;

import X.C0AJ7;
import X.C0AYD;
import X.C21248617yr;
import X.C2492009it;
import X.C264590AIk;
import X.C266060AOb;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomInteractEmoji;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@ProtoMessage("webcast.data.GiftStruct")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class Gift extends FlexModelBase<IGift> implements IGift {

    @SerializedName("action_type")
    public int actionType;

    @SerializedName("after_send_action")
    public int afterSendAction;

    @SerializedName("asset_ids")
    public List<Long> assetIds;

    @SerializedName("biz_type")
    public int bizType;

    @SerializedName("bottom_text")
    public Text bottomText;

    @IgnoreProtoDecode
    public C0AJ7 comboHint;

    @SerializedName("doodle")
    public boolean doodle;

    @IgnoreProtoFieldCheck
    @SerializedName("tray_dynamic_img_flippable")
    public boolean dynamicImgFlippable;

    @SerializedName("dynamic_img_for_selected")
    public ImageModel dynamicImgForSelected;

    @IgnoreProtoFieldCheck
    @SerializedName("emoji_interact_resource")
    public TalkRoomInteractEmoji emojiInteractResource;

    @SerializedName("for_first_recharge")
    public boolean forFirstRecharge;
    public boolean freeDisplay;

    @SerializedName("gift_buff_infos")
    public List<IGiftBuffInfo> giftBuffInfoList;

    @SerializedName("gift_confirm_info")
    public GiftConfirmInfo giftConfirmInfo;

    @SerializedName("gift_offline_time")
    public long giftEndingTime;

    @SerializedName("gift_msg_board")
    public C264590AIk giftMsgBoard;

    @SerializedName("gift_preview_info")
    public GiftPreviewInfo giftPreviewInfo;

    @SerializedName("gift_source")
    public int giftSource;

    @SerializedName("gift_tip")
    public IGiftTip giftTip;

    @SerializedName("gift_touch_label")
    public IGiftTouchLabel giftTouchLabel;

    @SerializedName("unselected_bottom_info")
    public C2492009it giftUnselectedBottomInfo;

    @SerializedName("biz_item")
    public GoodsBizItem goodsBizItem;

    @SerializedName("guide_url")
    public String guideUrl;
    public boolean hasSweepLight;
    public Boolean imageFormatOpt;
    public Boolean imageUrlOpt;

    @SerializedName("is_locked")
    public boolean isLocked;
    public boolean isTransformFromLiteGift;

    @SerializedName("banner_scheme_url")
    public String mBannerScheme;

    @SerializedName("business_text")
    public String mBusinessText;

    @SerializedName("cny_gift")
    public boolean mCnyGift;

    @SerializedName("combo")
    public boolean mCombo;

    @SerializedName("describe")
    public String mDescribe;

    @IgnoreProtoFieldCheck
    @SerializedName("describeColor")
    public int mDescribeColor;

    @SerializedName("diamond_count")
    public int mDiamondCount;

    @SerializedName("duration")
    public long mDuration;

    @SerializedName("event_name")
    public String mEventName;

    @SerializedName("fansclub_info")
    public C266060AOb mFansClubInfo;

    @SerializedName("for_fansclub")
    public boolean mForFansClub;

    @SerializedName("for_linkmic")
    public boolean mForLinkMic;

    @SerializedName("gift_banner")
    public C0AYD mGiftBanner;

    @SerializedName("group_info")
    public List<GiftGroupInfo> mGiftGroupList;

    @SerializedName("golden_beans")
    public long mGoldenBeanCount;

    @SerializedName("gray_scheme_url")
    public String mGrayAction;

    @SerializedName("honor_level")
    public long mHonorLevel;

    @SerializedName("id")
    public long mId;

    @SerializedName("image")
    public ImageModel mImage;

    @SerializedName("is_displayed_on_panel")
    public boolean mIsDisplayedOnPanel;

    @SerializedName("is_gray")
    public boolean mIsGray;

    @SerializedName("item_type")
    public int mItemType;

    @SerializedName("gift_label_icon")
    public ImageModel mLeftLogo;

    @SerializedName("gold_effect")
    public String mLiveUserPngInfo;

    @SerializedName("name")
    public String mName;

    @IgnoreProtoFieldCheck
    @SerializedName("nameColor")
    public int mNameColor;

    @SerializedName("noble_level")
    public long mNobleLevel;

    @SerializedName("primary_effect_id")
    public long mPrimaryEffectId;

    @SerializedName(SubSampleInformationBox.TYPE)
    @IgnoreProtoDecode
    public List<Object> mRedPacket;

    @SerializedName("scheme_url")
    public String mSchemeUrl;

    @SerializedName("special_effects")
    public Map<String, Long> mSpecialEffects;

    @SerializedName("trigger_words")
    public List<String> mTriggerWords;

    @SerializedName("type")
    public int mType;

    @SerializedName("vip_level")
    public long mVipLevel;

    @SerializedName("watermelon_seeds")
    public int mWatermelonSeeds;

    @SerializedName("webp_image")
    public ImageModel mWebpImage;

    @SerializedName("manual")
    public String manual;

    @SerializedName("mystery_shop_status")
    public int mysteryShopStatus;
    public long nowTimeDiffSeconds;

    @SerializedName("optional_asset_ids")
    public List<Long> optionalAssetIds;

    @SerializedName("req_extra_type")
    public long reqExtraType;

    @SerializedName("required_assets")
    public List<Long> requiredAssets;

    @SerializedName("selected_label")
    public IImageModel rightTopSelectedLabel;

    @SerializedName("selected_dynamic_effect")
    public long selectedDynamicEffect;

    @SerializedName("sort_extra")
    public String sortExtra;

    @IgnoreProtoFieldCheck
    @SerializedName("sort_score")
    public long sortScore;

    @SerializedName("need_sweep_light_count")
    public int sweepLightCount;

    @SerializedName("top_bar_text")
    public String topBarText;

    @SerializedName("top_right_avatar")
    public ImageModel topRightAvatar;

    @SerializedName("topic_id")
    public long topicId;

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public int getActionType() {
        return this.actionType;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public int getAfterSendAction() {
        return this.afterSendAction;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public List<Long> getAssetIds() {
        return this.assetIds;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public String getBannerScheme() {
        return this.mBannerScheme;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public int getBizType() {
        return this.bizType;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBase
    public Text getBottomText() {
        return this.bottomText;
    }

    public String getBusinessText() {
        return this.mBusinessText;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public C0AJ7 getComboHint() {
        return this.comboHint;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public String getDescribe() {
        return this.mDescribe;
    }

    public int getDescribeColor() {
        return this.mDescribeColor;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.IGiftBase, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public int getDiamondCount() {
        return this.mDiamondCount;
    }

    public boolean getDynamicImgFlippable() {
        return this.dynamicImgFlippable;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public TalkRoomInteractEmoji getEmojiInteractResource() {
        return this.emojiInteractResource;
    }

    public String getEventName() {
        return this.mEventName;
    }

    public C266060AOb getFansClubInfo() {
        return this.mFansClubInfo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public C0AYD getGiftBanner() {
        return this.mGiftBanner;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public GiftConfirmInfo getGiftConfirmInfo() {
        return this.giftConfirmInfo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public long getGiftEndingTime() {
        return this.giftEndingTime;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public List<GiftGroupInfo> getGiftGroupList() {
        return this.mGiftGroupList;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public GiftMsgBoard getGiftMsgBoard() {
        return this.giftMsgBoard;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.IGiftBase, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public GiftPreviewInfo getGiftPreviewInfo() {
        return this.giftPreviewInfo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public int getGiftSource() {
        return this.giftSource;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.IGiftBase
    public IGiftTip getGiftTip() {
        return this.giftTip;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public IGiftTouchLabel getGiftTouchLabel() {
        return this.giftTouchLabel;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public C2492009it getGiftUnselectedBottomInfo() {
        return this.giftUnselectedBottomInfo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public long getGoldenBeanCount() {
        return this.mGoldenBeanCount;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public GoodsBizItem getGoodsBizItem() {
        return this.goodsBizItem;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public String getGrayAction() {
        return this.mGrayAction;
    }

    public String getGuideUrl() {
        return this.guideUrl;
    }

    public long getHonorLevel() {
        return this.mHonorLevel;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.IGiftBase, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public long getId() {
        return this.mId;
    }

    public boolean getIsLock() {
        return this.isLocked;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public int getItemType() {
        return this.mItemType;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.IGiftBase, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public ImageModel getLeftLogo() {
        return this.mLeftLogo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public String getLiveUserPngInfo() {
        return this.mLiveUserPngInfo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public String getManual() {
        return this.manual;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public int getMysteryShopStatus() {
        return this.mysteryShopStatus;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.IGiftBase, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public String getName() {
        return this.mName;
    }

    public int getNameColor() {
        return this.mNameColor;
    }

    public long getNobleLevel() {
        return this.mNobleLevel;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public long getNowTimeDiffSeconds() {
        return this.nowTimeDiffSeconds;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public List<Long> getOptionalAssetIds() {
        return this.optionalAssetIds;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public long getPrimaryEffectId() {
        return this.mPrimaryEffectId;
    }

    public List<Object> getRedPacket() {
        return this.mRedPacket;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public long getReqExtraType() {
        return this.reqExtraType;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public List<Long> getRequiredAssets() {
        return this.requiredAssets;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public IImageModel getRightTopSelectedLabel() {
        return this.rightTopSelectedLabel;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public String getSchemeUrl() {
        return this.mSchemeUrl;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public long getSelectedDynamicEffect() {
        return this.selectedDynamicEffect;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public String getSortExtra() {
        return this.sortExtra;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public long getSortScore() {
        return this.sortScore;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public Map<String, Long> getSpecialEffects() {
        return this.mSpecialEffects;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public int getSweepLightCount() {
        return this.sweepLightCount;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public String getTopBarText() {
        return this.topBarText;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public ImageModel getTopRightAvatar() {
        return this.topRightAvatar;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public long getTopicId() {
        return this.topicId;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public boolean getTrayDynamicImgFlippable() {
        return this.dynamicImgFlippable;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public List<String> getTriggerWords() {
        return this.mTriggerWords;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.IGiftBase, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public int getType() {
        return this.mType;
    }

    public long getVipLevel() {
        return this.mVipLevel;
    }

    public int getWatermelonSeeds() {
        return this.mWatermelonSeeds;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public IImageModel getWebpImage() {
        return this.mWebpImage;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public boolean isCnyGift() {
        return this.mCnyGift;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.IGiftBase, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public boolean isDisplayedOnPanel() {
        return this.mIsDisplayedOnPanel;
    }

    public boolean isDoodle() {
        return this.doodle;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public boolean isForFansClub() {
        return this.mForFansClub;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public boolean isForFirstRecharge() {
        return this.forFirstRecharge;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public boolean isForLinkMic() {
        return this.mForLinkMic;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public boolean isFreeDisplay() {
        return this.freeDisplay;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public boolean isGray() {
        return this.mIsGray;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public boolean isHasSweepLight() {
        return this.hasSweepLight;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public boolean isRepeat() {
        return this.mCombo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public boolean isTransformFromLiteGift() {
        return this.isTransformFromLiteGift;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public boolean getRepeat() {
        return isRepeat();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public boolean isDomainOptEnable() {
        return this.imageUrlOpt.booleanValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public long getDuration() {
        if (this.mDuration <= 0) {
            this.mDuration = PageSessionHandleDelay.DEFAULT;
        }
        return this.mDuration;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public ImageModel getDynamicImgForSelected() {
        ImageModel imageModel = this.dynamicImgForSelected;
        if (imageModel != null) {
            return imageModel;
        }
        return new ImageModel();
    }

    public boolean isHonorGift() {
        if (this.mHonorLevel > 0) {
            return true;
        }
        return false;
    }

    public boolean isNewSupportGroup() {
        return !this.mGiftGroupList.isEmpty();
    }

    public boolean isNobleGift() {
        if (this.mNobleLevel > 0) {
            return true;
        }
        return false;
    }

    public boolean isSpecialOrStickerGift() {
        int i = this.mType;
        if (i != 2 && i != 4 && i != 8) {
            return false;
        }
        return true;
    }

    public boolean isSupportGroup() {
        if (this.mCombo && this.mType != 12) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public boolean isSupportLongPressCombo() {
        if (this.mCombo && this.mType != 12) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.IGiftBase, com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol
    public ImageModel getImage() {
        ImageModel imageModel;
        List<String> list;
        if (!this.imageUrlOpt.booleanValue() && this.imageFormatOpt.booleanValue() && (imageModel = this.mWebpImage) != null && (list = imageModel.mUrls) != null && list.size() > 0) {
            return this.mWebpImage;
        }
        return this.mImage;
    }

    public Gift() {
        super(IGift.class);
        this.mNameColor = -1;
        this.mDescribeColor = -1711276033;
        Boolean bool = Boolean.FALSE;
        this.imageFormatOpt = bool;
        this.imageUrlOpt = bool;
        this.mRedPacket = new ArrayList();
        this.mTriggerWords = new ArrayList();
        this.giftBuffInfoList = new ArrayList();
        this.assetIds = new ArrayList();
        this.optionalAssetIds = new ArrayList();
        this.comboHint = null;
        this.giftTip = (IGiftTip) C21248617yr.LIZLLL(IGiftTip.class);
        this.sweepLightCount = 0;
        this.hasSweepLight = false;
        this.freeDisplay = false;
        this.isTransformFromLiteGift = false;
        this.mGiftGroupList = new ArrayList();
        this.bottomText = null;
        this.giftMsgBoard = null;
        this.emojiInteractResource = null;
        this.dynamicImgFlippable = false;
        this.sortScore = 0L;
        this.giftTouchLabel = null;
        this.giftUnselectedBottomInfo = null;
        this.giftConfirmInfo = null;
        this.bizType = 0;
        this.goodsBizItem = null;
        this.giftSource = 0;
        this.requiredAssets = new ArrayList();
        this.rightTopSelectedLabel = null;
        this.selectedDynamicEffect = 0L;
        this.nowTimeDiffSeconds = 0L;
    }

    @SerializedName("action_type")
    public void setActionType(int i) {
        this.actionType = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void setAfterSendAction(int i) {
        this.afterSendAction = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void setAssetIds(List<Long> list) {
        this.assetIds = list;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    @SerializedName("banner_scheme_url")
    public void setBannerScheme(String str) {
        this.mBannerScheme = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void setBizType(int i) {
        this.bizType = i;
    }

    public void setBottomText(Text text) {
        this.bottomText = text;
    }

    @SerializedName("business_text")
    public void setBusinessText(String str) {
        this.mBusinessText = str;
    }

    @SerializedName("cny_gift")
    public void setCnyGift(boolean z) {
        this.mCnyGift = z;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void setComboHint(C0AJ7 c0aj7) {
        this.comboHint = c0aj7;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    @SerializedName("describe")
    public void setDescribe(String str) {
        this.mDescribe = str;
    }

    @SerializedName("describeColor")
    public void setDescribeColor(int i) {
        this.mDescribeColor = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.IGiftBase
    @SerializedName("diamond_count")
    public void setDiamondCount(int i) {
        this.mDiamondCount = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.IGiftBase
    public void setDisplayedOnPanel(boolean z) {
        this.mIsDisplayedOnPanel = z;
    }

    @SerializedName("doodle")
    public void setDoodle(boolean z) {
        this.doodle = z;
    }

    public void setDynamicImgFlippable(boolean z) {
        this.dynamicImgFlippable = z;
    }

    public void setEmojiInteractResource(TalkRoomInteractEmoji talkRoomInteractEmoji) {
        this.emojiInteractResource = talkRoomInteractEmoji;
    }

    @SerializedName("event_name")
    public void setEventName(String str) {
        this.mEventName = str;
    }

    @SerializedName("fansclub_info")
    public void setFansClubInfo(C266060AOb c266060AOb) {
        this.mFansClubInfo = c266060AOb;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    @SerializedName("for_fansclub")
    public void setForFansClub(boolean z) {
        this.mForFansClub = z;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void setForFirstRecharge(boolean z) {
        this.forFirstRecharge = z;
    }

    @SerializedName("for_linkmic")
    public void setForLinkMic(boolean z) {
        this.mForLinkMic = z;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void setFreeDisplay(boolean z) {
        this.freeDisplay = z;
    }

    public void setGiftBanner(C0AYD c0ayd) {
        this.mGiftBanner = c0ayd;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void setGiftEndingTime(long j) {
        this.giftEndingTime = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void setGiftPreviewInfo(GiftPreviewInfo giftPreviewInfo) {
        this.giftPreviewInfo = giftPreviewInfo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void setGiftSource(int i) {
        this.giftSource = i;
    }

    @SerializedName("golden_beans")
    public void setGoldenBeanCount(long j) {
        this.mGoldenBeanCount = j;
    }

    @SerializedName("is_gray")
    public void setGray(boolean z) {
        this.mIsGray = z;
    }

    @SerializedName("gray_scheme_url")
    public void setGrayAction(String str) {
        this.mGrayAction = str;
    }

    @SerializedName("guide_url")
    public void setGuideUrl(String str) {
        this.guideUrl = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void setHasSweepLight(boolean z) {
        this.hasSweepLight = z;
    }

    @SerializedName("honor_level")
    public void setHonorLevel(long j) {
        this.mHonorLevel = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.IGiftBase
    @SerializedName("id")
    public void setId(long j) {
        this.mId = j;
    }

    @SerializedName("image")
    public void setImage(ImageModel imageModel) {
        this.mImage = imageModel;
    }

    @SerializedName("is_displayed_on_panel")
    public void setIsDisplayedOnPanel(boolean z) {
        this.mIsDisplayedOnPanel = z;
    }

    public void setIsLock(boolean z) {
        this.isLocked = z;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    @SerializedName("item_type")
    public void setItemType(int i) {
        this.mItemType = i;
    }

    @SerializedName("gift_label_icon")
    public void setLeftLogo(ImageModel imageModel) {
        this.mLeftLogo = imageModel;
    }

    @SerializedName("gold_effect")
    public void setLiveUserPngInfo(String str) {
        this.mLiveUserPngInfo = str;
    }

    @SerializedName("manual")
    public void setManual(String str) {
        this.manual = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.IGiftBase
    @SerializedName("name")
    public void setName(String str) {
        this.mName = str;
    }

    @SerializedName("nameColor")
    public void setNameColor(int i) {
        this.mNameColor = i;
    }

    @SerializedName("noble_level")
    public void setNobleLevel(long j) {
        this.mNobleLevel = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void setNowTimeDiffSeconds(long j) {
        this.nowTimeDiffSeconds = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void setOptionalAssetIds(List<Long> list) {
        this.optionalAssetIds = list;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    @SerializedName("primary_effect_id")
    public void setPrimaryEffectId(long j) {
        this.mPrimaryEffectId = j;
    }

    public void setRedPacket(List list) {
        this.mRedPacket = list;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    @SerializedName("combo")
    public void setRepeat(boolean z) {
        this.mCombo = z;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void setReqExtraType(long j) {
        this.reqExtraType = j;
    }

    @SerializedName("scheme_url")
    public void setSchemeUrl(String str) {
        this.mSchemeUrl = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void setSelectedDynamicEffect(long j) {
        this.selectedDynamicEffect = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void setSortExtra(String str) {
        this.sortExtra = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    @SerializedName("special_effects")
    public void setSpecialEffects(Map<String, Long> map) {
        this.mSpecialEffects = map;
    }

    public void setSweepLightCount(int i) {
        this.sweepLightCount = i;
    }

    @SerializedName("top_bar_text")
    public void setTopBarText(String str) {
        this.topBarText = str;
    }

    @SerializedName("top_right_avatar")
    public void setTopRightAvatar(ImageModel imageModel) {
        this.topRightAvatar = imageModel;
    }

    public void setTopicId(long j) {
        this.topicId = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void setTransformFromLiteGift(boolean z) {
        this.isTransformFromLiteGift = z;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void setTriggerWords(List<String> list) {
        this.mTriggerWords = list;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.IGiftBase
    @SerializedName("type")
    public void setType(int i) {
        this.mType = i;
    }

    @SerializedName("vip_level")
    public void setVipLevel(long j) {
        this.mVipLevel = j;
    }

    @SerializedName("watermelon_seeds")
    public void setWatermelonSeeds(int i) {
        this.mWatermelonSeeds = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void enableDomainOpt(boolean z) {
        this.imageUrlOpt = Boolean.valueOf(z);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void enableImageFormatOpt(boolean z) {
        this.imageFormatOpt = Boolean.valueOf(z);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void setDomainOptEnable(boolean z) {
        this.imageUrlOpt = Boolean.valueOf(z);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void setGiftGroupList(List<? extends GiftGroupInfo> list) {
        this.mGiftGroupList = new ArrayList(list);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    @SerializedName("duration")
    public void setDuration(long j) {
        if (j <= 0) {
            return;
        }
        this.mDuration = j;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.IGiftBase
    public void setImage(IImageModel iImageModel) {
        setImage((ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iImageModel));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.model.IGiftBase
    public void setLeftLogo(IImageModel iImageModel) {
        this.mLeftLogo = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iImageModel);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void setWebpImage(IImageModel iImageModel) {
        this.mWebpImage = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iImageModel);
    }

    public static String toJsonString(Map<String, Long> map) {
        if (map != null && !map.isEmpty()) {
            return GsonProtectorUtils.toJson(GsonHelper.get(), map);
        }
        return "";
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGift
    public void setGiftMsgBoard(GiftMsgBoard giftMsgBoard) {
        if (giftMsgBoard == null) {
            this.giftMsgBoard = null;
            return;
        }
        C264590AIk c264590AIk = new C264590AIk();
        c264590AIk.forMsgBoard = giftMsgBoard.forMsgBoard;
        c264590AIk.promptText = giftMsgBoard.promptText;
        this.giftMsgBoard = c264590AIk;
    }

    public static List<Gift> fromJson(JSONArray jSONArray) {
        if (jSONArray == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(fromJson(jSONObjectOptJSONObject));
            }
        }
        return arrayList;
    }

    public static String toJson(List<Gift> list) {
        if (list != null && !list.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator<Gift> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(toJson(it.next()));
            }
            return jSONArray.toString();
        }
        return "";
    }

    public static Gift fromJson(JSONObject jSONObject) {
        Gift gift = new Gift();
        gift.setName(jSONObject.optString("name"));
        gift.setImage((ImageModel) GsonProtectorUtils.fromJson(GsonHelper.get(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject.optJSONObject("image")), ImageModel.class));
        gift.setDescribe(jSONObject.optString("describe", ""));
        gift.setId(jSONObject.optInt("id"));
        gift.setType(jSONObject.optInt("type"));
        gift.setDiamondCount(jSONObject.optInt("diamond_count"));
        gift.mCombo = jSONObject.optBoolean("combo");
        if (!TextUtils.isEmpty(jSONObject.optString(SubSampleInformationBox.TYPE))) {
            gift.setRedPacket((List) GsonProtectorUtils.fromJson(GsonHelper.get(), jSONObject.optString(SubSampleInformationBox.TYPE), new TypeToken<List<Object>>() { // from class: X.089H
            }.getType()));
        }
        gift.doodle = jSONObject.optBoolean("doodle");
        gift.setDuration(jSONObject.optInt("duration"));
        gift.setForLinkMic(jSONObject.optBoolean("for_linkmic"));
        gift.setNameColor(jSONObject.optInt("nameColor"));
        gift.setDescribeColor(jSONObject.optInt("describeColor"));
        gift.setActionType(jSONObject.optInt("action_type"));
        if (jSONObject.optJSONObject("gift_label_icon") != null) {
            gift.setLeftLogo((ImageModel) GsonProtectorUtils.fromJson(GsonHelper.get(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject.optJSONObject("gift_label_icon")), ImageModel.class));
        }
        gift.setPrimaryEffectId(jSONObject.optInt("primary_effect_id"));
        gift.mIsDisplayedOnPanel = jSONObject.optBoolean("is_displayed_on_panel", true);
        gift.setSpecialEffects((Map) GsonProtectorUtils.fromJson(GsonHelper.get(), jSONObject.optString("special_effects"), Map.class));
        gift.setManual(jSONObject.optString("manual"));
        gift.setLiveUserPngInfo(jSONObject.optString("gold_effect"));
        gift.setGoldenBeanCount(jSONObject.optInt("golden_beans"));
        gift.setGuideUrl(jSONObject.optString("guide_url"));
        gift.setItemType(jSONObject.optInt("item_type"));
        gift.setSchemeUrl(jSONObject.optString("scheme_url"));
        gift.setEventName(jSONObject.optString("event_name"));
        gift.setHonorLevel(jSONObject.optLong("honor_level"));
        gift.setForFansClub(jSONObject.optBoolean("for_fansclub"));
        gift.setNobleLevel(jSONObject.optLong("noble_level"));
        gift.setFansClubInfo((C266060AOb) GsonProtectorUtils.fromJson(GsonHelper.get(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject.optJSONObject("fansclub_info")), C266060AOb.class));
        gift.setBusinessText(jSONObject.optString("business_text"));
        gift.setCnyGift(jSONObject.optBoolean("cny_gift"));
        gift.setVipLevel(jSONObject.optLong("vip_level"));
        gift.setGray(jSONObject.optBoolean("is_gray"));
        gift.setGrayAction(jSONObject.optString("gray_scheme_url"));
        gift.setGiftBanner((C0AYD) GsonProtectorUtils.fromJson(GsonHelper.get(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject.optJSONObject("gift_banner")), C0AYD.class));
        return gift;
    }

    public static String toJson(Gift gift) throws JSONException {
        String json;
        String json2;
        if (gift == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", gift.getName());
            if (gift.getImage() == null) {
                json = "";
            } else {
                json = GsonProtectorUtils.toJson(GsonHelper.get(), gift.getImage());
            }
            jSONObject.put("image", json);
            jSONObject.put("describe", gift.getDescribe());
            jSONObject.put("id", gift.getId());
            jSONObject.put("type", gift.getType());
            jSONObject.put("diamond_count", gift.getDiamondCount());
            jSONObject.put("combo", gift.mCombo);
            if (gift.getRedPacket().size() > 0) {
                jSONObject.put(SubSampleInformationBox.TYPE, GsonProtectorUtils.toJson(GsonHelper.get(), gift.getRedPacket()));
            }
            jSONObject.put("doodle", gift.doodle);
            jSONObject.put("duration", gift.getDuration());
            jSONObject.put("for_linkmic", gift.isForLinkMic());
            jSONObject.put("nameColor", gift.getNameColor());
            jSONObject.put("describeColor", gift.getDescribeColor());
            jSONObject.put("action_type", gift.getActionType());
            if (gift.getLeftLogo() == null) {
                json2 = "";
            } else {
                json2 = GsonProtectorUtils.toJson(GsonHelper.get(), gift.getLeftLogo());
            }
            jSONObject.put("gift_label_icon", json2);
            jSONObject.put("primary_effect_id", gift.getPrimaryEffectId());
            jSONObject.put("is_displayed_on_panel", gift.mIsDisplayedOnPanel);
            jSONObject.put("special_effects", toJsonString(gift.getSpecialEffects()));
            jSONObject.put("manual", gift.getManual());
            jSONObject.put("gold_effect", gift.getLiveUserPngInfo());
            jSONObject.put("golden_beans", gift.getGoldenBeanCount());
            jSONObject.put("guide_url", gift.getGuideUrl());
            jSONObject.put("item_type", gift.getItemType());
            jSONObject.put("scheme_url", gift.getSchemeUrl());
            jSONObject.put("event_name", gift.getEventName());
            jSONObject.put("honor_level", gift.getHonorLevel());
            jSONObject.put("for_fansclub", gift.isForFansClub());
            jSONObject.put("noble_level", gift.getNobleLevel());
            jSONObject.put("fansclub_info", GsonProtectorUtils.toJson(GsonHelper.get(), gift.getFansClubInfo()));
            jSONObject.put("business_text", gift.getBusinessText());
            jSONObject.put("cny_gift", gift.isCnyGift());
            jSONObject.put("vip_level", gift.getVipLevel());
            jSONObject.put("is_gray", gift.isGray());
            jSONObject.put("gray_scheme_url", gift.getGrayAction());
            jSONObject.put("gift_banner", GsonProtectorUtils.toJson(GsonHelper.get(), gift.getGiftBanner()));
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.mo.gif22", "tj", "org/json/JSONException", ProfileManager.VERSION);
            return "";
        }
    }
}
