package com.bytedance.android.livesdk.ktvapi;

import X.AbstractC1429590nCE;
import X.C078W;
import X.C07ED;
import X.C0C61;
import X.C0C8C;
import X.C0C95;
import X.C0CDU;
import X.C0PO1;
import X.C0PQ6;
import X.C0PW2;
import X.C0PWF;
import X.C0PXQ;
import X.C269690Aaq;
import X.C269780Aaz;
import X.C314180CDd;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import X.InterfaceC2359281HGx;
import X.InterfaceC269540Aab;
import X.InterfaceC269770Aay;
import X.InterfaceC269810Ab2;
import X.InterfaceC313370CAa;
import X.InterfaceC313580CAv;
import X.InterfaceC639450Ovs;
import X.InterfaceC644870PBa;
import X.InterfaceC649520PSx;
import X.InterfaceC653610Pdc;
import X.InterfaceC653770Pds;
import X.InterfaceC654080PeN;
import X.InterfaceC654660PfJ;
import X.InterfaceC656580PiP;
import X.InterfaceC656590PiQ;
import X.InterfaceC669620Q8f;
import X.InterfaceC670190QAk;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkMatchType;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo;
import com.bytedance.android.live.utility.ServiceDummyLookup;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.livesdk.ktvapi.AbsKtvControlWidget;
import com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData;
import com.bytedance.android.livesdk.message.model.IOrderInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerChangeMediaInfoContent;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@ServiceLookup("com.bytedance.android.livesdk.ktvimpl.base.KtvService")
@ServiceDummyLookup("com.bytedance.android.livesdk.KtvServiceDummy")
/* loaded from: classes52.dex */
public interface IKtvService extends IService {
    public static final C314180CDd Companion = new Object() { // from class: X.0CDd
    };

    void accept(String str, String str2);

    Object cameraManager();

    boolean canSilenceSelf();

    void cancelApply(Consumer<Boolean> consumer, boolean z, String str);

    void checkAndApply(int i, String str, int i2, String str2);

    void checkAndReply(long j, String str, String str2, int i);

    void checkMatchAndApply(int i, String str, int i2, LinkMatchType linkMatchType, String str2, String str3);

    boolean continueAnchorLinkMic(int i, ILinkmicInfoWithRtcInfoData iLinkmicInfoWithRtcInfoData);

    InterfaceC669620Q8f createConcertFeedWidget(String str);

    Widget createConcertWidget();

    C269780Aaz createKtvCommand(Integer num, Boolean bool, String str, MusicPanel musicPanel, Boolean bool2, String str2, Integer num2);

    InterfaceC269810Ab2 createKtvComponentCmd(Integer num, Boolean bool, String str, Boolean bool2, String str2, Integer num2);

    void createKtvGroup(Context context);

    Widget createKtvRoomAnchorWidget(InterfaceC639450Ovs interfaceC639450Ovs, RadioStateCallback radioStateCallback, boolean z);

    Widget createKtvRoomGuestWidget(RadioStateCallback radioStateCallback);

    InterfaceC653610Pdc createLyricService(Context context, int i, ScrollLyricConfigV2 scrollLyricConfigV2);

    <T> InterfaceC656580PiP<T> createMvPreviewList(Context context, InterfaceC654660PfJ<T> interfaceC654660PfJ);

    C0PXQ createOpusMvService();

    Widget createRealTimeChorusRoomAnchorWidget(InterfaceC639450Ovs interfaceC639450Ovs, RadioStateCallback radioStateCallback, boolean z);

    Widget createRealTimeChorusRoomGuestWidget(RadioStateCallback radioStateCallback);

    InterfaceC644870PBa createSpeechRecognizer();

    InterfaceC669620Q8f createVideoChorusFeedWidget();

    Widget createVideoChorusWidget();

    boolean currentIsAudienceSingEnable();

    boolean currentIsMultipleKtvMode();

    boolean currentIsMultipleKtvModeV2();

    void disconnect(int i, boolean z, boolean z2, boolean z3, Function1<? super Boolean, Unit> function1);

    void enableAtmosphere(boolean z);

    void enableHardwareEcho(boolean z);

    void enablePreviewSong(boolean z);

    void enableVideoChorus(C269690Aaq c269690Aaq);

    void finishAudioTalk();

    InterfaceC269540Aab getChorusService();

    InterfaceC1162204Zt<Boolean> getCurrentIsMultipleKtvModeObservable();

    InterfaceC1162704Zy<KtvMusic> getCurrentSongOfSelf();

    String getEnterRoomType();

    HashMap<String, String> getGiftReportParam();

    InterfaceC1162204Zt<Boolean> getHasBgm();

    List<LinkerHeadRenderInfo> getHeadPointList();

    boolean getHideLyricsWhenSubtitleOpenSwitch();

    Object getInteractAnimationService();

    Observable<Integer> getKtvAllStateObservable();

    LayerDescriptor<MiddlewareBaseLayerContext> getKtvAudioRoomWidgetDescriptor();

    IKtvComponentFeedView getKtvComponentFeedView(Context context, boolean z);

    InterfaceC670190QAk getKtvComponentFeedViewService();

    boolean getKtvComponentLyricsViewShowStatus();

    InterfaceC1162204Zt<Integer> getKtvComponentStatusChangedObservable();

    AbsKtvControlWidget getKtvControlWidget(InterfaceC269770Aay interfaceC269770Aay, InterfaceC639450Ovs interfaceC639450Ovs);

    LiveDialogFragment getKtvFeedbackDialog(String str, InterfaceC654080PeN interfaceC654080PeN, boolean z);

    List<KtvMusic> getKtvRoomCurSelfOrderList(String str);

    String getKtvRoomCurrentSingerIdStr();

    String getKtvRoomCurrentSingerIdString();

    IInteractFeedView getKtvRoomFeedView(Context context, boolean z, int i);

    IInteractFeedView getKtvRoomFeedView(View view, Context context, boolean z, int i);

    C0PW2 getKtvRoomInfo();

    ILinkUserInfoCenter<ILinkPlayerInfoBridge> getLinkUserInfoCenter();

    InterfaceC313370CAa getLinkmicReturnRoomParams();

    InterfaceC644870PBa getLyricsRecognizer();

    Observable<C0PQ6> getMusicPlayProgressObservable();

    InterfaceC656590PiQ getOpusPreviewDialogBuilder();

    IInteractFeedView getRealTimeChorusFeedView(Context context, int i);

    Object getRealTimeChorusMicManager();

    String getRecentSongInfo();

    Pair<String, Map<String, Map<String, List<Object>>>> getRoomWrdsListenerData();

    int getSelfSilenceType();

    int getTtliveViewKtvRoomFeedResId(boolean z);

    KtvRoomUserLabel getUserKtvRoomLabel(String str);

    C0CDU getVideoChorusService();

    Class<? extends Widget> getWidgetClassByType(AbsKtvControlWidget.WidgetType widgetType);

    JsonObject handleDynamicJsbGetAction(JsonObject jsonObject);

    JsonObject handleDynamicJsbUpdateAction(JsonObject jsonObject);

    JsonObject handleKtvCommonJsbGetAction(JsonObject jsonObject);

    JsonObject handleKtvCommonJsbUpdateAction(JsonObject jsonObject);

    void handleSettingUpdate(List<? extends ILinkmicSetting> list);

    boolean hasEnterMultiChorusQueue();

    boolean hasSelfPrivateSong();

    boolean inMultipleKtv();

    boolean inMultipleKtvOld();

    ViewModel installKtvContext(DataCenter dataCenter);

    boolean interceptCloseRoom(Runnable runnable, boolean z);

    void invite(Object obj);

    void inviteToKtvGroup(long j, String str);

    boolean isAudienceSingEnableSwitchOn();

    boolean isCurrentUserIsSinger();

    boolean isEnableMvStage();

    boolean isEngineOn();

    Boolean isGuestCameraOpen(String str);

    boolean isInKtvState(int i);

    boolean isInRealTimeChorus();

    boolean isKtvChallengeOpened();

    boolean isKtvComponentOpen();

    boolean isKtvComponentV2Enable();

    boolean isKtvIsSingingState();

    boolean isMultiChorusEnable();

    boolean isMultipleKtvEnable(DataCenter dataCenter);

    InterfaceC1162204Zt<Boolean> isPushingExternalVideo();

    boolean isUserSelectMusic(String str);

    void kickOut(IBaseUser iBaseUser);

    InterfaceC1162704Zy<Integer> ktvCardState();

    InterfaceC1616790s4A<KtvSingerChangedEvent> ktvComponentSingerChangedEvent();

    void ktvContainerPositionUpdate(Float f, Integer num);

    IOrderInfo ktvCurrentSingerOrderInfo();

    InterfaceC1616790s4A<?> ktvStageReadyEvent();

    C0PO1 loadChorusDynamicJsbService(Context context, DataCenter dataCenter, C0C8C c0c8c);

    void loadKtvControlWidget(C0PWF c0pwf);

    void logHighScoreSongLabelClick(String str, String str2, String str3, String str4);

    void logHighScoreSongLabelShow(String str, String str2, String str3, String str4);

    void moveOrderedSongToOtherRoom(long j);

    Object muteManager();

    Disposable observeMultiChorusSwitchState(Consumer<Boolean> consumer);

    Disposable observerCurrentIsSinger(LifecycleOwner lifecycleOwner, boolean z, Consumer<Boolean> consumer);

    void onChallengeIconShow();

    void onChangeMediaInfo(ILinkerChangeMediaInfoContent iLinkerChangeMediaInfoContent, int i);

    void onClickToolbar(int i);

    void onPermitSuccess(String str);

    void onSei(String str, C0C61 c0c61);

    void onSwitchSceneMessage(ILinkMicMessageBridge iLinkMicMessageBridge);

    void openEffectMusicSelect(String str, InterfaceC649520PSx interfaceC649520PSx);

    void openKsong(String str);

    void openKtvChallenge(String str, Context context);

    void openKtvGroupUserList(Context context, String str);

    void openKtvRoomDialog(Context context, DataCenter dataCenter);

    InterfaceC1616790s4A<?> orderedListChangeEvent();

    void prepareDownloadSongMaterials(List<KtvMusic> list);

    InterfaceC653770Pds prepareMvService();

    android.util.Pair<String, InterfaceC2359281HGx> provideKtvBizParamInjector();

    C078W provideKtvRoomBehavior();

    android.util.Pair<String, InterfaceC2359281HGx> provideStageModeLogInjector();

    AbstractC1429590nCE<Void> providerSchemaActionImpl(String str);

    void removeKtvComponent();

    boolean requestConflictCheck(KtvConflictScene ktvConflictScene);

    KtvConflictScene requestConflictCheckForScene(KtvConflictScene ktvConflictScene);

    void saveEnterRoomType(String str);

    void sendKtvComponentV2Command(C269780Aaz c269780Aaz);

    void sendKtvComponentV2Command(InterfaceC269810Ab2 interfaceC269810Ab2);

    void setInviteCallback(InterfaceC313580CAv interfaceC313580CAv);

    void setKtvContext(Object obj);

    void setKtvCoreViewModel(Object obj);

    void setPermitCallback(C0C95 c0c95);

    void setVoiceKtvSwitchTime(long j);

    void showHighScoreSongListDialog(Context context, String str, String str2, String str3);

    void showKtvSingModeSettingDialog(FragmentManager fragmentManager, DataCenter dataCenter);

    void showLinkFollowDialog(boolean z, C07ED c07ed);

    InterfaceC1616790s4A<?> stageChangeToIdleEvent();

    InterfaceC1616790s4A<?> stageChangeToPreparedEvent();

    void switchAudioByClient(boolean z, List<IAnchorLinkUserBridge> list, ClientUIInfo clientUIInfo, long j, Map<Long, ? extends IRoomLinkerContentBridge> map, String str);

    void switchScene(int i, int i2, int i3, String str);

    void switchVoiceSceneWithCheck(Context context, String str);

    void tryAutoFastMatch();

    void tryOpenOrCloseGuestCamera(String str, String str2);

    void updateKtvComponentLyricsViewShowStatus(boolean z);

    void updateRealtimeChorusGuestStatus(String str, long j);
}
