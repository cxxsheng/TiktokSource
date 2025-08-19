package com.bytedance.android.live.liveinteract.api;

import X.AnonymousClass1752;
import X.C04NE;
import X.C04YE;
import X.C061L;
import X.C066K;
import X.C078W;
import X.C0AT1;
import X.C0B3X;
import X.C0BHE;
import X.C0BS4;
import X.C0C1Y;
import X.C0C3F;
import X.C0C3I;
import X.C0C3N;
import X.C0C3W;
import X.C0C5X;
import X.C0CB2;
import X.C0CD0;
import X.C0CDK;
import X.C0CFB;
import X.C0PBD;
import X.C0Q26;
import X.C0Q7B;
import X.C0Q7I;
import X.C0QC0;
import X.C0QHI;
import X.C12M5;
import X.C286760B5r;
import X.C667060PzJ;
import X.C668030Q2c;
import X.C671830QGs;
import X.C671870QGw;
import X.C941030aUE;
import X.InterfaceC1462520o3L;
import X.InterfaceC18554078j;
import X.InterfaceC1882570yyq;
import X.InterfaceC1891990zE2;
import X.InterfaceC21043117Gg;
import X.InterfaceC2359281HGx;
import X.InterfaceC267380ATd;
import X.InterfaceC271200AdH;
import X.InterfaceC271210AdI;
import X.InterfaceC277280An5;
import X.InterfaceC294680Ba3;
import X.InterfaceC294690Ba4;
import X.InterfaceC306210Bse;
import X.InterfaceC307920BvP;
import X.InterfaceC308310Bw2;
import X.InterfaceC308780Bwn;
import X.InterfaceC309000Bx9;
import X.InterfaceC310400BzP;
import X.InterfaceC310590Bzi;
import X.InterfaceC311130C1k;
import X.InterfaceC311570C3c;
import X.InterfaceC311580C3d;
import X.InterfaceC311640C3j;
import X.InterfaceC311650C3k;
import X.InterfaceC311670C3m;
import X.InterfaceC311680C3n;
import X.InterfaceC311690C3o;
import X.InterfaceC311700C3p;
import X.InterfaceC311710C3q;
import X.InterfaceC313450CAi;
import X.InterfaceC314510CEk;
import X.InterfaceC316000CKd;
import X.InterfaceC639450Ovs;
import X.InterfaceC644650PAe;
import X.InterfaceC658770Plw;
import X.InterfaceC668580Q4f;
import X.InterfaceC671650QGa;
import X.InterfaceC904320ZSx;
import X.InterfaceC908850ZeK;
import X.InterfaceC909070Zeg;
import X.InterfaceC909140Zen;
import X.InterfaceC945780abt;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.UserType;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.GiftMetaInfo;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.MultiLinkScriptInfo;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.BusinessDegradeStrategy;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudioSubtitleContent;
import com.bytedance.android.livesdk.chatroom.model.interact.IGetUserWaitingRankResult;
import com.bytedance.android.livesdk.rank.model.LinkerRankListResponse;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.feed.manager.IInteractFeedViewManager;
import com.bytedance.android.livesdkapi.feed.manager.ILivePreviewKtvComponentWidget;
import com.bytedance.android.livesdkapi.feed.manager.ISingleBroadcastPreviewKtvComponent;
import com.bytedance.android.livesdkapi.model.ParseSeiData;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.google.gson.JsonObject;
import com.ss.avframework.livestreamv2.core.LiveCore;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.live.liveinteract.InteractService")
/* loaded from: classes52.dex */
public interface IInteractService extends C0CFB {
    public static final HashMap<String, Integer> micRoomHostStateMap = new HashMap<>();
    public static final NextLiveData<List<? extends ILinkmicSetting>> linkMicSettings = new NextLiveData<>();
    public static final NextLiveData<Map<String, Object>> playModeParams = new NextLiveData<>();

    Integer adapterPlayerAlignModeIfNeed(int i, int i2);

    void addBusinessDegradeStrategy(BusinessDegradeStrategy businessDegradeStrategy);

    void anchorAudioSubtitleSwitchSetting(boolean z, String str, InterfaceC316000CKd interfaceC316000CKd);

    void apply(int i, String str, int i2);

    boolean audioSubtitleOpen();

    boolean canShowCommentShareVideoButton();

    boolean canShowCommentShareVideoOpenCloseToast();

    void changeExitCleanScreenStyle(ImageView imageView, TextView textView);

    String changeMode2String(int i);

    boolean chatRoomIsOpen();

    void clickLinkRoomFightIcon(Map<String, String> map);

    void commonWMUpdateLiveCoreAndRtcInfo(String str);

    void composeMultiLinkDisposableCall(Disposable disposable);

    LinkWindowLayoutConfig converLayoutConfigOffsetDynamic(LinkWindowLayoutConfig linkWindowLayoutConfig, int i);

    LinkWindowLayoutConfig convertLinkMicGameLayoutConfig(LinkWindowLayoutConfig linkWindowLayoutConfig);

    C078W createBehavior(Object obj, Context context);

    IChannelLinkService createChannelLinkService();

    InterfaceC314510CEk createDynamicWidget(ViewGroup viewGroup);

    C078W createInteractActingBehavior(Context context);

    C078W createInteractiveSongBehavior(Context context);

    C078W createInteractiveToolsBehavior(Context context);

    C061L createLinkMultiControlWidget(C0C5X c0c5x, ViewGroup viewGroup, Boolean bool);

    InterfaceC313450CAi createLinkRoomRtcManager(IRoom iRoom);

    Widget createLiveAwemePlayControlWidghet(FragmentManager fragmentManager, InterfaceC639450Ovs interfaceC639450Ovs);

    InterfaceC908850ZeK createLiveSeiHelper(InterfaceC909140Zen interfaceC909140Zen, InterfaceC909070Zeg interfaceC909070Zeg, InterfaceC21043117Gg interfaceC21043117Gg);

    C0QC0 createVoiceLiveThemeDialog(Context context, boolean z, C0Q7I c0q7i, int i);

    boolean currentIsCPositionUser();

    boolean currentUILayoutNeedAdjustCommentHeight();

    boolean dynamicFromAudience();

    boolean dynamicFromAudienceGuestCache();

    InterfaceC314510CEk dynamicService();

    InterfaceC314510CEk dynamicService(long j);

    boolean enableCaptureAudioOnBackground(boolean z);

    boolean enableMultiEnlarge(String str);

    boolean enableVideoChorus(Boolean bool, Integer num, String str, C04YE<Boolean> c04ye);

    void exitRoom();

    void fastMatchJump(long j, String str, String str2);

    boolean finishAudioTalk(String str);

    void finishVideoTalk(String str);

    void forceReverseCamera();

    InterfaceC267380ATd getAdventureService();

    List<InterfaceC277280An5> getAllNitaInfos(boolean z);

    SurfaceView getAnchorLinkmicSurfaceView();

    int getAnchorManualUiLayout();

    InterfaceC311670C3m getAnimationController();

    int getAudioTalkRadioBottomOffset(IRoom iRoom);

    int getAudioTalkSeatBottomPos(IRoom iRoom);

    C0C3I getAudioTalkService();

    C0Q26 getAvatarService();

    Map<String, Class> getChannelWRDSDataMap();

    InterfaceC271200AdH getCommonService();

    List<ILinkPlayerInfoBridge> getCrossRoomFightLinkUserInfoList();

    int getCurUILayout();

    ILinkPlayerInfoBridge getCurrentCPostion();

    String getCurrentFunctionType();

    List<Integer> getCurrentPlayModes();

    @Override // com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService
    int getCurrentScene();

    String getCurrentSwitchSceneSource();

    int getCurrentUiLayout();

    C078W getDigitAvatarBehavior();

    String getDisplayTicketStr(long j, List<Long> list, String str, String str2);

    C0CDK getDynamicEmojiDialog(Context context, DataCenter dataCenter, String str, boolean z);

    int getEnlargeGuestType();

    String getFunctionType2();

    String getFunctionType2BeforeReset();

    String getFunctionTypeForLog();

    long getGuestApplyPaidAmount();

    ILinkPlayerInfoBridge getGuestInfo(String str, String str2);

    Client getGuestRtcClient();

    InterfaceC639450Ovs getGuestRtcLiveStream();

    InterfaceC671650QGa getInteractAnimationService();

    InterfaceC271210AdI getInteractAudienceService();

    IInteractFeedView getInteractFeedView(Context context, SeiAppData seiAppData, int i, int i2);

    C04NE getInteractFloatWindowService();

    InterfaceC310400BzP getInteractLogUtils();

    C0BHE getInteractiveSongService();

    InterfaceC311710C3q getKtvComponentFeedViewManage();

    void getLayoutConfigFromGecko(int i, int i2, boolean z, boolean z2, int i3, C0CD0 c0cd0, boolean z3, Triple<Integer, Integer, String> triple, ClientUIInfo clientUIInfo, InterfaceC668580Q4f interfaceC668580Q4f, long j);

    C667060PzJ getLayoutConfigResult(LinkWindowLayoutConfig linkWindowLayoutConfig, int i, int i2, String str, Pair<Integer, Integer> pair);

    @Override // com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService
    String getLinkConnectionType();

    C0PBD getLinkMicGameFullLinkMonitor();

    InterfaceC1462520o3L getLinkMicGameLogUtils();

    InterfaceC644650PAe getLinkMicGameTraceUtils();

    InterfaceC311640C3j getLinkMicXplayBasicFullLinkMonitor();

    InterfaceC311650C3k getLinkMicXplayBasicTraceUtils();

    int getLinkMode();

    InterfaceC311680C3n getLinkMultiOutService();

    C0B3X getLinkPanelTransitService();

    @Override // com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService
    ILinkUserInfoCenter<ILinkPlayerInfoBridge> getLinkUserInfoCenter();

    Class<? extends Widget> getLinkmicSubtitleUIWidget();

    LiveCore getLiveCore(boolean z);

    Class<? extends LiveRecyclableWidget> getLiveMatrixEntranceWidget();

    ILivePreviewKtvComponentWidget getLivePreviewKtvComponentWidget(ViewGroup viewGroup, ISingleBroadcastPreviewKtvComponent iSingleBroadcastPreviewKtvComponent);

    InterfaceC904320ZSx getLivePreviewMultiLinkCommonWidget();

    String getLiveTypeForLog();

    RecyclerView getMicSeatRecyclerView();

    Config.MixStreamType getMixStreamType();

    int getMultiInteractMode();

    InterfaceC311690C3o getMultiLinkBridgeService();

    C286760B5r getMultiLinkPerfAbilityManager(boolean z);

    int getMultiLinkScene();

    InterfaceC18554078j getMultiLinkToolbarService();

    List<InterfaceC277280An5> getNitaInfosByScene(int i, Set<String> set, boolean z, boolean z2);

    int getOnLineCountFromPk();

    ArrayList<ILinkPlayerInfoBridge> getOnlineList();

    InterfaceC307920BvP getPlayModeService();

    Widget getPreloadDynamicWidget();

    IInteractFeedViewManager getPreviewInteractFeedViewManager(ViewGroup viewGroup, int i);

    C066K getProfileCardOutService();

    AnonymousClass1752 getRadioLinkService();

    Client getRtcClient(Boolean bool);

    Pair<Integer, Integer> getSeiVersionAndUILayoutForMultiLink(int i, int i2);

    int getSeiVersionFromUILayout(int i);

    C0C1Y getSelfDisciplineService();

    Pair<Integer, Integer> getSizeForXScreenAdjust(int i, int i2, int i3, int i4);

    InterfaceC658770Plw getSpatialAudioService();

    C0AT1 getStarWishService();

    C0BS4 getTalkRoomLogUtils();

    C0Q7B getThemeManager(boolean z);

    InterfaceC311130C1k getThemedCompetitionService();

    void getUserWaitingInfo(String str, int i, ILinkUserInfoCenter.IUserWaitingInfoCallback iUserWaitingInfoCallback);

    Single<C12M5<IGetUserWaitingRankResult>> getUserWaitingRankPosition(long j, long j2, int i);

    InterfaceC311700C3p getVideoCommentPanel(Context context, Fragment fragment, Boolean bool);

    int getVideoShowMode();

    C0C3F getVideoTalkService();

    void guestAudioSubtitleSwitchSetting(boolean z);

    @Deprecated(message = "尽量都使用guestBattleService向外提供能力，新增方法应该放在IGuestBattleOuterService中")
    InterfaceC309000Bx9 guestBattleContext();

    InterfaceC306210Bse guestBattleService();

    void guestDisconnect(int i, InterfaceC311570C3c interfaceC311570C3c);

    void handleInteractClick();

    void handleInteractState(DataCenter dataCenter, String str, InterfaceC311580C3d interfaceC311580C3d);

    void handleLinkLynxPanelJsbChangeAction(String str, String str2, JsonObject jsonObject, C0C3W c0c3w, DataCenter dataCenter);

    JsonObject handleLinkLynxPanelJsbGetAction(String str, String str2, JsonObject jsonObject);

    void handleLinkLynxPanelLinkControlAction(int i, DataCenter dataCenter, String str);

    void handleLinkLynxPanelMuteAction(int i, boolean z, boolean z2, boolean z3, String str, String str2);

    void handleServerPermissionErr(int i, int i2, Throwable th, Function0<Unit> function0, Function0<Unit> function02);

    boolean hasEmptySeatForLink();

    boolean hitEnlargeStageAb(IRoom iRoom);

    boolean hitStageAB();

    void initAndTurnOnChorusKTV();

    void initAndTurnOnKTV();

    void initAndTurnOnRadioLinkmicRoom(Runnable runnable, Runnable runnable2);

    void initAndTurnOnVoiceChatRoom();

    boolean isAnonymousUser(Long l);

    @Override // com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService
    boolean isAudienceLinkEngineOn();

    boolean isAudienceVideoLinkEngineOn();

    boolean isCanShowLinkmicAnnounce(boolean z);

    boolean isCanShowLinkmicAnnounce(boolean z, IRoom iRoom);

    boolean isCurrentSceneSupportShowCastEntrance();

    boolean isEnableDanmuGameClearScreen();

    boolean isEnableDanmuGameServerMerge();

    boolean isEnableTalkRoomEmoji();

    boolean isFixFloatWindowLayout(int i, int i2);

    boolean isGuestLinker();

    boolean isInLinkMicGameAnchorLinkMode();

    boolean isLinkCasting();

    boolean isLinkEverCast();

    boolean isLinkerUser(IBaseUser iBaseUser);

    boolean isLinkerUserUnSilence(IBaseUser iBaseUser);

    boolean isLiveShakeEnable();

    boolean isMicRoomHost(String str);

    boolean isMultiLinkScene();

    boolean isMultiLinkScene(IRoom iRoom);

    @Deprecated(message = "废弃，后续使用下面的 @isMultiLinkScene")
    boolean isMultiLive();

    boolean isOpenInteractiveSong();

    boolean isPCLandscape(int i, int i2);

    boolean isPaidInteractAudienceOnOrBiddingOpen();

    boolean isQuickInteractEnable();

    boolean isRoomFightSeiVersion(int i);

    boolean isRoomFightUILayout(int i);

    boolean isSelfVoiceChatRoomAudience();

    boolean isSupportLinkCastMiniApp();

    boolean isSupportedCommonUILayoutBySei(int i, int i2);

    boolean isTalkRoomLoaded();

    Boolean isThemedCompetitionOn();

    boolean isVideoChorus();

    boolean isVideoEqualCenterAllFullLayout(int i, int i2, int i3);

    boolean isVideoEqualCenterDynamicLayout(int i, int i2);

    boolean isVideoEqualCenterNewLayout(int i, int i2);

    boolean isVoiceMultiEnlargeSeat(int i, int i2);

    boolean isVoiceRadioLink();

    boolean isXplayEnableAudioFrame();

    void kickOutLinkUserInChatRoom(String str, String str2, String str3);

    InterfaceC308310Bw2 linkRoomFightService();

    void logMiniAppShareIconClick(String str, String str2, boolean z);

    void logMiniAppShareIconShow(String str, String str2, boolean z);

    void logPermit(IBaseUser iBaseUser, String str);

    void monitor(C0C3N c0c3n);

    void multiAnchorLoadVideoTalk();

    void multiAnchorUnloadVideoTalk();

    boolean needAdjustBottomDpForSearchFeed(int i, int i2, int i3);

    android.util.Pair<Boolean, Integer> needAdjustPublicScreenHeightForSubtitle(IRoom iRoom);

    boolean needAdjustScreen(int i, int i2, int i3);

    boolean needSpecialAdjustScreen(int i, int i2);

    boolean needUpdateLinkMicGameLayoutConfig();

    void onAudienceEnterRoom(IRoom iRoom);

    void onAudienceEnterRoomWithPreload(IRoom iRoom, long j, long j2);

    void onDownGradeInfo(boolean z, int i);

    void onFirstFrame(long j);

    void onInnerPageSelected(int i);

    void onLiveCoreAVLinkLogMonitor(String str, String str2, JSONObject jSONObject);

    void onProgramFrameErr();

    void onProgramHide();

    void onProgramShow();

    void onProgramStop();

    void onRtcAVLinkLogMonitor(String str, JSONObject jSONObject);

    void openEmojiDialog(String str, String str2);

    void openInviteOrPermitPanel(String str, int i);

    void openInvitePanel(String str);

    void openLinkmicSubtitleSettingDialog(Context context, String str, IAudioSubtitleContent iAudioSubtitleContent);

    void openLiveTalkRoomDialog(Context context, String str, boolean z, int i, int i2, InterfaceC1882570yyq interfaceC1882570yyq);

    void openVideoTalkRoomManageDialog(Context context, ILinkPlayerInfoBridge iLinkPlayerInfoBridge, Boolean bool, DataCenter dataCenter);

    C0QC0 openVoiceLiveThemeDialog(Context context, boolean z, String str, C0Q7I c0q7i, int i);

    InterfaceC294680Ba3 paidLinkMicContext();

    InterfaceC294690Ba4 paidLinkMicService();

    ClientUIInfo parseClientUIInfo(String str);

    ParseSeiData parseSeiDataBySei(String str);

    void permit(IBaseUser iBaseUser, String str);

    void permitPrepareApply(long j, String str);

    void pkInviteFailLoadWidget();

    void pkInviteUnloadWidget();

    void preloadDynamicContainer(Context context);

    void preloadDynamicWidget(Room room, LinkerDetail linkerDetail, RecyclableWidgetManager recyclableWidgetManager);

    void prepareApply(String str);

    void prepareInvite(long j, IBaseUser iBaseUser, String str);

    android.util.Pair<String, InterfaceC2359281HGx> provideChorusInfoLogInjector();

    Map<String, String> provideCommonParamsLog();

    android.util.Pair<String, InterfaceC2359281HGx> provideFromAudienceSourceLogInjector();

    android.util.Pair<String, InterfaceC2359281HGx> provideFunctionType2LogInjector();

    android.util.Pair<String, InterfaceC2359281HGx> provideFunctionTypeLogInjector();

    android.util.Pair<String, InterfaceC2359281HGx> providePlayModeLogInjector();

    android.util.Pair<String, InterfaceC2359281HGx> provideSubscribeLogInjector();

    void removePreloadDynamicWidget();

    void reportNitaInner(IRoom iRoom);

    void resetAnchorLinkmicSurfaceView(SurfaceView surfaceView);

    void resetBusinessDegradeStrategy(int i, String str);

    void resetMultiLinkPerfAbilityManager();

    void setCposition(long j, String str, boolean z, Function1<Boolean, Unit> function1);

    void setDynamicFromAudience(boolean z);

    void setDynamicFromAudienceGuestCache(boolean z);

    void setLinkEverCast(long j);

    void setOnNeedMuteAudioFullPage(boolean z);

    void showLinkDistributeSetting(Context context, int i, String str, Boolean bool, InterfaceC310590Bzi interfaceC310590Bzi);

    void showLynxGuestContributionRankList(Context context, IBaseUser iBaseUser, IRoom iRoom, Map<String, String> map);

    void start3DAnim(C0QHI c0qhi, GiftMetaInfo giftMetaInfo, C671870QGw c671870QGw, ITalkRoomInteractEmoji iTalkRoomInteractEmoji, String str, C671830QGs c671830QGs, MultiLinkScriptInfo multiLinkScriptInfo, InterfaceC1891990zE2 interfaceC1891990zE2);

    void startLinkCast(LinkScreenCastType linkScreenCastType, String str, int i, int i2, Bitmap bitmap, String str2, boolean z);

    void stopLinkCast(LinkScreenCastType linkScreenCastType, String str, boolean z);

    android.util.Pair<Boolean, String> subtitleExceptPlayModeOpen();

    boolean subtitleHitNewStyleAB(IRoom iRoom);

    boolean supportInteractActing();

    void switchScene(int i, int i2, String str, Integer num);

    void switchSceneWithConfirmCheck(Context context, int i, int i2, String str, Integer num, int i3);

    Observable<C941030aUE<LinkerRankListResponse>> syncLinkerRankList(long j, String str, String str2, String str3, String str4, long j2);

    InterfaceC308780Bwn teamFightService();

    UserType tryGetTargetUserType(String str);

    void tryOpenChooseGuestPanelWithUsage(Context context, String str, String str2);

    void updateFromAudienceSource(IRoom iRoom);

    void updateFunctionType2(IRoom iRoom);

    void updateLinkMicStatus(C668030Q2c c668030Q2c, C0C3W c0c3w, InterfaceC945780abt interfaceC945780abt);

    void updateSelfSilenceStatus(boolean z, C0CB2 c0cb2);

    void updateSwitchSceneSource(String str);

    void updateVideoTalkRoomOpenSource(String str);

    void updateViewInLiveBg(String str, JsonObject jsonObject, C0C3W c0c3w);
}
