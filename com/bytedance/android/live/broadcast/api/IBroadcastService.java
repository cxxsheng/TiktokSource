package com.bytedance.android.live.broadcast.api;

import X.AbstractBinderC1450780nkP;
import X.AbstractC1459490nyS;
import X.AbstractC15790060b;
import X.C063G;
import X.C06D1;
import X.C078W;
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
import X.C1445430nbm;
import X.C1449230nhu;
import X.C21049917Iw;
import X.C280640AsV;
import X.C941030aUE;
import X.InterfaceC1369305Hk;
import X.InterfaceC1407450mcW;
import X.InterfaceC1419550mw2;
import X.InterfaceC1433370nIK;
import X.InterfaceC1443380nYT;
import X.InterfaceC1443940nZN;
import X.InterfaceC1447990nfu;
import X.InterfaceC1448630ngw;
import X.InterfaceC1448780nhB;
import X.InterfaceC1450060njF;
import X.InterfaceC1453760npD;
import X.InterfaceC1455860nsb;
import X.InterfaceC1519505qQ;
import X.InterfaceC15942065x;
import X.InterfaceC18593079w;
import X.InterfaceC21052417Jv;
import X.InterfaceC2213791Bdu;
import X.InterfaceC313390CAc;
import X.InterfaceC316240CLb;
import X.InterfaceC639530Ow0;
import X.InterfaceC819210Vy8;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.live.broadcast.api.model.LiveToolbarMountType;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.browser.jsbridge.base.LiveGetReplaySettingResultModel;
import com.bytedance.android.live.browser.jsbridge.base.LiveUpdateReplaySettingResultModel;
import com.bytedance.android.live.browser.jsbridge.base.PaidPreviewVisibilityOptionsResultModel;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.utility.ServiceDummyLookup;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler;
import com.bytedance.android.livesdkapi.config.FastStartLiveConfig;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILivePreviewContainer;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.service.IBaseBroadcastService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.google.gson.JsonObject;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.live.broadcast.BroadcastService")
@ServiceDummyLookup("com.bytedance.android.live.broadcast.api.dummy.BroadcastServiceDummy")
/* loaded from: classes25.dex */
public interface IBroadcastService extends IBaseBroadcastService, IMiddlewareBroadcastService, IBroadcastServiceForSaas {
    InterfaceC1450060njF broadcastFloatWindowManager();

    void checkAndRequestBroadcastPermission(FragmentActivity fragmentActivity, LiveMode liveMode, String str, C1419490mvw c1419490mvw, InterfaceC1419550mw2 interfaceC1419550mw2);

    Observable<C1449230nhu<Room>> checkGameRoomState();

    boolean closeAllInteractPlugin(boolean z);

    void closeAndRestartBroadcast(Context context, boolean z);

    boolean closeInteractPluginCard(String str, boolean z);

    boolean closeLynxPlugin(C0PDT c0pdt);

    AbstractBinderC1450780nkP createBgBroadcastBinder();

    Fragment createBgBroadcastFragment(C0QK2 c0qk2, Bundle bundle);

    InterfaceC819210Vy8 createBgBrowseFragment(Bundle bundle);

    InterfaceC819210Vy8 createBgMirrorFragment(Bundle bundle);

    Fragment createBroadcastStreamFragment(C0QK2 c0qk2, LiveMode liveMode, StreamUrlExtra streamUrlExtra, String str);

    Fragment createBroadcastStreamFragment(C0QK2 c0qk2, LiveMode liveMode, StreamUrlExtra streamUrlExtra, String str, Bundle bundle);

    InterfaceC1519505qQ createCoverController(Fragment fragment, Room room);

    Fragment createLiveBroadcastFragment(C0QK2 c0qk2, InterfaceC15942065x interfaceC15942065x, Bundle bundle);

    ILivePreviewContainer createPreviewContainerFragment(Bundle bundle);

    C078W createReplayVisibilityBehavior(Context context, Episode episode);

    AbstractC15790060b createScreenControlWidget(InterfaceC1448780nhB interfaceC1448780nhB, ViewGroup viewGroup, IMessage iMessage);

    Widget createScreenLiveWidget(InterfaceC316240CLb interfaceC316240CLb);

    C280640AsV createStartLiveActivityProxy(FragmentActivity fragmentActivity);

    InterfaceC1453760npD createStartLiveFragment();

    InterfaceC1433370nIK createStickerStatusReportUtil();

    InterfaceC313390CAc createVideoTalkView(Context context, String str, boolean z, boolean z2, boolean z3, C0PL2 c0pl2);

    void destroyInitStartLiveData(boolean z);

    void downloadRequirements(List<String> list);

    void exitStableModel(String str);

    void fastStartLivePreLoad(FragmentActivity fragmentActivity, FastStartLiveConfig fastStartLiveConfig);

    IAnchorBizPanelService fetchAnchorBizPanelService();

    C06D1 fetchAnchorStatusPanelService();

    Observable<C12M5<Room>> fetchContinueRoomWithPb();

    String getAuthString(String str);

    InterfaceC18593079w getBroadcastBubbleManager();

    InterfaceC1443380nYT getBroadcastDotManager();

    String getDeviceNum(String str);

    ArrayList<String> getDeviceNumList(String str);

    InterfaceC1443940nZN getDotManager();

    IGameCPPreviewService getGameCPPreviewService();

    BaseStatefulMethod<JsonObject, LiveGetReplaySettingResultModel> getGetReplaySettingMethod();

    AbstractC1459490nyS getInteractPluginWidget(Fragment fragment, FragmentManager fragmentManager);

    LayerDescriptor<? extends LayerContext> getInteractToolInfoUploadServiceWidgetDescriptor();

    LayerDescriptor<? extends LayerContext> getInteractToolPerformanceWidgetDescriptor();

    C1425110n50 getInteractToolsMobInfo(String str);

    LiveWidget getInteractToolsServiceWidget();

    C063G getInteractionScopeManager(Long l, DataCenter dataCenter);

    LayerDescriptor<? extends LayerContext> getLiveAnchorTrialServiceWidget();

    C0PLW getLiveByteCastSinkService();

    IBaseSchemaHandler getOpenLiveVisiblePageActionHandler();

    BaseStatefulMethod<C1440800nUJ, PaidPreviewVisibilityOptionsResultModel> getPaidPreviewVisibilityOptionsMethod();

    Bitmap getPreviewBitmap();

    LiveMode getPreviewLiveMode();

    Boolean getPreviewToolbarDotInfo(String str, int i);

    Map<String, String> getRestartContinueLogExtra();

    Room getRestartContinueRoom();

    List<String> getRunningInteractPluginIds();

    Set<String> getRunningInteractPlugins();

    LayerDescriptor<? extends LayerContext> getScreenRecordMonitorWidgetDescriptor();

    InterfaceC1455860nsb getStableManager(DataCenter dataCenter);

    Class<? extends Widget> getStartLiveVisibilityTransformWidgetClass();

    BaseStatefulMethod<C0PF0, LiveUpdateReplaySettingResultModel> getUpdateReplaySettingMethod();

    <T> Class<T> getWidgetClass(int i);

    IXTBroadcastService getXTBroadcastService();

    InterfaceC1407450mcW getXTMediaBroadcastService();

    void handleAnchorPerformanceLevel(int i);

    void handleLowMemory();

    boolean handlerRestartBroadcastActivity(Context context, String str);

    void hideInteractPluginCard(String str);

    void init();

    boolean isInAudioPlayBackCapture();

    boolean isInterceptOnClickToolBar(DataCenter dataCenter, ToolbarButton toolbarButton);

    boolean isPluginRunning(String str);

    boolean isRequirementsDownloaded(List<String> list);

    boolean isUserInAnchorLink(String str);

    boolean isWiredCasting(String str);

    AnnieXWebKit loadAnnieXWebKit(Context context, Uri uri, String str, MethodFinder methodFinder, Map<String, Object> map, Function2<String, WebView, Void> function2, Function2<String, Throwable, Void> function22);

    void markDotClicked(String str);

    void markEnterSceneFromJsb(int i);

    void mountToolbarComponent(int i, LiveToolbarMountType liveToolbarMountType);

    void onActivityResult(int i, int i2, Intent intent, String str);

    void openAnnouncementPushDialog(Context context, Boolean bool);

    void openCategoryDialog(Context context, DataCenter dataCenter);

    void openForenoticeDialog(Context context, boolean z, boolean z2, ScheduledSettingInfo scheduledSettingInfo, InterfaceC1448630ngw interfaceC1448630ngw, int i, String str);

    boolean openPluginMiniApp(String str, String str2, String str3, Map<String, String> map);

    void openPosterGenerateDialog(Context context, C1410530mhU c1410530mhU);

    void openPreviewSettingDialog(Context context);

    void openRoomChoosePVCountDialog(FragmentActivity fragmentActivity, Room room, LiveMode liveMode);

    void openRoomIntroMediaDialog(FragmentActivity fragmentActivity, Room room, LiveMode liveMode);

    void openStableModeDialog(String str);

    void openVideoCategoryDialog(Context context, String str);

    void preInitStartLiveData(Long l, String... strArr);

    void preInitStartLiveData(String... strArr);

    void preInitStartLiveDataWithBundle(Bundle bundle, Long l, String... strArr);

    void preInitStartLiveOnComponentCreate(Long l, String... strArr);

    Object provideToolbarBehavior(int i, List<Object> list);

    void putInteractToolsMobInfo(String str, C1425110n50 c1425110n50);

    void recyclerPreviewBitmap();

    void removeInteractToolsMobInfo(String str);

    void removeToolbarComponent(int i);

    void reply(String str, int i, int i2, boolean z, long j, long j2, int i3, String str2, String str3, C21049917Iw c21049917Iw);

    Observable<C941030aUE<Object>> reportRoomEvent(int i, long j, int i2, String str);

    void resetHeap(LiveMode liveMode, Context context);

    void savePerfKeva(JSONObject jSONObject);

    void setMetadata(String str, String str2, Map<String, String> map);

    void setOnInvitedListener(InterfaceC21052417Jv interfaceC21052417Jv);

    void showAddAnchorShowDialog(Context context, int i, int i2, InterfaceC1369305Hk interfaceC1369305Hk);

    void showAnchorManagerInputDialog(Context context, int i, String str, InterfaceC1447990nfu interfaceC1447990nfu);

    boolean showInteractPluginCard(String str);

    void showLiveGameDiscoveryDialog(Context context, Bundle bundle);

    boolean showMultiCameraConnectionPanel(Context context, DataCenter dataCenter, Map<String, String> map);

    void startBrowse(String str);

    InterfaceC639530Ow0 startLiveManager();

    boolean startLynxPlugin(C0PDT c0pdt);

    void startWirelessBrowse(String str, String str2);

    void startWirelessMirror(HashMap<String, Object> map, String str);

    void stopBrowseMirror();

    void stopCastWithDialog(Context context, String str);

    void stopPoll(String str);

    void stopWirelessMirror(String str);

    void tryInitBrowseCastService(InterfaceC2213791Bdu interfaceC2213791Bdu);

    void tryInitCastService(Intent intent, InterfaceC2213791Bdu interfaceC2213791Bdu);

    void tryInitWiredCastService(Intent intent, InterfaceC2213791Bdu interfaceC2213791Bdu);

    void tryInitWirelessCastService(InterfaceC2213791Bdu interfaceC2213791Bdu);

    Observable<Integer> updateBroadcastRoomHashTag(C1445430nbm c1445430nbm);

    void updateGameMsgViewUserCount(Long l);

    boolean updateLynxPlugin(C0PDT c0pdt);
}
