package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.format.service.IFormatSDKService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.platformplayer.layout.LayoutContextCollect;
import com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext;
import com.bytedance.android.livesdk.chatroom.multitask.ILiveInnerDependentTaskHelper;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalVideoService;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.listener.IEnterReplayCallback;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdkapi.ILiveMiscService;
import com.bytedance.android.livesdkapi.IRecordStub;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.auth.IAuthRoutine;
import com.bytedance.android.livesdkapi.broadcast.IBroadcastMiniAppService;
import com.bytedance.android.livesdkapi.browse.ILiveBrowserService;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.android.livesdkapi.coin.CoinTaskStatus;
import com.bytedance.android.livesdkapi.config.FastStartLiveConfig;
import com.bytedance.android.livesdkapi.customize.ICustomizeTool;
import com.bytedance.android.livesdkapi.depend.live.ILiveMessageBridge;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILivePreviewContainer;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.IDislikeRepository;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService;
import com.bytedance.android.livesdkapi.feed.IOpenFeedRepository;
import com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.bytedance.android.livesdkapi.feed.manager.IInteractFeedViewManager;
import com.bytedance.android.livesdkapi.feed.manager.ILivePreviewKtvComponentWidget;
import com.bytedance.android.livesdkapi.feed.manager.ISingleBroadcastPreviewKtvComponent;
import com.bytedance.android.livesdkapi.feed.open.IOpenLiveListFactory;
import com.bytedance.android.livesdkapi.gamecp.IGameCpService;
import com.bytedance.android.livesdkapi.hybrid.ILiveHybridTool;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycle;
import com.bytedance.android.livesdkapi.livestate.ILiveStateChecker;
import com.bytedance.android.livesdkapi.livestate.ILiveStateService;
import com.bytedance.android.livesdkapi.livetrace.ILiveCloudGameTraceMonitor;
import com.bytedance.android.livesdkapi.livetrace.ILiveGameTraceMonitor;
import com.bytedance.android.livesdkapi.log.IAuthLogHelper;
import com.bytedance.android.livesdkapi.message.IPreviewMessageManager;
import com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService;
import com.bytedance.android.livesdkapi.model.AbsLiveMessage;
import com.bytedance.android.livesdkapi.model.ParseSeiData;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.monitor.ILiveHybridMonitor;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.livesdkapi.preview.IPreviewSeiService;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClientPool;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerFunctionHandler;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePreviewCoverView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePreviewFragment;
import com.bytedance.android.livesdkapi.roomplayer.ILivePurePreviewView;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LiveMetricsParams;
import com.bytedance.android.livesdkapi.service.ICommodityNoFilterUploadCallBack;
import com.bytedance.android.livesdkapi.service.ICurrentInteractionUiAction;
import com.bytedance.android.livesdkapi.service.IFeedRevenueContext;
import com.bytedance.android.livesdkapi.service.ILiveAnchorCenter;
import com.bytedance.android.livesdkapi.service.ILiveAnchorShareService;
import com.bytedance.android.livesdkapi.service.ILiveNetworkPredict;
import com.bytedance.android.livesdkapi.service.ILiveRoomPreloadService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.ILiveServiceForSaas$CC;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.service.IWidgetLiveService;
import com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService;
import com.bytedance.android.livesdkapi.service.vs.IVSVideoService;
import com.bytedance.android.livesdkapi.setting.HostSettingKey;
import com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper;
import com.bytedance.android.livesdkapi.test.ILiveTestService;
import com.bytedance.android.livesdkapi.urge.IExternalGiftService;
import com.bytedance.android.livesdkapi.util.IInteractPlayView;
import com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics;
import com.bytedance.android.livesdkapi.view.ILivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.android.livesdkapi.wallet.ILiveCJPayObserver;
import com.bytedance.android.livesdkapi.wallet.ILiveRealNameCallback;
import com.bytedance.android.openlive.realtime.IUserRealtimeSignalFeature;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveImpl;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GL9, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GL9 implements ILiveService, ILive {
    public final /* synthetic */ LiveImpl a = new LiveImpl();

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Observable<Unit> addExternalJsBridgeFactory(String str, AbstractC945640abf abstractC945640abf) {
        return this.a.addExternalJsBridgeFactory(str, abstractC945640abf);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void addParamsToFEGlobalProps(Map<String, Object> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.a.addParamsToFEGlobalProps(p0);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void addPrefetchInfoToWeb(Intent intent, HashMap<String, String> map) {
        this.a.addPrefetchInfoToWeb(intent, map);
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public final void addRecordStatsChangeListener(AnonymousClass0681 anonymousClass0681) {
        this.a.addRecordStatsChangeListener(anonymousClass0681);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void addRoomLifecycleObserver(long j, IRoomLifecycleObserver iRoomLifecycleObserver) {
        this.a.addRoomLifecycleObserver(j, iRoomLifecycleObserver);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void addXBridgeList(ArrayList<Class<?>> arrayList) {
        this.a.addXBridgeList(arrayList);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IAnnouncementService announcementService() {
        return this.a.announcementService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void asyncCheckRoomStatus(long j, InterfaceC279930ArM interfaceC279930ArM) {
        this.a.asyncCheckRoomStatus(j, interfaceC279930ArM);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void asyncCommerceFlashBubble() {
        this.a.asyncCommerceFlashBubble();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void asyncCommerceGoodsPageStatus(int i) {
        this.a.asyncCommerceGoodsPageStatus(i);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void blockVSLiveRotate(Boolean bool) {
        this.a.blockVSLiveRotate(bool);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean canHandleScheme(Uri uri) {
        return this.a.canHandleScheme(uri);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Boolean canShowLandeScape(Room room) {
        return this.a.canShowLandeScape(room);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void changeCoverVisibility(boolean z) {
        this.a.changeCoverVisibility(z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void changePublishStatus(ILiveRecordService.PublishStatus publishStatus, int i) {
        this.a.changePublishStatus(publishStatus, i);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void cjPay(Context context, String str, String str2, Map<String, String> map, String str3, Map<String, String> map2, Map<String, String> map3, ILiveCJPayObserver iLiveCJPayObserver) {
        this.a.cjPay(context, str, str2, map, str3, map2, map3, iLiveCJPayObserver);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Long clearAppAssetDir(boolean z) {
        return this.a.clearAppAssetDir(z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void clearMarkResource() {
        this.a.clearMarkResource();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Bundle clearOverdueResource() {
        return this.a.clearOverdueResource();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void clearSensitiveLRUAsset() {
        this.a.clearSensitiveLRUAsset();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void closeDrawer(Activity activity) {
        this.a.closeDrawer(activity);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void closeRoom(String str) {
        this.a.closeRoom(str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final AbstractBinderC1450780nkP creatBgBroadcastBinder() {
        return this.a.creatBgBroadcastBinder();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Fragment createCommonVerifyFragment(Context context, Bundle bundle) {
        return this.a.createCommonVerifyFragment(context, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IMessageManager createCustomSceneMessageManager(String str, long j, Context context, Map<String, String> map) {
        return this.a.createCustomSceneMessageManager(str, j, context, map);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Fragment createFansClubAutoLightFragment() {
        return this.a.createFansClubAutoLightFragment();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC819210Vy8 createLiveBgBroadcastFragment(Bundle bundle) {
        return this.a.createLiveBgBroadcastFragment(bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Fragment createLiveBroadcastFragment(InterfaceC15942065x interfaceC15942065x, Bundle bundle) {
        return this.a.createLiveBroadcastFragment(interfaceC15942065x, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC1416290mqm createLiveBrowserFragment(Bundle bundle) {
        return this.a.createLiveBrowserFragment(bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC927350a8A createLiveDistributionController(boolean z, C282550Ava c282550Ava) {
        return this.a.createLiveDistributionController(z, c282550Ava);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Fragment createLiveDynamicFragment(long j, Bundle bundle) {
        return this.a.createLiveDynamicFragment(j, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Fragment createLiveGiftAdFragment() {
        return this.a.createLiveGiftAdFragment();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Fragment createLiveLynxFragment(Context context, Bundle bundle) {
        return this.a.createLiveLynxFragment(context, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Fragment createLiveLynxFragmentWithLifecycle(Context context, Bundle bundle, CommonLifecycle commonLifecycle) {
        return this.a.createLiveLynxFragmentWithLifecycle(context, bundle, commonLifecycle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Fragment createLiveNotificationSettingFragment(Bundle bundle) {
        return this.a.createLiveNotificationSettingFragment(bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC1407540mcf createLiveResponseExtraInfoParser() {
        return this.a.createLiveResponseExtraInfoParser();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC282640Avj createLiveRoomFragment(long j, Bundle bundle) {
        return this.a.createLiveRoomFragment(j, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Fragment createLiveSettingFragment() {
        return this.a.createLiveSettingFragment();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Fragment createLiveSubBroadcastFragment(InterfaceC15942065x interfaceC15942065x, Bundle bundle) {
        return this.a.createLiveSubBroadcastFragment(interfaceC15942065x, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IPaidLivePresenter createPaidLivePresenter() {
        return this.a.createPaidLivePresenter();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IPaidLiveTraceMonitor createPaidLiveTraceMonitor() {
        return this.a.createPaidLiveTraceMonitor();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final ILivePreviewContainer createPreviewContainerFragment(Bundle bundle) {
        return this.a.createPreviewContainerFragment(bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IPreviewMessageManager createPreviewMessageManager(Context context, long j, Map<String, String> map) {
        return this.a.createPreviewMessageManager(context, j, map);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final AbstractC272200Aet createRoomListProvider(C922850a0u c922850a0u) {
        return this.a.createRoomListProvider(c922850a0u);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC1453760npD createStartLiveFragment() {
        return this.a.createStartLiveFragment();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Fragment createTakeTicketFragment(Intent intent) {
        return this.a.createTakeTicketFragment(intent);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IMessageManager createUnifyMessageManager(int i, int i2, long j, Context context, Map<String, String> map) {
        return this.a.createUnifyMessageManager(i, i2, j, context, map);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final <T> T createUplinkService(Class<T> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return (T) this.a.createUplinkService(p0);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void destroyInitStartLiveData(boolean z) {
        this.a.destroyInitStartLiveData(z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void endWatchLiveForCall(boolean z, Function0<Unit> function0) {
        this.a.endWatchLiveForCall(z, function0);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC1407520mcd eventBus() {
        return this.a.eventBus();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final C06AC eventService() {
        return this.a.eventService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void fastStartLivePreLoad(FragmentActivity fragmentActivity, FastStartLiveConfig fastStartLiveConfig) {
        this.a.fastStartLivePreLoad(fragmentActivity, fastStartLiveConfig);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final ILiveFeedOuterService feedOuterService() {
        return this.a.feedOuterService();
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public final Observable<Room> fetchRoomInfo(long j, String str, String str2) {
        return this.a.fetchRoomInfo(j, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public final Observable<Room> fetchRoomInfoWithScene(long j, String str, String str2, String str3) {
        return this.a.fetchRoomInfoWithScene(j, str, str2, str3);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Map<String, String> filterLiveEvent(String str, Map<String, String> map) {
        return this.a.filterLiveEvent(str, map);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void firstShowSeek(ILivePlayerClient iLivePlayerClient, int i) {
        this.a.firstShowSeek(iLivePlayerClient, i);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void forceResumeLivePlayController(String str) {
        this.a.forceResumeLivePlayController(str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void gamePromoteMonitorLink(int i, String str, Map<String, String> map) {
        this.a.gamePromoteMonitorLink(i, str, map);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IGamecpDependService gamecpDependService() {
        return this.a.gamecpDependService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void genCreateRoomTopic(Map<String, String> map, ArrayList<Map<String, String>> arrayList) {
        this.a.genCreateRoomTopic(map, arrayList);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC916060Zpx genOptRecommendHintService() {
        return this.a.genOptRecommendHintService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final C280640AsV getActivityProxy(FragmentActivity fragmentActivity, int i) {
        return this.a.getActivityProxy(fragmentActivity, i);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final ILiveAnchorShareService getAnchorShareService() {
        return this.a.getAnchorShareService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC1407480mcZ getBarrageLauncher(Context context, ViewGroup viewGroup) {
        return this.a.getBarrageLauncher(context, viewGroup);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IBroadcastMiniGameService getBroadcastMiniGameService() {
        return this.a.getBroadcastMiniGameService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Map<String, Object> getCacheByScheme(String str) {
        return this.a.getCacheByScheme(str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Fragment getCacheListFragment() {
        return this.a.getCacheListFragment();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    public final ICalendarManager getCalendarManager(Context p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return this.a.getCalendarManager(p0);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    public final ILiveCloudGameTraceMonitor getCloudGameTraceMonitor() {
        return this.a.getCloudGameTraceMonitor();
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public final InterfaceC921640Zyx getCommonMonitorService() {
        return this.a.getCommonMonitorService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final JSONObject getCommonProps(Context context, String str, Boolean bool, String str2) {
        return this.a.getCommonProps(context, str, bool, str2);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IComponentsAlign getComponentsAlign(AnonymousClass0690 anonymousClass0690) {
        return this.a.getComponentsAlign(anonymousClass0690);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void getConfigAndStrategyByKeyInt(JSONObject jSONObject) {
        this.a.getConfigAndStrategyByKeyInt(jSONObject);
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public final ICurrentInteractionUiAction getCurrentInteractionUiAction() {
        return this.a.getCurrentInteractionUiAction();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final MutableLiveData<Boolean> getDialogShowViewModel() {
        return this.a.getDialogShowViewModel();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Boolean getDiggScoreDegrade() {
        return this.a.getDiggScoreDegrade();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IExternalGiftService getExternalGiftService() {
        return this.a.getExternalGiftService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC915710ZpO getFakeDiggView(Context context) {
        return this.a.getFakeDiggView(context);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC902890ZNk getFeatureOuterService() {
        return this.a.getFeatureOuterService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC1407530mce getFeedSceneTracer() {
        return this.a.getFeedSceneTracer();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Observable<C1485210odw> getFollowService(String str, long j, String str2, String str3, HashMap<String, String> map) {
        return this.a.getFollowService(str, j, str2, str3, map);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IFormatSDKService getFormatSDKService() {
        return this.a.getFormatSDKService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void getGamePromoteRankSetting(String str, InterfaceC1407190mc6 interfaceC1407190mc6) {
        this.a.getGamePromoteRankSetting(str, interfaceC1407190mc6);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final C1HOT getGameStickerServiceV2() {
        return this.a.getGameStickerServiceV2();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    public final ILiveGameTraceMonitor getGameTraceMonitor() {
        return this.a.getGameTraceMonitor();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IInteractFeedView getInteractFeedViewByVer(Context context, SeiAppData seiAppData, int i, IFeedRevenueContext iFeedRevenueContext) {
        return this.a.getInteractFeedViewByVer(context, seiAppData, i, iFeedRevenueContext);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final List<InterfaceC908010Zcy> getInteractFeedViewImCaches() {
        return this.a.getInteractFeedViewImCaches();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public final IInteractPlayView getInteractPlayView(Context context) {
        return this.a.getInteractPlayView(context);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC1407430mcU getInteractStateMonitor() {
        return this.a.getInteractStateMonitor();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    public final InterfaceC311710C3q getKtvComponentFeedViewManage() {
        return this.a.getKtvComponentFeedViewManage();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC670190QAk getKtvComponentFeedViewService() {
        return this.a.getKtvComponentFeedViewService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IInteractFeedView getKtvRoomView(Context context, boolean z, int i) {
        return this.a.getKtvRoomView(context, z, i);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IInteractFeedView getKtvRoomView(View view, Context context, boolean z, int i) {
        return this.a.getKtvRoomView(view, context, z, i);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final long getLastEnterRoomTime() {
        return this.a.getLastEnterRoomTime();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Bitmap getLastFrame() {
        return this.a.getLastFrame();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final ILiveLifecycle getLifeCycle() {
        return this.a.getLifeCycle();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final ILiveBrowserService getLiveBrowserService() {
        return this.a.getLiveBrowserService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final List<CallAdapter.Factory> getLiveCallAdapters() {
        return this.a.getLiveCallAdapters();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final List<Converter.Factory> getLiveConverters() {
        return this.a.getLiveConverters();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final String getLiveCoreVersion() {
        return this.a.getLiveCoreVersion();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final String getLiveFloatWindowTag() {
        return this.a.getLiveFloatWindowTag();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final String getLiveFloatWindowTypeForLog() {
        return this.a.getLiveFloatWindowTypeForLog();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Pair<Bitmap, String> getLiveGeckoImgSrc(String str) {
        return this.a.getLiveGeckoImgSrc(str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC1640410sgG getLiveGiftPlayControllerManager() {
        return this.a.getLiveGiftPlayControllerManager();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    public final ILiveInnerDependentTaskHelper getLiveInnerDependentTaskHelper() {
        return this.a.getLiveInnerDependentTaskHelper();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    public final InterfaceC283580AxF getLiveInnerIndependentManage() {
        return this.a.getLiveInnerIndependentManage();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final List<Interceptor> getLiveInterceptors() {
        return this.a.getLiveInterceptors();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Fragment getLiveLynxFragment(Context context, String str) {
        return this.a.getLiveLynxFragment(context, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final ILiveMessageBridge getLiveMessageBridge() {
        return this.a.getLiveMessageBridge();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC914390ZnG getLiveMultiTabNewService() {
        return this.a.getLiveMultiTabNewService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC926810a7I getLiveMultiTabService() {
        return this.a.getLiveMultiTabService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC1292360jct getLiveNetConfigService() {
        return this.a.getLiveNetConfigService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final ILiveNetworkPredict getLiveNetworkPredict() {
        return this.a.getLiveNetworkPredict();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final boolean getLiveNotificationSettingEnableShow() {
        return this.a.getLiveNotificationSettingEnableShow();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public final C0B36 getLiveOntologyRecord() {
        return this.a.getLiveOntologyRecord();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    @Deprecated(message = "Deprecated in Java")
    public final InterfaceC1012920cMB getLivePlayController() {
        this.a.getLivePlayController();
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    @Deprecated(message = "Deprecated in Java")
    public final ILivePlayerClientPool getLivePlayerClientPool() {
        return this.a.getLivePlayerClientPool();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final LivePlayerLayoutContext getLivePlayerLayoutContext(LayoutContextCollect layoutContextCollect) {
        return this.a.getLivePlayerLayoutContext(layoutContextCollect);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final ILivePlayerLayoutManager getLivePlayerLayoutManager() {
        return this.a.getLivePlayerLayoutManager();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final ILivePlayerPosition getLivePlayerPosition(IRenderView iRenderView) {
        return this.a.getLivePlayerPosition(iRenderView);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    @Deprecated(message = "Deprecated in Java")
    public final ILivePlayerView getLivePlayerView(Context context) {
        return this.a.getLivePlayerView(context);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final <T> T getLivePluginProperties(String str, T p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.a.getLivePluginProperties(str, p1);
        return p1;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final ILivePreviewKtvComponentWidget getLivePreviewKtvComponentWidget(ViewGroup viewGroup, ISingleBroadcastPreviewKtvComponent iSingleBroadcastPreviewKtvComponent) {
        return this.a.getLivePreviewKtvComponentWidget(viewGroup, iSingleBroadcastPreviewKtvComponent);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    public final InterfaceC904320ZSx getLivePreviewMultiLinkCommonWidget() {
        return this.a.getLivePreviewMultiLinkCommonWidget();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final <T> T getLiveProperties(String str, T p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.a.getLiveProperties(str, p1);
        return p1;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC1407400mcR getLiveRetrofitFacade() {
        return this.a.getLiveRetrofitFacade();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final ILiveRoomPreloadService getLiveRoomPreloadService() {
        return this.a.getLiveRoomPreloadService();
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public final <T> T getLiveSettingValue(String str, T p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        return (T) this.a.getLiveSettingValue(str, p1);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC1407420mcT getLiveStreamMockService() {
        return this.a.getLiveStreamMockService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final ILiveTestService getLiveTestService() {
        return this.a.getLiveTestService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final int getLiveViewKtvRoomFeedResId(boolean z) {
        return this.a.getLiveViewKtvRoomFeedResId(z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final long getLocalPlayProgress(long j) {
        return this.a.getLocalPlayProgress(j);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Class getMessageClass(String str) {
        return this.a.getMessageClass(str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IMessageManager getMessageManager(long j, Context context, String str) {
        return this.a.getMessageManager(j, context, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final String getMultiProcessShareData() {
        return this.a.getMultiProcessShareData();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IMultiScenePreviewStatistics getMultiScenePreviewStatistics(long j) {
        return this.a.getMultiScenePreviewStatistics(j);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final int getNotificationIconResId(long j) {
        return this.a.getNotificationIconResId(j);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    public final long getNotificationOppositeValue(long j) {
        return this.a.getNotificationOppositeValue(j);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Object getOriginSettingValue(String str) {
        return this.a.getOriginSettingValue(str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IPerformanceManager getPerformanceManager() {
        return this.a.getPerformanceManager();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IMessageManager getPersonalPageMessageManager(long j, Context context, Map<String, String> map) {
        return this.a.getPersonalPageMessageManager(j, context, map);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC1092620eQj getPreviewBarrageService() {
        return this.a.getPreviewBarrageService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final IPreviewSeiService getPreviewSeiService() {
        return this.a.getPreviewSeiService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC1407510mcc getPreviewTraceMonitor() {
        return this.a.getPreviewTraceMonitor();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IMessageManager getPrivateLetterMessageManager(long j, Context context, Map<String, String> map) {
        return this.a.getPrivateLetterMessageManager(j, context, map);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final ILiveQrCodeShareHelper getQrCodeShareHelper(int i) {
        return this.a.getQrCodeShareHelper(i);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final long getReplayCacheSize() {
        return this.a.getReplayCacheSize();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC2266921DhP getReplayPlayService() {
        return this.a.getReplayPlayService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IReplayExternalVideoService getReplayVideoPlayerService() {
        return this.a.getReplayVideoPlayerService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC1407370mcO getSTIService() {
        return this.a.getSTIService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IMessageManager getSearchMessageManager(long j, Context context, Map<String, String> map) {
        return this.a.getSearchMessageManager(j, context, map);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IMessageManager getSearchPreviewMessageManager(long j, Context context, Map<String, String> map) {
        return this.a.getSearchPreviewMessageManager(j, context, map);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    public final Pair<Integer, Integer> getSeiVersionAndUILayoutForMultiLink(int i, int i2) {
        return this.a.getSeiVersionAndUILayoutForMultiLink(i, i2);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Long getSensitiveClearAssetSize() {
        return this.a.getSensitiveClearAssetSize();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Observable<Long> getServerPlayProgress(long j) {
        return this.a.getServerPlayProgress(j);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC278940Apl getStartLiveRoomIntercepter() {
        return this.a.getStartLiveRoomIntercepter();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC278940Apl getStartLiveRoomIntercepter(Context context) {
        return this.a.getStartLiveRoomIntercepter(context);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final C0ZTJ getStrategyOuterService() {
        return this.a.getStrategyOuterService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final long getUpdatePreviewSelectedTime() {
        return this.a.getUpdatePreviewSelectedTime();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final int getUserConsumeLevel() {
        return this.a.getUserConsumeLevel();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC890390Ype getUserSearchService() {
        return this.a.getUserSearchService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IVSVideoService getVSVideoService() {
        return this.a.getVSVideoService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IVideoFloatManager getVideoFloatManager() {
        return this.a.getVideoFloatManager();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Set<String> getWatchedRoomIds() {
        return this.a.getWatchedRoomIds();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final String getWebOriginSchema(Intent intent) {
        return this.a.getWebOriginSchema(intent);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final IWidgetLiveService getWidgetLiveService() {
        return this.a.getWidgetLiveService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC2267101Dhh getXTabRoomCacheService() {
        return this.a.getXTabRoomCacheService();
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public final boolean handleSchema(Context context, Uri uri) {
        return this.a.handleSchema(context, uri);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean handleSchemaWithCallback(Context context, Uri uri, DialogInterface.OnDismissListener onDismissListener) {
        return this.a.handleSchemaWithCallback(context, uri, onDismissListener);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean handleSchemaWithHostFallback(Context context, String str) {
        return this.a.handleSchemaWithHostFallback(context, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void handleShowGamePromoteRankSetting(Context context, int i, String str, Boolean bool, InterfaceC1407190mc6 interfaceC1407190mc6) {
        this.a.handleShowGamePromoteRankSetting(context, i, str, bool, interfaceC1407190mc6);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void handleShowLinkDistributionSetting(Context context, int i, String str, Boolean bool, InterfaceC310590Bzi interfaceC310590Bzi) {
        this.a.handleShowLinkDistributionSetting(context, i, str, bool, interfaceC310590Bzi);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Boolean hasLivePlayingMute() {
        return this.a.hasLivePlayingMute();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void hideLiveOperationArea() {
        this.a.hideLiveOperationArea();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void hotLiveEnterRoom(Map<String, String> map) {
        this.a.hotLiveEnterRoom(map);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void initBroadcast() {
        this.a.initBroadcast();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Context initContext(Context context) {
        return this.a.initContext(context);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void initGiftResourceCache() {
        this.a.initGiftResourceCache();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void initGiftResourceManager(Context context) {
        this.a.initGiftResourceManager(context);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void initWidgetDefaultPriority(Context p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.a.initWidgetDefaultPriority(p0);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void injectProtoDecoders(Map<Class, IProtoDecoder> map) {
        this.a.injectProtoDecoders(map);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void injectRoomControllerProvider(ILiveRoomControllerProvider iLiveRoomControllerProvider) {
        this.a.injectRoomControllerProvider(iLiveRoomControllerProvider);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean isAllowF2PopWindow() {
        return this.a.isAllowF2PopWindow();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean isAudienceLinkEngineOn() {
        return this.a.isAudienceLinkEngineOn();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Boolean isCurrentLivePlayerMute() {
        return this.a.isCurrentLivePlayerMute();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean isEnteringLinkmicFloatWindowSameRoom(long j) {
        return this.a.isEnteringLinkmicFloatWindowSameRoom(j);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean isFaceLiveSdkActivity(Activity p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return this.a.isFaceLiveSdkActivity(p0);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean isFoldScreen() {
        return this.a.isFoldScreen();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean isFromLiveForPreviewOrVideoHead(boolean z, boolean z2, long j) {
        return this.a.isFromLiveForPreviewOrVideoHead(z, z2, j);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean isInShop() {
        return this.a.isInShop();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean isLayoutSei(String str) {
        return this.a.isLayoutSei(str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean isLiveScene() {
        return this.a.isLiveScene();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean isLiveShakeEnable() {
        return this.a.isLiveShakeEnable();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean isLiveShareWithImExtra() {
        return this.a.isLiveShareWithImExtra();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean isLiveTalkRoomFloatWindowShowing() {
        return this.a.isLiveTalkRoomFloatWindowShowing();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean isMergeVSMediaRoom(IRoom iRoom) {
        return this.a.isMergeVSMediaRoom(iRoom);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean isNeedShowVSCacheEntrance() {
        return this.a.isNeedShowVSCacheEntrance();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean isPbRequestEnabled(Request request) {
        return this.a.isPbRequestEnabled(request);
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public final boolean isRecording() {
        return this.a.isRecording();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    public final boolean isSupportedCommonInteractFeedView(int i, int i2) {
        return this.a.isSupportedCommonInteractFeedView(i, i2);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void joinLiveMatrix(String str, InterfaceC1407300mcH interfaceC1407300mcH) {
        this.a.joinLiveMatrix(str, interfaceC1407300mcH);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void launchMatchShareByRoomId(Context context, String str, int i, String str2, String str3, String str4, boolean z) {
        this.a.launchMatchShareByRoomId(context, str, i, str2, str3, str4, z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void launchMatchTicketShare(Activity activity, Boolean bool, String str, String str2, String str3) {
        this.a.launchMatchTicketShare(activity, bool, str, str2, str3);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final <T> T liveAdService(Class<T> cls) {
        return (T) this.a.liveAdService(cls);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC1407490mca liveFeedEvent() {
        return this.a.liveFeedEvent();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void liveGeckoRegister() {
        this.a.liveGeckoRegister();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final <T> T liveLocalLifeService(Class<T> cls) {
        return (T) this.a.liveLocalLifeService(cls);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC1407500mcb liveLogger() {
        return this.a.liveLogger();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final <T> T liveMiniAppService(Class<T> cls) {
        return (T) this.a.liveMiniAppService(cls);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final ILiveMiscService liveMiscService() {
        return this.a.liveMiscService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public final ILivePlayerService livePlayerService() {
        return this.a.livePlayerService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void liveRoomReport(Context context, Bundle bundle) {
        this.a.liveRoomReport(context, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void liveVerifyMonitor(String str, JSONObject jSONObject) {
        this.a.liveVerifyMonitor(str, jSONObject);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void logNotificationShow(long j, String str, String str2) {
        this.a.logNotificationShow(j, str, str2);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void matchRoomOnDismissDialog(String str) {
        this.a.matchRoomOnDismissDialog(str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void matchRoomOnShowDialog(String str, Dialog dialog, int i) {
        this.a.matchRoomOnShowDialog(str, dialog, i);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void matchRoomOnShowDialog(String str, DialogFragment dialogFragment, int i) {
        this.a.matchRoomOnShowDialog(str, dialogFragment, i);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void muteLivePlayer() {
        this.a.muteLivePlayer();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    public final void notificationSettingModify(Context context, String str, long j, String str2, InterfaceC944200aZL interfaceC944200aZL, boolean z) {
        this.a.notificationSettingModify(context, str, j, str2, interfaceC944200aZL, z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void notifyCommodityNoFilterStatus(boolean z, boolean z2, ICommodityNoFilterUploadCallBack iCommodityNoFilterUploadCallBack) {
        this.a.notifyCommodityNoFilterStatus(z, z2, iCommodityNoFilterUploadCallBack);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void notifyIMFansManagePageDestory() {
        this.a.notifyIMFansManagePageDestory();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void notifyPreviewOrVideoHeadSelected(boolean z, long j) {
        this.a.notifyPreviewOrVideoHeadSelected(z, j);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void observePlayerEventHub(IRoomEventHub iRoomEventHub, LifecycleOwner lifecycleOwner, String str) {
        this.a.observePlayerEventHub(iRoomEventHub, lifecycleOwner, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void onLocaleChanged(Locale locale) {
        this.a.onLocaleChanged(locale);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void onOffsetChanged(float f, int i, long j) {
        this.a.onOffsetChanged(f, i, j);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void openCashVerify(Context context) {
        this.a.openCashVerify(context);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean openExternalUrl(Context context, String str, Uri uri) {
        return this.a.openExternalUrl(context, str, uri);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void openGameCPPlayerRankInstruction(Context context) {
        this.a.openGameCPPlayerRankInstruction(context);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Fragment openLiveDrawer(Activity activity, Bundle bundle, boolean z) {
        return this.a.openLiveDrawer(activity, bundle, z);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public final void openLiveFeedActivity(Context p0, HashMap<String, String> p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.a.openLiveFeedActivity(p0, p1);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void openLiveForenoticeDetailDialog(Context p0, InterfaceC1445490nbs interfaceC1445490nbs, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.a.openLiveForenoticeDetailDialog(p0, interfaceC1445490nbs, i);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void openLiveForenoticeDetailDialog(Context p0, InterfaceC1445490nbs interfaceC1445490nbs, int i, String str) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.a.openLiveForenoticeDetailDialog(p0, interfaceC1445490nbs, i, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void openLiveForenoticeDialog(Context p0, InterfaceC1445490nbs interfaceC1445490nbs) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.a.openLiveForenoticeDialog(p0, interfaceC1445490nbs);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public final boolean openLiveRecord() {
        return this.a.openLiveRecord();
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public final boolean openLiveRecordByJSB(JSONObject jSONObject) {
        return this.a.openLiveRecordByJSB(jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public final boolean openLiveRecordBySchema(String str) {
        return this.a.openLiveRecordBySchema(str);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public final boolean openLiveRecordBySchema(String str, Activity activity) {
        return this.a.openLiveRecordBySchema(str, activity);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void openRealNameAuth(Activity activity, String str, String str2, String str3, String str4, String str5, String str6, ILiveRealNameCallback iLiveRealNameCallback) {
        this.a.openRealNameAuth(activity, str, str2, str3, str4, str5, str6, iLiveRealNameCallback);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void openShareDialog(Context context, Activity p1, DataCenter dataCenter, Room p3, C07RV c07rv) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p3, "p3");
        this.a.openShareDialog(context, p1, dataCenter, p3, c07rv);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void openWallet(Context context, String str) {
        this.a.openWallet(context, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Spannable parseEmoji(Spannable spannable, int i) {
        return this.a.parseEmoji(spannable, i);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Spannable parseEmojiV2(SpannableString spannableString, int i) {
        return this.a.parseEmojiV2(spannableString, i);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final <T> T parseLiveStatusPushEvent(byte[] bArr, Class<T> cls) {
        return (T) this.a.parseLiveStatusPushEvent(bArr, cls);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    public final ParseSeiData parseSeiDataBySei(String str) {
        return this.a.parseSeiDataBySei(str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void pauseLivePlayController() {
        this.a.pauseLivePlayController();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    public final void postDialogSuccess(boolean z) {
        this.a.postDialogSuccess(z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void postReportReason(long j, long j2, long j3, String str) {
        this.a.postReportReason(j, j2, j3, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean preCreateSurface(Context context, long j, Bundle bundle) {
        return this.a.preCreateSurface(context, j, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void preInflateGiftPanelView(Context p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.a.preInflateGiftPanelView(p0, i);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void preInflateLiveView(Context p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.a.preInflateLiveView(p0, i);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void preInflateVSView(Context p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.a.preInflateVSView(p0, i);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void preInflateVSViewAtOnce(Context p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.a.preInflateVSViewAtOnce(p0, i);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void preInflateVerticalView(Context p0, int i, int i2, Set<String> set, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.a.preInflateVerticalView(p0, i, i2, set, z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void preInitStartLiveData(Long l, String... strArr) {
        this.a.preInitStartLiveData(l, strArr);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void preInitStartLiveData(String... strArr) {
        this.a.preInitStartLiveData(strArr);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void preInitStartLiveDataWithBundle(Bundle bundle, Long l, String... strArr) {
        this.a.preInitStartLiveDataWithBundle(bundle, l, strArr);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void preInitStartLiveOnComponentCreate(Long l, String... strArr) {
        this.a.preInitStartLiveOnComponentCreate(l, strArr);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void preOperateNoFilterStatus(boolean z, Bundle p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.a.preOperateNoFilterStatus(z, p1);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean prePullStream(long j, Bundle bundle) {
        return this.a.prePullStream(j, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void preRequestReplayBySchema(String str, boolean z) {
        this.a.preRequestReplayBySchema(str, z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void preRequestVideoBySchema(String str, boolean z) {
        this.a.preRequestVideoBySchema(str, z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void prefetch(String str) {
        this.a.prefetch(str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final C1407900mdF preload(String str, String str2) {
        return this.a.preload(str, str2);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void prepareReplayBackground(long j, ImageModel imageModel) {
        this.a.prepareReplayBackground(j, imageModel);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean prepareReplayPlayer(String str, Context context, Bundle bundle) {
        return this.a.prepareReplayPlayer(str, context, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void prepareVideoBackground(long j, ImageModel imageModel) {
        this.a.prepareVideoBackground(j, imageModel);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean prepareVideoPlayer(String str, Context context, Bundle bundle) {
        return this.a.prepareVideoPlayer(str, context, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void processPicoRoom(Room room, Context context) {
        this.a.processPicoRoom(room, context);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final List<Object> provideLynxLiveBehaviors() {
        return this.a.provideLynxLiveBehaviors();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean proxyLiveJsb(Context context, String str, JSONObject jSONObject, InterfaceC1410430mhK interfaceC1410430mhK) {
        return this.a.proxyLiveJsb(context, str, jSONObject, interfaceC1410430mhK);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Single<Long> queryLivePushStatus(HashMap<String, String> map) {
        return this.a.queryLivePushStatus(map);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Single<Long> queryRoomId(String str, String str2) {
        return this.a.queryRoomId(str, str2);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final JSONObject readGeckoFile(String str, String str2, String str3) {
        return this.a.readGeckoFile(str, str2, str3);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final long readGeckoFileVersion(String str, String str2, String str3) {
        return this.a.readGeckoFileVersion(str, str2, str3);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final JSONObject readGeckoFromChannel(String str, String str2, String str3) {
        return this.a.readGeckoFromChannel(str, str2, str3);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void recordEnterStart(String str) {
        this.a.recordEnterStart(str);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public final void refreshLoginState() {
        this.a.refreshLoginState();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void registerGeckoAk() {
        this.a.registerGeckoAk();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void registerPrepareListener(Long l, InterfaceC1407390mcQ interfaceC1407390mcQ) {
        this.a.registerPrepareListener(l, interfaceC1407390mcQ);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void registerReplayPrepareListener(Long l, C073F c073f) {
        this.a.registerReplayPrepareListener(l, c073f);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    public final void registerUgDialog(InterfaceC1407340mcL interfaceC1407340mcL) {
        this.a.registerUgDialog(interfaceC1407340mcL);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void releaseAllPreparedReplayPlayer(Context context) {
        this.a.releaseAllPreparedReplayPlayer(context);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void releaseAllPreparedVideoPlayer(Context context) {
        this.a.releaseAllPreparedVideoPlayer(context);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void relevantLiveEnterDrawerFeed(Context context, String p1, String p2, Bundle bundle) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        this.a.relevantLiveEnterDrawerFeed(context, p1, p2, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public final void removeRecordStatsChangeListener(AnonymousClass0681 anonymousClass0681) {
        this.a.removeRecordStatsChangeListener(anonymousClass0681);
    }

    @Override // com.ss.android.ugc.aweme.live.ILive
    public final void reportAwemeStats(Map<String, String> map) {
        this.a.reportAwemeStats(map);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void requestLLPanelIfWatchLater(long j, CompositeDisposable compositeDisposable, String str, Function1<? super List<C07N2>, Unit> function1) {
        this.a.requestLLPanelIfWatchLater(j, compositeDisposable, str, function1);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void requestLiveAddWatchLater(long j, String str, CompositeDisposable compositeDisposable, String str2, Function1<? super C07L9, Unit> function1) {
        this.a.requestLiveAddWatchLater(j, str, compositeDisposable, str2, function1);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void requestLiveCancelWatchLater(long j, String str, CompositeDisposable compositeDisposable, String str2, Function1<? super C07L9, Unit> function1) {
        this.a.requestLiveCancelWatchLater(j, str, compositeDisposable, str2, function1);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void resumeLivePlayController() {
        this.a.resumeLivePlayController();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final ILiveRoomService roomService() {
        return this.a.roomService();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void saveFirstShowProgressToLocal(long j, long j2, boolean z) {
        this.a.saveFirstShowProgressToLocal(j, j2, z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final <T> void saveLivePluginProperties(String str, T t2) {
        this.a.saveLivePluginProperties(str, t2);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void saveProgressToLocal(long j, long j2) {
        this.a.saveProgressToLocal(j, j2);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void saveProgressToServer(long j, long j2) {
        this.a.saveProgressToServer(j, j2);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void sendGift(String str, boolean z) {
        this.a.sendGift(str, z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void sendLog(String str, Map<String, String> map, Object... objArr) {
        this.a.sendLog(str, map, objArr);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void sendMessage(AbsLiveMessage p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.a.sendMessage(p0);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void sendMessage(boolean z) {
        this.a.sendMessage(z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void sentLoginSuccessEvent() {
        this.a.sentLoginSuccessEvent();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void setAutoUnmute(boolean z) {
        this.a.setAutoUnmute(z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void setGamePromoteRankSetting(String str, int i, InterfaceC1407190mc6 interfaceC1407190mc6) {
        this.a.setGamePromoteRankSetting(str, i, interfaceC1407190mc6);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void setGyroInitialStatus(int i) {
        this.a.setGyroInitialStatus(i);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void setIsOnNeedMuteAudioFullPage(boolean z) {
        this.a.setIsOnNeedMuteAudioFullPage(z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void setLiveNotificationLogParams(HashMap<String, String> map) {
        this.a.setLiveNotificationLogParams(map);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final void setOnNeedMuteAudioFullPage(boolean z) {
        this.a.setOnNeedMuteAudioFullPage(z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void setPbAdapterConfig() {
        this.a.setPbAdapterConfig();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void setRoomCache(Room room) {
        this.a.setRoomCache(room);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean shouldLivePushPreload(String str, String str2, String str3) {
        return this.a.shouldLivePushPreload(str, str2, str3);
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public final boolean shouldUseNewLivePlayerLayout() {
        return this.a.shouldUseNewLivePlayerLayout();
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public final boolean shouldUsePkFeedViewFix() {
        return this.a.shouldUsePkFeedViewFix();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void showDefaultNotificationSettingDialog(Context context, String str) {
        this.a.showDefaultNotificationSettingDialog(context, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void showLiveOperationArea() {
        this.a.showLiveOperationArea();
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public final void showLivePrivilegeManagerDialog(Context context) {
        this.a.showLivePrivilegeManagerDialog(context);
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    public final void showLiveProfileManagerDialog(Context context) {
        this.a.showLiveProfileManagerDialog(context);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void showNotificationSettingBottomDialog(Context context, long j, String str, String str2, InterfaceC944200aZL interfaceC944200aZL) {
        this.a.showNotificationSettingBottomDialog(context, j, str, str2, interfaceC944200aZL);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final DialogFragment showRechargeDialogExternal(Context context, Bundle bundle, InterfaceC21151517jC interfaceC21151517jC) {
        return this.a.showRechargeDialogExternal(context, bundle, interfaceC21151517jC);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void slideToExitRoom() {
        this.a.slideToExitRoom();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final boolean startAiPredict(String str, JSONObject jSONObject, InterfaceC910970Zhk interfaceC910970Zhk) {
        return this.a.startAiPredict(str, jSONObject, interfaceC910970Zhk);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void startLiveBrowser(String str, Bundle bundle, Context context) {
        this.a.startLiveBrowser(str, bundle, context);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final InterfaceC639530Ow0 startLiveManager() {
        return this.a.startLiveManager();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void startPreviewCardConditionMonitor(FragmentActivity fragmentActivity, Map<String, String> map) {
        this.a.startPreviewCardConditionMonitor(fragmentActivity, map);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void startPreviewExitGuideConditionMonitor(FragmentActivity fragmentActivity, Map<String, String> map) {
        this.a.startPreviewExitGuideConditionMonitor(fragmentActivity, map);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void stopAndRecycleRoomPlayer(String str) {
        this.a.stopAndRecycleRoomPlayer(str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void syncAssetsList() {
        this.a.syncAssetsList();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void syncGiftList() {
        this.a.syncGiftList();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void tryGetReplayRoom(long j, long j2, String str, IEnterReplayCallback iEnterReplayCallback) {
        this.a.tryGetReplayRoom(j, j2, str, iEnterReplayCallback);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void tryPreloadMultiLinkResource() {
        this.a.tryPreloadMultiLinkResource();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void unMuteLivePlayer() {
        this.a.unMuteLivePlayer();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    public final void unRegisterUgDialog(InterfaceC1407340mcL interfaceC1407340mcL) {
        this.a.unRegisterUgDialog(interfaceC1407340mcL);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void unregisterPreRequestListener(Long l) {
        this.a.unregisterPreRequestListener(l);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void unregisterReplayPreRequestListener(Long l) {
        this.a.unregisterReplayPreRequestListener(l);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void updateBroadcastRoomHashTag(C1445430nbm c1445430nbm, InterfaceC926660a73 interfaceC926660a73) {
        this.a.updateBroadcastRoomHashTag(c1445430nbm, interfaceC926660a73);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void updateDynamicStrategyInfo() {
        this.a.updateDynamicStrategyInfo();
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void verify(Activity activity, String str, Bundle bundle, InterfaceC1236290iAS interfaceC1236290iAS, boolean z) {
        this.a.verify(activity, str, bundle, interfaceC1236290iAS, z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final Single<Map<String, Boolean>> verifyWithDrawCertification(Activity activity, String str, List<String> list) {
        return this.a.verifyWithDrawCertification(activity, str, list);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final void walletIntercept(Activity activity, int i, String str, InterfaceC1416190mqc interfaceC1416190mqc, String str2, String str3, boolean z) {
        this.a.walletIntercept(activity, i, str, null, str2, str3, z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService
    public final String warmUpRoomPlayer(long j, Bundle bundle, Context context) {
        return this.a.warmUpRoomPlayer(j, bundle, context);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ void clearGiftMarkResource() {
        ILiveServiceForSaas$CC.$default$clearGiftMarkResource(this);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ void dismissLiveWindow() {
        ILiveServiceForSaas$CC.$default$dismissLiveWindow(this);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ void dismissLiveWindowAndStop() {
        ILiveServiceForSaas$CC.$default$dismissLiveWindowAndStop(this);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ void initECFloatWindowService() {
        ILiveServiceForSaas$CC.$default$initECFloatWindowService(this);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ IAuthRoutine authRoutine() {
        return ILiveServiceForSaas$CC.$default$authRoutine(this);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ IGameCpService gameCpService() {
        ILiveServiceForSaas$CC.$default$gameCpService(this);
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ IAuthLogHelper getAuthLogHelper() {
        ILiveServiceForSaas$CC.$default$getAuthLogHelper(this);
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ AbstractBinderC1450780nkP getBgBroadcastService() {
        return ILiveServiceForSaas$CC.$default$getBgBroadcastService(this);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ IBroadcastMiniAppService getBroadcastMiniappService() {
        ILiveServiceForSaas$CC.$default$getBroadcastMiniappService(this);
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ ICustomizeTool getCustomizeTool() {
        return ILiveServiceForSaas$CC.$default$getCustomizeTool(this);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ IDislikeRepository getDislikeRepository() {
        return ILiveServiceForSaas$CC.$default$getDislikeRepository(this);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ IOpenFeedRepository getFeedRepository() {
        return ILiveServiceForSaas$CC.$default$getFeedRepository(this);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ ILiveHybridMonitor getLiveHybridMonitor() {
        ILiveServiceForSaas$CC.$default$getLiveHybridMonitor(this);
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ ILiveHybridTool getLiveHybridTool() {
        ILiveServiceForSaas$CC.$default$getLiveHybridTool(this);
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ ILivePlayerFunctionHandler getLivePlayerFunctionHandler() {
        ILiveServiceForSaas$CC.$default$getLivePlayerFunctionHandler(this);
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ InterfaceC1407470mcY getLiveProvider() {
        ILiveServiceForSaas$CC.$default$getLiveProvider(this);
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ InterfaceC1407440mcV getLivePush() {
        ILiveServiceForSaas$CC.$default$getLivePush(this);
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ IRecordStub getLiveRecordStub() {
        return ILiveServiceForSaas$CC.$default$getLiveRecordStub(this);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ ILiveStateChecker getLiveStateChecker() {
        ILiveServiceForSaas$CC.$default$getLiveStateChecker(this);
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ ILiveStateService getLiveStateService() {
        return ILiveServiceForSaas$CC.$default$getLiveStateService(this);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ IOpenLiveListFactory getOpenLiveListFactory() {
        ILiveServiceForSaas$CC.$default$getOpenLiveListFactory(this);
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ InterfaceC1407460mcX getOuterLiveRoomService() {
        ILiveServiceForSaas$CC.$default$getOuterLiveRoomService(this);
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ InterfaceC1407350mcM getRecommendController() {
        ILiveServiceForSaas$CC.$default$getRecommendController(this);
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ IUserRealtimeSignalFeature getUserRealtimeSignalFeature() {
        return ILiveServiceForSaas$CC.$default$getUserRealtimeSignalFeature(this);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ void initFileProvider(String str) {
        ILiveServiceForSaas$CC.$default$initFileProvider(this, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ void setEventListener(InterfaceC1407780md3 interfaceC1407780md3) {
        ILiveServiceForSaas$CC.$default$setEventListener(this, interfaceC1407780md3);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ void updateAppSettings(JSONObject jSONObject) {
        ILiveServiceForSaas$CC.$default$updateAppSettings(this, jSONObject);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ View createLiveEntranceView(Context context) {
        return ILiveServiceForSaas$CC.$default$createLiveEntranceView(this, context);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ InterfaceC1407380mcP createLiveVerticalViewPager(Context context) {
        ILiveServiceForSaas$CC.$default$createLiveVerticalViewPager(this, context);
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ InterfaceC1416290mqm createSimpleBrowserFragment(Bundle bundle) {
        return ILiveServiceForSaas$CC.$default$createSimpleBrowserFragment(this, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ long getAuthToastTimeWithId(String str) {
        return ILiveServiceForSaas$CC.$default$getAuthToastTimeWithId(this, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ boolean isDigHoleDevice(Context context) {
        return ILiveServiceForSaas$CC.$default$isDigHoleDevice(this, context);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ ILivePreviewCoverView makePreviewCoverView(Context context) {
        ILiveServiceForSaas$CC.$default$makePreviewCoverView(this, context);
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ void showLiveWindow(Activity activity, JSONObject jSONObject) {
        ILiveServiceForSaas$CC.$default$showLiveWindow(this, activity, jSONObject);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ void updateSetting(HostSettingKey hostSettingKey, Object obj) {
        ILiveServiceForSaas$CC.$default$updateSetting(this, hostSettingKey, obj);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ ILivePreviewFragment getLivePreviewFragment(Context context, LiveMetricsParams liveMetricsParams) {
        ILiveServiceForSaas$CC.$default$getLivePreviewFragment(this, context, null);
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ IInteractFeedViewManager getPreviewInteractFeedViewManager(ViewGroup viewGroup, int i) {
        return ILiveServiceForSaas$CC.$default$getPreviewInteractFeedViewManager(this, viewGroup, i);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ ILivePurePreviewView makePurePreviewView(Context context, LiveMetricsParams liveMetricsParams) {
        ILiveServiceForSaas$CC.$default$makePurePreviewView(this, context, null);
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ ILivePreviewCoverView makePreviewCoverView(Context context, LiveMetricsParams liveMetricsParams) {
        ILiveServiceForSaas$CC.$default$makePreviewCoverView(this, context, null);
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ void asyncCheckRoomStatus(long j, String str, InterfaceC278990Apq interfaceC278990Apq) {
        ILiveServiceForSaas$CC.$default$asyncCheckRoomStatus(this, j, str, interfaceC278990Apq);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ void enterLiveForTask(InterfaceC278990Apq interfaceC278990Apq, CoinTaskStatus coinTaskStatus, Map map) {
        ILiveServiceForSaas$CC.$default$enterLiveForTask(this, interfaceC278990Apq, coinTaskStatus, map);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ void createPreviewContainerFragment(Context context, Bundle bundle, InterfaceC1448000nfv interfaceC1448000nfv) {
        ILiveServiceForSaas$CC.$default$createPreviewContainerFragment(this, context, bundle, null);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ void createStartLiveFragment(Context context, Bundle bundle, InterfaceC1448010nfw interfaceC1448010nfw) {
        ILiveServiceForSaas$CC.$default$createStartLiveFragment(this, context, bundle, null);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle) {
        return ILiveServiceForSaas$CC.$default$getHybridCard(this, context, uri, commonLifecycle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ String getOutFlowFeedUrl(String str, String str2, FeedType feedType) {
        return ILiveServiceForSaas$CC.$default$getOutFlowFeedUrl(this, str, str2, feedType);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ boolean handleSchemaFromHost(Context context, Uri uri, boolean z) {
        return ILiveServiceForSaas$CC.$default$handleSchemaFromHost(this, context, uri, z);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ ILivePreviewCoverView makePreviewCoverView(Context context, LiveMetricsParams liveMetricsParams, Bundle bundle) {
        ILiveServiceForSaas$CC.$default$makePreviewCoverView(this, context, null, bundle);
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ void openAnchorCenter(FragmentActivity fragmentActivity, String str, ILiveAnchorCenter iLiveAnchorCenter) {
        ILiveServiceForSaas$CC.$default$openAnchorCenter(this, fragmentActivity, str, null);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveService, com.ss.android.ugc.aweme.live.ILive
    public final /* bridge */ /* synthetic */ HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle) {
        return ILiveServiceForSaas$CC.$default$getHybridCard(this, context, uri, commonLifecycle, bundle);
    }
}
