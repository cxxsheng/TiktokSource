package com.bytedance.android.livehostapi.business.depend.share;

import X.C0LDV;
import X.C1484740odB;
import X.C1484910odS;
import X.C1617670s5a;
import X.C20675715oe;
import X.InterfaceC1093570eSG;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.commerce.DouPlusEntry;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.report.ReportReason;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class ShareParams {
    public HashMap<String, String> activityInfo;
    public IImageModel avatarLarge;
    public List<C1484910odS> avatarList;
    public IImageModel avatarMedium;
    public IImageModel avatarThumb;
    public ArrayList<String> blackUidList;
    public String broadcastRedPacketSchema;
    public long cameraId;
    public IBaseStreamUrl cameraStreamUrl;
    public int cameraType;
    public long channelId;
    public C1617670s5a commandDialogParam;
    public IImageModel cover;
    public String coverBottom;
    public String coverMask;
    public String coverMaskForMsg;
    public String coverTop;
    public String currentPeriod;
    public String description;
    public String displayId;
    public DouPlusEntry douPlusEntry;
    public boolean enableLandscapeOpt;
    public boolean enableLandscapePlayerOpt;
    public boolean enableMatchRoomDialogAnim;
    public boolean enablePoster;
    public boolean enablePromotion;
    public boolean enableScreenShot;
    public String enterFrom;
    public String enterMethod;
    public Episode episode;
    public long episodeId;
    public String episodePreviewText;
    public int episodeRecordType;
    public int episodeStage;
    public int episodeSubType;
    public int episodeType;
    public int episodeUpdateStatus;
    public HashMap<String, String> extraParams;
    public Bundle extras;
    public List fansGroups;
    public boolean hideDim;
    public boolean imHalfChatFragmentEnable;
    public Map<String, Map<String, Object>> imUserExtra;
    public String imageUrl;
    public long inviteId;
    public boolean isAnchor;
    public boolean isFastShareInPK;
    public boolean isFriendPrivate;
    public boolean isHalfScreen;
    public boolean isMergeVS;
    public boolean isMultiCamera;
    public boolean isNeedShareToDiary;
    public boolean isNewLiveChannel;
    public boolean isSubCamera;
    public boolean isSubScribeRoom;
    public boolean launchOnly;
    public String lifeExtraInfo;
    public Map<String, String> liveCommonShareParams;
    public WeakReference<ILivePlayerClient> livePlayerClient;
    public LiveWebShareParams liveWebShareParams;
    public String localPath;
    public HashMap<String, String> logExtraParams;
    public String logV3ActionType;
    public Map<String, String> logV3Params;
    public Bundle loginBundle;
    public String loginEnterFrom;
    public C1484740odB mLiveQrCodeConfig;
    public long mReportObjectId;
    public String mReportObjectIdStr;
    public long mReportOwnerId;
    public String mReportOwnerIdStr;
    public long matchId;
    public String matchTitle;
    public boolean needVisibilityLimit;
    public String ownerEncryptedIdStr;
    public String ownerId;
    public String ownerIdStr;
    public String ownerName;
    public String ownerSecUid;
    public int paidStatus;
    public int paidType;
    public String pkDefaultInputText;
    public long pkId;
    public String pkTopTitle;
    public String platform;
    public List<ReportReason> reasonList;
    public String requestId;
    public IRoom room;
    public long roomId;
    public String roomMemberCountStr;
    public String roomTitle;
    public String screenshotImageUrl;
    public String shareConfigId;
    public InterfaceC1093570eSG shareDialogListener;
    public String shareEnterFrom;
    public String shareEnterMethod;
    public C0LDV sharePublishParam;
    public ShareScene shareScene;
    public String shareSceneConfigName;
    public ShareSubScene shareSubScene;
    public long shortId;
    public boolean showVipIM;
    public boolean showVipIMRedDot;
    public long startShareTime;
    public String subScribePaidStatus;
    public String title;
    public long toRoomId;
    public String url;
    public long userId;
    public String userIdStr;
    public String vid;
    public String vipIMUri;
    public Map<String, String> vsRoomLog;
    public String vsSceneSource;
    public HashMap<String, String> whiteUidMap;

    public boolean enableScreenShot() {
        return this.enableScreenShot;
    }

    public IImageModel getAvatarLarge() {
        return this.avatarLarge;
    }

    public List<C1484910odS> getAvatarList() {
        return this.avatarList;
    }

    public IImageModel getAvatarMedium() {
        return this.avatarMedium;
    }

    public IImageModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public ArrayList<String> getBlackUidList() {
        return this.blackUidList;
    }

    public String getBroadcastRedPacketSchema() {
        return this.broadcastRedPacketSchema;
    }

    public long getCameraId() {
        return this.cameraId;
    }

    public IBaseStreamUrl getCameraStreamUrl() {
        return this.cameraStreamUrl;
    }

    public int getCameraType() {
        return this.cameraType;
    }

    public long getChannelId() {
        return this.channelId;
    }

    public IImageModel getCover() {
        return this.cover;
    }

    public String getCoverBottom() {
        return this.coverBottom;
    }

    public String getCoverMask() {
        return this.coverMask;
    }

    public String getCoverMaskForMsg() {
        return this.coverMaskForMsg;
    }

    public String getCoverTop() {
        return this.coverTop;
    }

    public String getCurrentPeriod() {
        return this.currentPeriod;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDisplayId() {
        return this.displayId;
    }

    public String getEnterFrom() {
        return this.enterFrom;
    }

    public String getEnterMethod() {
        return this.enterMethod;
    }

    public Episode getEpisode() {
        return this.episode;
    }

    public long getEpisodeId() {
        return this.episodeId;
    }

    public String getEpisodePreviewText() {
        return this.episodePreviewText;
    }

    public int getEpisodeRecordType() {
        return this.episodeRecordType;
    }

    public int getEpisodeStage() {
        return this.episodeStage;
    }

    public int getEpisodeSubType() {
        return this.episodeSubType;
    }

    public int getEpisodeType() {
        return this.episodeType;
    }

    public int getEpisodeUpdateStatus() {
        return this.episodeUpdateStatus;
    }

    public List getFansGroups() {
        return this.fansGroups;
    }

    public boolean getImHalfChatFragmentEnable() {
        return this.imHalfChatFragmentEnable;
    }

    public Map<String, Map<String, Object>> getImUserExtra() {
        return this.imUserExtra;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public long getInviteId() {
        return this.inviteId;
    }

    public String getLifeExtraInfo() {
        return this.lifeExtraInfo;
    }

    public Map<String, String> getLiveCommonShareParams() {
        return this.liveCommonShareParams;
    }

    public C1484740odB getLiveQrCodeConfig() {
        return this.mLiveQrCodeConfig;
    }

    public LiveWebShareParams getLiveWebShareParams() {
        return this.liveWebShareParams;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public String getLogV3ActionType() {
        return this.logV3ActionType;
    }

    public Map<String, String> getLogV3Params() {
        return this.logV3Params;
    }

    public Bundle getLoginBundle() {
        return this.loginBundle;
    }

    public String getLoginEnterFrom() {
        return this.loginEnterFrom;
    }

    public long getMatchIdId() {
        return this.matchId;
    }

    public String getMatchTitle() {
        return this.matchTitle;
    }

    public String getOwnerEncryptedIdStr() {
        return this.ownerEncryptedIdStr;
    }

    public String getOwnerName() {
        return this.ownerName;
    }

    public String getOwnerSecUid() {
        return this.ownerSecUid;
    }

    public int getPaidStatus() {
        return this.paidStatus;
    }

    public int getPaidType() {
        return this.paidType;
    }

    public String getPkDefaultInputText() {
        return this.pkDefaultInputText;
    }

    public long getPkId() {
        return this.pkId;
    }

    public String getPkTopTitle() {
        return this.pkTopTitle;
    }

    public String getPlatform() {
        return this.platform;
    }

    public List<ReportReason> getReasonList() {
        return this.reasonList;
    }

    public long getReportObjectId() {
        return this.mReportObjectId;
    }

    public String getReportObjectIdStr() {
        return this.mReportObjectIdStr;
    }

    public long getReportOwnerId() {
        return this.mReportOwnerId;
    }

    public String getReportOwnerIdStr() {
        return this.mReportOwnerIdStr;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public IRoom getRoom() {
        return this.room;
    }

    public long getRoomId() {
        return this.roomId;
    }

    public String getRoomMemberCountStr() {
        return this.roomMemberCountStr;
    }

    public String getRoomTitle() {
        return this.roomTitle;
    }

    public String getScreenshotImageUrl() {
        return this.screenshotImageUrl;
    }

    public String getShareConfigId() {
        return this.shareConfigId;
    }

    public InterfaceC1093570eSG getShareDialogListener() {
        return this.shareDialogListener;
    }

    public String getShareEnterFrom() {
        return this.shareEnterFrom;
    }

    public String getShareEnterMethod() {
        return this.shareEnterMethod;
    }

    public ShareScene getShareScene() {
        return this.shareScene;
    }

    public String getShareSceneConfigName() {
        return this.shareSceneConfigName;
    }

    public ShareSubScene getShareSubScene() {
        return this.shareSubScene;
    }

    public long getShortId() {
        return this.shortId;
    }

    public boolean getShowVipIM() {
        return this.showVipIM;
    }

    public boolean getShowVipIMRedDot() {
        return this.showVipIMRedDot;
    }

    public long getStartShareTime() {
        return this.startShareTime;
    }

    public String getSubScribePaidStatus() {
        return this.subScribePaidStatus;
    }

    public String getTitle() {
        return this.title;
    }

    public long getToRoomId() {
        return this.toRoomId;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUserIdStr() {
        return this.userIdStr;
    }

    public String getVid() {
        return this.vid;
    }

    public String getVipIMUri() {
        return this.vipIMUri;
    }

    public Map<String, String> getVsRoomLog() {
        return this.vsRoomLog;
    }

    public String getVsSceneSource() {
        return this.vsSceneSource;
    }

    public HashMap<String, String> getWhiteUidMap() {
        return this.whiteUidMap;
    }

    public boolean isAnchor() {
        return this.isAnchor;
    }

    public boolean isEnableLandscapeOpt() {
        return this.enableLandscapeOpt;
    }

    public boolean isEnableLandscapePlayerOpt() {
        return this.enableLandscapePlayerOpt;
    }

    public boolean isEnableMatchRoomDialogAnim() {
        return this.enableMatchRoomDialogAnim;
    }

    public boolean isEnablePoster() {
        return this.enablePoster;
    }

    public boolean isEnablePromotion() {
        return this.enablePromotion;
    }

    public boolean isFastShareInPK() {
        return this.isFastShareInPK;
    }

    public boolean isFriendPrivate() {
        return this.isFriendPrivate;
    }

    public boolean isHalfScreen() {
        return this.isHalfScreen;
    }

    public boolean isHideDim() {
        return this.hideDim;
    }

    public boolean isLaunchOnly() {
        return this.launchOnly;
    }

    public boolean isMergeVS() {
        return this.isMergeVS;
    }

    public boolean isMultiCamera() {
        return this.isMultiCamera;
    }

    public boolean isNeedShareToDiary() {
        return this.isNeedShareToDiary;
    }

    public boolean isNeedVisibilityLimit() {
        return this.needVisibilityLimit;
    }

    public boolean isNewLiveChannel() {
        return this.isNewLiveChannel;
    }

    public boolean isSubCamera() {
        return this.isSubCamera;
    }

    public boolean isSubScribeRoom() {
        return this.isSubScribeRoom;
    }

    public static C20675715oe builder() {
        return new C20675715oe();
    }

    public String getOwnerId() {
        String str = this.ownerId;
        if (str == null) {
            return "";
        }
        return str;
    }

    public String getOwnerIdStr() {
        String str = this.ownerIdStr;
        if (str == null) {
            return "";
        }
        return str;
    }

    public HashMap<String, String> getActivityInfo() {
        if (this.activityInfo == null) {
            this.activityInfo = new HashMap<>();
        }
        return this.activityInfo;
    }

    public C1617670s5a getCommandShareParams() {
        if (this.commandDialogParam == null) {
            this.commandDialogParam = new C1617670s5a();
        }
        return this.commandDialogParam;
    }

    public DouPlusEntry getDouPlusEntry() {
        DouPlusEntry douPlusEntry = this.douPlusEntry;
        if (douPlusEntry == null) {
            return DouPlusEntry.defaultOne();
        }
        return douPlusEntry;
    }

    public HashMap<String, String> getExtraParams() {
        if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
        }
        return this.extraParams;
    }

    public Bundle getExtras() {
        Bundle bundle = this.extras;
        if (bundle == null) {
            return new Bundle();
        }
        return bundle;
    }

    public ILivePlayerClient getLivePlayerClient() {
        WeakReference<ILivePlayerClient> weakReference = this.livePlayerClient;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public HashMap<String, String> getLogExtraParams() {
        if (this.logExtraParams == null) {
            this.logExtraParams = new HashMap<>();
        }
        return this.logExtraParams;
    }

    public C0LDV getSharePublishParam() {
        if (this.sharePublishParam == null) {
            this.sharePublishParam = new C0LDV();
        }
        return this.sharePublishParam;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareParams{platform='");
        sb.append(this.platform);
        sb.append('\'');
        sb.append(", userIdStr=");
        sb.append(this.userIdStr);
        sb.append(", roomId=");
        sb.append(this.roomId);
        sb.append(", ownerId=");
        sb.append(this.ownerId);
        sb.append(", ownerIdStr='");
        sb.append(this.ownerIdStr);
        sb.append('\'');
        sb.append(", ownerEncryptedIdStr='");
        sb.append(this.ownerEncryptedIdStr);
        sb.append('\'');
        sb.append(", shortId=");
        sb.append(this.shortId);
        sb.append(", displayId='");
        sb.append(this.displayId);
        sb.append('\'');
        sb.append(", avatarThumb=");
        sb.append(this.avatarThumb);
        sb.append(", avatarMedium=");
        sb.append(this.avatarMedium);
        sb.append(", avatarLarge=");
        sb.append(this.avatarLarge);
        sb.append(", cover=");
        sb.append(this.cover);
        sb.append(", ownerName='");
        sb.append(this.ownerName);
        sb.append('\'');
        sb.append(", url='");
        sb.append(this.url);
        sb.append('\'');
        sb.append(", title='");
        sb.append(this.title);
        sb.append('\'');
        sb.append(", roomTitle='");
        sb.append(this.roomTitle);
        sb.append('\'');
        sb.append(", description='");
        sb.append(this.description);
        sb.append('\'');
        sb.append(", imageUrl='");
        sb.append(this.imageUrl);
        sb.append('\'');
        sb.append(", localPath='");
        sb.append(this.localPath);
        sb.append('\'');
        sb.append(", isAnchor=");
        sb.append(this.isAnchor);
        sb.append(", requestId='");
        sb.append(this.requestId);
        sb.append('\'');
        sb.append(", logV3ActionType='");
        sb.append(this.logV3ActionType);
        sb.append('\'');
        sb.append(", douPlusEntry=");
        sb.append(this.douPlusEntry);
        sb.append(", vid='");
        sb.append(this.vid);
        sb.append('\'');
        sb.append(", ownerSecUid='");
        sb.append(this.ownerSecUid);
        sb.append('\'');
        sb.append(", launchOnly=");
        sb.append(this.launchOnly);
        sb.append(", enablePromotion=");
        sb.append(this.enablePromotion);
        sb.append(", showVipIM=");
        sb.append(this.showVipIM);
        sb.append(", vipIMUri='");
        sb.append(this.vipIMUri);
        sb.append('\'');
        sb.append(", showVipIMRedDot=");
        sb.append(this.showVipIMRedDot);
        sb.append(", fansGroups=");
        sb.append(this.fansGroups);
        sb.append(", enablePoster=");
        sb.append(this.enablePoster);
        sb.append(", logV3Params=");
        sb.append(this.logV3Params);
        sb.append(", mReportObjectId=");
        sb.append(this.mReportObjectId);
        sb.append(", mReportOwnerId=");
        sb.append(this.mReportOwnerId);
        sb.append(", reasonList=");
        sb.append(this.reasonList);
        sb.append(", room=");
        sb.append(this.room);
        sb.append(", shareScene=");
        sb.append(this.shareScene);
        sb.append(", shareSubScene=");
        sb.append(this.shareSubScene);
        sb.append(", extraParams=");
        sb.append(this.extraParams);
        sb.append(", logExtraParams=");
        sb.append(this.logExtraParams);
        sb.append(", activityInfo=");
        sb.append(this.activityInfo);
        sb.append(", commandDialogParam=");
        sb.append(this.commandDialogParam);
        sb.append(", sharePublishParam=");
        sb.append(this.sharePublishParam);
        sb.append(", shareConfigId=");
        sb.append(this.shareConfigId);
        sb.append(", shareSceneConfigName=");
        sb.append(this.shareSceneConfigName);
        sb.append(", roomMemberCountStr='");
        sb.append(this.roomMemberCountStr);
        sb.append('\'');
        sb.append(", shareDialogListener=");
        sb.append(this.shareDialogListener);
        sb.append(", hideDim=");
        sb.append(this.hideDim);
        sb.append(", isFastShareInPK=");
        sb.append(this.isFastShareInPK);
        sb.append(", coverTop='");
        sb.append(this.coverTop);
        sb.append('\'');
        sb.append(", coverBottom='");
        sb.append(this.coverBottom);
        sb.append('\'');
        sb.append(", coverMask='");
        sb.append(this.coverMask);
        sb.append('\'');
        sb.append(", pkTopTitle='");
        sb.append(this.pkTopTitle);
        sb.append('\'');
        sb.append(", pkDefaultInputText='");
        sb.append(this.pkDefaultInputText);
        sb.append('\'');
        sb.append(", coverMaskForMsg='");
        sb.append(this.coverMaskForMsg);
        sb.append('\'');
        sb.append(", enableMatchRoomDialogAnim=");
        sb.append(this.enableMatchRoomDialogAnim);
        sb.append(", pkId=");
        sb.append(this.pkId);
        sb.append(", channelId=");
        sb.append(this.channelId);
        sb.append(", toRoomId=");
        sb.append(this.toRoomId);
        sb.append(", liveWebShareParams=");
        sb.append(this.liveWebShareParams);
        sb.append(", extras=");
        sb.append(this.extras);
        sb.append(", episodeId=");
        sb.append(this.episodeId);
        sb.append(", episodeStage=");
        sb.append(this.episodeStage);
        sb.append(", episodeRecordType=");
        sb.append(this.episodeRecordType);
        sb.append(", episodeSubType=");
        sb.append(this.episodeSubType);
        sb.append(", episodeType=");
        sb.append(this.episodeType);
        sb.append(", paidType=");
        sb.append(this.paidType);
        sb.append(", paidStatus=");
        sb.append(this.paidStatus);
        sb.append(", subScribePaidStatus=");
        sb.append(this.subScribePaidStatus);
        sb.append(", isSubScribeRoom=");
        sb.append(this.isSubScribeRoom);
        sb.append(", currentPeriod='");
        sb.append(this.currentPeriod);
        sb.append('\'');
        sb.append(", vsRoomLog=");
        sb.append(this.vsRoomLog);
        sb.append(", avatarList=");
        sb.append(this.avatarList);
        sb.append(",inviteId=");
        sb.append(this.inviteId);
        sb.append(", screenshotImageUrl='");
        sb.append(this.screenshotImageUrl);
        sb.append('\'');
        sb.append(", enterFrom='");
        sb.append(this.enterFrom);
        sb.append('\'');
        sb.append(", needVisibilityLimit=");
        sb.append(this.needVisibilityLimit);
        sb.append(", isFriendPrivate=");
        sb.append(this.isFriendPrivate);
        sb.append(", whiteUidMap=");
        sb.append(this.whiteUidMap);
        sb.append(", blackUidList=");
        sb.append(this.blackUidList);
        sb.append(", isMergeVS=");
        sb.append(this.isMergeVS);
        sb.append(", mLiveQrCodeConfig=");
        sb.append(this.mLiveQrCodeConfig);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCameraId(long j) {
        this.cameraId = j;
    }

    public void setCameraStreamUrl(IBaseStreamUrl iBaseStreamUrl) {
        this.cameraStreamUrl = iBaseStreamUrl;
    }

    public void setCameraType(int i) {
        this.cameraType = i;
    }

    public void setDisplayId(String str) {
        this.displayId = str;
    }

    public void setLifeExtraInfo(String str) {
        this.lifeExtraInfo = str;
    }

    public void setLiveQrCodeConfig(C1484740odB c1484740odB) {
        this.mLiveQrCodeConfig = c1484740odB;
    }

    public void setMatchTitle(String str) {
        this.matchTitle = str;
    }

    public void setOwnerEncryptedIdStr(String str) {
        this.ownerEncryptedIdStr = str;
    }

    public void setReportObjectIdStr(String str) {
        this.mReportObjectIdStr = str;
    }

    public void setReportOwnerIdStr(String str) {
        this.mReportOwnerIdStr = str;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setShareEnterMethod(String str) {
        this.shareEnterMethod = str;
    }

    public void setSubCamera(boolean z) {
        this.isSubCamera = z;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public static C20675715oe buildShareScene(ShareScene shareScene) {
        return new C20675715oe(shareScene);
    }

    public static C20675715oe buildUponEpisode(Episode episode) {
        return new C20675715oe(episode);
    }

    public static C20675715oe buildUponReplay(Episode episode) {
        return new C20675715oe(episode, 0);
    }

    public static C20675715oe buildUponRoom(IRoom iRoom) {
        return new C20675715oe(iRoom);
    }

    public static C20675715oe buildUponUser(IBaseUser iBaseUser) {
        return new C20675715oe(iBaseUser);
    }

    public void setLivePlayerClient(ILivePlayerClient iLivePlayerClient) {
        this.livePlayerClient = new WeakReference<>(iLivePlayerClient);
    }

    private String getLifeExtraInfo(C20675715oe c20675715oe) throws JSONException {
        if (TextUtils.isEmpty(c20675715oe.LLIIJI)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        String str = c20675715oe.LJLJL;
        String str2 = c20675715oe.LJLJJL;
        String str3 = c20675715oe.LJLLILLLL;
        String str4 = c20675715oe.LJLLI;
        if (TextUtils.isEmpty(str)) {
            str = c20675715oe.LJLJLJ;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = c20675715oe.LJLJLLL;
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = c20675715oe.LJLL;
        }
        if (TextUtils.isEmpty(str4)) {
            str4 = c20675715oe.LJFF;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("life_share_id", c20675715oe.LLIIJI);
            jSONObject2.put("from_user_id", str4);
            jSONObject2.put("enter_from", "livebroadcasting");
            jSONObject2.put("room_id", String.valueOf(c20675715oe.LIZIZ));
            jSONObject2.put("enter_from_merge", str);
            jSONObject2.put("enter_method", str2);
            jSONObject2.put("action_type", str3);
            jSONObject.put("life_share_ext", jSONObject2);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv33.bu.dep.sha.sha83", "glifexi", "org/json/JSONException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public ShareParams(C20675715oe c20675715oe) {
        this.imHalfChatFragmentEnable = true;
        this.platform = c20675715oe.LIZ;
        this.title = c20675715oe.LJIILL;
        this.description = c20675715oe.LJIIZILJ;
        this.imageUrl = c20675715oe.LJIJ;
        this.url = c20675715oe.LJIILJJIL;
        this.localPath = c20675715oe.LJIJI;
        this.roomId = c20675715oe.LIZIZ;
        this.ownerId = c20675715oe.LIZJ;
        this.userId = c20675715oe.LJ;
        this.userIdStr = c20675715oe.LJFF;
        this.ownerIdStr = c20675715oe.LJIIIIZZ;
        this.shortId = c20675715oe.LJI;
        this.avatarThumb = c20675715oe.LJIIIZ;
        this.avatarMedium = c20675715oe.LJIIJ;
        this.avatarLarge = c20675715oe.LJIIJJI;
        this.cover = c20675715oe.LJIIL;
        this.ownerName = c20675715oe.LJIILIIL;
        this.isAnchor = c20675715oe.LJIJJ;
        this.requestId = c20675715oe.LJIJJLI;
        this.logV3ActionType = c20675715oe.LJIL;
        this.reasonList = null;
        this.room = c20675715oe.LJJIIJZLJL;
        this.logV3Params = c20675715oe.LJJIIZ;
        this.displayId = c20675715oe.LJII;
        this.vid = null;
        this.mReportObjectId = c20675715oe.LJJ;
        this.mReportOwnerId = c20675715oe.LJJI;
        this.mReportObjectIdStr = c20675715oe.LJJIFFI;
        this.episode = c20675715oe.LJJLIL;
        this.mReportOwnerIdStr = c20675715oe.LJJII;
        this.ownerEncryptedIdStr = c20675715oe.LIZLLL;
        this.douPlusEntry = c20675715oe.LJJIII;
        this.ownerSecUid = c20675715oe.LJJIIJ;
        this.launchOnly = c20675715oe.LJJIIZI;
        this.roomMemberCountStr = c20675715oe.LJJIJIIJIL;
        this.enablePromotion = c20675715oe.LJJIJIL;
        this.shareScene = c20675715oe.LJJIJL;
        String str = c20675715oe.LJJIZ;
        this.shareSubScene = c20675715oe.LJJIJLIJ;
        this.shareSceneConfigName = c20675715oe.LJJIL;
        this.shareConfigId = str;
        this.extraParams = c20675715oe.LJJJ;
        this.liveCommonShareParams = c20675715oe.LJJJIL;
        this.imUserExtra = c20675715oe.LJJJJ;
        this.logExtraParams = c20675715oe.LJJJI;
        this.activityInfo = c20675715oe.LJJJJI;
        this.commandDialogParam = c20675715oe.LJJJJIZL;
        this.showVipIM = c20675715oe.LJJJJJL;
        this.vipIMUri = c20675715oe.LJJJJL;
        this.showVipIMRedDot = c20675715oe.LJJJJLI;
        this.liveWebShareParams = c20675715oe.LJJJJLL;
        this.shareDialogListener = c20675715oe.LJJJJZ;
        this.hideDim = c20675715oe.LJJJJZI;
        this.isFastShareInPK = c20675715oe.LJJJZ;
        this.coverTop = c20675715oe.LJJL;
        this.coverBottom = c20675715oe.LJJLI;
        this.coverMask = c20675715oe.LJJLIIIIJ;
        this.pkDefaultInputText = c20675715oe.LJJLIIIJILLIZJL;
        this.coverMaskForMsg = c20675715oe.LJJLIIIJJI;
        this.enableMatchRoomDialogAnim = c20675715oe.LJJLIIIJJIZ;
        this.pkId = c20675715oe.LJJLIIIJL;
        this.toRoomId = c20675715oe.LJJLIIJ;
        this.broadcastRedPacketSchema = c20675715oe.LJJLIIIJLJLI;
        this.channelId = c20675715oe.LJJLIIIJLLLLLLLZ;
        this.pkTopTitle = c20675715oe.LJJLIIIJ;
        this.roomTitle = c20675715oe.LJIILLIIL;
        this.fansGroups = c20675715oe.LJJJLIIL;
        this.enablePoster = c20675715oe.LJJJLL;
        this.extras = c20675715oe.LJJJLZIJ;
        this.episodeId = c20675715oe.LJJLJ;
        this.episodeStage = c20675715oe.LJJLJLI;
        this.episodeSubType = c20675715oe.LJJZ;
        this.episodeType = c20675715oe.LJJZZI;
        this.currentPeriod = c20675715oe.LJLI;
        this.vsSceneSource = c20675715oe.LJJZZIII;
        this.episodeUpdateStatus = c20675715oe.LJLIIIL;
        this.enableLandscapePlayerOpt = c20675715oe.LJLIL;
        this.enableLandscapeOpt = c20675715oe.LJLILLLLZI;
        this.episodePreviewText = c20675715oe.LJLIIL;
        this.episodeRecordType = c20675715oe.LJJLL;
        this.vsRoomLog = null;
        this.avatarList = null;
        this.screenshotImageUrl = c20675715oe.LJLJI;
        this.enterFrom = c20675715oe.LJLJJI;
        this.enterMethod = c20675715oe.LJLJJL;
        this.shareEnterMethod = c20675715oe.LJLJJLL;
        this.shareEnterFrom = c20675715oe.LJLJL;
        this.paidType = c20675715oe.LJLLLL;
        this.isSubScribeRoom = c20675715oe.LJLLLLLL;
        this.paidStatus = c20675715oe.LJLZ;
        this.subScribePaidStatus = c20675715oe.LJZ;
        this.needVisibilityLimit = c20675715oe.LJZI;
        this.isFriendPrivate = c20675715oe.LJZL;
        this.whiteUidMap = c20675715oe.LL;
        this.inviteId = c20675715oe.LJJIJ;
        this.isNewLiveChannel = c20675715oe.LJJIJIIJI;
        this.blackUidList = c20675715oe.LLD;
        this.isMergeVS = c20675715oe.LJL;
        this.mLiveQrCodeConfig = c20675715oe.LLFFF;
        this.isHalfScreen = c20675715oe.LLFZ;
        this.livePlayerClient = c20675715oe.LLI;
        this.isNeedShareToDiary = c20675715oe.LJLLJ;
        this.enableScreenShot = c20675715oe.LJLLL;
        this.sharePublishParam = c20675715oe.LJJJJJ;
        this.loginBundle = c20675715oe.LLIFFJFJJ;
        this.loginEnterFrom = c20675715oe.LLII;
        this.matchTitle = null;
        IVSCameraInfo iVSCameraInfo = c20675715oe.LLIIIILZ;
        this.isSubCamera = c20675715oe.LLIIIJ;
        this.isMultiCamera = c20675715oe.LLIIIL;
        this.startShareTime = c20675715oe.LLIIIZ;
        this.imHalfChatFragmentEnable = c20675715oe.LLIIII;
        if (iVSCameraInfo != null) {
            IImageModel cover = iVSCameraInfo.getCover();
            IImageModel verticalCover = iVSCameraInfo.getVerticalCover();
            String title = iVSCameraInfo.getTitle();
            if (cover != null) {
                this.cover = cover;
            } else if (verticalCover != null) {
                this.cover = verticalCover;
            }
            if (!TextUtils.isEmpty(title)) {
                this.title = title;
            }
            this.cameraType = iVSCameraInfo.getCameraType();
            this.cameraId = iVSCameraInfo.getCameraId();
            this.cameraStreamUrl = iVSCameraInfo.getStreamUrl();
            this.matchId = iVSCameraInfo.getMatchId();
        }
        if (isMultiCamera()) {
            this.shareConfigId = "19469";
        }
        if (this.extraParams == null) {
            this.extraParams = new HashMap<>();
        }
        HashMap<String, String> map = this.extraParams;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.cameraId);
        sb.append("");
        map.put("camera_id", StringBuilderCache.release(sb));
        HashMap<String, String> map2 = this.extraParams;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.matchId);
        sb2.append("");
        map2.put("match_id", StringBuilderCache.release(sb2));
        HashMap<String, String> map3 = this.extraParams;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.cameraType);
        sb3.append("");
        map3.put("camera_type", StringBuilderCache.release(sb3));
        this.lifeExtraInfo = getLifeExtraInfo(c20675715oe);
    }

    public static C20675715oe buildUponParams(String str, String str2) {
        return new C20675715oe(str, str2);
    }

    public static C20675715oe buildUponParams(long j, long j2) {
        return new C20675715oe(j, j2);
    }
}
