package X;

import com.bytedance.android.live.api.IAuthenticationInfo;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IClip;
import com.bytedance.android.livesdkapi.depend.model.live.IContentTag;
import com.bytedance.android.livesdkapi.depend.model.live.IEpisodePreviewImage;
import com.bytedance.android.livesdkapi.depend.model.live.IExtension;
import com.bytedance.android.livesdkapi.depend.model.live.IGameCPData;
import com.bytedance.android.livesdkapi.depend.model.live.IHeadBubble;
import com.bytedance.android.livesdkapi.depend.model.live.ILabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.ILinkerUsers;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveNearbyTVInfo;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveStatusInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IMetaHostInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IOptions;
import com.bytedance.android.livesdkapi.depend.model.live.IPart;
import com.bytedance.android.livesdkapi.depend.model.live.IPlaySetting;
import com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea;
import com.bytedance.android.livesdkapi.depend.model.live.IPreviewGuide;
import com.bytedance.android.livesdkapi.depend.model.live.IPreviewMeta;
import com.bytedance.android.livesdkapi.depend.model.live.IPullData;
import com.bytedance.android.livesdkapi.depend.model.live.IQuality;
import com.bytedance.android.livesdkapi.depend.model.live.IRelevantEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.IRelevantRecommendation;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAppearance;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomStats;
import com.bytedance.android.livesdkapi.depend.model.live.ISpliceLabel;
import com.bytedance.android.livesdkapi.depend.model.live.ISrConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.IVsInfo;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IBaseEpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeHighLight;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodePaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodePremierePlay;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodePreviewBottom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeStartHighLight;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeStatistics;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeUserStatistics;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeVideo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeVideoModelContainer;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeWatchInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IPaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IStartLocation;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSWatermark;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSWatermarkIcon;
import com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.TVStationRoomStruct;
import com.ss.android.ugc.aweme.feed.model.live.Appearance;
import com.ss.android.ugc.aweme.feed.model.live.ContentTag;
import com.ss.android.ugc.aweme.feed.model.live.FollowInfo;
import com.ss.android.ugc.aweme.feed.model.live.GameCPData;
import com.ss.android.ugc.aweme.feed.model.live.HeadBubble;
import com.ss.android.ugc.aweme.feed.model.live.LabelInfo;
import com.ss.android.ugc.aweme.feed.model.live.LinkerDetail;
import com.ss.android.ugc.aweme.feed.model.live.LinkerUsers;
import com.ss.android.ugc.aweme.feed.model.live.LiveCoreSDKData;
import com.ss.android.ugc.aweme.feed.model.live.LiveImageModel;
import com.ss.android.ugc.aweme.feed.model.live.LiveStatusInfo;
import com.ss.android.ugc.aweme.feed.model.live.LiveStreamUrl;
import com.ss.android.ugc.aweme.feed.model.live.LiveStreamUrlExtra;
import com.ss.android.ugc.aweme.feed.model.live.LiveUser;
import com.ss.android.ugc.aweme.feed.model.live.MetaHostInfo;
import com.ss.android.ugc.aweme.feed.model.live.NewEpisodeStruct;
import com.ss.android.ugc.aweme.feed.model.live.NewLiveRoomStruct;
import com.ss.android.ugc.aweme.feed.model.live.NewVSCameraInfo;
import com.ss.android.ugc.aweme.feed.model.live.PaidLiveData;
import com.ss.android.ugc.aweme.feed.model.live.Part;
import com.ss.android.ugc.aweme.feed.model.live.PreviewExposeData;
import com.ss.android.ugc.aweme.feed.model.live.PreviewExtendArea;
import com.ss.android.ugc.aweme.feed.model.live.PreviewGuide;
import com.ss.android.ugc.aweme.feed.model.live.PreviewMeta;
import com.ss.android.ugc.aweme.feed.model.live.RelevantEpisode;
import com.ss.android.ugc.aweme.feed.model.live.RelevantRecommendation;
import com.ss.android.ugc.aweme.feed.model.live.SpliceLabel;
import com.ss.android.ugc.aweme.feed.model.live.StreamUrlStruct;
import com.ss.android.ugc.aweme.feed.model.live.TicketData;
import com.ss.android.ugc.aweme.feed.model.live.VoiceLiveTheme;
import com.ss.android.ugc.aweme.feed.model.live.VsInfo;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeHighLight;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeMod;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodePaidInfo;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodePremierePlay;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodePreviewBottom;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodePreviewImage;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeStartHighLight;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeStatistics;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeUserStatistics;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeVideo;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeVideoModelContainer;
import com.ss.android.ugc.aweme.feed.model.live.vs.StartLocation;
import com.ss.android.ugc.aweme.feed.model.live.vs.VSWatermark;
import com.ss.android.ugc.aweme.feed.model.live.vs.VSWatermarkIcon;
import com.ss.android.ugc.aweme.feed.model.live.vs.WatchInfo;
import com.ss.android.ugc.aweme.profile.model.AuthenticationInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AZi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268990AZi {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v41, types: [com.ss.android.ugc.aweme.feed.model.live.Appearance] */
    /* JADX WARN: Type inference failed for: r9v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v18, types: [java.util.ArrayList] */
    public static NewLiveRoomStruct LJII(IRoom iRoom) {
        LiveUser liveUser;
        IRoomStats iRoomStats;
        TVStationRoomStruct tVStationRoomStruct;
        LinkerUsers linkerUsers;
        ArrayList arrayList;
        VoiceLiveTheme voiceLiveTheme;
        NewEpisodeStruct newEpisodeStruct;
        NewVSCameraInfo newVSCameraInfo;
        EpisodePaidInfo episodePaidInfo;
        WatchInfo watchInfo;
        ArrayList arrayList2;
        EpisodeStartHighLight episodeStartHighLight;
        EpisodeStatistics episodeStatistics;
        EpisodePremierePlay episodePremierePlay;
        ArrayList arrayList3;
        EpisodeUserStatistics episodeUserStatistics;
        EpisodePreviewImage episodePreviewImage;
        EpisodePreviewBottom episodePreviewBottom;
        VSWatermark vSWatermark;
        ArrayList arrayList4;
        WatchInfo watchInfo2;
        PreviewExposeData previewExposeData;
        PreviewGuide previewGuide;
        ArrayList arrayList5;
        PreviewExtendArea previewExtendArea;
        ArrayList arrayList6;
        HeadBubble headBubble;
        ?? EmptyList;
        Appearance appearance;
        RelevantRecommendation relevantRecommendation;
        ArrayList arrayList7;
        List<IRelevantEpisode> episodes;
        LinkerDetail linkerDetail;
        LiveStatusInfo liveStatusInfo;
        PaidLiveData paidLiveData;
        GameCPData gameCPData = null;
        if (iRoom == null) {
            return null;
        }
        if (C157700cG.LIZ) {
            try {
                NewLiveRoomStruct newLiveRoomStruct = (NewLiveRoomStruct) C09E0.LIZ().fromJson(C09E0.LIZ().toJson(iRoom), NewLiveRoomStruct.class);
                if (newLiveRoomStruct != null) {
                    newLiveRoomStruct.init();
                }
                return newLiveRoomStruct;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ut.roo13", "roo2nerostr5", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        NewLiveRoomStruct newLiveRoomStruct2 = new NewLiveRoomStruct();
        newLiveRoomStruct2.id = iRoom.getId();
        newLiveRoomStruct2.status = iRoom.getStatus();
        IBaseUser owner = iRoom.getOwner();
        if (owner == null) {
            liveUser = null;
        } else {
            liveUser = new LiveUser();
            liveUser.id = C269010AZk.LIZ(owner.getIdString());
            liveUser.secUid = owner.getSecUid();
            liveUser.shortId = owner.getShortId();
            liveUser.nickname = owner.getNickName();
            liveUser.avatarLarger = C269030AZm.LIZIZ(owner.getAvatarLarge());
            liveUser.avatarMedium = C269030AZm.LIZIZ(owner.getAvatarMedium());
            liveUser.avatarThumb = C269030AZm.LIZIZ(owner.getAvatarThumb());
            if (owner.getFollowInfo() != null) {
                FollowInfo followInfo = new FollowInfo();
                liveUser.followInfo = followInfo;
                followInfo.followerCount = owner.getFollowInfo().getFollowerCount();
                liveUser.followInfo.followingCount = owner.getFollowInfo().getFollowingCount();
                liveUser.followInfo.followStatus = owner.getFollowInfo().getFollowStatus();
                liveUser.followInfo.pushStatus = owner.getFollowInfo().getPushStatus();
            }
            liveUser.uniqueId = owner.getDisplayId();
            liveUser.secret = owner.getSecret();
            liveUser.gender = owner.getGender();
            liveUser.remarkName = owner.getRemarkNameOrNickname();
            IAuthenticationInfo authenticationInfo = owner.getAuthenticationInfo();
            if (authenticationInfo != null) {
                AuthenticationInfo authenticationInfo2 = new AuthenticationInfo();
                liveUser.mAuthenticationInfo = authenticationInfo2;
                authenticationInfo2.customVerify = authenticationInfo.getCustomVerify();
                liveUser.mAuthenticationInfo.enterpriseVerifyReason = authenticationInfo.getEnterpriseVerifyReason();
                liveUser.mAuthenticationInfo.levelList = authenticationInfo.getLevelList();
            }
        }
        newLiveRoomStruct2.owner = liveUser;
        newLiveRoomStruct2.title = iRoom.getTitle();
        newLiveRoomStruct2.user_count = iRoom.getUserCount();
        newLiveRoomStruct2.roomCover = C269030AZm.LIZIZ(iRoom.getCover());
        newLiveRoomStruct2.liveTypeAudio = iRoom.isLiveTypeAudio();
        newLiveRoomStruct2.isThirdParty = iRoom.isThirdPartyFlex();
        newLiveRoomStruct2.isScreenshot = iRoom.isScreenshot();
        newLiveRoomStruct2.isOfficialType = iRoom.isOfficialType();
        newLiveRoomStruct2.liveTypeVsLive = iRoom.getLiveTypeVsLive();
        newLiveRoomStruct2.liveTypeVsPremiere = iRoom.getLiveTypeVsPremiere();
        newLiveRoomStruct2.ownerUserId = C269010AZk.LIZ(iRoom.getOwnerUserIdString());
        newLiveRoomStruct2.videoFeedTag = iRoom.getVideoFeedTag();
        newLiveRoomStruct2.withLinkmic = iRoom.isWithLinkMic();
        newLiveRoomStruct2.stream_url = LJIIIIZZ(iRoom.getStreamUrl());
        newLiveRoomStruct2.liveRecommendInfo = iRoom.getItemExplicitInfo();
        newLiveRoomStruct2.clientVersion = iRoom.getClientVersion();
        newLiveRoomStruct2.platform = iRoom.getPlatform();
        newLiveRoomStruct2.roomLayout = iRoom.getRoomLayout();
        newLiveRoomStruct2.layout = iRoom.getLayoutExt();
        newLiveRoomStruct2.privateInfo = iRoom.getPrivateInfo();
        IRoomStats stats = iRoom.getStats();
        if (stats != null && (iRoomStats = (IRoomStats) C21248617yr.LIZLLL(IRoomStats.class)) != null) {
            iRoomStats.setTotalUser(stats.getTotalUser());
            iRoomStats.setTotalUserStr(stats.getTotalUserStr());
            iRoomStats.setUserCountStr(stats.getUserCountStr());
        } else {
            iRoomStats = null;
        }
        newLiveRoomStruct2.roomStas = iRoomStats;
        ILiveNearbyTVInfo tvInfo = iRoom.getTvInfo();
        if (tvInfo == null) {
            tVStationRoomStruct = null;
        } else {
            tVStationRoomStruct = new TVStationRoomStruct();
            tVStationRoomStruct.isIdle = tvInfo.isIsIdle();
            tVStationRoomStruct.statesDesc = tvInfo.getStatesDesc();
        }
        newLiveRoomStruct2.tvStationRoomStruct = tVStationRoomStruct;
        newLiveRoomStruct2.challengeInfo = iRoom.getLiveHashTagJsonStr();
        newLiveRoomStruct2.contentLabel = C269030AZm.LIZ(iRoom.getContentLabel());
        newLiveRoomStruct2.operationLabel = C269030AZm.LIZ(iRoom.getOperationLabel());
        newLiveRoomStruct2.contentTag = iRoom.getContentTag();
        newLiveRoomStruct2.linkMicLayout = iRoom.getLinkMicLayout();
        newLiveRoomStruct2.autoCover = iRoom.getAutoCover();
        newLiveRoomStruct2.preEnterTime = iRoom.getPreEnterTime();
        newLiveRoomStruct2.luckymoneyNum = iRoom.getRedEnvelopeNumber();
        ILinkerUsers linkerUsers2 = iRoom.getLinkerUsers();
        if (linkerUsers2 == null) {
            linkerUsers = null;
        } else {
            linkerUsers = new LinkerUsers();
            linkerUsers.setCount(linkerUsers2.getCount());
            List<IBaseUser> baseUsersInfo = linkerUsers2.getBaseUsersInfo();
            if (baseUsersInfo != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(baseUsersInfo, 10));
                Iterator it = baseUsersInfo.iterator();
                while (it.hasNext()) {
                    arrayList.add(C269030AZm.LIZJ((IBaseUser) it.next()));
                }
            } else {
                arrayList = null;
            }
            linkerUsers.setUsersInfo(arrayList);
        }
        newLiveRoomStruct2.linkerUsers = linkerUsers;
        IVoiceLiveTheme voiceLiveTheme2 = iRoom.getVoiceLiveTheme();
        if (voiceLiveTheme2 == null) {
            voiceLiveTheme = null;
        } else {
            voiceLiveTheme = new VoiceLiveTheme();
            voiceLiveTheme.id = voiceLiveTheme2.getId();
            voiceLiveTheme.imageUri = voiceLiveTheme2.getImageUri();
            voiceLiveTheme.imageType = voiceLiveTheme2.getImageType();
            voiceLiveTheme.staticBackground = C269030AZm.LIZ(voiceLiveTheme2.getStaticBackground());
            voiceLiveTheme.animatedBackground = C269030AZm.LIZ(voiceLiveTheme2.getAnimatedBackground());
            voiceLiveTheme.effectAvatarTalk = C269030AZm.LIZ(voiceLiveTheme2.getEffectAvatarTalk());
            voiceLiveTheme.effectAvatarStartTalk = C269030AZm.LIZ(voiceLiveTheme2.getEffectAvatarStartTalk());
            voiceLiveTheme.seatIcon = C269030AZm.LIZ(voiceLiveTheme2.getSeatIcon());
            voiceLiveTheme.thumbnailBackground = C269030AZm.LIZ(voiceLiveTheme2.getThumbnailBackground());
            voiceLiveTheme.singleStaticBackground = C269030AZm.LIZ(voiceLiveTheme2.getSingleStaticBackground());
        }
        newLiveRoomStruct2.voiceLiveTheme = voiceLiveTheme;
        newLiveRoomStruct2.background = C269030AZm.LIZ(iRoom.getBackground());
        newLiveRoomStruct2.linkmicDisplayType = iRoom.getLinkmicDisplayType();
        newLiveRoomStruct2.isOfficialChannelRoom = iRoom.isOfficialChannelRoom();
        newLiveRoomStruct2.linkerMap = iRoom.getLinkMap();
        IEpisodeExtraInfo episodeExtra = iRoom.getEpisodeExtra();
        if (episodeExtra == null) {
            newEpisodeStruct = null;
        } else {
            newEpisodeStruct = new NewEpisodeStruct();
            IVSCameraInfo priorityCameraInfo = episodeExtra.getPriorityCameraInfo();
            if (priorityCameraInfo == null) {
                newVSCameraInfo = null;
            } else {
                newVSCameraInfo = new NewVSCameraInfo();
                newVSCameraInfo.cameraId = priorityCameraInfo.getCameraId();
                newVSCameraInfo.cameraIdStr = priorityCameraInfo.getCameraIdStr();
                newVSCameraInfo.title = priorityCameraInfo.getTitle();
                newVSCameraInfo.cover = C269030AZm.LIZ(priorityCameraInfo.getCover());
                newVSCameraInfo.verticalCover = C269030AZm.LIZ(priorityCameraInfo.getVerticalCover());
                newVSCameraInfo.streamUrl = LJIIIIZZ(priorityCameraInfo.getStreamUrl());
                newVSCameraInfo.startTim = priorityCameraInfo.getStartTim();
                newVSCameraInfo.endTime = priorityCameraInfo.getEndTime();
                newVSCameraInfo.style = priorityCameraInfo.getStyle();
            }
            newEpisodeStruct.newPriorityCameraInfo = newVSCameraInfo;
            newEpisodeStruct.mode = LIZIZ(episodeExtra.getEpisodeMod());
            newEpisodeStruct.showName = episodeExtra.getShowName();
            newEpisodeStruct.currentPeriod = episodeExtra.getCurrentPeriod();
            newEpisodeStruct.watchPeriod = episodeExtra.getWatchPeriod();
            newEpisodeStruct.latestPeriod = episodeExtra.getLatestPeriod();
            IEpisodePaidInfo paidInfo = episodeExtra.getPaidInfo();
            if (paidInfo == null) {
                episodePaidInfo = null;
            } else {
                episodePaidInfo = new EpisodePaidInfo();
                episodePaidInfo.paidType = paidInfo.getPaidType();
                episodePaidInfo.viewRight = paidInfo.getViewRight();
                episodePaidInfo.freeDuration = paidInfo.getFreeDuration();
                episodePaidInfo.feedFreeDuration = paidInfo.getFeedFreeDuration();
                episodePaidInfo.videoInfo = LIZJ(paidInfo.getVideoInfo());
            }
            newEpisodeStruct.paidInfo = episodePaidInfo;
            newEpisodeStruct.title = episodeExtra.getTitle();
            IEpisodeWatchInfo episodeWatchInfo = episodeExtra.getEpisodeWatchInfo();
            if (episodeWatchInfo == null) {
                watchInfo = null;
            } else {
                watchInfo = new WatchInfo();
                watchInfo.desc = episodeWatchInfo.getDesc();
                watchInfo.count = episodeWatchInfo.getCount();
            }
            newEpisodeStruct.watchInfo = watchInfo;
            Long id = episodeExtra.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            newEpisodeStruct.id = id.longValue();
            newEpisodeStruct.idStr = episodeExtra.getEpisodeIdStr();
            newEpisodeStruct.itemId = episodeExtra.getItemId();
            newEpisodeStruct.relationLabel = episodeExtra.getRelationPlaceText();
            newEpisodeStruct.operationLabels = episodeExtra.getOperationPlaceTextList();
            newEpisodeStruct.seasonId = episodeExtra.seasonId();
            newEpisodeStruct.liveUser = LJI(episodeExtra.getLiveUser());
            newEpisodeStruct.ownerUserId = C269010AZk.LIZ(episodeExtra.getOwnerUserIdStr());
            newEpisodeStruct.background = C269030AZm.LIZ(episodeExtra.getBackground());
            newEpisodeStruct.previewBackground = C269030AZm.LIZ(episodeExtra.getPreviewBackground());
            newEpisodeStruct.cover = C269030AZm.LIZIZ(episodeExtra.getCover());
            newEpisodeStruct.coverVertical = C269030AZm.LIZ(episodeExtra.getSeasonCoverVertical());
            newEpisodeStruct.video = LIZJ(episodeExtra.getVideo());
            List<IEpisodeHighLight> highlights = episodeExtra.getHighlights();
            if (highlights != null) {
                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(highlights, 10));
                Iterator it2 = highlights.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(LIZ((IEpisodeHighLight) it2.next()));
                }
            } else {
                arrayList2 = null;
            }
            newEpisodeStruct.highlights = arrayList2;
            IEpisodeStartHighLight startHighLight = episodeExtra.getStartHighLight();
            if (startHighLight == null) {
                episodeStartHighLight = null;
            } else {
                episodeStartHighLight = new EpisodeStartHighLight();
                episodeStartHighLight.standard = startHighLight.isStandard();
                episodeStartHighLight.description = startHighLight.getDescription();
                episodeStartHighLight.location = startHighLight.getLocation();
            }
            newEpisodeStruct.startHighLight = episodeStartHighLight;
            newEpisodeStruct.highLightFirst = episodeExtra.getHighLightFirst();
            IEpisodeStatistics statistics = episodeExtra.getStatistics();
            if (statistics == null) {
                episodeStatistics = null;
            } else {
                episodeStatistics = new EpisodeStatistics();
                episodeStatistics.id = statistics.getId();
                episodeStatistics.commentCount = statistics.getCommentCount();
                episodeStatistics.diggCount = statistics.getDiggCount();
                episodeStatistics.downloadCount = statistics.getDownloadCount();
                episodeStatistics.playCount = statistics.getPlayCount();
                episodeStatistics.shareSount = statistics.getShareSount();
                episodeStatistics.forwardCount = statistics.getForwardCount();
                episodeStatistics.loseCount = statistics.getLoseCount();
                episodeStatistics.loseCommentCount = statistics.getLoseCommentCount();
            }
            newEpisodeStruct.statistics = episodeStatistics;
            IEpisodePremierePlay firstShowPlayControl = episodeExtra.getFirstShowPlayControl();
            if (firstShowPlayControl == null) {
                episodePremierePlay = null;
            } else {
                episodePremierePlay = new EpisodePremierePlay();
                List<? extends IEpisodeHighLight> highlights2 = firstShowPlayControl.getHighlights();
                if (highlights2 != null) {
                    arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(highlights2, 10));
                    Iterator it3 = highlights2.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(LIZ((IEpisodeHighLight) it3.next()));
                    }
                } else {
                    arrayList3 = null;
                }
                episodePremierePlay.highlights = arrayList3;
                episodePremierePlay.playType = firstShowPlayControl.getPlayType();
                episodePremierePlay.startTime = firstShowPlayControl.getStartTime();
            }
            newEpisodeStruct.firstShowPlayControl = episodePremierePlay;
            newEpisodeStruct.roomId = episodeExtra.getRoomId();
            IEpisodeUserStatistics userStatistics = episodeExtra.getUserStatistics();
            if (userStatistics != null) {
                episodeUserStatistics = new EpisodeUserStatistics();
                episodeUserStatistics.watchDuration = userStatistics.getWatchDuration();
                episodeUserStatistics.watchRatio = userStatistics.getWatchRatio();
            } else {
                episodeUserStatistics = null;
            }
            newEpisodeStruct.userStatistics = episodeUserStatistics;
            newEpisodeStruct.style = episodeExtra.style();
            IEpisodePreviewImage previewImage = episodeExtra.getPreviewImage();
            if (previewImage == null) {
                episodePreviewImage = null;
            } else {
                episodePreviewImage = new EpisodePreviewImage();
                episodePreviewImage.previewImageUp = C269030AZm.LIZ(previewImage.getPreviewImageUp());
                episodePreviewImage.previewImageDown = C269030AZm.LIZ(previewImage.getPreviewImageDown());
                episodePreviewImage.previewType = previewImage.getPreviewType();
                episodePreviewImage.previewWordUp = previewImage.getPreviewWordUp();
                episodePreviewImage.previewWordDown = previewImage.getPreviewWordDown();
            }
            newEpisodeStruct.previewImage = episodePreviewImage;
            IEpisodePreviewBottom previewBottom = episodeExtra.getPreviewBottom();
            if (previewBottom == null) {
                episodePreviewBottom = null;
            } else {
                episodePreviewBottom = new EpisodePreviewBottom();
                episodePreviewBottom.watchPeriodStr = previewBottom.getWatchPeriodStr();
                episodePreviewBottom.latestPeriodStr = previewBottom.getLatestPeriodStr();
            }
            newEpisodeStruct.previewBottom = episodePreviewBottom;
            IVSWatermark vsWatermark = episodeExtra.getVsWatermark();
            if (vsWatermark == null) {
                vSWatermark = null;
            } else {
                vSWatermark = new VSWatermark();
                vSWatermark.setPosition(vsWatermark.getPositionFlex());
                List<IVSWatermarkIcon> vsWatermarkIconFlex = vsWatermark.getVsWatermarkIconFlex();
                if (vsWatermarkIconFlex != null) {
                    arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(vsWatermarkIconFlex, 10));
                    for (IVSWatermarkIcon iVSWatermarkIcon : vsWatermarkIconFlex) {
                        VSWatermarkIcon vSWatermarkIcon = new VSWatermarkIcon();
                        vSWatermarkIcon.setIcon(C269030AZm.LIZ(iVSWatermarkIcon.getIconFlex()));
                        vSWatermarkIcon.setIconWidth(iVSWatermarkIcon.getIconWidthFlex());
                        vSWatermarkIcon.setIconType(iVSWatermarkIcon.getIconTypeFlex());
                        vSWatermarkIcon.setLandscapeMargin(iVSWatermarkIcon.getLandscapeMarginFlex());
                        vSWatermarkIcon.setPortraitMargin(iVSWatermarkIcon.getPortraitMarginFlex());
                        arrayList4.add(vSWatermarkIcon);
                    }
                } else {
                    arrayList4 = null;
                }
                vSWatermark.setVsWatermarkIcon(arrayList4);
            }
            newEpisodeStruct.vsWatermark = vSWatermark;
            newEpisodeStruct.mod = LIZIZ(episodeExtra.getMod());
            IEpisodeWatchInfo seasonWatchInfo = episodeExtra.getSeasonWatchInfo();
            if (seasonWatchInfo == null) {
                watchInfo2 = null;
            } else {
                watchInfo2 = new WatchInfo();
                watchInfo2.desc = seasonWatchInfo.getDesc();
                watchInfo2.count = seasonWatchInfo.getCount();
            }
            newEpisodeStruct.seasonWatchInfo = watchInfo2;
        }
        newLiveRoomStruct2.episodeExtra = newEpisodeStruct;
        newLiveRoomStruct2.startTime = iRoom.getStartTimeFlex();
        newLiveRoomStruct2.liveRoomMode = iRoom.getLiveRoomMode();
        newLiveRoomStruct2.anchorAbMap = iRoom.getAnchorAbMapFlex();
        newLiveRoomStruct2.acquaintanceStatus = iRoom.getAcquaintanceStatus();
        newLiveRoomStruct2.assistLabel = LIZLLL(iRoom.getAssistLabel());
        newLiveRoomStruct2.dynamicLabel = LIZLLL(iRoom.getDynamicLabel());
        IPreviewExposeData exposeData = iRoom.getExposeData();
        if (exposeData == null) {
            previewExposeData = null;
        } else {
            previewExposeData = new PreviewExposeData();
            previewExposeData.setStyle(exposeData.getStyle());
            IPreviewGuide previewGuide2 = exposeData.getPreviewGuide();
            if (previewGuide2 == null) {
                previewGuide = null;
            } else {
                previewGuide = new PreviewGuide();
                previewGuide.setIcon(C269030AZm.LIZ(previewGuide2.getIcon()));
                previewGuide.setTip(previewGuide2.getTip());
                previewGuide.setType(previewGuide2.getType());
                previewGuide.setRollTips(previewGuide2.getRollTips());
                previewGuide.setCouponMateId(previewGuide2.getCouponMateId());
            }
            previewExposeData.setPreviewGuide(previewGuide);
            List<IPreviewMeta> metas = exposeData.getMetas();
            if (metas != null) {
                arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(metas, 10));
                for (IPreviewMeta iPreviewMeta : metas) {
                    PreviewMeta previewMeta = new PreviewMeta();
                    previewMeta.setType(iPreviewMeta.getType());
                    MetaHostInfo metaHostInfo = new MetaHostInfo();
                    IMetaHostInfo host = iPreviewMeta.getHost();
                    metaHostInfo.setIcon(C269030AZm.LIZ(host != null ? host.getIcon() : null));
                    IMetaHostInfo host2 = iPreviewMeta.getHost();
                    metaHostInfo.setTip(host2 != null ? host2.getTip() : null);
                    previewMeta.setHost(metaHostInfo);
                    previewMeta.setContent(iPreviewMeta.getContent());
                    arrayList5.add(previewMeta);
                }
            } else {
                arrayList5 = null;
            }
            previewExposeData.setMetas(arrayList5);
            previewExposeData.setScrollAfterMs(exposeData.getScrollAfterMs());
            previewExposeData.setMessageScrollAfterMs(exposeData.getMessageScrollAfterMs());
            previewExposeData.setMessageScrollIntervalMs(exposeData.getMessageScrollIntervalMs());
            previewExposeData.setNeedRealtime(exposeData.getNeedRealtime());
            previewExposeData.setPreviewIntro(exposeData.getPreviewIntro());
            IPreviewExtendArea previewExtend = exposeData.getPreviewExtend();
            if (previewExtend == null) {
                previewExtendArea = null;
            } else {
                previewExtendArea = new PreviewExtendArea();
                previewExtendArea.setExtendIcon(C269030AZm.LIZ(previewExtend.getExtendIcon()));
                previewExtendArea.setExtendPreText(previewExtend.getExtendPreText());
                previewExtendArea.setExtendText(previewExtend.getExtendText());
                previewExtendArea.setExtendType(previewExtend.getExtendType());
                previewExtendArea.setUseMarquee(previewExtend.getUseMarquee());
                previewExtendArea.setExtra(previewExtend.getExtra());
                previewExtendArea.setIcontype(previewExtend.getIcontype());
                List<IPart> rightPart = previewExtend.getRightPart();
                if (rightPart != null) {
                    arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(rightPart, 10));
                    for (IPart iPart : rightPart) {
                        Part part = new Part();
                        part.setFontSize(iPart.getFontSize());
                        part.setInterval(iPart.getInterval());
                        part.setText(iPart.getText());
                        arrayList6.add(part);
                    }
                } else {
                    arrayList6 = null;
                }
                previewExtendArea.setRightPart(arrayList6);
                previewExtendArea.setButtonPart(previewExtend.getButtonPart());
            }
            previewExposeData.setPreviewExtend(previewExtendArea);
            previewExposeData.setShowUvPv(exposeData.getShowUvPv());
            previewExposeData.setShowNameAbberviation(exposeData.getShowNameAbberviation());
        }
        newLiveRoomStruct2.previewExposeData = previewExposeData;
        IRoomAppearance appearanceFlex = iRoom.getAppearanceFlex();
        if (appearanceFlex == null) {
            appearance = null;
        } else {
            ?? appearance2 = new Appearance();
            IHeadBubble bubble = appearanceFlex.getBubble();
            if (bubble == null) {
                headBubble = null;
            } else {
                headBubble = new HeadBubble();
                headBubble.setType(bubble.getType());
                headBubble.setRollTips(bubble.getRollTips());
                headBubble.setIcon(C269030AZm.LIZ(bubble.getIcon()));
                headBubble.setRollAfterMs(bubble.getRollAfterMs());
                headBubble.setCouponMateId(bubble.getCouponMateId());
            }
            appearance2.setBubble(headBubble);
            appearance2.setPreviewStyle(appearanceFlex.getPreviewStyle());
            appearance2.setUpRightStatsDisplayType(appearanceFlex.getMTopRightShowType());
            List<? extends IContentTag> contentTags = appearanceFlex.getContentTags();
            if (contentTags != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(contentTags, 10));
                for (IContentTag iContentTag : contentTags) {
                    Intrinsics.checkNotNull(iContentTag);
                    ContentTag contentTag = new ContentTag();
                    contentTag.setText(iContentTag.getText());
                    EmptyList.add(contentTag);
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            appearance2.setContentTags(EmptyList);
            appearance = appearance2;
        }
        newLiveRoomStruct2.mAppearance = appearance;
        IRelevantRecommendation relevantRecommendationFlex = iRoom.getRelevantRecommendationFlex();
        if (relevantRecommendationFlex == null) {
            relevantRecommendation = null;
        } else {
            relevantRecommendation = new RelevantRecommendation();
            relevantRecommendation.setBottomBarType(relevantRecommendationFlex.getBottomBarType());
            relevantRecommendation.setIcon(C269030AZm.LIZIZ(relevantRecommendationFlex.getIcon()));
            relevantRecommendation.setNextText(relevantRecommendationFlex.getNextText());
            relevantRecommendation.setPreText(relevantRecommendationFlex.getPreText());
            relevantRecommendation.setRelevantType(relevantRecommendationFlex.getRelevantType());
            IVsInfo vsInfo = relevantRecommendationFlex.getVsInfo();
            VsInfo vsInfo2 = new VsInfo();
            if (vsInfo == null || (episodes = vsInfo.getEpisodes()) == null) {
                arrayList7 = null;
            } else {
                arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(episodes, 10));
                for (IRelevantEpisode iRelevantEpisode : episodes) {
                    RelevantEpisode relevantEpisode = new RelevantEpisode();
                    relevantEpisode.setEpisodeId(iRelevantEpisode.getEpisodeId());
                    relevantEpisode.setCurrentPeriod(iRelevantEpisode.getCurrentPeriod());
                    relevantEpisode.setEpisodeCover(C269030AZm.LIZIZ(iRelevantEpisode.getEpisodeCover()));
                    relevantEpisode.setEpisodeName(iRelevantEpisode.getEpisodeName());
                    relevantEpisode.setSeasonId(iRelevantEpisode.getSeasonId());
                    try {
                        String itemId = iRelevantEpisode.getItemId();
                        relevantEpisode.setItemId(itemId != null ? Long.valueOf(Long.parseLong(itemId)) : null);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ut.roo13", "rel4epi1hosd", "java/lang/Throwable", ProfileManager.VERSION);
                        relevantEpisode.setItemId(0L);
                    }
                    arrayList7.add(relevantEpisode);
                }
            }
            vsInfo2.setEpisodes(arrayList7);
            relevantRecommendation.setVsInfo(vsInfo2);
        }
        newLiveRoomStruct2.relevantRecommendation = relevantRecommendation;
        newLiveRoomStruct2.hasCommerceGoods = iRoom.getHasCommerceGoods();
        ILinkerDetail linkerDetail2 = iRoom.getLinkerDetail();
        if (linkerDetail2 == null) {
            linkerDetail = null;
        } else {
            linkerDetail = new LinkerDetail();
            linkerDetail.setPlayModes(linkerDetail2.getPlayModes());
        }
        newLiveRoomStruct2.linkerDetail = linkerDetail;
        ILiveStatusInfo liveStatusInfo2 = iRoom.getLiveStatusInfo();
        if (liveStatusInfo2 == null) {
            liveStatusInfo = null;
        } else {
            liveStatusInfo = new LiveStatusInfo();
            liveStatusInfo.setLiveStatus(liveStatusInfo2.getLiveStatus());
            liveStatusInfo.setPreviewText(liveStatusInfo2.getPreviewText());
            liveStatusInfo.setLiveUser(LJI(liveStatusInfo2.getLiveUser()));
            Map<Integer, IImageModel> liveNotifyLight = liveStatusInfo2.getLiveNotifyLight();
            if (liveNotifyLight != null) {
                for (Map.Entry<Integer, IImageModel> entry : liveNotifyLight.entrySet()) {
                    Map<Integer, LiveImageModel> liveNotifyLight2 = liveStatusInfo.getLiveNotifyLight();
                    if (liveNotifyLight2 != null) {
                        liveNotifyLight2.put(entry.getKey(), C269030AZm.LIZ(entry.getValue()));
                    }
                }
            }
            liveStatusInfo.setPreviewText(liveStatusInfo2.getPreviewText());
        }
        newLiveRoomStruct2.liveStatusInfo = liveStatusInfo;
        IPaidLiveData paidLiveData2 = iRoom.getPaidLiveData();
        if (paidLiveData2 == null) {
            paidLiveData = null;
        } else {
            paidLiveData = new PaidLiveData();
            paidLiveData.setPaidType(paidLiveData2.getPaidType());
            paidLiveData.setViewRight(paidLiveData2.getViewRight());
            Long lMo327getDuration = paidLiveData2.mo327getDuration();
            paidLiveData.setDuration(lMo327getDuration != null ? lMo327getDuration.longValue() : 0L);
            paidLiveData.setTicketData(new TicketData());
            TicketData ticketData = paidLiveData.getTicketData();
            if (ticketData != null) {
                ITicketData ticketSession = paidLiveData2.getTicketSession();
                ticketData.setTitle(ticketSession != null ? ticketSession.getTitle() : null);
                ITicketData ticketSession2 = paidLiveData2.getTicketSession();
                ticketData.setTicketSessionId(ticketSession2 != null ? ticketSession2.getTicketId() : 0L);
                ITicketData ticketSession3 = paidLiveData2.getTicketSession();
                ticketData.setPrice(ticketSession3 != null ? ticketSession3.getPrice() : null);
                ITicketData ticketSession4 = paidLiveData2.getTicketSession();
                ticketData.setReleaseTime(ticketSession4 != null ? ticketSession4.getReleaseTime() : null);
                ITicketData ticketSession5 = paidLiveData2.getTicketSession();
                ticketData.setJumpUrl(ticketSession5 != null ? ticketSession5.getTicketPanelJumpUrl() : null);
                ITicketData ticketSession6 = paidLiveData2.getTicketSession();
                ticketData.setCardJumpUrl(ticketSession6 != null ? ticketSession6.getTicketExplanationCardUrl() : null);
                ITicketData ticketSession7 = paidLiveData2.getTicketSession();
                ticketData.setTags(ticketSession7 != null ? ticketSession7.getTags() : null);
                ITicketData ticketSession8 = paidLiveData2.getTicketSession();
                ticketData.setCover(C269030AZm.LIZIZ(ticketSession8 != null ? ticketSession8.getCover() : null));
            }
            paidLiveData.setDelivery(paidLiveData2.mo326getDelivery() != null ? r2.intValue() : 0L);
            paidLiveData.setNeedDeliveryNotice(Intrinsics.areEqual(paidLiveData2.getShowDeliveryTip(), Boolean.TRUE));
        }
        newLiveRoomStruct2.paidLiveData = paidLiveData;
        newLiveRoomStruct2.hasCommerceGoods = iRoom.getHasCommerceGoods();
        IGameCPData gameCPData2 = iRoom.getGameCPData();
        if (gameCPData2 != null) {
            gameCPData = new GameCPData();
            gameCPData.setAPromotedA(gameCPData2.isAPromotedA());
            gameCPData.setGameId(gameCPData2.getGameId());
            gameCPData.setGameName(gameCPData2.getGameName());
        }
        newLiveRoomStruct2.gameCPData = gameCPData;
        newLiveRoomStruct2.init();
        return newLiveRoomStruct2;
    }

    public static EpisodeHighLight LIZ(IEpisodeHighLight iEpisodeHighLight) {
        if (iEpisodeHighLight == null) {
            return null;
        }
        EpisodeHighLight episodeHighLight = new EpisodeHighLight();
        episodeHighLight.location = iEpisodeHighLight.getLocation();
        episodeHighLight.description = iEpisodeHighLight.getDescription();
        episodeHighLight.image = C269030AZm.LIZIZ(iEpisodeHighLight.getImage());
        return episodeHighLight;
    }

    public static EpisodeMod LIZIZ(IBaseEpisodeMod iBaseEpisodeMod) {
        if (iBaseEpisodeMod == null) {
            return null;
        }
        EpisodeMod episodeMod = new EpisodeMod();
        episodeMod.stage = iBaseEpisodeMod.getEpisodeStage();
        episodeMod.type = iBaseEpisodeMod.getEpisodeType();
        episodeMod.subType = iBaseEpisodeMod.getEpisodeSubType();
        episodeMod.recordType = iBaseEpisodeMod.getEpisodeRecordType();
        return episodeMod;
    }

    public static LiveCoreSDKData.Clip LJ(IClip iClip) {
        if (iClip == null) {
            return null;
        }
        LiveCoreSDKData.Clip clip = new LiveCoreSDKData.Clip();
        clip.setH(iClip.getH());
        clip.setW(iClip.getW());
        clip.setX(iClip.getX());
        clip.setY(iClip.getY());
        return clip;
    }

    public static EpisodeVideo LIZJ(IEpisodeVideo iEpisodeVideo) {
        EpisodeVideoModelContainer episodeVideoModelContainer;
        StartLocation startLocation;
        EpisodeVideoModelContainer episodeVideoModelContainer2;
        EpisodeVideoModelContainer episodeVideoModelContainer3 = null;
        if (iEpisodeVideo == null) {
            return null;
        }
        EpisodeVideo episodeVideo = new EpisodeVideo();
        IEpisodeVideoModelContainer playInfo = iEpisodeVideo.getPlayInfo();
        if (playInfo != null) {
            episodeVideoModelContainer = new EpisodeVideoModelContainer();
            episodeVideoModelContainer.json = playInfo.getJson();
        } else {
            episodeVideoModelContainer = null;
        }
        episodeVideo.playInfo = episodeVideoModelContainer;
        IStartLocation startPosition = iEpisodeVideo.getStartPosition();
        if (startPosition != null) {
            startLocation = new StartLocation();
            startLocation.loc = startPosition.getLoc();
            startLocation.time = startPosition.getTime();
        } else {
            startLocation = null;
        }
        episodeVideo.startPosition = startLocation;
        episodeVideo.duration = iEpisodeVideo.getDuration();
        IEpisodeVideoModelContainer castInfo = iEpisodeVideo.getCastInfo();
        if (castInfo != null) {
            episodeVideoModelContainer2 = new EpisodeVideoModelContainer();
            episodeVideoModelContainer2.json = castInfo.getJson();
        } else {
            episodeVideoModelContainer2 = null;
        }
        episodeVideo.castInfo = episodeVideoModelContainer2;
        IEpisodeVideoModelContainer watermarkedEncrypt = iEpisodeVideo.getWatermarkedEncrypt();
        if (watermarkedEncrypt != null) {
            episodeVideoModelContainer3 = new EpisodeVideoModelContainer();
            episodeVideoModelContainer3.json = watermarkedEncrypt.getJson();
        }
        episodeVideo.watermarkedEncrypt = episodeVideoModelContainer3;
        episodeVideo.vid = iEpisodeVideo.getVid();
        return episodeVideo;
    }

    public static LabelInfo LIZLLL(ILabelInfo iLabelInfo) {
        SpliceLabel spliceLabel = null;
        if (iLabelInfo == null) {
            return null;
        }
        long labelType = iLabelInfo.getLabelType();
        long displayType = iLabelInfo.getDisplayType();
        ISpliceLabel spliceLabel2 = iLabelInfo.getSpliceLabel();
        if (spliceLabel2 != null) {
            spliceLabel = new SpliceLabel(spliceLabel2.getText(), spliceLabel2.getTextColor(), C269030AZm.LIZ(spliceLabel2.getBackground()), C269030AZm.LIZ(spliceLabel2.getIcon()));
        }
        return new LabelInfo(labelType, displayType, spliceLabel, C269030AZm.LIZ(iLabelInfo.getWholeLabel()), iLabelInfo.getExtra());
    }

    public static LiveCoreSDKData.PullData LJFF(IPullData iPullData) {
        LiveCoreSDKData.Options options;
        LiveCoreSDKData.Quality quality;
        ArrayList arrayList;
        LiveCoreSDKData.Quality quality2;
        LiveCoreSDKData.Extension extension = null;
        if (iPullData == null) {
            return null;
        }
        LiveCoreSDKData.PullData pullData = new LiveCoreSDKData.PullData();
        IOptions options2 = iPullData.getOptions();
        if (options2 == null) {
            options = null;
        } else {
            options = new LiveCoreSDKData.Options();
            IQuality defaultQuality = options2.getDefaultQuality();
            if (defaultQuality == null) {
                quality = null;
            } else {
                quality = new LiveCoreSDKData.Quality();
                quality.name = defaultQuality.getName();
                quality.sdkKey = defaultQuality.getSdkKey();
            }
            options.setDefaultQuality(quality);
            List<? extends IQuality> qualityList = options2.getQualityList();
            if (qualityList != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(qualityList, 10));
                for (IQuality iQuality : qualityList) {
                    if (iQuality == null) {
                        quality2 = null;
                    } else {
                        quality2 = new LiveCoreSDKData.Quality();
                        quality2.name = iQuality.getName();
                        quality2.sdkKey = iQuality.getSdkKey();
                    }
                    arrayList.add(quality2);
                }
            } else {
                arrayList = null;
            }
            options.setQualityList(arrayList);
        }
        pullData.setOptions(options);
        pullData.setStreamData(iPullData.getStreamData());
        pullData.setHlsDataUnencrypted(iPullData.getHlsDataUnencrypted());
        pullData.kind = iPullData.getKind();
        IExtension extension2 = iPullData.getExtension();
        if (extension2 != null) {
            extension = new LiveCoreSDKData.Extension();
            extension.setGameClip(LJ(extension2.getGameClip()));
            extension.setCameraClip(LJ(extension2.getCameraClip()));
            extension.setCameraHidden(extension2.getCameraHidden());
        }
        pullData.setExtension(extension);
        return pullData;
    }

    public static com.ss.android.ugc.aweme.feed.model.live.vs.LiveUser LJI(IBaseUser iBaseUser) {
        long followingCount;
        long followStatus;
        long followerCount;
        if (iBaseUser == null) {
            return null;
        }
        com.ss.android.ugc.aweme.feed.model.live.vs.LiveUser liveUser = new com.ss.android.ugc.aweme.feed.model.live.vs.LiveUser();
        liveUser.id = C269010AZk.LIZ(iBaseUser.getIdString());
        liveUser.secUid = iBaseUser.getSecUid();
        liveUser.shortId = iBaseUser.getShortId();
        liveUser.nickname = iBaseUser.getNickName();
        liveUser.avatarLarge = C269030AZm.LIZIZ(iBaseUser.getAvatarLarge());
        liveUser.avatarMedium = C269030AZm.LIZIZ(iBaseUser.getAvatarMedium());
        liveUser.avatarThumb = C269030AZm.LIZIZ(iBaseUser.getAvatarThumb());
        com.ss.android.ugc.aweme.feed.model.live.vs.FollowInfo followInfo = new com.ss.android.ugc.aweme.feed.model.live.vs.FollowInfo();
        liveUser.followInfo = followInfo;
        IFollowInfo followInfo2 = iBaseUser.getFollowInfo();
        long pushStatus = 0;
        if (followInfo2 != null) {
            followingCount = followInfo2.getFollowingCount();
        } else {
            followingCount = 0;
        }
        followInfo.followingCount = followingCount;
        IFollowInfo followInfo3 = iBaseUser.getFollowInfo();
        if (followInfo3 != null) {
            followStatus = followInfo3.getFollowStatus();
        } else {
            followStatus = 0;
        }
        followInfo.followStatus = followStatus;
        IFollowInfo followInfo4 = iBaseUser.getFollowInfo();
        if (followInfo4 != null) {
            followerCount = followInfo4.getFollowerCount();
        } else {
            followerCount = 0;
        }
        followInfo.followerCount = followerCount;
        IFollowInfo followInfo5 = iBaseUser.getFollowInfo();
        if (followInfo5 != null) {
            pushStatus = followInfo5.getPushStatus();
        }
        followInfo.pushStatus = pushStatus;
        liveUser.uniqueId = iBaseUser.getDisplayId();
        liveUser.secret = iBaseUser.getSecret();
        return liveUser;
    }

    public static LiveStreamUrl LJIIIIZZ(IBaseStreamUrl iBaseStreamUrl) {
        StreamUrlStruct.PlaySetting playSetting;
        LinkedHashMap linkedHashMap;
        LiveStreamUrlExtra liveStreamUrlExtra;
        LiveCoreSDKData liveCoreSDKData = null;
        if (iBaseStreamUrl == null) {
            return null;
        }
        LiveStreamUrl liveStreamUrl = new LiveStreamUrl();
        liveStreamUrl.id = iBaseStreamUrl.getId();
        liveStreamUrl.setIdStr(iBaseStreamUrl.getIdStr());
        IPlaySetting play = iBaseStreamUrl.getPlay();
        if (play == null) {
            playSetting = null;
        } else {
            playSetting = new StreamUrlStruct.PlaySetting();
            playSetting.horizontal = play.getHorizontal();
            playSetting.vertical = play.getVertical();
        }
        liveStreamUrl.play = playSetting;
        Map<String, IPullData> pullDatas = iBaseStreamUrl.getPullDatas();
        if (pullDatas != null) {
            try {
                linkedHashMap = new LinkedHashMap();
                for (String str : pullDatas.keySet()) {
                    LiveCoreSDKData.PullData pullDataLJFF = LJFF(pullDatas.get(str));
                    if (pullDataLJFF != null) {
                        linkedHashMap.put(str, pullDataLJFF);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ut.roo13", "livpul2hosd", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            linkedHashMap = null;
        }
        liveStreamUrl.pullDatas = linkedHashMap;
        liveStreamUrl.provider = iBaseStreamUrl.getProvider();
        liveStreamUrl.rtmp_push_url = iBaseStreamUrl.getRtmpPushUrl();
        liveStreamUrl.setPushUrlList(iBaseStreamUrl.getPushUrlList());
        liveStreamUrl.rtmp_pull_url = iBaseStreamUrl.getRtmpPullUrl();
        liveStreamUrl.setFlvPullUrl(iBaseStreamUrl.getFlvPullUrl());
        liveStreamUrl.setResolutionName(iBaseStreamUrl.getResolutionName());
        liveStreamUrl.pullSdkParams = iBaseStreamUrl.getPullSdkParamsMap();
        liveStreamUrl.candidateResolution = iBaseStreamUrl.getCandidateResolution();
        liveStreamUrl.defaultResolution = iBaseStreamUrl.getDefaultResolutionFlex();
        IStreamUrlExtra extra = iBaseStreamUrl.getExtra();
        if (extra == null) {
            liveStreamUrlExtra = null;
        } else {
            liveStreamUrlExtra = new LiveStreamUrlExtra();
            liveStreamUrlExtra.setNgbPushUrl(extra.getNgbPushUrl());
            liveStreamUrlExtra.setNgbPushUrlPrefix(extra.getNgbPushUrlPrefix());
            liveStreamUrlExtra.setHeight(extra.getHeight());
            liveStreamUrlExtra.setWidth(extra.getWidth());
            liveStreamUrlExtra.setMinBitrate(extra.getMinBitrate());
            liveStreamUrlExtra.setDefaultBitrate(extra.getDefaultBitrate());
            liveStreamUrlExtra.setMaxBitrate(extra.getMaxBitrate());
            liveStreamUrlExtra.setProfile(extra.getProfile());
            liveStreamUrlExtra.setHardwareEncode(extra.isHardwareEncode());
            liveStreamUrlExtra.setBitrateAdaptStrategy(extra.getBitrateAdaptStrategy());
            liveStreamUrlExtra.setFPS(extra.getFPS());
            liveStreamUrlExtra.setAnchorInteractProfile(extra.getAnchorInteractProfile());
            liveStreamUrlExtra.setAudienceInteractProfile(extra.getAudienceInteractProfile());
            ISrConfig srConfig = extra.getSrConfig();
            if (srConfig != null) {
                LiveStreamUrlExtra.SrConfig srConfig2 = new LiveStreamUrlExtra.SrConfig();
                srConfig2.enabled = srConfig.isEnabled();
                srConfig2.antiAlias = srConfig.isAntiAlias();
                srConfig2.strength = srConfig.getStrength();
                liveStreamUrlExtra.setSrConfig(srConfig2);
            }
            liveStreamUrlExtra.setEnableH265(extra.isEnableH265());
            liveStreamUrlExtra.setGopSec(extra.getGopSec());
            liveStreamUrlExtra.setEnableBFrame(extra.isEnableH265());
            liveStreamUrlExtra.setRoi(extra.isRoi());
            liveStreamUrlExtra.setSwRoi(extra.isSwRoi());
        }
        liveStreamUrl.setExtra(liveStreamUrlExtra);
        liveStreamUrl.defaultPullSdkParams = iBaseStreamUrl.getDefaultPullSdkParams();
        liveStreamUrl.setPushSdkParams(iBaseStreamUrl.getPushSdkParams());
        ILiveCoreSDKData liveCoreSDKData2 = iBaseStreamUrl.getLiveCoreSDKData();
        if (liveCoreSDKData2 != null) {
            liveCoreSDKData = new LiveCoreSDKData();
            liveCoreSDKData.setPullData(LJFF(liveCoreSDKData2.getPullData()));
            liveCoreSDKData.setSize(liveCoreSDKData2.getSize());
        }
        liveStreamUrl.setLiveCoreSDKData(liveCoreSDKData);
        liveStreamUrl.setStreamOrientation(iBaseStreamUrl.getStreamOrientation());
        return liveStreamUrl;
    }
}
