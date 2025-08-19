package com.bytedance.android.live.broadcast.api.dummy;

import X.AbstractBinderC1450780nkP;
import X.AbstractC1459490nyS;
import X.AbstractC15790060b;
import X.C063G;
import X.C06D1;
import X.C078W;
import X.C0C78;
import X.C0CDJ;
import X.C0PDT;
import X.C0PF0;
import X.C0PL2;
import X.C0PLW;
import X.C0QK2;
import X.C12M5;
import X.C1410530mhU;
import X.C1419490mvw;
import X.C1425110n50;
import X.C1440800nUJ;
import X.C1442240nWd;
import X.C1445430nbm;
import X.C1449230nhu;
import X.C21049917Iw;
import X.C280640AsV;
import X.C312720C7n;
import X.C639220OvV;
import X.C941030aUE;
import X.InterfaceC1369305Hk;
import X.InterfaceC1407450mcW;
import X.InterfaceC1419550mw2;
import X.InterfaceC1433370nIK;
import X.InterfaceC1443380nYT;
import X.InterfaceC1443940nZN;
import X.InterfaceC1446410ndM;
import X.InterfaceC1446490ndU;
import X.InterfaceC1447990nfu;
import X.InterfaceC1448000nfv;
import X.InterfaceC1448010nfw;
import X.InterfaceC1448630ngw;
import X.InterfaceC1448780nhB;
import X.InterfaceC1450060njF;
import X.InterfaceC1453760npD;
import X.InterfaceC1455860nsb;
import X.InterfaceC1519505qQ;
import X.InterfaceC15845062e;
import X.InterfaceC15942065x;
import X.InterfaceC18593079w;
import X.InterfaceC21052417Jv;
import X.InterfaceC2213791Bdu;
import X.InterfaceC269820Ab3;
import X.InterfaceC313390CAc;
import X.InterfaceC314190CDe;
import X.InterfaceC314930CGa;
import X.InterfaceC316240CLb;
import X.InterfaceC639450Ovs;
import X.InterfaceC639530Ow0;
import X.InterfaceC659480Pn5;
import X.InterfaceC670560QBv;
import X.InterfaceC819210Vy8;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.live.broadcast.api.IAnchorBizPanelService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IBroadcastServiceForSaas;
import com.bytedance.android.live.broadcast.api.IGameCPPreviewService;
import com.bytedance.android.live.broadcast.api.IXTBroadcastService;
import com.bytedance.android.live.broadcast.api.model.LiveToolbarMountType;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.browser.jsbridge.base.LiveGetReplaySettingResultModel;
import com.bytedance.android.live.browser.jsbridge.base.LiveOpenRoomMemberLimitExemptionDialogResultModel;
import com.bytedance.android.live.browser.jsbridge.base.LiveUpdateReplaySettingResultModel;
import com.bytedance.android.live.browser.jsbridge.base.PaidPreviewVisibilityOptionsResultModel;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdkapi.config.FastStartLiveConfig;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILivePreviewContainer;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.google.gson.JsonObject;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class BroadcastServiceDummy implements IBroadcastService {
    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService, com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public InterfaceC1450060njF broadcastFloatWindowManager() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.IBaseBroadcastService
    public void cameraDirtyDetect(float f, int i) {
    }

    public void checkAndRequestBroadcastPermission(Fragment fragment, LiveMode liveMode, String str, C1419490mvw c1419490mvw, InterfaceC1419550mw2 interfaceC1419550mw2) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void checkAndRequestBroadcastPermission(FragmentActivity fragmentActivity, LiveMode liveMode, String str, C1419490mvw c1419490mvw, InterfaceC1419550mw2 interfaceC1419550mw2) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Observable<C1449230nhu<Room>> checkGameRoomState() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public Disposable checkToolbarPermission(Context context, Long l, String str, InterfaceC269820Ab3 interfaceC269820Ab3) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean closeAllInteractPlugin(boolean z) {
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void closeAndRestartBroadcast(Context context, boolean z) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean closeInteractPluginCard(String str, boolean z) {
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean closeLynxPlugin(C0PDT c0pdt) {
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public AbstractBinderC1450780nkP createBgBroadcastBinder() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Fragment createBgBroadcastFragment(C0QK2 c0qk2, Bundle bundle) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC819210Vy8 createBgBrowseFragment(Bundle bundle) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC819210Vy8 createBgMirrorFragment(Bundle bundle) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Fragment createBroadcastStreamFragment(C0QK2 c0qk2, LiveMode liveMode, StreamUrlExtra streamUrlExtra, String str) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Fragment createBroadcastStreamFragment(C0QK2 c0qk2, LiveMode liveMode, StreamUrlExtra streamUrlExtra, String str, Bundle bundle) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC1519505qQ createCoverController(Fragment fragment, Room room) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public InterfaceC314930CGa createDigitAvatarPreView(Context context) {
        return null;
    }

    public InterfaceC15845062e createEffectGestureDetector(Context context) {
        return null;
    }

    public void createInteractPluginCard(String str, View view) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public InterfaceC314190CDe createLinkInRoomView(InterfaceC639450Ovs interfaceC639450Ovs, Context context, int i) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public C0C78 createLinkVideoView(Context context, C312720C7n c312720C7n, String str, boolean z) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Fragment createLiveBroadcastFragment(C0QK2 c0qk2, InterfaceC15942065x interfaceC15942065x, Bundle bundle) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public ILivePreviewContainer createPreviewContainerFragment(Bundle bundle) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastServiceForSaas
    public final /* synthetic */ void createPreviewContainerFragment(Context context, Bundle bundle, InterfaceC1448000nfv interfaceC1448000nfv) {
        IBroadcastServiceForSaas.CC.$default$createPreviewContainerFragment(this, context, bundle, null);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public C078W createReplayVisibilityBehavior(Context context, Episode episode) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public AbstractC15790060b createScreenControlWidget(InterfaceC1448780nhB interfaceC1448780nhB, ViewGroup viewGroup, IMessage iMessage) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Widget createScreenLiveWidget(InterfaceC316240CLb interfaceC316240CLb) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public C280640AsV createStartLiveActivityProxy(FragmentActivity fragmentActivity) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC1453760npD createStartLiveFragment() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastServiceForSaas
    public final /* synthetic */ void createStartLiveFragment(Context context, InterfaceC1448010nfw interfaceC1448010nfw) {
        IBroadcastServiceForSaas.CC.$default$createStartLiveFragment(this, context, null);
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC1433370nIK createStickerStatusReportUtil() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService, com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public InterfaceC313390CAc createVideoTalkView(Context context, String str, boolean z, boolean z2, boolean z3, C0PL2 c0pl2) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public C0CDJ createVoiceRoomVideoView(Context context, String str) {
        return null;
    }

    public Fragment createXTMediaBroadcastFragment(InterfaceC15942065x interfaceC15942065x, Bundle bundle) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void destroyInitStartLiveData(boolean z) {
    }

    public InterfaceC659480Pn5 digitAvatarEffectHelper() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void downloadRequirements(List<String> list) {
    }

    @Override // com.bytedance.android.livesdkapi.service.IBaseBroadcastService
    public void enterStableModel(boolean z, String str) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void exitStableModel(String str) {
    }

    @Override // com.bytedance.android.livesdkapi.service.IBaseBroadcastService
    public void fastStartLive(FragmentActivity fragmentActivity, FastStartLiveConfig fastStartLiveConfig, ArrayList<InterfaceC1446410ndM> arrayList, InterfaceC1446490ndU interfaceC1446490ndU) {
    }

    @Override // com.bytedance.android.livesdkapi.service.IBaseBroadcastService
    public void fastStartLiveForSchema(Context context, FastStartLiveConfig fastStartLiveConfig, ArrayList<InterfaceC1446410ndM> arrayList, InterfaceC1446490ndU interfaceC1446490ndU) {
    }

    public boolean fastStartLivePreCheck(FragmentActivity fragmentActivity, LiveMode liveMode) {
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void fastStartLivePreLoad(FragmentActivity fragmentActivity, FastStartLiveConfig fastStartLiveConfig) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public IAnchorBizPanelService fetchAnchorBizPanelService() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public C06D1 fetchAnchorStatusPanelService() {
        return null;
    }

    public Observable<C1449230nhu<Room>> fetchContinueRoom() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Observable<C12M5<Room>> fetchContinueRoomWithPb() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public String getAuthString(String str) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC18593079w getBroadcastBubbleManager() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC1443380nYT getBroadcastDotManager() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public int getCastingType() {
        return 0;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public String getDeviceNum(String str) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public ArrayList<String> getDeviceNumList(String str) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC1443940nZN getDotManager() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public IGameCPPreviewService getGameCPPreviewService() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public BaseStatefulMethod<JsonObject, LiveGetReplaySettingResultModel> getGetReplaySettingMethod() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public AbstractC1459490nyS getInteractPluginWidget(Fragment fragment, FragmentManager fragmentManager) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public LayerDescriptor<? extends LayerContext> getInteractToolInfoUploadServiceWidgetDescriptor() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public LayerDescriptor<? extends LayerContext> getInteractToolPerformanceWidgetDescriptor() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public C1425110n50 getInteractToolsMobInfo(String str) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public LiveWidget getInteractToolsServiceWidget() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public C063G getInteractionScopeManager(Long l, DataCenter dataCenter) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public LayerDescriptor<? extends LayerContext> getLiveAnchorTrialServiceWidget() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public C0PLW getLiveByteCastSinkService() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public String getLiveCoreVersion() {
        return "";
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public IBaseSchemaHandler getOpenLiveVisiblePageActionHandler() {
        return null;
    }

    public BaseStatefulMethod<JsonObject, LiveOpenRoomMemberLimitExemptionDialogResultModel> getOpenRoomMemberLimitExemptionDialogMethod() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public BaseStatefulMethod<C1440800nUJ, PaidPreviewVisibilityOptionsResultModel> getPaidPreviewVisibilityOptionsMethod() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Bitmap getPreviewBitmap() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Boolean getPreviewToolbarDotInfo(String str, int i) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Map<String, String> getRestartContinueLogExtra() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Room getRestartContinueRoom() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public LayerDescriptor<? extends LayerContext> getScreenRecordMonitorWidgetDescriptor() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC1455860nsb getStableManager(DataCenter dataCenter) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Class<? extends Widget> getStartLiveVisibilityTransformWidgetClass() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public BaseStatefulMethod<C0PF0, LiveUpdateReplaySettingResultModel> getUpdateReplaySettingMethod() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public <T> Class<T> getWidgetClass(int i) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public IXTBroadcastService getXTBroadcastService() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC1407450mcW getXTMediaBroadcastService() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void handleAnchorPerformanceLevel(int i) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void handleLowMemory() {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean handlerRestartBroadcastActivity(Context context, String str) {
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public boolean hasPoiPermission() {
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void hideInteractPluginCard(String str) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService, com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void init() {
    }

    public void installPlugin(InterfaceC2213791Bdu interfaceC2213791Bdu) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public boolean isAudienceCasting() {
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public boolean isCasting() {
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean isInAudioPlayBackCapture() {
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean isInterceptOnClickToolBar(DataCenter dataCenter, ToolbarButton toolbarButton) {
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public boolean isPlayingGame() {
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean isPluginRunning(String str) {
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean isRequirementsDownloaded(List<String> list) {
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean isUserInAnchorLink(String str) {
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean isWiredCasting(String str) {
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void justReportRoomEvent(int i, long j, int i2, String str) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public InterfaceC670560QBv linkEffectHelper() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public AnnieXWebKit loadAnnieXWebKit(Context context, Uri uri, String str, MethodFinder methodFinder, Map<String, Object> map, Function2<String, WebView, Void> function2, Function2<String, Throwable, Void> function22) {
        return null;
    }

    public Observable<Integer> loadShortVideoRes() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void markDotClicked(String str) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void markEnterSceneFromJsb(int i) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void markPopupShown(int i) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void minimizeCast() {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void mountToolbarComponent(int i, LiveToolbarMountType liveToolbarMountType) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void onActivityResult(int i, int i2, Intent intent, String str) {
    }

    @Override // com.bytedance.android.livesdkapi.service.IBaseBroadcastService
    public void onInnerPushViewClick(int i) {
    }

    @Override // com.bytedance.android.livesdkapi.service.IBaseBroadcastService
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void openAnnouncementPushDialog(Context context, Boolean bool) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void openCategoryDialog(Context context, DataCenter dataCenter) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void openForenoticeDialog(Context context, boolean z, boolean z2, ScheduledSettingInfo scheduledSettingInfo, InterfaceC1448630ngw interfaceC1448630ngw, int i, String str) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean openPluginMiniApp(String str, String str2, String str3, Map<String, String> map) {
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void openPosterGenerateDialog(Context context, C1410530mhU c1410530mhU) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void openPreviewSettingDialog(Context context) {
    }

    public void openPrivilegeDetailSettingDialog(Context context) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void openRoomChoosePVCountDialog(FragmentActivity fragmentActivity, Room room, LiveMode liveMode) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void openRoomIntroDialog(FragmentActivity fragmentActivity, IRoom iRoom, LiveMode liveMode, Long l, C1442240nWd c1442240nWd, Function1<? super C1442240nWd, Unit> function1, Function1<? super Boolean, Unit> function12) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void openRoomIntroMediaDialog(FragmentActivity fragmentActivity, Room room, LiveMode liveMode) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void openStableModeDialog(String str) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void openVideoCategoryDialog(Context context, String str) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void pauseCast(Integer num) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void preInitStartLiveData(Long l, String... strArr) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void preInitStartLiveData(String... strArr) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void preInitStartLiveDataWithBundle(Bundle bundle, Long l, String... strArr) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void preInitStartLiveOnComponentCreate(Long l, String... strArr) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Object provideToolbarBehavior(int i, List<Object> list) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void putInteractToolsMobInfo(String str, C1425110n50 c1425110n50) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void recyclerPreviewBitmap() {
    }

    public void registerScopeService() {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void removeInteractToolsMobInfo(String str) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void removeToolbarComponent(int i) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void reply(String str, int i, int i2, boolean z, long j, long j2, int i3, String str2, String str3, C21049917Iw c21049917Iw) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Observable<C941030aUE<Object>> reportRoomEvent(int i, long j, int i2, String str) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void resetHeap(LiveMode liveMode, Context context) {
    }

    @Override // com.bytedance.android.livesdkapi.service.IBaseBroadcastService
    public void restoreVideoRecordActivity(Context context) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void resumeCast(Integer num) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void savePerfKeva(JSONObject jSONObject) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void setMetadata(String str, String str2, Map<String, String> map) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void setOnInvitedListener(InterfaceC21052417Jv interfaceC21052417Jv) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public boolean shouldShowGuidePromptBubble(int i) {
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void showAddAnchorShowDialog(Context context, int i, int i2, InterfaceC1369305Hk interfaceC1369305Hk) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void showAnchorManagerInputDialog(Context context, int i, String str, InterfaceC1447990nfu interfaceC1447990nfu) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean showInteractPluginCard(String str) {
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void showLiveGameDiscoveryDialog(Context context, Bundle bundle) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean showMultiCameraConnectionPanel(Context context, DataCenter dataCenter, Map<String, String> map) {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.IBaseBroadcastService
    public void showRestartBroadcastConfirmDialog(Context context) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void startBrowse(String str) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void startCast(C639220OvV c639220OvV) {
    }

    @Override // com.bytedance.android.livesdkapi.service.IBaseBroadcastService
    public void startContinueBroadcastActivity(Activity activity, String str, InterfaceC1446490ndU interfaceC1446490ndU) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public InterfaceC639530Ow0 startLiveManager() {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean startLynxPlugin(C0PDT c0pdt) {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.IBaseBroadcastService
    public void startMultiProcessContinueBroadcastActivity(Activity activity, String str) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void startWirelessBrowse(String str, String str2) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void startWirelessMirror(HashMap<String, Object> map, String str) {
    }

    public void stopBrowse(String str) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void stopBrowseMirror() {
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void stopCast(Integer num) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void stopCast(Integer num, String str) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void stopCastWithDialog(Context context, String str) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void stopPoll(String str) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void stopWirelessMirror(String str) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void tryInitBrowseCastService(InterfaceC2213791Bdu interfaceC2213791Bdu) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void tryInitCastService(Intent intent, InterfaceC2213791Bdu interfaceC2213791Bdu) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void tryInitWiredCastService(Intent intent, InterfaceC2213791Bdu interfaceC2213791Bdu) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void tryInitWirelessCastService(InterfaceC2213791Bdu interfaceC2213791Bdu) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Observable<Integer> updateBroadcastRoomHashTag(C1445430nbm c1445430nbm) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void updateCastSize(float f, float f2, float f3, float f4, int i, int i2) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService
    public void updateCastSize(String str, float f, float f2, float f3, float f4, int i, int i2) {
    }

    public Observable<String> updateForenoticeInfo(ScheduledSettingInfo scheduledSettingInfo) {
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public void updateGameMsgViewUserCount(Long l) {
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public boolean updateLynxPlugin(C0PDT c0pdt) {
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public LiveMode getPreviewLiveMode() {
        return LiveMode.UNDEFINED;
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public List<String> getRunningInteractPluginIds() {
        return new ArrayList();
    }

    @Override // com.bytedance.android.live.broadcast.api.IBroadcastService
    public Set<String> getRunningInteractPlugins() {
        return Collections.emptySet();
    }

    public BroadcastServiceDummy() {
        ServiceManager.registerService(IBroadcastService.class, this);
    }
}
