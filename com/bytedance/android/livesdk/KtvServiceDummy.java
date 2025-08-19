package com.bytedance.android.livesdk;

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
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkMatchType;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.livesdk.ktvapi.AbsKtvControlWidget;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.KtvConflictScene;
import com.bytedance.android.livesdk.ktvapi.KtvRoomUserLabel;
import com.bytedance.android.livesdk.ktvapi.KtvSingerChangedEvent;
import com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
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
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KtvServiceDummy implements IKtvService {
    public final InterfaceC1162204Zt<Boolean> currentIsMultipleKtvModeObservable;
    public final InterfaceC1162704Zy<KtvMusic> currentSongOfSelf;
    public final InterfaceC1162204Zt<Boolean> hasBgm;
    public final InterfaceC1162204Zt<Boolean> isPushingExternalVideo;
    public final Observable<Integer> ktvAllStateObservable;
    public final InterfaceC1162204Zt<Integer> ktvComponentStatusChangedObservable;
    public final String ktvRoomCurrentSingerIdString;
    public final Observable<C0PQ6> musicPlayProgressObservable;
    public final String recentSongInfo;

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void accept(String id, String secUid) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Object cameraManager() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean canSilenceSelf() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void cancelApply(Consumer<Boolean> consumer, boolean z, String str) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void checkAndApply(int i, String applySource, int i2, String fromSource) {
        Intrinsics.checkNotNullParameter(applySource, "applySource");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void checkAndReply(long j, String secToUserId, String toUserIdString, int i) {
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        Intrinsics.checkNotNullParameter(toUserIdString, "toUserIdString");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void checkMatchAndApply(int i, String applySource, int i2, LinkMatchType matchType, String fromSource, String taskName) {
        Intrinsics.checkNotNullParameter(applySource, "applySource");
        Intrinsics.checkNotNullParameter(matchType, "matchType");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean continueAnchorLinkMic(int i, ILinkmicInfoWithRtcInfoData iLinkmicInfoWithRtcInfoData) {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC669620Q8f createConcertFeedWidget(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Widget createConcertWidget() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public C269780Aaz createKtvCommand(Integer num, Boolean bool, String str, MusicPanel musicPanel, Boolean bool2, String str2, Integer num2) {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC269810Ab2 createKtvComponentCmd(Integer num, Boolean bool, String str, Boolean bool2, String str2, Integer num2) {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void createKtvGroup(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Widget createKtvRoomAnchorWidget(InterfaceC639450Ovs liveStream, RadioStateCallback radioStateCallback, boolean z) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Widget createKtvRoomGuestWidget(RadioStateCallback radioStateCallback) {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public C0PXQ createOpusMvService() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Widget createRealTimeChorusRoomAnchorWidget(InterfaceC639450Ovs liveStream, RadioStateCallback radioStateCallback, boolean z) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Widget createRealTimeChorusRoomGuestWidget(RadioStateCallback radioStateCallback) {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC644870PBa createSpeechRecognizer() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC669620Q8f createVideoChorusFeedWidget() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Widget createVideoChorusWidget() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean currentIsAudienceSingEnable() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean currentIsMultipleKtvMode() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean currentIsMultipleKtvModeV2() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void disconnect(int i, boolean z, boolean z2, boolean z3, Function1<? super Boolean, Unit> function1) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void enableAtmosphere(boolean z) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void enableHardwareEcho(boolean z) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void enablePreviewSong(boolean z) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void enableVideoChorus(C269690Aaq model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void finishAudioTalk() {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC269540Aab getChorusService() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public String getEnterRoomType() {
        return "";
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public HashMap<String, String> getGiftReportParam() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public List<LinkerHeadRenderInfo> getHeadPointList() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean getHideLyricsWhenSubtitleOpenSwitch() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Object getInteractAnimationService() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public LayerDescriptor<MiddlewareBaseLayerContext> getKtvAudioRoomWidgetDescriptor() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public IKtvComponentFeedView getKtvComponentFeedView(Context context, boolean z) {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC670190QAk getKtvComponentFeedViewService() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean getKtvComponentLyricsViewShowStatus() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public AbsKtvControlWidget getKtvControlWidget(InterfaceC269770Aay interfaceC269770Aay, InterfaceC639450Ovs interfaceC639450Ovs) {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public LiveDialogFragment getKtvFeedbackDialog(String requestPage, InterfaceC654080PeN interfaceC654080PeN, boolean z) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public String getKtvRoomCurrentSingerIdStr() {
        return "";
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public IInteractFeedView getKtvRoomFeedView(Context context, boolean z, int i) {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public IInteractFeedView getKtvRoomFeedView(View inflatedKtvFeedView, Context context, boolean z, int i) {
        Intrinsics.checkNotNullParameter(inflatedKtvFeedView, "inflatedKtvFeedView");
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public C0PW2 getKtvRoomInfo() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public ILinkUserInfoCenter<ILinkPlayerInfoBridge> getLinkUserInfoCenter() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC313370CAa getLinkmicReturnRoomParams() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC644870PBa getLyricsRecognizer() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC656590PiQ getOpusPreviewDialogBuilder() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public IInteractFeedView getRealTimeChorusFeedView(Context context, int i) {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Object getRealTimeChorusMicManager() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Pair<String, Map<String, Map<String, List<Object>>>> getRoomWrdsListenerData() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public int getSelfSilenceType() {
        return 0;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public int getTtliveViewKtvRoomFeedResId(boolean z) {
        return 0;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public C0CDU getVideoChorusService() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public JsonObject handleDynamicJsbGetAction(JsonObject jsonObject) {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public JsonObject handleDynamicJsbUpdateAction(JsonObject extraData) {
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public JsonObject handleKtvCommonJsbGetAction(JsonObject jsonObject) {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public JsonObject handleKtvCommonJsbUpdateAction(JsonObject extraData) {
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void handleSettingUpdate(List<? extends ILinkmicSetting> settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean hasEnterMultiChorusQueue() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean hasSelfPrivateSong() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean inMultipleKtv() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean inMultipleKtvOld() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public ViewModel installKtvContext(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean interceptCloseRoom(Runnable runnable, boolean z) {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void invite(Object params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void inviteToKtvGroup(long j, String str) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isAudienceSingEnableSwitchOn() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isCurrentUserIsSinger() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isEnableMvStage() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isEngineOn() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Boolean isGuestCameraOpen(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isInKtvState(int i) {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isInRealTimeChorus() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isKtvChallengeOpened() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isKtvComponentOpen() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isKtvComponentV2Enable() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isKtvIsSingingState() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isMultiChorusEnable() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isMultipleKtvEnable(DataCenter dataCenter) {
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isUserSelectMusic(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void kickOut(IBaseUser targetUser) {
        Intrinsics.checkNotNullParameter(targetUser, "targetUser");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1162704Zy<Integer> ktvCardState() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1616790s4A<KtvSingerChangedEvent> ktvComponentSingerChangedEvent() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void ktvContainerPositionUpdate(Float f, Integer num) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public OrderInfo ktvCurrentSingerOrderInfo() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1616790s4A<?> ktvStageReadyEvent() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public C0PO1 loadChorusDynamicJsbService(Context context, DataCenter dataCenter, C0C8C c0c8c) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void loadKtvControlWidget(C0PWF absInteractionFragment) {
        Intrinsics.checkNotNullParameter(absInteractionFragment, "absInteractionFragment");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void logHighScoreSongLabelClick(String requestPage, String toUserId, String toUserType, String liveType) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(toUserType, "toUserType");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void logHighScoreSongLabelShow(String requestPage, String toUserId, String toUserType, String liveType) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(toUserType, "toUserType");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void moveOrderedSongToOtherRoom(long j) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Object muteManager() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Disposable observeMultiChorusSwitchState(Consumer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Disposable observerCurrentIsSinger(LifecycleOwner lifecycleOwner, boolean z, Consumer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void onChallengeIconShow() {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void onChangeMediaInfo(ILinkerChangeMediaInfoContent info, int i) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void onClickToolbar(int i) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void onPermitSuccess(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void onSei(String sei, C0C61 info) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void onSwitchSceneMessage(ILinkMicMessageBridge iLinkMicMessageBridge) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void openEffectMusicSelect(String str, InterfaceC649520PSx ktvMusicSelectedCallBack) {
        Intrinsics.checkNotNullParameter(ktvMusicSelectedCallBack, "ktvMusicSelectedCallBack");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void openKsong(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void openKtvChallenge(String str, Context context) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void openKtvGroupUserList(Context context, String groupdId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(groupdId, "groupdId");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void openKtvRoomDialog(Context context, DataCenter dataCenter) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1616790s4A<?> orderedListChangeEvent() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void prepareDownloadSongMaterials(List<KtvMusic> list) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC653770Pds prepareMvService() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public android.util.Pair<String, InterfaceC2359281HGx> provideKtvBizParamInjector() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public C078W provideKtvRoomBehavior() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public android.util.Pair<String, InterfaceC2359281HGx> provideStageModeLogInjector() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public AbstractC1429590nCE<Void> providerSchemaActionImpl(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void removeKtvComponent() {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean requestConflictCheck(KtvConflictScene toScene) {
        Intrinsics.checkNotNullParameter(toScene, "toScene");
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void saveEnterRoomType(String enterRoomType) {
        Intrinsics.checkNotNullParameter(enterRoomType, "enterRoomType");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void sendKtvComponentV2Command(C269780Aaz cmd) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void sendKtvComponentV2Command(InterfaceC269810Ab2 interfaceC269810Ab2) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void setInviteCallback(InterfaceC313580CAv interfaceC313580CAv) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void setKtvContext(Object obj) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void setKtvCoreViewModel(Object obj) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void setPermitCallback(C0C95 c0c95) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void setVoiceKtvSwitchTime(long j) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void showHighScoreSongListDialog(Context context, String str, String str2, String str3) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void showKtvSingModeSettingDialog(FragmentManager fm, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void showLinkFollowDialog(boolean z, C07ED callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1616790s4A<?> stageChangeToIdleEvent() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1616790s4A<?> stageChangeToPreparedEvent() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void switchAudioByClient(boolean z, List<IAnchorLinkUserBridge> data, ClientUIInfo clientUIInfo, long j, Map<Long, ? extends IRoomLinkerContentBridge> map, String reason) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void switchScene(int i, int i2, int i3, String str) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void switchVoiceSceneWithCheck(Context context, String toScene) {
        Intrinsics.checkNotNullParameter(toScene, "toScene");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void tryAutoFastMatch() {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void tryOpenOrCloseGuestCamera(String interactId, String userIdStr) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Intrinsics.checkNotNullParameter(userIdStr, "userIdStr");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void updateKtvComponentLyricsViewShowStatus(boolean z) {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void updateRealtimeChorusGuestStatus(String toUsers, long j) {
        Intrinsics.checkNotNullParameter(toUsers, "toUsers");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1162204Zt<Boolean> getCurrentIsMultipleKtvModeObservable() {
        return this.currentIsMultipleKtvModeObservable;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1162704Zy<KtvMusic> getCurrentSongOfSelf() {
        return this.currentSongOfSelf;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1162204Zt<Boolean> getHasBgm() {
        return this.hasBgm;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Observable<Integer> getKtvAllStateObservable() {
        return this.ktvAllStateObservable;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1162204Zt<Integer> getKtvComponentStatusChangedObservable() {
        return this.ktvComponentStatusChangedObservable;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public String getKtvRoomCurrentSingerIdString() {
        return this.ktvRoomCurrentSingerIdString;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Observable<C0PQ6> getMusicPlayProgressObservable() {
        return this.musicPlayProgressObservable;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public String getRecentSongInfo() {
        return this.recentSongInfo;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1162204Zt<Boolean> isPushingExternalVideo() {
        return this.isPushingExternalVideo;
    }

    public KtvServiceDummy() {
        ServiceManager.registerService(IKtvService.class, this);
        this.recentSongInfo = "";
        this.ktvRoomCurrentSingerIdString = "";
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public KtvRoomUserLabel getUserKtvRoomLabel(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return KtvRoomUserLabel.UNKNOWN;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public KtvConflictScene requestConflictCheckForScene(KtvConflictScene toScene) {
        Intrinsics.checkNotNullParameter(toScene, "toScene");
        return KtvConflictScene.SCENE_NONE;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public List<KtvMusic> getKtvRoomCurSelfOrderList(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Class<? extends Widget> getWidgetClassByType(AbsKtvControlWidget.WidgetType widgetType) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        throw new NotImplementedError(null, 1, null);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public <T> InterfaceC656580PiP<T> createMvPreviewList(Context context, InterfaceC654660PfJ<T> provider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(provider, "provider");
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC653610Pdc createLyricService(Context context, int i, ScrollLyricConfigV2 scrollLyricConfigV2) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }
}
