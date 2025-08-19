package com.bytedance.android.live.revenue.model.extension;

import X.C06WB;
import X.C07WH;
import X.C0C2R;
import X.C21248617yr;
import X.C264230AHa;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IRoomIntroLabel;
import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.model.extension.main.IMainRoomOthersData;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.strategy.AdStrategyFeatures;
import com.bytedance.android.livesdkapi.depend.model.DesireInfo;
import com.bytedance.android.livesdkapi.depend.model.live.ActivityRoomSkinInfo;
import com.bytedance.android.livesdkapi.depend.model.live.AnchorTabLabel;
import com.bytedance.android.livesdkapi.depend.model.live.CommentaryRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IAnchorData;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.IExtension;
import com.bytedance.android.livesdkapi.depend.model.live.IGameCPData;
import com.bytedance.android.livesdkapi.depend.model.live.ILabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.ILinkerUsers;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveHashTagInfo;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveNearbyTVInfo;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveStatusInfo;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.IRelevantRecommendation;
import com.bytedance.android.livesdkapi.depend.model.live.IReplayInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAppearance;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBasisData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomCart;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomStats;
import com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.PSSelectedMessageInfo;
import com.bytedance.android.livesdkapi.depend.model.live.PublicScreenSpeedConfig;
import com.bytedance.android.livesdkapi.depend.model.live.RoomExtra;
import com.bytedance.android.livesdkapi.depend.model.live.RoomGameData;
import com.bytedance.android.livesdkapi.depend.model.live.RoomIMInfo;
import com.bytedance.android.livesdkapi.depend.model.live.RoomInteractData;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.circleinfo.ICircleInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.toolbar.RoomStreamDataObject;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes50.dex */
public class IMainRoomExtensionImpl extends ModelExtensionBase<IRoom, IMainRoom> implements IMainRoom, C07WH {
    public final Map<String, String> anchorAbMap;
    public final IMainRoomDef$IRoomGameDataExt gameData;
    public NullableCachedModelProperty<IMainRoomDef$IRoomGameDataExt> gameDataDelegate;
    public final IMainRoomDef$IOfficialChannelInfoExt officialChannelInfo;
    public NullableCachedModelProperty<IMainRoomDef$IOfficialChannelInfoExt> officialChannelInfoDelegate;
    public final IMainRoomOthersData others;
    public CachedModelProperty<IMainRoomOthersData> othersDelegate;
    public final long platform;
    public final long webcastSdkVersion;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void addGameStickerType(Integer num) {
        getFlexInstance().addGameStickerType(num);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean allowGift() {
        return getFlexInstance().allowGift();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IBaseUser authorFlex() {
        return getFlexInstance().authorFlex();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String buildPullUrl() {
        return getFlexInstance().buildPullUrl();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final RoomExtra extra() {
        return getFlexInstance().extra();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final long getAcquaintanceStatus() {
        return getFlexInstance().getAcquaintanceStatus();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final ActivityRoomSkinInfo getActivityRoomSkinInfo() {
        return getFlexInstance().getActivityRoomSkinInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final AdStrategyFeatures getAdStrategyFeatures() {
        return getFlexInstance().getAdStrategyFeatures();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final Map<String, String> getAnchorABMap() {
        return getFlexInstance().getAnchorABMap();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final Map<String, String> getAnchorAbMapFlex() {
        return getFlexInstance().getAnchorAbMapFlex();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getAnchorAbValue(String str) {
        return getFlexInstance().getAnchorAbValue(str);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IAnchorData getAnchorData() {
        return getFlexInstance().getAnchorData();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getAnchorId() {
        return getFlexInstance().getAnchorId();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final AnchorTabLabel getAnchorTabLabel() {
        return getFlexInstance().getAnchorTabLabel();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final int getAnchorTabType() {
        return getFlexInstance().getAnchorTabType();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IRoomAppearance getAppearanceFlex() {
        return getFlexInstance().getAppearanceFlex();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final ILabelInfo getAssistLabel() {
        return getFlexInstance().getAssistLabel();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getAudienceType() {
        return getFlexInstance().getAudienceType();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final long getAutoCover() {
        return getFlexInstance().getAutoCover();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IImageModel getBackground() {
        return getFlexInstance().getBackground();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IBaseUser getBaseOwner() {
        return getFlexInstance().getBaseOwner();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IRoomBasisData getBasisRoomData() {
        return getFlexInstance().getBasisRoomData();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final int getBusinessLive() {
        return getFlexInstance().getBusinessLive();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final ICircleInfo getCircleInfo() {
        return getFlexInstance().getCircleInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getClientVersion() {
        return getFlexInstance().getClientVersion();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final CommentaryRoomInfo getCommentaryRoomInfo() {
        return getFlexInstance().getCommentaryRoomInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final int getCompoundSceneType() {
        return getFlexInstance().getCompoundSceneType();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getCompoundStreamData() {
        return getFlexInstance().getCompoundStreamData();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IImageModel getContentLabel() {
        return getFlexInstance().getContentLabel();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getContentTag() {
        return getFlexInstance().getContentTag();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IImageModel getCover() {
        return getFlexInstance().getCover();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getCoverUrl() {
        return getFlexInstance().getCoverUrl();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final long getCreateTime() {
        return getFlexInstance().getCreateTime();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final DesireInfo getDesireInfo() {
        return getFlexInstance().getDesireInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final long getDiggCount() {
        return getFlexInstance().getDiggCount();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getDistanceCity() {
        return getFlexInstance().getDistanceCity();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getDistanceKm() {
        return getFlexInstance().getDistanceKm();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getDygamePromoteInstanceId() {
        return getFlexInstance().getDygamePromoteInstanceId();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final ILabelInfo getDynamicLabel() {
        return getFlexInstance().getDynamicLabel();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getEnterLogId() {
        return getFlexInstance().getEnterLogId();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IEpisodeExtraInfo getEpisodeComponentData() {
        return getFlexInstance().getEpisodeComponentData();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoomBase
    public final IEpisodeExtraInfo getEpisodeExtra() {
        return getFlexInstance().getEpisodeExtra();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IPreviewExposeData getExposeData() {
        return getFlexInstance().getExposeData();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IExtension getExtension() {
        return getFlexInstance().getExtension();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IExtension getExtensionFlex() {
        return getFlexInstance().getExtensionFlex();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final int getFansMessageStyle() {
        return getFlexInstance().getFansMessageStyle();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final long getFinishTime() {
        return getFlexInstance().getFinishTime();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final int getFollowMessageStyle() {
        return getFlexInstance().getFollowMessageStyle();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IGameCPData getGameCPData() {
        return getFlexInstance().getGameCPData();
    }

    @Override // com.bytedance.android.live.revenue.model.extension.IMainRoom
    public IMainRoomDef$IRoomGameDataExt getGameData() {
        return this.gameDataDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final Set<Integer> getGameStickerTypes() {
        return getFlexInstance().getGameStickerTypes();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final Long getGameTagId() {
        return getFlexInstance().getGameTagId();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final int getGiftMessageStyle() {
        return getFlexInstance().getGiftMessageStyle();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean getHasCommerceGoods() {
        return getFlexInstance().getHasCommerceGoods();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final long getHasGamePromote() {
        return getFlexInstance().getHasGamePromote();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final long getId() {
        return getFlexInstance().getId();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoomBase
    public final String getIdStr() {
        return getFlexInstance().getIdStr();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final Long getInitTime() {
        return getFlexInstance().getInitTime();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getIntroduction() {
        return getFlexInstance().getIntroduction();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getItemExplicitInfo() {
        return getFlexInstance().getItemExplicitInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getLabels() {
        return getFlexInstance().getLabels();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final long getLandscapeCommentStyle() {
        return getFlexInstance().getLandscapeCommentStyle();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final long getLayoutExt() {
        return getFlexInstance().getLayoutExt();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getLifeShareId() {
        return getFlexInstance().getLifeShareId();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final ILinkInitResult getLinkInitResult() {
        return getFlexInstance().getLinkInitResult();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final Map<String, Long> getLinkMap() {
        return getFlexInstance().getLinkMap();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final long getLinkMicLayout() {
        return getFlexInstance().getLinkMicLayout();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final int getLinkMicScene() {
        return getFlexInstance().getLinkMicScene();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final ILinkerDetail getLinkerDetail() {
        return getFlexInstance().getLinkerDetail();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final ILinkerUsers getLinkerUsers() {
        return getFlexInstance().getLinkerUsers();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final int getLinkmicDisplayType() {
        return getFlexInstance().getLinkmicDisplayType();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final ILiveHashTagInfo getLiveHashTagInfo() {
        return getFlexInstance().getLiveHashTagInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getLiveHashTagJsonStr() {
        return getFlexInstance().getLiveHashTagJsonStr();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getLivePlatformSource() {
        return getFlexInstance().getLivePlatformSource();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getLiveReason() {
        return getFlexInstance().getLiveReason();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final long getLiveRoomMode() {
        return getFlexInstance().getLiveRoomMode();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getLiveRoomStampsJson() {
        return getFlexInstance().getLiveRoomStampsJson();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final ILiveStatusInfo getLiveStatusInfo() {
        return getFlexInstance().getLiveStatusInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean getLiveTypeVsLive() {
        return getFlexInstance().getLiveTypeVsLive();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean getLiveTypeVsPremiere() {
        return getFlexInstance().getLiveTypeVsPremiere();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getLog_pb() {
        return getFlexInstance().getLog_pb();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final int getMosaicStatusFlex() {
        return getFlexInstance().getMosaicStatusFlex();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getMultiStreamData() {
        return getFlexInstance().getMultiStreamData();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getMultiStreamDataFromPool() {
        return getFlexInstance().getMultiStreamDataFromPool();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getMultiStreamDefaultQualitySdkKey() {
        return getFlexInstance().getMultiStreamDefaultQualitySdkKey();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final C06WB getOfficialChannelExtraInfo() {
        return getFlexInstance().getOfficialChannelExtraInfo();
    }

    @Override // com.bytedance.android.live.revenue.model.extension.IMainRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public IMainRoomDef$IOfficialChannelInfoExt getOfficialChannelInfo() {
        return this.officialChannelInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IOfficialChannelInfo getOfficialChannelInfo() {
        return getFlexInstance().getOfficialChannelInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final long getOfficialChannelUid() {
        return getFlexInstance().getOfficialChannelUid();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getOfficialChannelUidString() {
        return getFlexInstance().getOfficialChannelUidString();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IImageModel getOperationLabel() {
        return getFlexInstance().getOperationLabel();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final int getOrientation() {
        return getFlexInstance().getOrientation();
    }

    @Override // com.bytedance.android.live.revenue.model.extension.IMainRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public IMainRoomOthersData getOthers() {
        return this.othersDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IRoomOthersData getOthers() {
        return getFlexInstance().getOthers();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoomBase
    public final IBaseUser getOwner() {
        return getFlexInstance().getOwner();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getOwnerUserIdString() {
        return getFlexInstance().getOwnerUserIdString();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final PSSelectedMessageInfo getPSSelectedMessageInfo() {
        return getFlexInstance().getPSSelectedMessageInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IPaidLiveData getPaidLiveData() {
        return getFlexInstance().getPaidLiveData();
    }

    @Override // com.bytedance.android.live.revenue.model.extension.IMainRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final int getPlatform() {
        return getFlexInstance().getPlatform();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final long getPreEnterTime() {
        return getFlexInstance().getPreEnterTime();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getPrivateInfo() {
        return getFlexInstance().getPrivateInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final PublicScreenSpeedConfig getPublicScreenSpeedConfig() {
        return getFlexInstance().getPublicScreenSpeedConfig();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final int getPullType() {
        return getFlexInstance().getPullType();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final int getRedEnvelopeNumber() {
        return getFlexInstance().getRedEnvelopeNumber();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IRelevantRecommendation getRelevantRecommendationFlex() {
        return getFlexInstance().getRelevantRecommendationFlex();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IReplayInfo getReplayInfo() {
        return getFlexInstance().getReplayInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getRequestId() {
        return getFlexInstance().getRequestId();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IRoomAuthStatus getRoomAuthStatus() {
        return getFlexInstance().getRoomAuthStatus();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IRoomCart getRoomCart() {
        return getFlexInstance().getRoomCart();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final RoomGameData getRoomGameData() {
        return getFlexInstance().getRoomGameData();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final long getRoomId() {
        return getFlexInstance().getRoomId();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final RoomIMInfo getRoomImInfo() {
        return getFlexInstance().getRoomImInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final RoomInteractData getRoomInteractData() {
        return getFlexInstance().getRoomInteractData();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IRoomIntroLabel getRoomIntroLabel() {
        return getFlexInstance().getRoomIntroLabel();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final int getRoomLayout() {
        return getFlexInstance().getRoomLayout();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IRoomOthersData getRoomOthers() {
        return getFlexInstance().getRoomOthers();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getRoomRevenueOpenGameAppId() {
        return getFlexInstance().getRoomRevenueOpenGameAppId();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final List<C0C2R> getRoomStamps() {
        return getFlexInstance().getRoomStamps();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final RoomStreamDataObject getRoomStreamDataObject() {
        return getFlexInstance().getRoomStreamDataObject();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final int getRoomVisibilityRange() {
        return getFlexInstance().getRoomVisibilityRange();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoomBase
    public final IRoomSpecificSceneTypeInfo getSceneTypeInfo() {
        return getFlexInstance().getSceneTypeInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final int getShareMessageStyle() {
        return getFlexInstance().getShareMessageStyle();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getShareUrl() {
        return getFlexInstance().getShareUrl();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final ShortTermIndicatorConfig getShortTermIndicatorConfig() {
        return getFlexInstance().getShortTermIndicatorConfig();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getSourceType() {
        return getFlexInstance().getSourceType();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final long getStartTimeFlex() {
        return getFlexInstance().getStartTimeFlex();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IRoomStats getStats() {
        return getFlexInstance().getStats();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final int getStatus() {
        return getFlexInstance().getStatus();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final List<String> getStrategyFeatWhitelist() {
        return getFlexInstance().getStrategyFeatWhitelist();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final long getStreamCloseTime() {
        return getFlexInstance().getStreamCloseTime();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final long getStreamId() {
        return getFlexInstance().getStreamId();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final LiveMode getStreamType() {
        return getFlexInstance().getStreamType();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IBaseStreamUrl getStreamUrl() {
        return getFlexInstance().getStreamUrl();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IBaseStreamUrlExtra getStreamUrlExtra() {
        return getFlexInstance().getStreamUrlExtra();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IStreamUrlExtra getStreamUrlExtraSafely() {
        return getFlexInstance().getStreamUrlExtraSafely();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IStreamUrlExtra getStreamUrlExtraSafelyFlex() {
        return getFlexInstance().getStreamUrlExtraSafelyFlex();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getTitle() {
        return getFlexInstance().getTitle();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final ILiveToolbarData getToolbarData() {
        return getFlexInstance().getToolbarData();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final ILiveNearbyTVInfo getTvInfo() {
        return getFlexInstance().getTvInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final int getUserCount() {
        return getFlexInstance().getUserCount();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final int getVRType() {
        return getFlexInstance().getVRType();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getVid() {
        return getFlexInstance().getVid();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String getVideoFeedTag() {
        return getFlexInstance().getVideoFeedTag();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final RoomViewStats getViewStats() {
        return getFlexInstance().getViewStats();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final IVoiceLiveTheme getVoiceLiveTheme() {
        return getFlexInstance().getVoiceLiveTheme();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean hasCommerceGoods() {
        return getFlexInstance().hasCommerceGoods();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean hasValidImInfo() {
        return getFlexInstance().hasValidImInfo();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void init() {
        getFlexInstance().init();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isCompoundScene() {
        return getFlexInstance().isCompoundScene();
    }

    @Override // com.bytedance.android.live.revenue.model.extension.IMainRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isD3Room() {
        return getFlexInstance().isD3Room();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final String isEcomCart() {
        return getFlexInstance().isEcomCart();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isEnableChat(boolean z) {
        return getFlexInstance().isEnableChat(z);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isFromRecommendCard() {
        return getFlexInstance().isFromRecommendCard();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isGameCPRoom() {
        return getFlexInstance().isGameCPRoom();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final int isGameRoom() {
        return getFlexInstance().isGameRoom();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isGuestAnchor(String str) {
        return getFlexInstance().isGuestAnchor(str);
    }

    @Override // com.bytedance.android.live.revenue.model.extension.IMainRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isKoiRoom() {
        return getFlexInstance().isKoiRoom();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isLifeLocal() {
        return getFlexInstance().isLifeLocal();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoomBase
    public final boolean isLiveTypeAudio() {
        return getFlexInstance().isLiveTypeAudio();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isLiveTypeSandbox() {
        return getFlexInstance().isLiveTypeSandbox();
    }

    @Override // com.bytedance.android.live.revenue.model.extension.IMainRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isMatchRoom() {
        return getFlexInstance().isMatchRoom();
    }

    @Override // com.bytedance.android.live.revenue.model.extension.IMainRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom, X.InterfaceC1593910rTG
    public final boolean isMediaRoom() {
        return getFlexInstance().isMediaRoom();
    }

    @Override // com.bytedance.android.live.revenue.model.extension.IMainRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isMergeFirstShow() {
        return getFlexInstance().isMergeFirstShow();
    }

    @Override // com.bytedance.android.live.revenue.model.extension.IMainRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom, X.InterfaceC1593910rTG
    public final boolean isMergeVSRoom() {
        return getFlexInstance().isMergeVSRoom();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isOfficialChannelRoom() {
        return getFlexInstance().isOfficialChannelRoom();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isOfficialType() {
        return getFlexInstance().isOfficialType();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isPaidRoom() {
        return getFlexInstance().isPaidRoom();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isPaidSubscribeRoom() {
        return getFlexInstance().isPaidSubscribeRoom();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isPullUrlValid() {
        return getFlexInstance().isPullUrlValid();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isReplay() {
        return getFlexInstance().isReplay();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isScreenshot() {
        return getFlexInstance().isScreenshot();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isSofaRoom() {
        return getFlexInstance().isSofaRoom();
    }

    @Override // com.bytedance.android.live.revenue.model.extension.IMainRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isStar() {
        return getFlexInstance().isStar();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isSupportCamera() {
        return getFlexInstance().isSupportCamera();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isTemplateEnable() {
        return getFlexInstance().isTemplateEnable();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isThirdParty() {
        return getFlexInstance().isThirdParty();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isThirdPartyFlex() {
        return getFlexInstance().isThirdPartyFlex();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isUnionLiveInfoNotNull() {
        return getFlexInstance().isUnionLiveInfoNotNull();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isUnionLiveRoom() {
        return getFlexInstance().isUnionLiveRoom();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isVideoCameraVersion() {
        return getFlexInstance().isVideoCameraVersion();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isVipRoom() {
        return getFlexInstance().isVipRoom();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isVrRoom() {
        return getFlexInstance().isVrRoom();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isVsLive() {
        return getFlexInstance().isVsLive();
    }

    @Override // com.bytedance.android.live.revenue.model.extension.IMainRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isVsRoom() {
        return getFlexInstance().isVsRoom();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean isWithLinkMic() {
        return getFlexInstance().isWithLinkMic();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final boolean replay() {
        return getFlexInstance().replay();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void setAnchorTabLabel(AnchorTabLabel anchorTabLabel) {
        getFlexInstance().setAnchorTabLabel(anchorTabLabel);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void setAnchorTabType(int i) {
        getFlexInstance().setAnchorTabType(i);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void setBaseOwner(IBaseUser iBaseUser) {
        getFlexInstance().setBaseOwner(iBaseUser);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void setBaseStreamUrl(IBaseStreamUrl iBaseStreamUrl) {
        getFlexInstance().setBaseStreamUrl(iBaseStreamUrl);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void setBasisRoomData(IRoomBasisData iRoomBasisData) {
        getFlexInstance().setBasisRoomData(iRoomBasisData);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void setEnterLogId(String str) {
        getFlexInstance().setEnterLogId(str);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void setId(long j) {
        getFlexInstance().setId(j);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoomBase
    public final void setIdStr(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        getFlexInstance().setIdStr(p0);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void setIntroduction(String str) {
        getFlexInstance().setIntroduction(str);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void setLinkInitResult(ILinkInitResult iLinkInitResult) {
        getFlexInstance().setLinkInitResult(iLinkInitResult);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void setLiveRoomStampsInfo(List<C0C2R> list) {
        getFlexInstance().setLiveRoomStampsInfo(list);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void setLiveRoomStampsJson(String str) {
        getFlexInstance().setLiveRoomStampsJson(str);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void setLog_pb(String str) {
        getFlexInstance().setLog_pb(str);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void setOwner(IBaseUser iBaseUser) {
        getFlexInstance().setOwner(iBaseUser);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void setPullType(int i) {
        getFlexInstance().setPullType(i);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void setRequestId(String str) {
        getFlexInstance().setRequestId(str);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void setRoomStreamDataObject(RoomStreamDataObject roomStreamDataObject) {
        getFlexInstance().setRoomStreamDataObject(roomStreamDataObject);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void setShortTitle(String str) {
        getFlexInstance().setShortTitle(str);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void setStatus(int i) {
        getFlexInstance().setStatus(i);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void setStreamId(long j) {
        getFlexInstance().setStreamId(j);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void setTitle(String str) {
        getFlexInstance().setTitle(str);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public final void setVoiceLiveTheme(IVoiceLiveTheme iVoiceLiveTheme) {
        getFlexInstance().setVoiceLiveTheme(iVoiceLiveTheme);
    }

    public IMainRoomExtensionImpl() {
        this((IRoom) ((FlexModel) C21248617yr.LIZLLL(IRoom.class)));
    }

    @Override // com.bytedance.android.live.revenue.model.extension.IMainRoom
    public Map<String, String> getAnchorAbMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IMainRoom.Companion.getClass();
        return (Map) dataNode.get(C264230AHa.LIZIZ, linkedHashMap);
    }

    @Override // com.bytedance.android.live.revenue.model.extension.IMainRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoom
    public long getPlatform() {
        FlexDataNode dataNode = getDataNode();
        IMainRoom.Companion.getClass();
        return ((Long) dataNode.get(C264230AHa.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.revenue.model.extension.IMainRoom
    public long getWebcastSdkVersion() {
        FlexDataNode dataNode = getDataNode();
        IMainRoom.Companion.getClass();
        return ((Long) dataNode.get(C264230AHa.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainRoomExtensionImpl(IRoom flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IMainRoom.Companion.getClass();
        this.othersDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), C264230AHa.LJ, null);
        this.officialChannelInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C264230AHa.LJFF, null);
        this.gameDataDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C264230AHa.LJI, null);
    }
}
