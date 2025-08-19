package X;

import android.content.Context;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.bridge.method.abs.GetDownloadGiftAssetsResultModel;
import com.bytedance.android.anya.BaseMVIViewModel;
import com.bytedance.android.debug.DebugAssetsManager;
import com.bytedance.android.format.revenue.scope.FormatRevenueInstanceScope;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.asr.aio.ASRManagerService;
import com.bytedance.android.livesdk.gift.biggift.BigGiftPluginManager;
import com.bytedance.android.livesdk.gift.biggift.viewModel.BigGiftViewModel;
import com.bytedance.android.livesdk.gift.fastgift.ToolbarFastGiftBehavior;
import com.bytedance.android.livesdk.gift.grouplive.component.GroupComponentDataStore;
import com.bytedance.android.livesdk.gift.grouplive.component.GroupComponentFacade;
import com.bytedance.android.livesdk.gift.grouplive.component.GroupComponentScope;
import com.bytedance.android.livesdk.gift.grouplive.component.GroupScope;
import com.bytedance.android.livesdk.gift.grouplive.component.repo.GroupComponentRepo;
import com.bytedance.android.livesdk.gift.grouplive.component.service.GroupCardCreateService;
import com.bytedance.android.livesdk.gift.grouplive.component.viewmodel.GroupComponentViewModel;
import com.bytedance.android.livesdk.gift.platform.business.anchor.AnchorTrayPostEffectService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datalayer.GiftMVIMarketingUseCase;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datalayer.GiftMVISeriesUseCase;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftCardDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDefaultLocationInfoDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftExpansionControlsDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftGroupCardDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftListSortDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftMVICarnivalDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftOperationDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftPanelAssetDownloadDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftScrollDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftSearchDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftTabDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftTopPanelDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftTopicDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper.CarnivalEventTracker;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.ReceiverViewScope;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.TopViewScope;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPanelViewPreloadService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListCacheRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftMostlyUsedRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.monitor.GiftExtraInterfaceMonitor;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GroupLiveReceiverService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.rpc_service.GiftActivityProgressDataUseCase;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.rpc_service.GiftGroupCardDataUseCase;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.rpc_service.GiftReceiverDataUseCase;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.rpc_service.GiftTabDataUseCase;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.rpc_service.PrivilegeDataUseCase;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIDSNoticeViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIDetailViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIDynamicPanelViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIListViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIMinorsNoticeViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIOnlineReceiverViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIReceiverViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIRechargeViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVISearchViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITabViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITopExchangeViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITopPanelViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITopViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVITopicViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIUserInfoViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftMVIVerticalListViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftPanelViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GIftMVIActivityViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftGroupViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIBannerViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIBuffCardContainerViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIBuffCardViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVICarnivalTopViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVICarouselViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVICollectionViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVICustomTopViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIDIYCardContainerViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIDIYTopViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIEmptyTopViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIGroupCardViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIGroupViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVILynxTouchViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVISeriesViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVITopDetailViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMarketingViewModel;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetsCleanService;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.livesdk.gift.platform.business.effect.atmosphere.AtmosphereDataStore;
import com.bytedance.android.livesdk.gift.platform.business.effect.atmosphere.AtmosphereFacade;
import com.bytedance.android.livesdk.gift.platform.business.effect.delete.GiftRoomCleanCacheService;
import com.bytedance.android.livesdk.gift.platform.business.effect.service.EffectStatisticsService;
import com.bytedance.android.livesdk.gift.platform.business.giftwall.GiftWallPreRequestManager;
import com.bytedance.android.livesdk.gift.platform.business.pkTray.CrossRoomTrayDataStore;
import com.bytedance.android.livesdk.gift.platform.business.pkTray.CrossRoomTrayScope;
import com.bytedance.android.livesdk.gift.platform.business.toolbar.ToolbarGiftBehavior;
import com.bytedance.android.livesdk.gift.platform.business.tray2.manager.GiftTrayDataStore;
import com.bytedance.android.livesdk.gift.platform.core.GiftServiceKt;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListFilterService;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListPanelRepository;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListRepository;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.RevenueImageUrlService;
import com.bytedance.android.livesdk.gift.platform.core.interceptor.AssetsInterceptorNew;
import com.bytedance.android.livesdk.gift.platform.core.interceptor.GiftInterceptorNew;
import com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.UgcGiftDialogViewModel;
import com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.UgcGiftPoolViewModel;
import com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.UgcPoolPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.UgcSalePanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsDeleteGlobalService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.CarnivalMessageService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.DialogAfterSendService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.FePageAfterSendService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftClientAIIntegratedService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftConfirmService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftDataStorageService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftEventService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftInRoomService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftListPagingService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftListPreLoadService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftLogService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftMostlyUsedDataStore;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftPanelMetrics;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftPanelMonitorService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftRoomEffectSwitchService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftScopeProviderService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.InteractEffectService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.PropListService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.SendGiftRelationService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.SendGiftService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.TopAssetMsgService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.sort.GiftSEISortService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.sort.GiftStickerSortService;
import com.bytedance.android.livesdk.gift.platform.core.ui.configuration.repo.GiftEffectRepo;
import com.bytedance.android.livesdk.gift.platform.format.FormatGiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.format.panel.statemachine.FormatGiftListViewModel;
import com.bytedance.android.livesdk.gift.platform.format.panel.statemachine.FormatGiftReceiverViewModel;
import com.bytedance.android.livesdk.gift.platform.format.panel.statemachine.FormatGiftTabViewModel;
import com.bytedance.android.livesdk.gift.platform.format.service.FormatGiftListService;
import com.bytedance.android.livesdk.gift.platform.format.service.FormatSendGiftService;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0svx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650140svx implements ModuleManifest, ServiceFactory {
    public static final C1650140svx LIZIZ = new C1650140svx();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(GiftListPanelRepository.class, Collections.singleton(InterfaceC1643670slW.class), this, 0), new ServiceDescriptor(AssetsInterceptorNew.class, SetsKt__SetsKt.emptySet(), this, 1), new ServiceDescriptor(C1650520swZ.class, Collections.singleton(InterfaceC1650900sxB.class), this, 2), new ServiceDescriptor(GiftListPagingService.class, SetsKt__SetsKt.emptySet(), this, 3), new ServiceDescriptor(C1641850sia.class, SetsKt__SetsKt.emptySet(), this, 4), new ServiceDescriptor(GiftScopeProviderService.class, SetsKt__SetsKt.emptySet(), this, 5), new ServiceDescriptor(DebugAssetsManager.class, Collections.singleton(InterfaceC21236817wx.class), this, 6), new ServiceDescriptor(C929930aCK.class, Collections.singleton(IBackendHandler.class), this, 7), new ServiceDescriptor(C1650360swJ.class, Collections.singleton(InterfaceC1650890sxA.class), this, 8), new ServiceDescriptor(C1483680obT.class, Collections.singleton(InterfaceC1424960n4l.class), this, 9), new ServiceDescriptor(C1647510sri.class, SetsKt__SetsKt.emptySet(), this, 10), new ServiceDescriptor(C1652540szp.class, SetsKt__SetsKt.emptySet(), this, 11), new ServiceDescriptor(C1643310skw.class, SetsKt__SetsKt.emptySet(), this, 12), new ServiceDescriptor(GiftListCacheRepo.class, Collections.singleton(InterfaceC21227017vN.class), this, 13), new ServiceDescriptor(AssetsCleanService.class, SetsKt__SetsKt.emptySet(), this, 14), new ServiceDescriptor(EffectStatisticsService.class, Collections.singleton(InterfaceC21244317yA.class), this, 15), new ServiceDescriptor(GiftServiceKt.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{IGiftService.class, InterfaceC1636390sZm.class}), this, 16), new ServiceDescriptor(C1643620slR.class, Collections.singleton(InterfaceC1643610slQ.class), this, 17), new ServiceDescriptor(GiftListFilterService.class, SetsKt__SetsKt.emptySet(), this, 18), new ServiceDescriptor(GiftListRepository.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1643320skx.class, InterfaceC21225717vA.class}), this, 19), new ServiceDescriptor(RevenueImageUrlService.class, SetsKt__SetsKt.emptySet(), this, 20), new ServiceDescriptor(C1480380oW9.class, SetsKt__SetsKt.emptySet(), this, 21), new ServiceDescriptor(C1650250sw8.class, Collections.singleton(InterfaceC1650300swD.class), this, 22), new ServiceDescriptor(AssetsDeleteGlobalService.class, SetsKt__SetsKt.emptySet(), this, 23), new ServiceDescriptor(AssetsService.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{IAssetsManager.class, InterfaceC1641570si8.class}), this, 24), new ServiceDescriptor(C671480QFj.class, SetsKt__SetsKt.emptySet(), this, 25), new ServiceDescriptor(C1419020mvB.class, SetsKt__SetsKt.emptySet(), this, 26), new ServiceDescriptor(C1643770slg.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1643780slh.class, InterfaceC21225117v4.class}), this, 27), new ServiceDescriptor(C1480330oW4.class, SetsKt__SetsKt.emptySet(), this, 28), new ServiceDescriptor(SendGiftRelationService.class, SetsKt__SetsKt.emptySet(), this, 29), new ServiceDescriptor(FormatSendGiftService.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{FormatSendGiftService.class, InterfaceC1418210mts.class}), this, 30), new ServiceDescriptor(ToolbarFastGiftBehavior.class, SetsKt__SetsKt.emptySet(), this, 31), new ServiceDescriptor(GiftRoomCleanCacheService.class, SetsKt__SetsKt.emptySet(), this, 32), new ServiceDescriptor(C1642000sip.class, SetsKt__SetsKt.emptySet(), this, 33), new ServiceDescriptor(GiftTrayDataStore.class, Collections.singleton(InterfaceC1639350seY.class), this, 34), new ServiceDescriptor(C1642570sjk.class, SetsKt__SetsKt.emptySet(), this, 35), new ServiceDescriptor(GiftListPanelRepository.class, Collections.singleton(InterfaceC1643670slW.class), this, 36), new ServiceDescriptor(AssetsInterceptorNew.class, SetsKt__SetsKt.emptySet(), this, 37), new ServiceDescriptor(GiftInterceptorNew.class, SetsKt__SetsKt.emptySet(), this, 38), new ServiceDescriptor(C1641650siG.class, SetsKt__SetsKt.emptySet(), this, 39), new ServiceDescriptor(GiftListPagingService.class, SetsKt__SetsKt.emptySet(), this, 40), new ServiceDescriptor(C1641850sia.class, SetsKt__SetsKt.emptySet(), this, 41), new ServiceDescriptor(GiftScopeProviderService.class, SetsKt__SetsKt.emptySet(), this, 42), new ServiceDescriptor(C1650510swY.class, Collections.singleton(InterfaceC1650900sxB.class), this, 43), new ServiceDescriptor(C1650470swU.class, Collections.singleton(InterfaceC1650790sx0.class), this, 44), new ServiceDescriptor(GroupComponentFacade.class, SetsKt__SetsKt.emptySet(), this, 45), new ServiceDescriptor(GroupComponentViewModel.class, SetsKt__SetsKt.emptySet(), this, 46), new ServiceDescriptor(GroupComponentDataStore.class, SetsKt__SetsKt.emptySet(), this, 47), new ServiceDescriptor(GroupComponentRepo.class, SetsKt__SetsKt.emptySet(), this, 48), new ServiceDescriptor(GroupCardCreateService.class, SetsKt__SetsKt.emptySet(), this, 49), new ServiceDescriptor(C1418160mtn.class, SetsKt__SetsKt.emptySet(), this, 50), new ServiceDescriptor(C21100917b2.class, Collections.singleton(InterfaceC21101017b3.class), this, 51), new ServiceDescriptor(C1651380sxx.class, Collections.singleton(InterfaceC21101517b8.class), this, 52), new ServiceDescriptor(C1651350sxu.class, Collections.singleton(InterfaceC21101517b8.class), this, 53), new ServiceDescriptor(C1651410sy0.class, Collections.singleton(InterfaceC21101517b8.class), this, 54), new ServiceDescriptor(C1651490sy8.class, Collections.singleton(InterfaceC21101517b8.class), this, 55), new ServiceDescriptor(C1651430sy2.class, Collections.singleton(InterfaceC21101517b8.class), this, 56), new ServiceDescriptor(C1651440sy3.class, Collections.singleton(InterfaceC21101517b8.class), this, 57), new ServiceDescriptor(C1651450sy4.class, Collections.singleton(InterfaceC21101517b8.class), this, 58), new ServiceDescriptor(C1651460sy5.class, Collections.singleton(InterfaceC21101517b8.class), this, 59), new ServiceDescriptor(C1651470sy6.class, Collections.singleton(InterfaceC21101517b8.class), this, 60), new ServiceDescriptor(C1651500sy9.class, Collections.singleton(InterfaceC21101517b8.class), this, 61), new ServiceDescriptor(C1651510syA.class, Collections.singleton(InterfaceC21101517b8.class), this, 62), new ServiceDescriptor(C1651360sxv.class, Collections.singleton(InterfaceC21101517b8.class), this, 63), new ServiceDescriptor(C1651480sy7.class, Collections.singleton(InterfaceC21101517b8.class), this, 64), new ServiceDescriptor(C1651520syB.class, Collections.singleton(InterfaceC21101517b8.class), this, 65), new ServiceDescriptor(C1651390sxy.class, Collections.singleton(InterfaceC21101517b8.class), this, 66), new ServiceDescriptor(C1651400sxz.class, Collections.singleton(InterfaceC21101517b8.class), this, 67), new ServiceDescriptor(C1651370sxw.class, Collections.singleton(InterfaceC21101517b8.class), this, 68), new ServiceDescriptor(C1651420sy1.class, Collections.singleton(InterfaceC21101517b8.class), this, 69), new ServiceDescriptor(CrossRoomTrayDataStore.class, Collections.singleton(InterfaceC1642510sje.class), this, 70), new ServiceDescriptor(C1642680sjv.class, SetsKt__SetsKt.emptySet(), this, 71), new ServiceDescriptor(C1642480sjb.class, SetsKt__SetsKt.emptySet(), this, 72), new ServiceDescriptor(UgcGiftPoolViewModel.class, SetsKt__SetsKt.emptySet(), this, 73), new ServiceDescriptor(UgcGiftDialogViewModel.class, SetsKt__SetsKt.emptySet(), this, 74), new ServiceDescriptor(GiftMVIMarketingUseCase.class, SetsKt__SetsKt.emptySet(), this, 75), new ServiceDescriptor(GiftMVISeriesUseCase.class, SetsKt__SetsKt.emptySet(), this, 76), new ServiceDescriptor(C1651030sxO.class, SetsKt__SetsKt.emptySet(), this, 77), new ServiceDescriptor(C1650530swa.class, SetsKt__SetsKt.emptySet(), this, 78), new ServiceDescriptor(GiftCardDataStore.class, SetsKt__SetsKt.emptySet(), this, 79), new ServiceDescriptor(GiftDefaultLocationInfoDataStore.class, SetsKt__SetsKt.emptySet(), this, 80), new ServiceDescriptor(GiftDialogStateDataStore.class, Collections.singleton(InterfaceC1651570syG.class), this, 81), new ServiceDescriptor(GiftExpansionControlsDataStore.class, SetsKt__SetsKt.emptySet(), this, 82), new ServiceDescriptor(GiftGroupCardDataStore.class, SetsKt__SetsKt.emptySet(), this, 83), new ServiceDescriptor(GiftListSortDataStore.class, SetsKt__SetsKt.emptySet(), this, 84), new ServiceDescriptor(GiftMVICarnivalDataStore.class, SetsKt__SetsKt.emptySet(), this, 85), new ServiceDescriptor(GiftOperationDataStore.class, SetsKt__SetsKt.emptySet(), this, 86), new ServiceDescriptor(GiftPanelAssetDownloadDataStore.class, SetsKt__SetsKt.emptySet(), this, 87), new ServiceDescriptor(C21200317r4.class, SetsKt__SetsKt.emptySet(), this, 88), new ServiceDescriptor(C21196417qR.class, SetsKt__SetsKt.emptySet(), this, 89), new ServiceDescriptor(GiftScrollDataStore.class, SetsKt__SetsKt.emptySet(), this, 90), new ServiceDescriptor(GiftSearchDataStore.class, Collections.singleton(InterfaceC21062517Ns.class), this, 91), new ServiceDescriptor(GiftTabDataStore.class, SetsKt__SetsKt.emptySet(), this, 92), new ServiceDescriptor(GiftTopPanelDataStore.class, SetsKt__SetsKt.emptySet(), this, 93), new ServiceDescriptor(GiftTopicDataStore.class, Collections.singleton(InterfaceC1652600szv.class), this, 94), new ServiceDescriptor(C1651960syt.class, SetsKt__SetsKt.emptySet(), this, 95), new ServiceDescriptor(C1642720sjz.class, SetsKt__SetsKt.emptySet(), this, 96), new ServiceDescriptor(C1641400shr.class, SetsKt__SetsKt.emptySet(), this, 97), new ServiceDescriptor(C1649020su9.class, SetsKt__SetsKt.emptySet(), this, 98), new ServiceDescriptor(C21196517qS.class, SetsKt__SetsKt.emptySet(), this, 99), new ServiceDescriptor(C1651260sxl.class, SetsKt__SetsKt.emptySet(), this, 100), new ServiceDescriptor(C21196917qW.class, SetsKt__SetsKt.emptySet(), this, 101), new ServiceDescriptor(GiftExtraInterfaceMonitor.class, Collections.singleton(InterfaceC1647930ssO.class), this, 102), new ServiceDescriptor(C1649250suW.class, SetsKt__SetsKt.emptySet(), this, 103), new ServiceDescriptor(C1650370swK.class, Collections.singleton(InterfaceC1650390swM.class), this, 104), new ServiceDescriptor(GiftActivityProgressDataUseCase.class, Collections.singleton(InterfaceC1650400swN.class), this, 105), new ServiceDescriptor(C1651020sxN.class, Collections.singleton(InterfaceC1650600swh.class), this, 106), new ServiceDescriptor(C1651170sxc.class, Collections.singleton(InterfaceC1651200sxf.class), this, 107), new ServiceDescriptor(GiftGroupCardDataUseCase.class, Collections.singleton(InterfaceC20989616yB.class), this, 108), new ServiceDescriptor(C1649770svM.class, Collections.singleton(InterfaceC1649780svN.class), this, 109), new ServiceDescriptor(GiftReceiverDataUseCase.class, Collections.singleton(InterfaceC1649260suX.class), this, 110), new ServiceDescriptor(C1650160svz.class, Collections.singleton(InterfaceC1648420stB.class), this, 111), new ServiceDescriptor(C1650380swL.class, Collections.singleton(InterfaceC1650410swO.class), this, 112), new ServiceDescriptor(C1650190sw2.class, Collections.singleton(InterfaceC1650280swB.class), this, 113), new ServiceDescriptor(GiftTabDataUseCase.class, Collections.singleton(InterfaceC1651050sxQ.class), this, 114), new ServiceDescriptor(PrivilegeDataUseCase.class, Collections.singleton(InterfaceC21185417of.class), this, 115), new ServiceDescriptor(GiftMVIDSNoticeViewModel.class, Collections.singleton(BaseMVIViewModel.class), this, 116), new ServiceDescriptor(GiftMVIDetailViewModel.class, Collections.singleton(BaseMVIViewModel.class), this, 117), new ServiceDescriptor(GiftMVIDynamicPanelViewModel.class, Collections.singleton(BaseMVIViewModel.class), this, 118), new ServiceDescriptor(GiftMVIListViewModel.class, Collections.singleton(BaseMVIViewModel.class), this, 119), new ServiceDescriptor(GiftMVIMinorsNoticeViewModel.class, Collections.singleton(BaseMVIViewModel.class), this, 120), new ServiceDescriptor(GiftMVIOnlineReceiverViewModel.class, Collections.singleton(BaseMVIViewModel.class), this, BuildConfig.VERSION_CODE), new ServiceDescriptor(GiftMVIReceiverViewModel.class, Collections.singleton(BaseMVIViewModel.class), this, 122), new ServiceDescriptor(GiftMVIRechargeViewModel.class, Collections.singleton(BaseMVIViewModel.class), this, 123), new ServiceDescriptor(GiftMVISearchViewModel.class, Collections.singleton(BaseMVIViewModel.class), this, 124), new ServiceDescriptor(GiftMVITabViewModel.class, Collections.singleton(BaseMVIViewModel.class), this, 125), new ServiceDescriptor(GiftMVITopExchangeViewModel.class, Collections.singleton(BaseMVIViewModel.class), this, 126), new ServiceDescriptor(GiftMVITopPanelViewModel.class, Collections.singleton(BaseMVIViewModel.class), this, NitaOptAB.OPEN_ALL), new ServiceDescriptor(GiftMVITopViewModel.class, Collections.singleton(BaseMVIViewModel.class), this, 128), new ServiceDescriptor(GiftMVITopicViewModel.class, Collections.singleton(BaseMVIViewModel.class), this, 129), new ServiceDescriptor(GiftMVIUserInfoViewModel.class, Collections.singleton(BaseMVIViewModel.class), this, 130), new ServiceDescriptor(GiftMVIVerticalListViewModel.class, Collections.singleton(BaseMVIViewModel.class), this, 131), new ServiceDescriptor(GiftPanelViewModel.class, Collections.singleton(BaseMVIViewModel.class), this, 132), new ServiceDescriptor(GIftMVIActivityViewModel.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21107317c4.class, BaseMVIViewModel.class}), this, 133), new ServiceDescriptor(GiftGroupViewModel.class, Collections.singleton(BaseMVIViewModel.class), this, 134), new ServiceDescriptor(GiftMVIBannerViewModel.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21107317c4.class, BaseMVIViewModel.class}), this, 135), new ServiceDescriptor(GiftMVIBuffCardContainerViewModel.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21107317c4.class, BaseMVIViewModel.class}), this, 136), new ServiceDescriptor(GiftMVIBuffCardViewModel.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21107317c4.class, BaseMVIViewModel.class}), this, 137), new ServiceDescriptor(GiftMVICarnivalTopViewModel.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21107317c4.class, BaseMVIViewModel.class}), this, 138), new ServiceDescriptor(GiftMVICarouselViewModel.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21107317c4.class, BaseMVIViewModel.class}), this, 139), new ServiceDescriptor(GiftMVICollectionViewModel.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21107317c4.class, BaseMVIViewModel.class}), this, 140), new ServiceDescriptor(GiftMVICustomTopViewModel.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21107317c4.class, BaseMVIViewModel.class}), this, 141), new ServiceDescriptor(GiftMVIDIYCardContainerViewModel.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21107317c4.class, BaseMVIViewModel.class}), this, 142), new ServiceDescriptor(GiftMVIDIYTopViewModel.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21107317c4.class, BaseMVIViewModel.class}), this, 143), new ServiceDescriptor(GiftMVIEmptyTopViewModel.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21107317c4.class, BaseMVIViewModel.class}), this, 144), new ServiceDescriptor(GiftMVIGroupCardViewModel.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21107317c4.class, BaseMVIViewModel.class}), this, 145), new ServiceDescriptor(GiftMVIGroupViewModel.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21107317c4.class, BaseMVIViewModel.class}), this, 146), new ServiceDescriptor(GiftMVILynxTouchViewModel.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21107317c4.class, BaseMVIViewModel.class}), this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), new ServiceDescriptor(GiftMVISeriesViewModel.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21107317c4.class, BaseMVIViewModel.class}), this, 148), new ServiceDescriptor(GiftMVITopDetailViewModel.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21107317c4.class, BaseMVIViewModel.class}), this, 149), new ServiceDescriptor(GiftMarketingViewModel.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21107317c4.class, BaseMVIViewModel.class}), this, 150), new ServiceDescriptor(C1642730sk0.class, Collections.singleton(C1642730sk0.class), this, 151), new ServiceDescriptor(GiftConfirmService.class, SetsKt__SetsKt.emptySet(), this, 152), new ServiceDescriptor(GiftMostlyUsedDataStore.class, SetsKt__SetsKt.emptySet(), this, 153), new ServiceDescriptor(C1645770sou.class, SetsKt__SetsKt.emptySet(), this, 154), new ServiceDescriptor(GiftPanelMetrics.class, SetsKt__SetsKt.emptySet(), this, 155), new ServiceDescriptor(GiftPanelMonitorService.class, SetsKt__SetsKt.emptySet(), this, 156), new ServiceDescriptor(C1647590srq.class, SetsKt__SetsKt.emptySet(), this, 157), new ServiceDescriptor(C14RS.class, SetsKt__SetsKt.emptySet(), this, 158), new ServiceDescriptor(C1651910syo.class, SetsKt__SetsKt.emptySet(), this, 159), new ServiceDescriptor(C1650180sw1.class, SetsKt__SetsKt.emptySet(), this, BalanceExecutionNormalLow.ID), new ServiceDescriptor(C468180IHl.class, Collections.singleton(C468180IHl.class), this, 161), new ServiceDescriptor(C1650590swg.class, SetsKt__SetsKt.emptySet(), this, 162), new ServiceDescriptor(ASRManagerService.class, Collections.singleton(InterfaceC1651160sxb.class), this, 163), new ServiceDescriptor(BigGiftPluginManager.class, Collections.singleton(InterfaceC1642450sjY.class), this, 164), new ServiceDescriptor(BigGiftViewModel.class, SetsKt__SetsKt.emptySet(), this, 165), new ServiceDescriptor(C1483690obU.class, SetsKt__SetsKt.emptySet(), this, 166), new ServiceDescriptor(C1650310swE.class, SetsKt__SetsKt.emptySet(), this, 167), new ServiceDescriptor(C1644460smn.class, SetsKt__SetsKt.emptySet(), this, 168), new ServiceDescriptor(AnchorTrayPostEffectService.class, SetsKt__SetsKt.emptySet(), this, 169), new ServiceDescriptor(C1642520sjf.class, SetsKt__SetsKt.emptySet(), this, 170), new ServiceDescriptor(C1650130svw.class, SetsKt__SetsKt.emptySet(), this, 171), new ServiceDescriptor(CarnivalEventTracker.class, SetsKt__SetsKt.emptySet(), this, 172), new ServiceDescriptor(C1646400spv.class, SetsKt__SetsKt.emptySet(), this, 173), new ServiceDescriptor(GiftPanelViewPreloadService.class, SetsKt__SetsKt.emptySet(), this, 174), new ServiceDescriptor(C1650010svk.class, SetsKt__SetsKt.emptySet(), this, 175), new ServiceDescriptor(GiftExtraRepo.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1651060sxR.class, InterfaceC1651140sxZ.class, InterfaceC1645180snx.class}), this, 176), new ServiceDescriptor(GiftMostlyUsedRepo.class, SetsKt__SetsKt.emptySet(), this, 177), new ServiceDescriptor(C1647440srb.class, SetsKt__SetsKt.emptySet(), this, 178), new ServiceDescriptor(C1643860slp.class, SetsKt__SetsKt.emptySet(), this, 179), new ServiceDescriptor(C1651070sxS.class, SetsKt__SetsKt.emptySet(), this, 180), new ServiceDescriptor(C1647370srU.class, SetsKt__SetsKt.emptySet(), this, 181), new ServiceDescriptor(C269470AaU.class, SetsKt__SetsKt.emptySet(), this, 182), new ServiceDescriptor(C1640770sgq.class, Collections.singleton(InterfaceC1640760sgp.class), this, 183), new ServiceDescriptor(C1647430sra.class, SetsKt__SetsKt.emptySet(), this, 184), new ServiceDescriptor(GiftReceiverRepoService.class, SetsKt__SetsKt.emptySet(), this, 185), new ServiceDescriptor(C1645850sp2.class, SetsKt__SetsKt.emptySet(), this, 186), new ServiceDescriptor(C1647180srB.class, SetsKt__SetsKt.emptySet(), this, 187), new ServiceDescriptor(GroupLiveReceiverService.class, SetsKt__SetsKt.emptySet(), this, 188), new ServiceDescriptor(C1650230sw6.class, Collections.singleton(InterfaceC1650810sx2.class), this, 189), new ServiceDescriptor(AtmosphereDataStore.class, SetsKt__SetsKt.emptySet(), this, com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE), new ServiceDescriptor(AtmosphereFacade.class, SetsKt__SetsKt.emptySet(), this, 191), new ServiceDescriptor(C21103217bP.class, SetsKt__SetsKt.emptySet(), this, 192), new ServiceDescriptor(C17MF.class, Collections.singleton(C17MF.class), this, 193), new ServiceDescriptor(GiftWallPreRequestManager.class, SetsKt__SetsKt.emptySet(), this, 194), new ServiceDescriptor(C1637810sc4.class, SetsKt__SetsKt.emptySet(), this, 195), new ServiceDescriptor(C21045417Hd.class, SetsKt__SetsKt.emptySet(), this, 196), new ServiceDescriptor(C1642790sk6.class, SetsKt__SetsKt.emptySet(), this, 197), new ServiceDescriptor(ToolbarGiftBehavior.class, SetsKt__SetsKt.emptySet(), this, 198), new ServiceDescriptor(C1419030mvC.class, SetsKt__SetsKt.emptySet(), this, 199), new ServiceDescriptor(C1638120scZ.class, SetsKt__SetsKt.emptySet(), this, CameraPositionSearchWaitTime.DEFAULT), new ServiceDescriptor(C1641300shh.class, SetsKt__SetsKt.emptySet(), this, 201), new ServiceDescriptor(CarnivalMessageService.class, Collections.singleton(InterfaceC1649530suy.class), this, 202), new ServiceDescriptor(C0ZNY.class, SetsKt__SetsKt.emptySet(), this, 203), new ServiceDescriptor(DialogAfterSendService.class, SetsKt__SetsKt.emptySet(), this, 204), new ServiceDescriptor(C671260QEn.class, SetsKt__SetsKt.emptySet(), this, 205), new ServiceDescriptor(C0QH2.class, SetsKt__SetsKt.emptySet(), this, 206), new ServiceDescriptor(FePageAfterSendService.class, SetsKt__SetsKt.emptySet(), this, 207), new ServiceDescriptor(C1640820sgv.class, SetsKt__SetsKt.emptySet(), this, 208), new ServiceDescriptor(GiftClientAIIntegratedService.class, SetsKt__SetsKt.emptySet(), this, 209), new ServiceDescriptor(C1649750svK.class, SetsKt__SetsKt.emptySet(), this, 210), new ServiceDescriptor(C1640340sg9.class, SetsKt__SetsKt.emptySet(), this, 211), new ServiceDescriptor(GiftDataStorageService.class, SetsKt__SetsKt.emptySet(), this, 212), new ServiceDescriptor(GiftEventService.class, SetsKt__SetsKt.emptySet(), this, 213), new ServiceDescriptor(GiftInRoomService.class, SetsKt__SetsKt.emptySet(), this, 214), new ServiceDescriptor(C1647460srd.class, SetsKt__SetsKt.emptySet(), this, 215), new ServiceDescriptor(C1644650sn6.class, SetsKt__SetsKt.emptySet(), this, 216), new ServiceDescriptor(GiftListPreLoadService.class, SetsKt__SetsKt.emptySet(), this, 217), new ServiceDescriptor(C1643550slK.class, SetsKt__SetsKt.emptySet(), this, 218), new ServiceDescriptor(GiftLogService.class, SetsKt__SetsKt.emptySet(), this, 219), new ServiceDescriptor(C1643840sln.class, Collections.singleton(InterfaceC1643850slo.class), this, 220), new ServiceDescriptor(C1640580sgX.class, SetsKt__SetsKt.emptySet(), this, 221), new ServiceDescriptor(C1635830sYs.class, SetsKt__SetsKt.emptySet(), this, 222), new ServiceDescriptor(GiftRoomEffectSwitchService.class, SetsKt__SetsKt.emptySet(), this, 223), new ServiceDescriptor(InteractEffectService.class, SetsKt__SetsKt.emptySet(), this, 224), new ServiceDescriptor(C1640090sfk.class, SetsKt__SetsKt.emptySet(), this, 225), new ServiceDescriptor(C1647600srr.class, SetsKt__SetsKt.emptySet(), this, 226), new ServiceDescriptor(C21045817Hh.class, SetsKt__SetsKt.emptySet(), this, 227), new ServiceDescriptor(PropListService.class, Collections.singleton(InterfaceC21225817vB.class), this, 228), new ServiceDescriptor(SendGiftService.class, Collections.singleton(InterfaceC21223517uo.class), this, 229), new ServiceDescriptor(TopAssetMsgService.class, SetsKt__SetsKt.emptySet(), this, 230), new ServiceDescriptor(C1626880sKR.class, SetsKt__SetsKt.emptySet(), this, 231), new ServiceDescriptor(GiftSEISortService.class, SetsKt__SetsKt.emptySet(), this, 232), new ServiceDescriptor(GiftStickerSortService.class, SetsKt__SetsKt.emptySet(), this, 233), new ServiceDescriptor(C1485320oe7.class, SetsKt__SetsKt.emptySet(), this, 234), new ServiceDescriptor(C1636480sZv.class, SetsKt__SetsKt.emptySet(), this, 235), new ServiceDescriptor(C1648820stp.class, Collections.singleton(C1648820stp.class), this, 236), new ServiceDescriptor(FormatGiftListService.class, Collections.singleton(FormatGiftListService.class), this, 237), new ServiceDescriptor(C1648490stI.class, Collections.singleton(InterfaceC1648460stF.class), this, 238), new ServiceDescriptor(FormatGiftListViewModel.class, Collections.singleton(FormatGiftListViewModel.class), this, 239), new ServiceDescriptor(C1648380st7.class, Collections.singleton(C1648380st7.class), this, ReportExperiment.MASK_REPORT), new ServiceDescriptor(FormatGiftReceiverViewModel.class, Collections.singleton(FormatGiftReceiverViewModel.class), this, 241), new ServiceDescriptor(FormatGiftTabViewModel.class, Collections.singleton(FormatGiftTabViewModel.class), this, 242)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{FormatRevenueInstanceScope.class, RevenueGlobalScope.class, RevenueInstanceScope.class, GroupComponentScope.class, GroupScope.class, ReceiverViewScope.class, TopViewScope.class, CrossRoomTrayScope.class, UgcPoolPanelScope.class, UgcSalePanelScope.class, GiftPanelScope.class, GiftScope.class, FormatGiftPanelScope.class});
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        ServiceDescriptor serviceDescriptor;
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, FormatRevenueInstanceScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[0], serviceDescriptorArr[1], serviceDescriptorArr[2], serviceDescriptorArr[3], serviceDescriptorArr[4], serviceDescriptorArr[5]});
        }
        if (Intrinsics.areEqual(scopeCls, RevenueGlobalScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr2 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr2[6], serviceDescriptorArr2[7], serviceDescriptorArr2[8], serviceDescriptorArr2[9], serviceDescriptorArr2[10], serviceDescriptorArr2[11], serviceDescriptorArr2[12], serviceDescriptorArr2[13], serviceDescriptorArr2[14], serviceDescriptorArr2[15], serviceDescriptorArr2[16], serviceDescriptorArr2[17], serviceDescriptorArr2[18], serviceDescriptorArr2[19], serviceDescriptorArr2[20], serviceDescriptorArr2[21], serviceDescriptorArr2[22], serviceDescriptorArr2[23], serviceDescriptorArr2[24], serviceDescriptorArr2[25], serviceDescriptorArr2[26], serviceDescriptorArr2[27], serviceDescriptorArr2[28], serviceDescriptorArr2[29], serviceDescriptorArr2[30]});
        }
        if (Intrinsics.areEqual(scopeCls, RevenueInstanceScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr3 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr3[31], serviceDescriptorArr3[32], serviceDescriptorArr3[33], serviceDescriptorArr3[34], serviceDescriptorArr3[35], serviceDescriptorArr3[36], serviceDescriptorArr3[37], serviceDescriptorArr3[38], serviceDescriptorArr3[39], serviceDescriptorArr3[40], serviceDescriptorArr3[41], serviceDescriptorArr3[42], serviceDescriptorArr3[43], serviceDescriptorArr3[44]});
        }
        if (Intrinsics.areEqual(scopeCls, GroupComponentScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr4 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr4[45], serviceDescriptorArr4[46]});
        }
        if (Intrinsics.areEqual(scopeCls, GroupScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr5 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr5[47], serviceDescriptorArr5[48], serviceDescriptorArr5[49], serviceDescriptorArr5[50]});
        }
        if (Intrinsics.areEqual(scopeCls, ReceiverViewScope.class)) {
            serviceDescriptor = this.LIZ[51];
        } else {
            if (Intrinsics.areEqual(scopeCls, TopViewScope.class)) {
                ServiceDescriptor[] serviceDescriptorArr6 = this.LIZ;
                return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr6[52], serviceDescriptorArr6[53], serviceDescriptorArr6[54], serviceDescriptorArr6[55], serviceDescriptorArr6[56], serviceDescriptorArr6[57], serviceDescriptorArr6[58], serviceDescriptorArr6[59], serviceDescriptorArr6[60], serviceDescriptorArr6[61], serviceDescriptorArr6[62], serviceDescriptorArr6[63], serviceDescriptorArr6[64], serviceDescriptorArr6[65], serviceDescriptorArr6[66], serviceDescriptorArr6[67], serviceDescriptorArr6[68], serviceDescriptorArr6[69]});
            }
            if (Intrinsics.areEqual(scopeCls, CrossRoomTrayScope.class)) {
                ServiceDescriptor[] serviceDescriptorArr7 = this.LIZ;
                return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr7[70], serviceDescriptorArr7[71], serviceDescriptorArr7[72]});
            }
            if (Intrinsics.areEqual(scopeCls, UgcPoolPanelScope.class)) {
                serviceDescriptor = this.LIZ[73];
            } else {
                if (!Intrinsics.areEqual(scopeCls, UgcSalePanelScope.class)) {
                    if (Intrinsics.areEqual(scopeCls, GiftPanelScope.class)) {
                        ServiceDescriptor[] serviceDescriptorArr8 = this.LIZ;
                        return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr8[75], serviceDescriptorArr8[76], serviceDescriptorArr8[77], serviceDescriptorArr8[78], serviceDescriptorArr8[79], serviceDescriptorArr8[80], serviceDescriptorArr8[81], serviceDescriptorArr8[82], serviceDescriptorArr8[83], serviceDescriptorArr8[84], serviceDescriptorArr8[85], serviceDescriptorArr8[86], serviceDescriptorArr8[87], serviceDescriptorArr8[88], serviceDescriptorArr8[89], serviceDescriptorArr8[90], serviceDescriptorArr8[91], serviceDescriptorArr8[92], serviceDescriptorArr8[93], serviceDescriptorArr8[94], serviceDescriptorArr8[95], serviceDescriptorArr8[96], serviceDescriptorArr8[97], serviceDescriptorArr8[98], serviceDescriptorArr8[99], serviceDescriptorArr8[100], serviceDescriptorArr8[101], serviceDescriptorArr8[102], serviceDescriptorArr8[103], serviceDescriptorArr8[104], serviceDescriptorArr8[105], serviceDescriptorArr8[106], serviceDescriptorArr8[107], serviceDescriptorArr8[108], serviceDescriptorArr8[109], serviceDescriptorArr8[110], serviceDescriptorArr8[111], serviceDescriptorArr8[112], serviceDescriptorArr8[113], serviceDescriptorArr8[114], serviceDescriptorArr8[115], serviceDescriptorArr8[116], serviceDescriptorArr8[117], serviceDescriptorArr8[118], serviceDescriptorArr8[119], serviceDescriptorArr8[120], serviceDescriptorArr8[121], serviceDescriptorArr8[122], serviceDescriptorArr8[123], serviceDescriptorArr8[124], serviceDescriptorArr8[125], serviceDescriptorArr8[126], serviceDescriptorArr8[127], serviceDescriptorArr8[128], serviceDescriptorArr8[129], serviceDescriptorArr8[130], serviceDescriptorArr8[131], serviceDescriptorArr8[132], serviceDescriptorArr8[133], serviceDescriptorArr8[134], serviceDescriptorArr8[135], serviceDescriptorArr8[136], serviceDescriptorArr8[137], serviceDescriptorArr8[138], serviceDescriptorArr8[139], serviceDescriptorArr8[140], serviceDescriptorArr8[141], serviceDescriptorArr8[142], serviceDescriptorArr8[143], serviceDescriptorArr8[144], serviceDescriptorArr8[145], serviceDescriptorArr8[146], serviceDescriptorArr8[147], serviceDescriptorArr8[148], serviceDescriptorArr8[149], serviceDescriptorArr8[150], serviceDescriptorArr8[151], serviceDescriptorArr8[152], serviceDescriptorArr8[153], serviceDescriptorArr8[154], serviceDescriptorArr8[155], serviceDescriptorArr8[156], serviceDescriptorArr8[157], serviceDescriptorArr8[158], serviceDescriptorArr8[159], serviceDescriptorArr8[160]});
                    }
                    if (Intrinsics.areEqual(scopeCls, GiftScope.class)) {
                        ServiceDescriptor[] serviceDescriptorArr9 = this.LIZ;
                        return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr9[161], serviceDescriptorArr9[162], serviceDescriptorArr9[163], serviceDescriptorArr9[164], serviceDescriptorArr9[165], serviceDescriptorArr9[166], serviceDescriptorArr9[167], serviceDescriptorArr9[168], serviceDescriptorArr9[169], serviceDescriptorArr9[170], serviceDescriptorArr9[171], serviceDescriptorArr9[172], serviceDescriptorArr9[173], serviceDescriptorArr9[174], serviceDescriptorArr9[175], serviceDescriptorArr9[176], serviceDescriptorArr9[177], serviceDescriptorArr9[178], serviceDescriptorArr9[179], serviceDescriptorArr9[180], serviceDescriptorArr9[181], serviceDescriptorArr9[182], serviceDescriptorArr9[183], serviceDescriptorArr9[184], serviceDescriptorArr9[185], serviceDescriptorArr9[186], serviceDescriptorArr9[187], serviceDescriptorArr9[188], serviceDescriptorArr9[189], serviceDescriptorArr9[190], serviceDescriptorArr9[191], serviceDescriptorArr9[192], serviceDescriptorArr9[193], serviceDescriptorArr9[194], serviceDescriptorArr9[195], serviceDescriptorArr9[196], serviceDescriptorArr9[197], serviceDescriptorArr9[198], serviceDescriptorArr9[199], serviceDescriptorArr9[200], serviceDescriptorArr9[201], serviceDescriptorArr9[202], serviceDescriptorArr9[203], serviceDescriptorArr9[204], serviceDescriptorArr9[205], serviceDescriptorArr9[206], serviceDescriptorArr9[207], serviceDescriptorArr9[208], serviceDescriptorArr9[209], serviceDescriptorArr9[210], serviceDescriptorArr9[211], serviceDescriptorArr9[212], serviceDescriptorArr9[213], serviceDescriptorArr9[214], serviceDescriptorArr9[215], serviceDescriptorArr9[216], serviceDescriptorArr9[217], serviceDescriptorArr9[218], serviceDescriptorArr9[219], serviceDescriptorArr9[220], serviceDescriptorArr9[221], serviceDescriptorArr9[222], serviceDescriptorArr9[223], serviceDescriptorArr9[224], serviceDescriptorArr9[225], serviceDescriptorArr9[226], serviceDescriptorArr9[227], serviceDescriptorArr9[228], serviceDescriptorArr9[229], serviceDescriptorArr9[230], serviceDescriptorArr9[231], serviceDescriptorArr9[232], serviceDescriptorArr9[233], serviceDescriptorArr9[234], serviceDescriptorArr9[235], serviceDescriptorArr9[236], serviceDescriptorArr9[237], serviceDescriptorArr9[238]});
                    }
                    if (Intrinsics.areEqual(scopeCls, FormatGiftPanelScope.class)) {
                        ServiceDescriptor[] serviceDescriptorArr10 = this.LIZ;
                        return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr10[239], serviceDescriptorArr10[240], serviceDescriptorArr10[241], serviceDescriptorArr10[242]});
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Undefined Scope ");
                    sb.append(scopeCls);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                serviceDescriptor = this.LIZ[74];
            }
        }
        return Collections.singletonList(serviceDescriptor);
    }

    @Override // com.bytedance.android.scope.internal.ServiceFactory
    public final C07VH instantiateService(ServiceDescriptor serviceDesc, C17W9 context) {
        Intrinsics.checkNotNullParameter(serviceDesc, "serviceDesc");
        Intrinsics.checkNotNullParameter(context, "context");
        int serviceFactoryIndex = serviceDesc.getServiceFactoryIndex();
        switch (serviceFactoryIndex) {
            case 0:
                return new GiftListPanelRepository((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (GiftListCacheRepo) C17W8.LIZJ(context, GiftListCacheRepo.class, "listGlobalCacheRepo"), (InterfaceC1530005s7) C17W8.LIZJ(context, InterfaceC1530005s7.class, "scope"), (InterfaceC1643320skx) C17W8.LIZJ(context, InterfaceC1643320skx.class, "giftListRepository"), (GiftListFilterService) C17W8.LIZJ(context, GiftListFilterService.class, "listFilterService"), (C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "giftListService"));
            case 1:
                return new AssetsInterceptorNew((InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "messageService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (AssetsService) C17W8.LIZJ(context, AssetsService.class, "assetsService"), (C17PT) C17W8.LIZJ(context, C17PT.class, "userService"));
            case 2:
                return new C1650520swZ((FormatRevenueInstanceScope) C17W8.LIZJ(context, FormatRevenueInstanceScope.class, "scope"));
            case 3:
                return new GiftListPagingService((GiftListPanelRepository) C17W8.LIZJ(context, GiftListPanelRepository.class, "giftListPanelRepository"));
            case 4:
                return new C1641850sia((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 5:
                return new GiftScopeProviderService((InterfaceC1650900sxB) C17W8.LIZJ(context, InterfaceC1650900sxB.class, "parentScopeProvider"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "roomService"));
            case 6:
                return new DebugAssetsManager();
            case 7:
                return new C929930aCK();
            case 8:
                return new C1650360swJ();
            case 9:
                return new C1483680obT();
            case 10:
                return new C1647510sri();
            case 11:
                return new C07VH() { // from class: X.0szp
                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.C07VH
                    public final void onStart() {
                        ReadOnlyProperty readOnlyProperty = C1651950sys.LIZIZ;
                        KProperty<?>[] kPropertyArr = C1651950sys.LIZ;
                        C21112417ct.LIZ = ((Boolean) readOnlyProperty.getValue(null, kPropertyArr[0])).booleanValue();
                        C21112417ct.LIZIZ = ((Boolean) C1651950sys.LIZJ.getValue(null, kPropertyArr[1])).booleanValue();
                        C21112417ct.LIZJ = ((Boolean) C1651950sys.LIZLLL.getValue(null, kPropertyArr[2])).booleanValue();
                        C21112417ct.LIZLLL = ((Boolean) C1651950sys.LJ.getValue(null, kPropertyArr[3])).booleanValue();
                        C21112417ct.LJ = ((Boolean) C1651950sys.LJFF.getValue(null, kPropertyArr[4])).booleanValue();
                        if (((Boolean) C1651950sys.LJI.getValue(null, kPropertyArr[5])).booleanValue()) {
                            C21112317cs.LIZ = new InterfaceC21115717dQ() { // from class: X.0vjX
                                @Override // X.InterfaceC21115717dQ
                                public final void LIZ(String msg, Throwable th) {
                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                }

                                @Override // X.InterfaceC21115717dQ
                                public final void logD(String tag, String msg) {
                                    Intrinsics.checkNotNullParameter(tag, "tag");
                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                }

                                @Override // X.InterfaceC21115717dQ
                                public final void logW(String tag, String msg) {
                                    Intrinsics.checkNotNullParameter(tag, "tag");
                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                }
                            };
                        } else {
                            C21112317cs.LIZ = new InterfaceC21115717dQ() { // from class: X.17d2
                                @Override // X.InterfaceC21115717dQ
                                public final void LIZ(String msg, Throwable th) {
                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                    C21223317um.LIZIZ("ttlive_anya_executor", msg, th);
                                }

                                @Override // X.InterfaceC21115717dQ
                                public final void logD(String tag, String msg) {
                                    Intrinsics.checkNotNullParameter(tag, "tag");
                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                    C21223317um.LIZ(tag, msg);
                                }

                                @Override // X.InterfaceC21115717dQ
                                public final void logW(String tag, String msg) {
                                    Intrinsics.checkNotNullParameter(tag, "tag");
                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                    C21223317um.LJ(tag, msg, null);
                                }
                            };
                        }
                    }
                };
            case 12:
                return new C1643310skw();
            case 13:
                return new GiftListCacheRepo();
            case 14:
                return new AssetsCleanService();
            case 15:
                return new EffectStatisticsService();
            case 16:
                return new GiftServiceKt();
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return new C1643620slR();
            case 18:
                return new GiftListFilterService((AssetsService) C17W8.LIZJ(context, AssetsService.class, "assetsService"), (C21127317fI) C17W8.LIZJ(context, C21127317fI.class, "resourceRecordService"));
            case 19:
                return new GiftListRepository((GiftListCacheRepo) C17W8.LIZJ(context, GiftListCacheRepo.class, "listGlobalCacheRepo"), (C1643310skw) C17W8.LIZJ(context, C1643310skw.class, "fastGiftCacheRepo"));
            case 20:
                return new RevenueImageUrlService();
            case 21:
                return new C1480380oW9((AssetsService) C17W8.LIZJ(context, AssetsService.class, "assertService"), (InterfaceC1480300oW1) C17W8.LIZJ(context, InterfaceC1480300oW1.class, "effectService"));
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return new C1650250sw8((AssetsService) C17W8.LIZJ(context, AssetsService.class, "assetService"));
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return new AssetsDeleteGlobalService((AssetsService) C17W8.LIZJ(context, AssetsService.class, "globalAssetsService"));
            case 24:
                return new AssetsService((C21127317fI) C17W8.LIZJ(context, C21127317fI.class, "resourceRecordService"), (C21213917tG) C17W8.LIZJ(context, C21213917tG.class, "assetsDownloadPolicyService"));
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return new C671480QFj();
            case 26:
                final C17AI c17ai = (C17AI) C17W8.LIZJ(context, C17AI.class, "hybridService");
                final InterfaceC21068717Qc interfaceC21068717Qc = (InterfaceC21068717Qc) C17W8.LIZJ(context, InterfaceC21068717Qc.class, "shareViewService");
                return new C07VH(c17ai, interfaceC21068717Qc) { // from class: X.0mvB
                    public final C17AI a;
                    public final InterfaceC21068717Qc b;
                    public final CompositeDisposable c;

                    @Override // X.C07VH
                    public final void onStop() {
                        this.c.clear();
                    }

                    @Override // X.C07VH
                    public final void onStart() {
                        this.c.add(this.a.qk(new InterfaceC1417900mtN() { // from class: X.0msw
                            @Override // X.InterfaceC1417910mtO
                            public final Map<String, InterfaceC1418390muA<Object, ?>> LIZ(IJSBridgeManager iJSBridgeManager) {
                                return C1417660msz.LIZ(iJSBridgeManager);
                            }

                            @Override // X.InterfaceC1417910mtO
                            public final Map<String, BaseStatelessMethod<Object, ?>> LIZIZ(IJSBridgeManager iJSBridgeManager) {
                                return C1417660msz.LIZIZ(iJSBridgeManager);
                            }

                            @Override // X.InterfaceC1417900mtN
                            public final Map<String, BaseStatelessMethod<?, ?>> LIZJ(IJSBridgeManager manager) {
                                Intrinsics.checkNotNullParameter(manager, "manager");
                                return MapsKt__MapsKt.emptyMap();
                            }

                            @Override // X.InterfaceC1417900mtN
                            public final Map<String, BaseStatefulMethod.Provider> LIZLLL(IJSBridgeManager manager) {
                                Intrinsics.checkNotNullParameter(manager, "manager");
                                return MapsKt__MapsKt.mapOf(TuplesKt.to("downloadGiftAsset", new BaseStatefulMethod.Provider() { // from class: X.0PGq
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new C646310PGo();
                                    }
                                }), TuplesKt.to("getAssetsPath", new BaseStatefulMethod.Provider() { // from class: X.0PFt
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new C646090PFs();
                                    }
                                }), TuplesKt.to("getGiftExtraData", new BaseStatefulMethod.Provider() { // from class: X.0mmU
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new C1413620mmT();
                                    }
                                }), TuplesKt.to("getDownloadGiftAssets", new BaseStatefulMethod.Provider() { // from class: X.0mmR
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new AbstractC1411130miS<C1413590mmQ, GetDownloadGiftAssetsResultModel>() { // from class: X.0mmP
                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void invoke(Object obj, CallContext context2) {
                                                int i;
                                                long jIntValue;
                                                C1413590mmQ params = (C1413590mmQ) obj;
                                                Intrinsics.checkNotNullParameter(params, "params");
                                                Intrinsics.checkNotNullParameter(context2, "context");
                                                try {
                                                    ((IGiftService) ServiceManager.LJIIJ(IGiftService.class)).initGiftResourceManager(C1621630sBy.LJI());
                                                    Integer numLIZIZ = params.LIZIZ();
                                                    if (numLIZIZ != null && numLIZIZ.intValue() == 0) {
                                                        i = 1008;
                                                    } else {
                                                        i = 1007;
                                                    }
                                                    IGiftService iGiftService = (IGiftService) ServiceManager.LJIIJ(IGiftService.class);
                                                    String strLIZJ = params.LIZJ();
                                                    if (strLIZJ == null) {
                                                        strLIZJ = "JSB";
                                                    }
                                                    Integer numLIZ = params.LIZ();
                                                    if (numLIZ != null) {
                                                        jIntValue = numLIZ.intValue();
                                                    } else {
                                                        jIntValue = 0;
                                                    }
                                                    iGiftService.downloadAssets(strLIZJ, jIntValue, new InterfaceC21212917t6() { // from class: X.0my4
                                                        @Override // X.InterfaceC21212917t6
                                                        public final void LIZJ(boolean z) {
                                                        }

                                                        @Override // X.InterfaceC21212917t6
                                                        public final void LIZ(long j) {
                                                            C1413580mmP c1413580mmP = this.LIZ;
                                                            GetDownloadGiftAssetsResultModel getDownloadGiftAssetsResultModel = new GetDownloadGiftAssetsResultModel();
                                                            getDownloadGiftAssetsResultModel.LIZ(GetDownloadGiftAssetsResultModel.Code.Success);
                                                            getDownloadGiftAssetsResultModel.LIZJ("cancel");
                                                            C1420820my5 c1420820my5 = new C1420820my5();
                                                            c1420820my5.LIZ(1);
                                                            getDownloadGiftAssetsResultModel.LIZIZ(c1420820my5);
                                                            c1413580mmP.finishWithResult(getDownloadGiftAssetsResultModel);
                                                        }

                                                        @Override // X.InterfaceC21212917t6
                                                        public final void onFailed(Throwable t2) {
                                                            Intrinsics.checkNotNullParameter(t2, "t");
                                                            C1413580mmP c1413580mmP = this.LIZ;
                                                            GetDownloadGiftAssetsResultModel getDownloadGiftAssetsResultModel = new GetDownloadGiftAssetsResultModel();
                                                            getDownloadGiftAssetsResultModel.LIZ(GetDownloadGiftAssetsResultModel.Code.Success);
                                                            StringBuilder sb = StringBuilderCache.get();
                                                            sb.append("failed, ");
                                                            sb.append(t2.getStackTrace());
                                                            getDownloadGiftAssetsResultModel.LIZJ(StringBuilderCache.release(sb));
                                                            C1420820my5 c1420820my5 = new C1420820my5();
                                                            c1420820my5.LIZ(2);
                                                            getDownloadGiftAssetsResultModel.LIZIZ(c1420820my5);
                                                            c1413580mmP.finishWithResult(getDownloadGiftAssetsResultModel);
                                                        }

                                                        @Override // X.InterfaceC21212917t6
                                                        public final void LIZLLL(long j, String path) {
                                                            Intrinsics.checkNotNullParameter(path, "path");
                                                            C1413580mmP c1413580mmP = this.LIZ;
                                                            GetDownloadGiftAssetsResultModel getDownloadGiftAssetsResultModel = new GetDownloadGiftAssetsResultModel();
                                                            getDownloadGiftAssetsResultModel.LIZ(GetDownloadGiftAssetsResultModel.Code.Success);
                                                            getDownloadGiftAssetsResultModel.LIZJ("success");
                                                            C1420820my5 c1420820my5 = new C1420820my5();
                                                            c1420820my5.LIZ(0);
                                                            StringBuilder sb = StringBuilderCache.get();
                                                            sb.append("file://");
                                                            sb.append(path);
                                                            c1420820my5.LIZIZ(StringBuilderCache.release(sb));
                                                            getDownloadGiftAssetsResultModel.LIZIZ(c1420820my5);
                                                            c1413580mmP.finishWithResult(getDownloadGiftAssetsResultModel);
                                                        }
                                                    }, i);
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.get118", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                                    finishWithFailure(e);
                                                }
                                            }
                                        };
                                    }
                                }));
                            }
                        }));
                        this.b.registerMethod("revenue.requestStickerEffectStatus", C1419150mvO.a);
                    }

                    {
                        Intrinsics.checkNotNullParameter(c17ai, "hybridService");
                        Intrinsics.checkNotNullParameter(interfaceC21068717Qc, "shareViewService");
                        this.a = c17ai;
                        this.b = interfaceC21068717Qc;
                        this.c = new CompositeDisposable();
                    }
                };
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return new C1643770slg((RevenueGlobalScope) C17W8.LIZJ(context, RevenueGlobalScope.class, "scope"), (GiftListCacheRepo) C17W8.LIZJ(context, GiftListCacheRepo.class, "listGlobalCacheRepo"), (C1643310skw) C17W8.LIZJ(context, C1643310skw.class, "fastGiftCacheRepo"));
            case 28:
                return new C1480330oW4();
            case 29:
                return new SendGiftRelationService();
            case 30:
                return new FormatSendGiftService();
            case 31:
                return new ToolbarFastGiftBehavior((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1643890sls) C17W8.LIZJ(context, InterfaceC1643890sls.class, "toolbarService"), (InterfaceC1644080smB) C17W8.LIZJ(context, InterfaceC1644080smB.class, "bubbleManager"));
            case 32:
                return new GiftRoomCleanCacheService((C1641740siP) C17W8.LIZJ(context, C1641740siP.class, "cleanGlobalManagerService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "revRoomService"));
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return new C1642000sip((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                Object objLIZJ = C17W8.LIZJ(context, RevenueInstanceScope.class, "inst");
                return new GiftTrayDataStore(((RevenueInstanceScope) objLIZJ).getRevenueInstance(), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return new C1642570sjk((GiftTrayDataStore) C17W8.LIZJ(context, GiftTrayDataStore.class, "store"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return new GiftListPanelRepository((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (GiftListCacheRepo) C17W8.LIZJ(context, GiftListCacheRepo.class, "listGlobalCacheRepo"), (InterfaceC1530005s7) C17W8.LIZJ(context, InterfaceC1530005s7.class, "scope"), (InterfaceC1643320skx) C17W8.LIZJ(context, InterfaceC1643320skx.class, "giftListRepository"), (GiftListFilterService) C17W8.LIZJ(context, GiftListFilterService.class, "listFilterService"), (C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "giftListService"));
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return new AssetsInterceptorNew((InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "messageService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (AssetsService) C17W8.LIZJ(context, AssetsService.class, "assetsService"), (C17PT) C17W8.LIZJ(context, C17PT.class, "userService"));
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return new GiftInterceptorNew((InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "messageService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "roomMessageService"));
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return new C1641650siG((InterfaceC261430A6g) C17W8.LIZJ(context, InterfaceC261430A6g.class, "notifyMessageSender"), (InterfaceC1628390sMs) C17W8.LIZJ(context, InterfaceC1628390sMs.class, "messageManagerService"), (C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "listService"));
            case 40:
                return new GiftListPagingService((GiftListPanelRepository) C17W8.LIZJ(context, GiftListPanelRepository.class, "giftListPanelRepository"));
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return new C1641850sia((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return new GiftScopeProviderService((InterfaceC1650900sxB) C17W8.LIZJ(context, InterfaceC1650900sxB.class, "parentScopeProvider"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "roomService"));
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return new C1650510swY((RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "scope"));
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return new C1650470swU();
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return new GroupComponentFacade((GroupComponentScope) C17W8.LIZJ(context, GroupComponentScope.class, "scope"));
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return new GroupComponentViewModel((GroupComponentDataStore) C17W8.LIZJ(context, GroupComponentDataStore.class, "dataStore"), (GroupScope) C17W8.LIZJ(context, GroupScope.class, "scope"), ((GiftScope) C17W8.LIZJ(context, GroupComponentScope.class, "roomContext")).getRoomContext());
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return new GroupComponentDataStore((GroupScope) C17W8.LIZJ(context, GroupScope.class, "scope"), (GroupCardCreateService) C17W8.LIZJ(context, GroupCardCreateService.class, "cardCreateService"), ((GiftScope) C17W8.LIZJ(context, GroupScope.class, "roomContext")).getRoomContext(), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 48:
                return new GroupComponentRepo((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (GroupComponentDataStore) C17W8.LIZJ(context, GroupComponentDataStore.class, "dataStore"), ((GiftScope) C17W8.LIZJ(context, GroupScope.class, "roomContext")).getRoomContext(), (InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "roomMessageService"));
            case 49:
                return new GroupCardCreateService((GroupScope) C17W8.LIZJ(context, GroupScope.class, "scope"), ((GiftScope) C17W8.LIZJ(context, GroupScope.class, "context")).getContext(), (InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "roomService"));
            case 50:
                return new C1418160mtn((GroupScope) C17W8.LIZJ(context, GroupScope.class, "scope"));
            case 51:
                return new C21100917b2();
            case 52:
                return new C1651380sxx();
            case 53:
                return new C1651350sxu();
            case 54:
                return new C1651410sy0();
            case 55:
                return new C1651490sy8();
            case 56:
                return new C1651430sy2();
            case 57:
                return new C1651440sy3();
            case 58:
                return new C1651450sy4();
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return new C1651460sy5();
            case 60:
                return new C1651470sy6();
            case 61:
                return new C1651500sy9();
            case BaseNotice.CREATOR /* 62 */:
                return new C1651510syA();
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return new C1651360sxv();
            case 64:
                return new C1651480sy7();
            case 65:
                return new C1651520syB();
            case 66:
                return new C1651390sxy();
            case 67:
                return new C1651400sxz();
            case 68:
                return new C1651370sxw();
            case 69:
                return new C1651420sy1();
            case 70:
                return new CrossRoomTrayDataStore((C1642480sjb) C17W8.LIZJ(context, C1642480sjb.class, "messageQueue"), (C1642680sjv) C17W8.LIZJ(context, C1642680sjv.class, "trayFacade"), ((GiftScope) C17W8.LIZJ(context, CrossRoomTrayScope.class, "dataCenter")).getDataCenter(), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "roomMessageService"), (ILinkService) C17W8.LIZJ(context, ILinkService.class, "revlinkService"));
            case 71:
                return new C1642680sjv();
            case 72:
                return new C1642480sjb();
            case 73:
                return new UgcGiftPoolViewModel((UgcPoolPanelScope) C17W8.LIZJ(context, UgcPoolPanelScope.class, "scope"));
            case 74:
                return new UgcGiftDialogViewModel((UgcSalePanelScope) C17W8.LIZJ(context, UgcSalePanelScope.class, "scope"));
            case 75:
                return new GiftMVIMarketingUseCase((GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"));
            case 76:
                return new GiftMVISeriesUseCase((GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"));
            case 77:
                return new C1651030sxO((C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "giftPanelLogService"), (C1647600srr) C17W8.LIZJ(context, C1647600srr.class, "openDialogService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 78:
                return new C1650530swa();
            case 79:
                return new GiftCardDataStore((InterfaceC21093617Zr) C17W8.LIZJ(context, InterfaceC21093617Zr.class, "rpcService"), (C1649750svK) C17W8.LIZJ(context, C1649750svK.class, "diyservice"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"), (GiftLogService) C17W8.LIZJ(context, GiftLogService.class, "giftLogService"));
            case 80:
                return new GiftDefaultLocationInfoDataStore(((GiftPanelScope) C17W8.LIZJ(context, GiftPanelScope.class, "locationGiftInfo")).getLocateGiftInfo(), (GiftListRepository) C17W8.LIZJ(context, GiftListRepository.class, "giftListRepository"));
            case 81:
                return new GiftDialogStateDataStore((GiftMVIMarketingUseCase) C17W8.LIZJ(context, GiftMVIMarketingUseCase.class, "marketingUseCase"), (GiftMVISeriesUseCase) C17W8.LIZJ(context, GiftMVISeriesUseCase.class, "seriesUseCase"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (C1647600srr) C17W8.LIZJ(context, C1647600srr.class, "openDialogService"), (InterfaceC1643320skx) C17W8.LIZJ(context, InterfaceC1643320skx.class, "giftListRepository"), (InterfaceC1643670slW) C17W8.LIZJ(context, InterfaceC1643670slW.class, "giftListPanelRepository"), (C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "giftListService"), (GiftListSortDataStore) C17W8.LIZJ(context, GiftListSortDataStore.class, "listSortDataStore"), (InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "roomDataService"), (GiftScope) C17W8.LIZJ(context, GiftScope.class, "scope"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "giftPanelLogService"), (GiftReceiverRepoService) C17W8.LIZJ(context, GiftReceiverRepoService.class, "receiverRepoService"));
            case 82:
                return new GiftExpansionControlsDataStore((InterfaceC21093617Zr) C17W8.LIZJ(context, InterfaceC21093617Zr.class, "rpcService"));
            case 83:
                return new GiftGroupCardDataStore();
            case 84:
                return new GiftListSortDataStore((C1643550slK) C17W8.LIZJ(context, C1643550slK.class, "listSortService"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (GiftStickerSortService) C17W8.LIZJ(context, GiftStickerSortService.class, "giftStickerSortService"));
            case 85:
                return new GiftMVICarnivalDataStore((InterfaceC1649530suy) C17W8.LIZJ(context, InterfaceC1649530suy.class, "carnivalInRoomMessageService"));
            case 86:
                return new GiftOperationDataStore((InterfaceC21093617Zr) C17W8.LIZJ(context, InterfaceC21093617Zr.class, "rpcService"));
            case 87:
                return new GiftPanelAssetDownloadDataStore((GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (AssetsService) C17W8.LIZJ(context, AssetsService.class, "assetService"));
            case 88:
                return new C21200317r4();
            case 89:
                return new C21196417qR((InterfaceC21151417jB) C17W8.LIZJ(context, InterfaceC21151417jB.class, "rechargeService"));
            case 90:
                return new GiftScrollDataStore();
            case 91:
                return new GiftSearchDataStore();
            case 92:
                return new GiftTabDataStore((GiftListPanelRepository) C17W8.LIZJ(context, GiftListPanelRepository.class, "giftPanelListRepository"), (PropListService) C17W8.LIZJ(context, PropListService.class, "propListService"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"), (GiftDefaultLocationInfoDataStore) C17W8.LIZJ(context, GiftDefaultLocationInfoDataStore.class, "giftDefaultLocationInfoDataStore"), (GiftListRepository) C17W8.LIZJ(context, GiftListRepository.class, "giftListRepository"));
            case 93:
                return new GiftTopPanelDataStore((InterfaceC21093617Zr) C17W8.LIZJ(context, InterfaceC21093617Zr.class, "rpcService"));
            case 94:
                return new GiftTopicDataStore((C1643860slp) C17W8.LIZJ(context, C1643860slp.class, "topicRepo"), (C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "giftListService"), (GiftSearchDataStore) C17W8.LIZJ(context, GiftSearchDataStore.class, "giftSearchDataStore"));
            case 95:
                return new C1651960syt();
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return new C1642720sjz((GiftPanelScope) C17W8.LIZJ(context, GiftPanelScope.class, "scope"), C17W8.LIZ(context, BaseMVIViewModel.class));
            case 97:
                return new C1641400shr();
            case 98:
                return new C1649020su9((GiftScope) C17W8.LIZJ(context, GiftScope.class, "scope"), (C1647370srU) C17W8.LIZJ(context, C1647370srU.class, "allMicService"), (C1650530swa) C17W8.LIZJ(context, C1650530swa.class, "buffRepository"), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "giftPanelLogService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"), (GiftSearchDataStore) C17W8.LIZJ(context, GiftSearchDataStore.class, "giftSearchDataStore"), (C1647180srB) C17W8.LIZJ(context, C1647180srB.class, "giftSelectReceiverService"));
            case 99:
                return new C21196517qS(((GiftScope) C17W8.LIZJ(context, GiftPanelScope.class, "dataCenter")).getDataCenter(), (GiftScope) C17W8.LIZJ(context, GiftScope.class, "scope"), (C1642720sjz) C17W8.LIZJ(context, C1642720sjz.class, "giftMVIFacade"));
            case 100:
                return new C1651260sxl((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (GiftScope) C17W8.LIZJ(context, GiftScope.class, "scope"), (C1642720sjz) C17W8.LIZJ(context, C1642720sjz.class, "giftMVIFacade"));
            case 101:
                return new C21196917qW((GiftScope) C17W8.LIZJ(context, GiftScope.class, "scope"), (C1642720sjz) C17W8.LIZJ(context, C1642720sjz.class, "giftMVIFacade"));
            case 102:
                return new GiftExtraInterfaceMonitor((INetworkService) C17W8.LIZJ(context, INetworkService.class, "networkService"));
            case 103:
                return new C1649250suW((C1645850sp2) C17W8.LIZJ(context, C1645850sp2.class, "recommendReceiverService"), (C1647180srB) C17W8.LIZJ(context, C1647180srB.class, "selectReceiverService"), (GiftReceiverRepoService) C17W8.LIZJ(context, GiftReceiverRepoService.class, "giftReceiverRepoService"), (C1647370srU) C17W8.LIZJ(context, C1647370srU.class, "giftAllMicService"), (C1647460srd) C17W8.LIZJ(context, C1647460srd.class, "internalScopeService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (GiftScope) C17W8.LIZJ(context, GiftScope.class, "scope"), (GiftMVICarnivalDataStore) C17W8.LIZJ(context, GiftMVICarnivalDataStore.class, "carnivalDataStore"));
            case 104:
                return new C1650370swK((C21196417qR) C17W8.LIZJ(context, C21196417qR.class, "rechargeDataStore"));
            case 105:
                return new GiftActivityProgressDataUseCase((GiftMVICarnivalDataStore) C17W8.LIZJ(context, GiftMVICarnivalDataStore.class, "carnivalDataStore"));
            case 106:
                return new C1651020sxN((C1651030sxO) C17W8.LIZJ(context, C1651030sxO.class, "fansClubDataStore"));
            case 107:
                return new C1651170sxc((GiftGroupCardDataStore) C17W8.LIZJ(context, GiftGroupCardDataStore.class, "groupCardDataStore"), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "giftPanelLogService"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"), (C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "giftListService"));
            case 108:
                return new GiftGroupCardDataUseCase((GiftGroupCardDataStore) C17W8.LIZJ(context, GiftGroupCardDataStore.class, "groupCardDataStore"));
            case 109:
                return new C1649770svM((C1647180srB) C17W8.LIZJ(context, C1647180srB.class, "selectReceiverService"));
            case 110:
                return new GiftReceiverDataUseCase((C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "giftPanelReceiverService"), (C1647430sra) C17W8.LIZJ(context, C1647430sra.class, "giftReceiverModeService"), (C1647370srU) C17W8.LIZJ(context, C1647370srU.class, "giftAllMicService"));
            case 111:
                return new C1650160svz((C1647600srr) C17W8.LIZJ(context, C1647600srr.class, "openDialogService"), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "giftPanelLogService"), (GiftMVIVerticalListViewModel) C17W8.LIZJ(context, GiftMVIVerticalListViewModel.class, "giftMVIVerticalListViewModel"));
            case 112:
                return new C1650380swL((C21196417qR) C17W8.LIZJ(context, C21196417qR.class, "giftRechargeDataStore"));
            case 113:
                return new C1650190sw2((GiftTabDataStore) C17W8.LIZJ(context, GiftTabDataStore.class, "tabDataStore"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"), (C1650180sw1) C17W8.LIZJ(context, C1650180sw1.class, "propTipService"), (GiftTopicDataStore) C17W8.LIZJ(context, GiftTopicDataStore.class, "giftTopicDataStore"), (PropListService) C17W8.LIZJ(context, PropListService.class, "propListService"), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "giftPanelLogService"), ((GiftScope) C17W8.LIZJ(context, GiftPanelScope.class, "dataCenter")).getDataCenter(), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (C1643860slp) C17W8.LIZJ(context, C1643860slp.class, "topicRepo"));
            case 114:
                return new GiftTabDataUseCase((GiftTabDataStore) C17W8.LIZJ(context, GiftTabDataStore.class, "giftTabDataStore"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"));
            case 115:
                return new PrivilegeDataUseCase((C21200317r4) C17W8.LIZJ(context, C21200317r4.class, "profitDataStore"));
            case 116:
                return new GiftMVIDSNoticeViewModel((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 117:
                return new GiftMVIDetailViewModel((GiftOperationDataStore) C17W8.LIZJ(context, GiftOperationDataStore.class, "operationDataStore"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (C21200317r4) C17W8.LIZJ(context, C21200317r4.class, "profitDataStore"));
            case 118:
                return new GiftMVIDynamicPanelViewModel((C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "giftListService"), (GiftListRepository) C17W8.LIZJ(context, GiftListRepository.class, "giftListRepository"), ((GiftPanelScope) C17W8.LIZJ(context, GiftPanelScope.class, "locateGiftInfo")).getLocateGiftInfo(), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "extraDataStore"), (C21196417qR) C17W8.LIZJ(context, C21196417qR.class, "rechargeDataStore"), (C21200317r4) C17W8.LIZJ(context, C21200317r4.class, "profitDataStore"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "giftPanelReceiverService"), (C1647430sra) C17W8.LIZJ(context, C1647430sra.class, "giftReceiverModeService"), (C1651030sxO) C17W8.LIZJ(context, C1651030sxO.class, "fansClubDataStore"), (GiftListSortDataStore) C17W8.LIZJ(context, GiftListSortDataStore.class, "listSortDataStore"), (GiftMVICarnivalDataStore) C17W8.LIZJ(context, GiftMVICarnivalDataStore.class, "giftMVICarnivalDataStore"), (GiftListPanelRepository) C17W8.LIZJ(context, GiftListPanelRepository.class, "giftListPanelRepository"), (GiftPanelMonitorService) C17W8.LIZJ(context, GiftPanelMonitorService.class, "giftPanelMonitorService"), (GiftOperationDataStore) C17W8.LIZJ(context, GiftOperationDataStore.class, "operationDataStore"), (GiftTopicDataStore) C17W8.LIZJ(context, GiftTopicDataStore.class, "topicDataStore"), (GiftScrollDataStore) C17W8.LIZJ(context, GiftScrollDataStore.class, "giftScrollDataStore"), (PropListService) C17W8.LIZJ(context, PropListService.class, "propListService"), (C1650010svk) C17W8.LIZJ(context, C1650010svk.class, "preloaderService"), (GiftSearchDataStore) C17W8.LIZJ(context, GiftSearchDataStore.class, "giftSearchDataStore"), (GiftMostlyUsedDataStore) C17W8.LIZJ(context, GiftMostlyUsedDataStore.class, "giftMostlyUsedDataStore"), (GiftTabDataStore) C17W8.LIZJ(context, GiftTabDataStore.class, "giftTabDataStore"), (GiftDefaultLocationInfoDataStore) C17W8.LIZJ(context, GiftDefaultLocationInfoDataStore.class, "defaultLocationInfoDataStore"));
            case 119:
                return new GiftMVIListViewModel((GiftMVIVerticalListViewModel) C17W8.LIZJ(context, GiftMVIVerticalListViewModel.class, "verticalView"));
            case 120:
                return new GiftMVIMinorsNoticeViewModel((C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "giftPanelLogService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case BuildConfig.VERSION_CODE /* 121 */:
                GiftScope giftScope = (GiftScope) C17W8.LIZJ(context, GiftPanelScope.class, "dataCenter");
                return new GiftMVIOnlineReceiverViewModel((C1647180srB) C17W8.LIZJ(context, C1647180srB.class, "selectReceiverService"), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "logService"), giftScope.getDataCenter(), (C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "giftListService"), (GiftReceiverRepoService) C17W8.LIZJ(context, GiftReceiverRepoService.class, "receiverRepoService"), (C1647370srU) C17W8.LIZJ(context, C1647370srU.class, "allMicService"), giftScope.getRoomContext(), (InterfaceC1643670slW) C17W8.LIZJ(context, InterfaceC1643670slW.class, "listPanelRepository"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 122:
                return new GiftMVIReceiverViewModel(((GiftScope) C17W8.LIZJ(context, GiftPanelScope.class, "dataCenter")).getDataCenter(), (GiftMVIOnlineReceiverViewModel) C17W8.LIZJ(context, GiftMVIOnlineReceiverViewModel.class, "stateMachineViewModel"), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "logService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"));
            case 123:
                return new GiftMVIRechargeViewModel(((GiftScope) C17W8.LIZJ(context, GiftPanelScope.class, "dataCenter")).getDataCenter(), (C1647600srr) C17W8.LIZJ(context, C1647600srr.class, "openDialogService"), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "giftPanelLogService"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"));
            case 124:
                return new GiftMVISearchViewModel((GiftSearchDataStore) C17W8.LIZJ(context, GiftSearchDataStore.class, "giftSearchDataStore"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (C1650130svw) C17W8.LIZJ(context, C1650130svw.class, "giftDIYDataStore"), (GiftCardDataStore) C17W8.LIZJ(context, GiftCardDataStore.class, "cardDataStore"), (InterfaceC1643320skx) C17W8.LIZJ(context, InterfaceC1643320skx.class, "giftListRepository"), (C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "giftListService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (C1649020su9) C17W8.LIZJ(context, C1649020su9.class, "panelSendGiftRepo"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"), (C1647460srd) C17W8.LIZJ(context, C1647460srd.class, "internalScopeService"), (InterfaceC1647930ssO) C17W8.LIZJ(context, InterfaceC1647930ssO.class, "giftExtraInterfaceMonitor"), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "giftPanelLogService"), (C1647370srU) C17W8.LIZJ(context, C1647370srU.class, "allMicService"), (SendGiftService) C17W8.LIZJ(context, SendGiftService.class, "giftSendService"), (C1646400spv) C17W8.LIZJ(context, C1646400spv.class, "sendPreCheckService"), (GiftGroupCardDataStore) C17W8.LIZJ(context, GiftGroupCardDataStore.class, "giftGroupCardDataStore"), (GiftConfirmService) C17W8.LIZJ(context, GiftConfirmService.class, "giftConfirmService"), (C1650530swa) C17W8.LIZJ(context, C1650530swa.class, "buffRepository"), (GiftMVICarnivalDataStore) C17W8.LIZJ(context, GiftMVICarnivalDataStore.class, "giftMVICarnivalDataStore"), (GiftListSortDataStore) C17W8.LIZJ(context, GiftListSortDataStore.class, "listSortDataStore"), (GiftListPanelRepository) C17W8.LIZJ(context, GiftListPanelRepository.class, "listPanelRepository"), (C1647180srB) C17W8.LIZJ(context, C1647180srB.class, "giftSelectReceiverService"), (C1647600srr) C17W8.LIZJ(context, C1647600srr.class, "openDialogService"));
            case 125:
                GiftPanelScope giftPanelScope = (GiftPanelScope) C17W8.LIZJ(context, GiftPanelScope.class, "dataCenter");
                return new GiftMVITabViewModel(giftPanelScope.getDataCenter(), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "giftPanelLogService"), (GiftLogService) C17W8.LIZJ(context, GiftLogService.class, "giftLogService"), (C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "giftListService"), (C1641850sia) C17W8.LIZJ(context, C1641850sia.class, "giftListRoomService"), giftPanelScope.getLocateGiftInfo(), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1643670slW) C17W8.LIZJ(context, InterfaceC1643670slW.class, "listPanelRepository"), (GiftListRepository) C17W8.LIZJ(context, GiftListRepository.class, "giftListRepository"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"), (GiftReceiverRepoService) C17W8.LIZJ(context, GiftReceiverRepoService.class, "receiverRepoService"), (PropListService) C17W8.LIZJ(context, PropListService.class, "propListService"), (GiftDataStorageService) C17W8.LIZJ(context, GiftDataStorageService.class, "dataStorageService"), (GiftExpansionControlsDataStore) C17W8.LIZJ(context, GiftExpansionControlsDataStore.class, "expansionControlsDataStore"), (GiftTopicDataStore) C17W8.LIZJ(context, GiftTopicDataStore.class, "giftTopicDataStore"), (C1643860slp) C17W8.LIZJ(context, C1643860slp.class, "giftTopicRepo"), (GiftSearchDataStore) C17W8.LIZJ(context, GiftSearchDataStore.class, "giftSearchDataStore"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"));
            case 126:
                return new GiftMVITopExchangeViewModel();
            case NitaOptAB.OPEN_ALL /* 127 */:
                return new GiftMVITopPanelViewModel((GiftTopPanelDataStore) C17W8.LIZJ(context, GiftTopPanelDataStore.class, "giftTopPanelDataStore"));
            case 128:
                return new GiftMVITopViewModel(C17W8.LIZ(context, InterfaceC21107317c4.class), ((GiftScope) C17W8.LIZJ(context, GiftPanelScope.class, "dataCenter")).getDataCenter(), (C1647600srr) C17W8.LIZJ(context, C1647600srr.class, "dialogService"), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "giftPanelLogService"), (C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "giftListService"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (C1641400shr) C17W8.LIZJ(context, C1641400shr.class, "giftPanelListTempRepo"), (C1647370srU) C17W8.LIZJ(context, C1647370srU.class, "giftAllMicService"), (InterfaceC1643670slW) C17W8.LIZJ(context, InterfaceC1643670slW.class, "giftListPanelRepository"), (GiftListRepository) C17W8.LIZJ(context, GiftListRepository.class, "giftListRepository"), (C1650130svw) C17W8.LIZJ(context, C1650130svw.class, "giftDiyDataStore"), (GiftMVICarnivalDataStore) C17W8.LIZJ(context, GiftMVICarnivalDataStore.class, "giftMVICarnivalDataStore"), (GiftListSortDataStore) C17W8.LIZJ(context, GiftListSortDataStore.class, "listSortDataStore"), (GiftTopicDataStore) C17W8.LIZJ(context, GiftTopicDataStore.class, "giftTopicDataStore"), (GiftScrollDataStore) C17W8.LIZJ(context, GiftScrollDataStore.class, "giftScrollDataStore"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"), (GiftSearchDataStore) C17W8.LIZJ(context, GiftSearchDataStore.class, "giftSearchDataStore"), (GiftMostlyUsedDataStore) C17W8.LIZJ(context, GiftMostlyUsedDataStore.class, "giftMostlyUsedDataStore"), (PropListService) C17W8.LIZJ(context, PropListService.class, "propListService"));
            case 129:
                return new GiftMVITopicViewModel((GiftTopicDataStore) C17W8.LIZJ(context, GiftTopicDataStore.class, "dataStore"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "dialogStateDataStore"));
            case 130:
                return new GiftMVIUserInfoViewModel((C1647370srU) C17W8.LIZJ(context, C1647370srU.class, "giftAllMicService"), (C1651960syt) C17W8.LIZJ(context, C1651960syt.class, "userInfoDataStore"), (GiftCardDataStore) C17W8.LIZJ(context, GiftCardDataStore.class, "giftCardDataStore"), (GiftGroupCardDataStore) C17W8.LIZJ(context, GiftGroupCardDataStore.class, "giftGroupCardDataStore"));
            case 131:
                GiftPanelScope giftPanelScope2 = (GiftPanelScope) C17W8.LIZJ(context, GiftPanelScope.class, "locateGiftInfo");
                return new GiftMVIVerticalListViewModel(giftPanelScope2.getLocateGiftInfo(), (C1649020su9) C17W8.LIZJ(context, C1649020su9.class, "panelSendGiftRepo"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), giftPanelScope2.getDataCenter(), (C1647460srd) C17W8.LIZJ(context, C1647460srd.class, "internalScopeService"), (C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "giftListService"), (PropListService) C17W8.LIZJ(context, PropListService.class, "propListService"), (C1651910syo) C17W8.LIZJ(context, C1651910syo.class, "giftTimerService"), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "giftPanelLogService"), (GiftPanelMonitorService) C17W8.LIZJ(context, GiftPanelMonitorService.class, "giftPanelMonitorService"), (C1647600srr) C17W8.LIZJ(context, C1647600srr.class, "openDialogService"), (C1646400spv) C17W8.LIZJ(context, C1646400spv.class, "sendPreCheckService"), (GiftReceiverRepoService) C17W8.LIZJ(context, GiftReceiverRepoService.class, "receiverRepoService"), (C1647370srU) C17W8.LIZJ(context, C1647370srU.class, "allMicService"), (SendGiftService) C17W8.LIZJ(context, SendGiftService.class, "giftSendService"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (GiftConfirmService) C17W8.LIZJ(context, GiftConfirmService.class, "giftConfirmService"), (C1650530swa) C17W8.LIZJ(context, C1650530swa.class, "buffRepository"), (C1641400shr) C17W8.LIZJ(context, C1641400shr.class, "giftPanelListTempRepo"), (C1650010svk) C17W8.LIZJ(context, C1650010svk.class, "giftPreloaderService"), (GiftListPanelRepository) C17W8.LIZJ(context, GiftListPanelRepository.class, "listPanelRepository"), (InterfaceC1643320skx) C17W8.LIZJ(context, InterfaceC1643320skx.class, "giftListRepository"), (GiftPanelViewPreloadService) C17W8.LIZJ(context, GiftPanelViewPreloadService.class, "panelPreloadService"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"), (C1650130svw) C17W8.LIZJ(context, C1650130svw.class, "giftDIYDataStore"), (GiftListFilterService) C17W8.LIZJ(context, GiftListFilterService.class, "giftListFilterService"), (GiftCardDataStore) C17W8.LIZJ(context, GiftCardDataStore.class, "cardDataStore"), (GiftMVICarnivalDataStore) C17W8.LIZJ(context, GiftMVICarnivalDataStore.class, "giftMVICarnivalDataStore"), (GiftListPagingService) C17W8.LIZJ(context, GiftListPagingService.class, "giftListPagingService"), (GiftGroupCardDataStore) C17W8.LIZJ(context, GiftGroupCardDataStore.class, "giftGroupCardDataStore"), (GiftDataStorageService) C17W8.LIZJ(context, GiftDataStorageService.class, "dataStorageService"), (GiftTopicDataStore) C17W8.LIZJ(context, GiftTopicDataStore.class, "giftTopicDataStore"), (C1643860slp) C17W8.LIZJ(context, C1643860slp.class, "giftTopicRepo"), (GiftListSortDataStore) C17W8.LIZJ(context, GiftListSortDataStore.class, "listSortDataStore"), (GiftScrollDataStore) C17W8.LIZJ(context, GiftScrollDataStore.class, "giftScrollDataStore"), (GiftPanelAssetDownloadDataStore) C17W8.LIZJ(context, GiftPanelAssetDownloadDataStore.class, "giftPanelAssetDownloadDataStore"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"), (InterfaceC1647930ssO) C17W8.LIZJ(context, InterfaceC1647930ssO.class, "giftExtraInterfaceMonitor"), (GiftSearchDataStore) C17W8.LIZJ(context, GiftSearchDataStore.class, "giftSearchDataStore"), (GiftMostlyUsedDataStore) C17W8.LIZJ(context, GiftMostlyUsedDataStore.class, "giftMostlyUsedDataStore"), (C1647180srB) C17W8.LIZJ(context, C1647180srB.class, "giftSelectReceiverService"), (GiftTabDataStore) C17W8.LIZJ(context, GiftTabDataStore.class, "giftTabDataStore"), (C1650180sw1) C17W8.LIZJ(context, C1650180sw1.class, "propTipService"));
            case 132:
                return new GiftPanelViewModel((GiftMVIReceiverViewModel) C17W8.LIZJ(context, GiftMVIReceiverViewModel.class, "receiverVM"), (GiftMVIListViewModel) C17W8.LIZJ(context, GiftMVIListViewModel.class, "listVM"), (GiftMVITabViewModel) C17W8.LIZJ(context, GiftMVITabViewModel.class, "tabVM"), (GiftMVIRechargeViewModel) C17W8.LIZJ(context, GiftMVIRechargeViewModel.class, "rechargeVM"), (GiftMVITopViewModel) C17W8.LIZJ(context, GiftMVITopViewModel.class, "topVM"), (GiftMVIMinorsNoticeViewModel) C17W8.LIZJ(context, GiftMVIMinorsNoticeViewModel.class, "noticeVM"), (GiftMVIDSNoticeViewModel) C17W8.LIZJ(context, GiftMVIDSNoticeViewModel.class, "dsNoticeVM"), (GiftMVITopExchangeViewModel) C17W8.LIZJ(context, GiftMVITopExchangeViewModel.class, "topExchangeVM"), (GiftPanelMonitorService) C17W8.LIZJ(context, GiftPanelMonitorService.class, "panelMonitorService"), (GiftMVIUserInfoViewModel) C17W8.LIZJ(context, GiftMVIUserInfoViewModel.class, "userInfoViewModel"), (GiftMVITopPanelViewModel) C17W8.LIZJ(context, GiftMVITopPanelViewModel.class, "topPanelViewModel"), (GiftMVIDynamicPanelViewModel) C17W8.LIZJ(context, GiftMVIDynamicPanelViewModel.class, "dynamicPanelViewModel"), (GiftMVITopicViewModel) C17W8.LIZJ(context, GiftMVITopicViewModel.class, "topicViewModel"), (GiftMVIDetailViewModel) C17W8.LIZJ(context, GiftMVIDetailViewModel.class, "detailViewModel"), (GiftGroupViewModel) C17W8.LIZJ(context, GiftGroupViewModel.class, "groupViewModel"), (GiftMVISearchViewModel) C17W8.LIZJ(context, GiftMVISearchViewModel.class, "giftSearchViewModel"), (C1647600srr) C17W8.LIZJ(context, C1647600srr.class, "dialogService"));
            case 133:
                return new GIftMVIActivityViewModel((C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "giftListService"), (InterfaceC1643320skx) C17W8.LIZJ(context, InterfaceC1643320skx.class, "giftListRepository"), (GiftMVICarnivalDataStore) C17W8.LIZJ(context, GiftMVICarnivalDataStore.class, "giftMVICarnivalDataStore"), (GiftTopicDataStore) C17W8.LIZJ(context, GiftTopicDataStore.class, "giftTopicDataStore"), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "giftPanelLogService"));
            case 134:
                return new GiftGroupViewModel((C1649020su9) C17W8.LIZJ(context, C1649020su9.class, "sendGiftRepo"), (C1647460srd) C17W8.LIZJ(context, C1647460srd.class, "internalScopeService"), (PropListService) C17W8.LIZJ(context, PropListService.class, "propListService"), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "giftPanelLogService"), (C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "giftListService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"), (C1647370srU) C17W8.LIZJ(context, C1647370srU.class, "allMicService"), (C1650530swa) C17W8.LIZJ(context, C1650530swa.class, "buffRepo"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (InterfaceC1643320skx) C17W8.LIZJ(context, InterfaceC1643320skx.class, "giftListRepo"), (GiftCardDataStore) C17W8.LIZJ(context, GiftCardDataStore.class, "cardDataStore"), (C1646400spv) C17W8.LIZJ(context, C1646400spv.class, "sendPreCheckService"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"), (GiftSearchDataStore) C17W8.LIZJ(context, GiftSearchDataStore.class, "giftSearchDataStore"), (GiftMostlyUsedDataStore) C17W8.LIZJ(context, GiftMostlyUsedDataStore.class, "giftMostlyUsedDataStore"));
            case 135:
                return new GiftMVIBannerViewModel(((GiftPanelScope) C17W8.LIZJ(context, GiftPanelScope.class, "locateGiftInfo")).getLocateGiftInfo(), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "logService"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (GiftListSortDataStore) C17W8.LIZJ(context, GiftListSortDataStore.class, "listSortDataStore"), (C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "listService"), (C1647370srU) C17W8.LIZJ(context, C1647370srU.class, "allMicService"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"));
            case 136:
                return new GiftMVIBuffCardContainerViewModel(((GiftPanelScope) C17W8.LIZJ(context, GiftPanelScope.class, "locateGiftInfo")).getLocateGiftInfo(), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "logService"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (GiftListSortDataStore) C17W8.LIZJ(context, GiftListSortDataStore.class, "listSortDataStore"), (C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "listService"), (C1647370srU) C17W8.LIZJ(context, C1647370srU.class, "allMicService"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"));
            case 137:
                return new GiftMVIBuffCardViewModel(((GiftPanelScope) C17W8.LIZJ(context, GiftPanelScope.class, "locateGiftInfo")).getLocateGiftInfo(), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "logService"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (C1647460srd) C17W8.LIZJ(context, C1647460srd.class, "internalScopeService"), (GiftMVIMarketingUseCase) C17W8.LIZJ(context, GiftMVIMarketingUseCase.class, "giftMarketingUseCase"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"));
            case 138:
                return new GiftMVICarnivalTopViewModel((GiftMVICarnivalDataStore) C17W8.LIZJ(context, GiftMVICarnivalDataStore.class, "giftMVICarnivalDataStore"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"));
            case 139:
                return new GiftMVICarouselViewModel(((GiftPanelScope) C17W8.LIZJ(context, GiftPanelScope.class, "locateGiftInfo")).getLocateGiftInfo(), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "logService"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"));
            case 140:
                return new GiftMVICollectionViewModel(((GiftPanelScope) C17W8.LIZJ(context, GiftPanelScope.class, "locateGiftInfo")).getLocateGiftInfo(), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "logService"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"));
            case 141:
                return new GiftMVICustomTopViewModel((GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"));
            case 142:
                return new GiftMVIDIYCardContainerViewModel(((GiftPanelScope) C17W8.LIZJ(context, GiftPanelScope.class, "locateGiftInfo")).getLocateGiftInfo(), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "logService"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (GiftListSortDataStore) C17W8.LIZJ(context, GiftListSortDataStore.class, "listSortDataStore"), (C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "listService"), (C1647370srU) C17W8.LIZJ(context, C1647370srU.class, "allMicService"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"));
            case 143:
                GiftPanelScope giftPanelScope3 = (GiftPanelScope) C17W8.LIZJ(context, GiftPanelScope.class, "dataCenter");
                return new GiftMVIDIYTopViewModel((C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "giftPanelLogService"), (GiftLogService) C17W8.LIZJ(context, GiftLogService.class, "giftLogService"), (AssetsService) C17W8.LIZJ(context, AssetsService.class, "assertService"), giftPanelScope3.getDataCenter(), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), giftPanelScope3.getLocateGiftInfo(), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (C1649750svK) C17W8.LIZJ(context, C1649750svK.class, "giftDIYService"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"), (GiftMVIMarketingUseCase) C17W8.LIZJ(context, GiftMVIMarketingUseCase.class, "giftMarketingUseCase"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"));
            case 144:
                return new GiftMVIEmptyTopViewModel(((GiftScope) C17W8.LIZJ(context, GiftPanelScope.class, "dataCenter")).getDataCenter(), (C1647600srr) C17W8.LIZJ(context, C1647600srr.class, "openDialogService"), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "giftPanelLogService"), (GiftInRoomService) C17W8.LIZJ(context, GiftInRoomService.class, "giftInRoomService"));
            case 145:
                return new GiftMVIGroupCardViewModel(((GiftPanelScope) C17W8.LIZJ(context, GiftPanelScope.class, "locateGiftInfo")).getLocateGiftInfo(), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "logService"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"));
            case 146:
                return new GiftMVIGroupViewModel((C1649020su9) C17W8.LIZJ(context, C1649020su9.class, "sendGiftRepo"), (C1647460srd) C17W8.LIZJ(context, C1647460srd.class, "internalScopeService"), (PropListService) C17W8.LIZJ(context, PropListService.class, "propListService"), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "giftPanelLogService"), (C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "giftListService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (C1647370srU) C17W8.LIZJ(context, C1647370srU.class, "allMicService"), (C1650530swa) C17W8.LIZJ(context, C1650530swa.class, "buffRepo"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (InterfaceC1643320skx) C17W8.LIZJ(context, InterfaceC1643320skx.class, "giftListRepo"), (GiftCardDataStore) C17W8.LIZJ(context, GiftCardDataStore.class, "cardDataStore"), (C1646400spv) C17W8.LIZJ(context, C1646400spv.class, "sendPreCheckService"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"), (GiftMostlyUsedDataStore) C17W8.LIZJ(context, GiftMostlyUsedDataStore.class, "giftMostlyUsedDataStore"));
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return new GiftMVILynxTouchViewModel((C1647370srU) C17W8.LIZJ(context, C1647370srU.class, "giftAllMicService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomService"), (C17PT) C17W8.LIZJ(context, C17PT.class, "userService"), (GiftCardDataStore) C17W8.LIZJ(context, GiftCardDataStore.class, "giftCardDataStore"), (GiftGroupCardDataStore) C17W8.LIZJ(context, GiftGroupCardDataStore.class, "giftGroupCardDataStore"));
            case 148:
                return new GiftMVISeriesViewModel((GiftMVISeriesUseCase) C17W8.LIZJ(context, GiftMVISeriesUseCase.class, "seriesUseCase"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (C1641400shr) C17W8.LIZJ(context, C1641400shr.class, "giftPanelListTempRepo"), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "giftPanelLogService"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"), (GiftListRepository) C17W8.LIZJ(context, GiftListRepository.class, "giftListRepository"), (InterfaceC1643670slW) C17W8.LIZJ(context, InterfaceC1643670slW.class, "giftListPanelRepository"), (GiftListSortDataStore) C17W8.LIZJ(context, GiftListSortDataStore.class, "listSortDataStore"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"));
            case 149:
                return new GiftMVITopDetailViewModel();
            case 150:
                return new GiftMarketingViewModel((GiftMVIMarketingUseCase) C17W8.LIZJ(context, GiftMVIMarketingUseCase.class, "giftMarketingUseCase"), (GiftDialogStateDataStore) C17W8.LIZJ(context, GiftDialogStateDataStore.class, "giftDialogStateDataStore"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (C1650130svw) C17W8.LIZJ(context, C1650130svw.class, "giftDiyDataStore"), (GiftListSortDataStore) C17W8.LIZJ(context, GiftListSortDataStore.class, "listSortDataStore"), (C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "listService"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"));
            case 151:
                return new C1642730sk0((GiftListFilterService) C17W8.LIZJ(context, GiftListFilterService.class, "listFilterService"));
            case 152:
                return new GiftConfirmService(((GiftScope) C17W8.LIZJ(context, GiftPanelScope.class, "context")).getContext());
            case 153:
                return new GiftMostlyUsedDataStore((GiftListPreLoadService) C17W8.LIZJ(context, GiftListPreLoadService.class, "giftListPreloadService"), (GiftMostlyUsedRepo) C17W8.LIZJ(context, GiftMostlyUsedRepo.class, "giftMostlyUsedRepo"));
            case 154:
                GiftPanelScope giftPanelScope4 = (GiftPanelScope) C17W8.LIZJ(context, GiftPanelScope.class, "giftLogExtra");
                return new C1645770sou(giftPanelScope4.getGiftLogExtra(), giftPanelScope4.getDataCenter(), (GiftLogService) C17W8.LIZJ(context, GiftLogService.class, "giftLogService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"), (GiftReceiverRepoService) C17W8.LIZJ(context, GiftReceiverRepoService.class, "receiverRepoService"), (C1647370srU) C17W8.LIZJ(context, C1647370srU.class, "allMicService"), (PropListService) C17W8.LIZJ(context, PropListService.class, "propListService"), (GiftDataStorageService) C17W8.LIZJ(context, GiftDataStorageService.class, "dataStorageService"), (C1635830sYs) C17W8.LIZJ(context, C1635830sYs.class, "panelLogAggregationService"), (GiftListSortDataStore) C17W8.LIZJ(context, GiftListSortDataStore.class, "giftPanelSortDataStore"), (GroupLiveReceiverService) C17W8.LIZJ(context, GroupLiveReceiverService.class, "groupLiveReceiverService"), (C1643550slK) C17W8.LIZJ(context, C1643550slK.class, "giftListSortService"), (GiftStickerSortService) C17W8.LIZJ(context, GiftStickerSortService.class, "giftStickerSortService"));
            case 155:
                return new GiftPanelMetrics();
            case 156:
                return new GiftPanelMonitorService((GiftInRoomService) C17W8.LIZJ(context, GiftInRoomService.class, "giftInRoomService"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (GiftPanelMetrics) C17W8.LIZJ(context, GiftPanelMetrics.class, "giftPanelMetrics"), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "panelLogService"), (C1650010svk) C17W8.LIZJ(context, C1650010svk.class, "giftPreloaderService"), (SendGiftRelationService) C17W8.LIZJ(context, SendGiftRelationService.class, "sendGiftRelationService"), (GiftDataStorageService) C17W8.LIZJ(context, GiftDataStorageService.class, "dataStorageService"));
            case 157:
                return new C1647590srq((GiftPanelScope) C17W8.LIZJ(context, GiftPanelScope.class, "scope"), ((GiftScope) C17W8.LIZJ(context, GiftPanelScope.class, "mDataCenter")).getDataCenter(), (ToolbarGiftBehavior) C17W8.LIZJ(context, ToolbarGiftBehavior.class, "toolbarGiftBehavior"), (C1647460srd) C17W8.LIZJ(context, C1647460srd.class, "internalScopeService"), (C1645770sou) C17W8.LIZJ(context, C1645770sou.class, "giftPanelLogService"), (C1642720sjz) C17W8.LIZJ(context, C1642720sjz.class, "giftMVIFacade"), (C1647430sra) C17W8.LIZJ(context, C1647430sra.class, "receiverModeService"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"), (InterfaceC1647930ssO) C17W8.LIZJ(context, InterfaceC1647930ssO.class, "giftExtraInterfaceMonitor"));
            case 158:
                return new C14RS();
            case 159:
                return new C1651910syo((GiftPanelScope) C17W8.LIZJ(context, GiftPanelScope.class, "scope"));
            case BalanceExecutionNormalLow.ID /* 160 */:
                return new C1650180sw1((C1649250suW) C17W8.LIZJ(context, C1649250suW.class, "receiverService"), (PropListService) C17W8.LIZJ(context, PropListService.class, "propListService"));
            case 161:
                return new C468180IHl();
            case 162:
                final Context context2 = ((GiftScope) C17W8.LIZJ(context, GiftScope.class, "context")).getContext();
                final ASRManagerService aSRManagerService = (ASRManagerService) C17W8.LIZJ(context, ASRManagerService.class, "asrService");
                return new C07VH(context2, aSRManagerService) { // from class: X.0swg
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(aSRManagerService, "asrService");
                    }
                };
            case 163:
                return new ASRManagerService((C468180IHl) C17W8.LIZJ(context, C468180IHl.class, "giftASREventTracker"));
            case 164:
                GiftScope giftScope2 = (GiftScope) C17W8.LIZJ(context, GiftScope.class, "dataCenter");
                return new BigGiftPluginManager((BigGiftViewModel) C17W8.LIZJ(context, BigGiftViewModel.class, "viewModel"), (C1647460srd) C17W8.LIZJ(context, C1647460srd.class, "giftInternalScopeService"), (InterfaceC1649530suy) C17W8.LIZJ(context, InterfaceC1649530suy.class, "carnivalMessageService"), (C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "giftListService"), giftScope2.getDataCenter(), giftScope2.getContext(), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (C1644460smn) C17W8.LIZJ(context, C1644460smn.class, "livePetGiftPlugin"));
            case 165:
                return new BigGiftViewModel((C1646400spv) C17W8.LIZJ(context, C1646400spv.class, "giftSendPreCheckService"), (DialogAfterSendService) C17W8.LIZJ(context, DialogAfterSendService.class, "dialogAfterSendService"), (FePageAfterSendService) C17W8.LIZJ(context, FePageAfterSendService.class, "fePageAfterSendService"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (InterfaceC1649530suy) C17W8.LIZJ(context, InterfaceC1649530suy.class, "carnivalInRoomMessageService"));
            case 166:
                return new C1483690obU((C1483680obT) C17W8.LIZJ(context, C1483680obT.class, "externalService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 167:
                final InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService");
                final GiftScope giftScope3 = (GiftScope) C17W8.LIZJ(context, GiftScope.class, "giftScope");
                return new C07VH(interfaceC1642330sjM, giftScope3) { // from class: X.0swE
                    public final InterfaceC1642330sjM a;
                    public final GiftScope b;
                    public GroupScope c;

                    @Override // X.C07VH
                    public final void onStart() {
                        GiftScope giftScope4 = this.b;
                        if (C21234017wV.LIZIZ(giftScope4) && giftScope4 != null) {
                            GroupScope.__ScopeImpl __scopeimpl = new GroupScope.__ScopeImpl(this.b);
                            __scopeimpl.__buildScope();
                            C21234017wV.LIZ(__scopeimpl);
                            this.c = __scopeimpl;
                        }
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                        GroupScope groupScope = this.c;
                        if (groupScope != null && C21234017wV.LIZIZ(groupScope)) {
                            C21234017wV.LIZJ(groupScope);
                        }
                        this.c = null;
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC1642330sjM, "roomDataService");
                        Intrinsics.checkNotNullParameter(giftScope3, "giftScope");
                        this.a = interfaceC1642330sjM;
                        this.b = giftScope3;
                    }
                };
            case 168:
                GiftScope giftScope4 = (GiftScope) C17W8.LIZJ(context, GiftScope.class, "context");
                return new C1644460smn(giftScope4.getContext(), giftScope4.getDataCenter(), (C1647460srd) C17W8.LIZJ(context, C1647460srd.class, "giftInternalScopeService"), (C1647600srr) C17W8.LIZJ(context, C1647600srr.class, "openDialogService"));
            case 169:
                return new AnchorTrayPostEffectService((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 170:
                return new C1642520sjf();
            case 171:
                return new C1650130svw();
            case 172:
                return new CarnivalEventTracker((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1649530suy) C17W8.LIZJ(context, InterfaceC1649530suy.class, "carnivalInRoomMessageService"));
            case 173:
                return new C1646400spv((GiftReceiverRepoService) C17W8.LIZJ(context, GiftReceiverRepoService.class, "receiverRepoService"), (C1647370srU) C17W8.LIZJ(context, C1647370srU.class, "allMicService"), (AssetsService) C17W8.LIZJ(context, AssetsService.class, "assetService"), (C1650130svw) C17W8.LIZJ(context, C1650130svw.class, "diyDataStore"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (C1642790sk6) C17W8.LIZJ(context, C1642790sk6.class, "giftTransactionMonitor"), (C1647440srb) C17W8.LIZJ(context, C1647440srb.class, "receiverService"));
            case 174:
                return new GiftPanelViewPreloadService(((GiftScope) C17W8.LIZJ(context, GiftScope.class, "context")).getContext(), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 175:
                return new C1650010svk(((GiftScope) C17W8.LIZJ(context, GiftScope.class, "context")).getContext(), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (GiftListPanelRepository) C17W8.LIZJ(context, GiftListPanelRepository.class, "listPanelRepository"), (C1645850sp2) C17W8.LIZJ(context, C1645850sp2.class, "recommendReceiverService"), (C1647180srB) C17W8.LIZJ(context, C1647180srB.class, "selectReceiverService"), (SendGiftRelationService) C17W8.LIZJ(context, SendGiftRelationService.class, "sendGiftRelationService"));
            case 176:
                return new GiftExtraRepo((GiftScope) C17W8.LIZJ(context, GiftScope.class, "scope"), (InterfaceC1648100ssf) C17W8.LIZJ(context, InterfaceC1648100ssf.class, "revUplinkCompat"), (C1651070sxS) C17W8.LIZJ(context, C1651070sxS.class, "pageExtraDataSource"));
            case 177:
                return new GiftMostlyUsedRepo((InterfaceC1643320skx) C17W8.LIZJ(context, InterfaceC1643320skx.class, "giftListRepository"), (C1647440srb) C17W8.LIZJ(context, C1647440srb.class, "giftReceiverService"));
            case 178:
                return new C1647440srb((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (C1647370srU) C17W8.LIZJ(context, C1647370srU.class, "allMicService"), (C1647180srB) C17W8.LIZJ(context, C1647180srB.class, "selectReceiverService"), (C1647180srB) C17W8.LIZJ(context, C1647180srB.class, "giftSelectReceiverService"));
            case 179:
                return new C1643860slp();
            case 180:
                return new C1651070sxS();
            case 181:
                return new C1647370srU((GiftReceiverRepoService) C17W8.LIZJ(context, GiftReceiverRepoService.class, "giftReceiverRepoService"), (GiftScope) C17W8.LIZJ(context, GiftScope.class, "scope"), (GiftLogService) C17W8.LIZJ(context, GiftLogService.class, "logService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 182:
                return new C269470AaU((InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "roomMessageService"), (C1645850sp2) C17W8.LIZJ(context, C1645850sp2.class, "recommendReceiverService"));
            case 183:
                return new C1640770sgq();
            case 184:
                return new C1647430sra((GiftReceiverRepoService) C17W8.LIZJ(context, GiftReceiverRepoService.class, "receiverRepoService"), (GiftScope) C17W8.LIZJ(context, GiftScope.class, "scope"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (C1647370srU) C17W8.LIZJ(context, C1647370srU.class, "allMicService"), (C1647440srb) C17W8.LIZJ(context, C1647440srb.class, "receiverService"));
            case 185:
                return new GiftReceiverRepoService((GiftScope) C17W8.LIZJ(context, GiftScope.class, "scope"), ((GiftScope) C17W8.LIZJ(context, GiftScope.class, "dataCenter")).getDataCenter(), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "roomMessageService"), (ILinkService) C17W8.LIZJ(context, ILinkService.class, "revlinkService"), (InterfaceC20905216kZ) C17W8.LIZJ(context, InterfaceC20905216kZ.class, "pkAudienceService"), (GroupLiveReceiverService) C17W8.LIZJ(context, GroupLiveReceiverService.class, "groupLiveReceiverService"));
            case 186:
                return new C1645850sp2((GiftReceiverRepoService) C17W8.LIZJ(context, GiftReceiverRepoService.class, "giftReceiverRepoService"), (GiftLogService) C17W8.LIZJ(context, GiftLogService.class, "giftLogService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 187:
                return new C1647180srB((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (GiftReceiverRepoService) C17W8.LIZJ(context, GiftReceiverRepoService.class, "giftReceiverRepoService"), (C1647370srU) C17W8.LIZJ(context, C1647370srU.class, "allMicService"), (GiftLogService) C17W8.LIZJ(context, GiftLogService.class, "logService"));
            case 188:
                return new GroupLiveReceiverService((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 189:
                return new C1650230sw6();
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return new AtmosphereDataStore((GiftScope) C17W8.LIZJ(context, GiftScope.class, "giftScope"));
            case 191:
                return new AtmosphereFacade((GiftScope) C17W8.LIZJ(context, GiftScope.class, "scope"));
            case 192:
                return new C21103217bP((AtmosphereDataStore) C17W8.LIZJ(context, AtmosphereDataStore.class, "dataStore"));
            case 193:
                return new C17MF((GiftScope) C17W8.LIZJ(context, GiftScope.class, "scope"), ((GiftScope) C17W8.LIZJ(context, GiftScope.class, "context")).getContext());
            case 194:
                return new GiftWallPreRequestManager((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (SendGiftRelationService) C17W8.LIZJ(context, SendGiftRelationService.class, "sendGiftRelationService"));
            case 195:
                return new C1637810sc4(((GiftScope) C17W8.LIZJ(context, GiftScope.class, "context")).getContext());
            case 196:
                return new C21045417Hd((GiftScope) C17W8.LIZJ(context, GiftScope.class, "giftScope"));
            case 197:
                return new C1642790sk6((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 198:
                return new ToolbarGiftBehavior(((GiftScope) C17W8.LIZJ(context, GiftScope.class, "context")).getContext(), (InterfaceC1644080smB) C17W8.LIZJ(context, InterfaceC1644080smB.class, "bubbleService"), (InterfaceC1643890sls) C17W8.LIZJ(context, InterfaceC1643890sls.class, "toolbarService"), (GiftListPreLoadService) C17W8.LIZJ(context, GiftListPreLoadService.class, "giftListPreLoadService"), (GiftPanelViewPreloadService) C17W8.LIZJ(context, GiftPanelViewPreloadService.class, "giftPanelViewPreloadService"), (GiftListCacheRepo) C17W8.LIZJ(context, GiftListCacheRepo.class, "listGlobalCacheRepo"), (C1647600srr) C17W8.LIZJ(context, C1647600srr.class, "openDialogService"), (C1647510sri) C17W8.LIZJ(context, C1647510sri.class, "anchorGiftPanelProviderService"));
            case 199:
                return new C1419030mvC();
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return new C1638120scZ((AssetsService) C17W8.LIZJ(context, AssetsService.class, "assetsService"));
            case 201:
                return new C1641300shh((AssetsService) C17W8.LIZJ(context, AssetsService.class, "assetsService"));
            case 202:
                return new CarnivalMessageService((InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "roomMessageService"), (GiftReceiverRepoService) C17W8.LIZJ(context, GiftReceiverRepoService.class, "giftReceiverRepoService"), (C1647180srB) C17W8.LIZJ(context, C1647180srB.class, "giftSelectReceiverService"), (C1645850sp2) C17W8.LIZJ(context, C1645850sp2.class, "giftRecommendReceiverService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 203:
                return new C0ZNY();
            case 204:
                return new DialogAfterSendService();
            case 205:
                return new C07VH() { // from class: X.0QEn
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                        final C671480QFj c671480QFj = (C671480QFj) C1486800ogV.LIZ(C671480QFj.class);
                        Disposable disposable = c671480QFj.b;
                        if ((disposable != null && !disposable.isDisposed()) || !c671480QFj.c) {
                            return;
                        }
                        c671480QFj.c = false;
                        c671480QFj.b = Single.create(new SingleOnSubscribe() { // from class: X.0PPR
                            @Override // io.reactivex.SingleOnSubscribe
                            public final void subscribe(SingleEmitter<Unit> it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                for (Map.Entry<String, Integer> entry : c671480QFj.a.entrySet()) {
                                    entry.getKey();
                                    Downloader.getInstance(C1621630sBy.LJI()).cancel(entry.getValue().intValue());
                                }
                                c671480QFj.getClass();
                                String absolutePath = C1621630sBy.LJI().getDir("activity_image", 0).getAbsolutePath();
                                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                File file = new File(absolutePath);
                                if (file.exists() && file.isDirectory()) {
                                    File[] fileArrListFiles = file.listFiles();
                                    if (fileArrListFiles != null) {
                                        Iterator it2 = ArrayIteratorKt.iterator(fileArrListFiles);
                                        while (it2.hasNext()) {
                                            File file2 = (File) it2.next();
                                            if (file2.exists()) {
                                                Intrinsics.checkNotNull(file2);
                                                C0PPS.LIZIZ(file2);
                                            }
                                        }
                                    }
                                    it.onSuccess(Unit.INSTANCE);
                                }
                            }
                        }).observeOn(Schedulers.io()).subscribe();
                    }
                };
            case 206:
                return new C0QH2();
            case 207:
                return new FePageAfterSendService();
            case 208:
                return new C1640820sgv((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (GiftScope) C17W8.LIZJ(context, GiftScope.class, "scope"));
            case 209:
                return new GiftClientAIIntegratedService((C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "giftListService"));
            case 210:
                return new C1649750svK((C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "giftListService"), (InterfaceC1643320skx) C17W8.LIZJ(context, InterfaceC1643320skx.class, "giftListRepo"), (C1650130svw) C17W8.LIZJ(context, C1650130svw.class, "giftDiyDataStore"));
            case 211:
                return new C1640340sg9();
            case 212:
                return new GiftDataStorageService((SendGiftRelationService) C17W8.LIZJ(context, SendGiftRelationService.class, "sendGiftRelationService"));
            case 213:
                GiftScope giftScope5 = (GiftScope) C17W8.LIZJ(context, GiftScope.class, "context");
                return new GiftEventService((GiftReceiverRepoService) C17W8.LIZJ(context, GiftReceiverRepoService.class, "receiverRepoService"), (C1647600srr) C17W8.LIZJ(context, C1647600srr.class, "openDialogService"), giftScope5.getContext(), giftScope5.getDataCenter(), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 214:
                return new GiftInRoomService((C1647600srr) C17W8.LIZJ(context, C1647600srr.class, "dialogService"), (GiftReceiverRepoService) C17W8.LIZJ(context, GiftReceiverRepoService.class, "receiverRepoService"), (C1644650sn6) C17W8.LIZJ(context, C1644650sn6.class, "giftlinkModeBroadcastService"));
            case 215:
                GiftScope giftScope6 = (GiftScope) C17W8.LIZJ(context, GiftScope.class, "context");
                return new C1647460srd(giftScope6.getContext(), giftScope6.getDataCenter());
            case 216:
                return new C1644650sn6(((GiftScope) C17W8.LIZJ(context, GiftScope.class, "dataCenter")).getDataCenter());
            case 217:
                return new GiftListPreLoadService((C1645850sp2) C17W8.LIZJ(context, C1645850sp2.class, "recommendReceiverService"), (C1647180srB) C17W8.LIZJ(context, C1647180srB.class, "selectReceiverService"), ((GiftScope) C17W8.LIZJ(context, GiftScope.class, "mDataCenter")).getDataCenter(), (InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "roomDataService"));
            case 218:
                return new C1643550slK((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 219:
                return new GiftLogService((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 220:
                return new C1643840sln();
            case 221:
                GiftScope giftScope7 = (GiftScope) C17W8.LIZJ(context, GiftScope.class, "context");
                return new C1640580sgX(giftScope7.getContext(), giftScope7.getDataCenter(), (GiftEventService) C17W8.LIZJ(context, GiftEventService.class, "giftEventService"), (C1647600srr) C17W8.LIZJ(context, C1647600srr.class, "OpenDialogService"), (C1638120scZ) C17W8.LIZJ(context, C1638120scZ.class, "giftTrayMessageService"), (InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "roomMessageService"), (AssetsService) C17W8.LIZJ(context, AssetsService.class, "assetsService"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (AssetsInterceptorNew) C17W8.LIZJ(context, AssetsInterceptorNew.class, "assetsInterceptorNew"), (C21045817Hh) C17W8.LIZJ(context, C21045817Hh.class, "pkBattlePropCardService"), (InteractEffectService) C17W8.LIZJ(context, InteractEffectService.class, "interactEffectService"), (C1643550slK) C17W8.LIZJ(context, C1643550slK.class, "giftListSortService"), (InterfaceC21103617bT) C17W8.LIZJ(context, InterfaceC21103617bT.class, "revInteractEffectService"), (C1647440srb) C17W8.LIZJ(context, C1647440srb.class, "receiverService"));
            case 222:
                return new C1635830sYs();
            case 223:
                return new GiftRoomEffectSwitchService();
            case 224:
                return new InteractEffectService((InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "roomService"));
            case 225:
                return new C1640090sfk((AssetsService) C17W8.LIZJ(context, AssetsService.class, "assetsService"), (C1641720siN) C17W8.LIZJ(context, C1641720siN.class, "resourceRoomService"));
            case 226:
                GiftScope giftScope8 = (GiftScope) C17W8.LIZJ(context, GiftScope.class, "context");
                return new C1647600srr((GiftScope) C17W8.LIZJ(context, GiftScope.class, "scope"), giftScope8.getContext(), giftScope8.getDataCenter(), (C1647370srU) C17W8.LIZJ(context, C1647370srU.class, "allMicService"), (GiftReceiverRepoService) C17W8.LIZJ(context, GiftReceiverRepoService.class, "receiverRepoService"), (GiftPanelViewPreloadService) C17W8.LIZJ(context, GiftPanelViewPreloadService.class, "panelPreloadService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (GiftExtraRepo) C17W8.LIZJ(context, GiftExtraRepo.class, "giftExtraRepo"), (C1645850sp2) C17W8.LIZJ(context, C1645850sp2.class, "recommendReceiverService"), (C1647180srB) C17W8.LIZJ(context, C1647180srB.class, "selectReceiverService"), (GiftClientAIIntegratedService) C17W8.LIZJ(context, GiftClientAIIntegratedService.class, "giftClientAiIntegratedService"));
            case 227:
                return new C21045817Hh();
            case 228:
                return new PropListService((GiftScope) C17W8.LIZJ(context, GiftScope.class, "scope"));
            case 229:
                return new SendGiftService((GiftScope) C17W8.LIZJ(context, GiftScope.class, "scope"), ((GiftScope) C17W8.LIZJ(context, GiftScope.class, "dataCenter")).getDataCenter(), (C1647440srb) C17W8.LIZJ(context, C1647440srb.class, "receiverService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (GiftReceiverRepoService) C17W8.LIZJ(context, GiftReceiverRepoService.class, "giftReceiverRepoService"));
            case 230:
                return new TopAssetMsgService((InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "roomMessageService"), (InterfaceC1480300oW1) C17W8.LIZJ(context, InterfaceC1480300oW1.class, "effectService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 231:
                return new C1626880sKR();
            case 232:
                return new GiftSEISortService((C1643550slK) C17W8.LIZJ(context, C1643550slK.class, "giftListSortService"), (InterfaceC21066517Pg) C17W8.LIZJ(context, InterfaceC21066517Pg.class, "seiService"));
            case 233:
                return new GiftStickerSortService((C1643550slK) C17W8.LIZJ(context, C1643550slK.class, "giftListSortService"), (InterfaceC1643320skx) C17W8.LIZJ(context, InterfaceC1643320skx.class, "giftListRepository"), (C1643770slg) C17W8.LIZJ(context, C1643770slg.class, "giftListService"));
            case 234:
                return new C1485320oe7((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"));
            case 235:
                final InterfaceC1636450sZs interfaceC1636450sZs = (InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "roomDataService");
                return new C07VH(interfaceC1636450sZs) { // from class: X.0sZv
                    public final InterfaceC1636450sZs a;
                    public final GiftEffectRepo b;
                    public final CompositeDisposable c;

                    @Override // X.C07VH
                    public final void onStop() {
                        this.c.clear();
                    }

                    @Override // X.C07VH
                    public final void onStart() {
                        if (this.a.isAnchor() && !C1649330sue.LJIJI()) {
                            GiftEffectRepo giftEffectRepo = this.b;
                            String idStr = this.a.k6().getIdStr();
                            giftEffectRepo.getClass();
                            DisposableKt.bind(GiftEffectRepo.LIZJ(idStr, true).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(), this.c);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC1636450sZs, "roomDataService");
                        this.a = interfaceC1636450sZs;
                        this.b = new GiftEffectRepo();
                        this.c = new CompositeDisposable();
                    }
                };
            case 236:
                Object objLIZJ2 = C17W8.LIZJ(context, GiftScope.class, "context");
                C17W8.LIZIZ(context, DataCenter.class);
                return new C1648820stp(((GiftScope) objLIZJ2).getContext());
            case 237:
                return new FormatGiftListService((GiftScope) C17W8.LIZJ(context, GiftScope.class, "scope"), (InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "revRoomService"));
            case 238:
                GiftScope giftScope9 = (GiftScope) C17W8.LIZJ(context, GiftScope.class, "context");
                return new C1648490stI((GiftScope) C17W8.LIZJ(context, GiftScope.class, "scope"), giftScope9.getContext(), giftScope9.getDataCenter());
            case 239:
                Object objLIZJ3 = C17W8.LIZJ(context, FormatGiftPanelScope.class, "context");
                return new FormatGiftListViewModel(((GiftScope) objLIZJ3).getContext(), (DataCenter) C17W8.LIZIZ(context, DataCenter.class));
            case ReportExperiment.MASK_REPORT /* 240 */:
                Object objLIZJ4 = C17W8.LIZJ(context, FormatGiftPanelScope.class, "context");
                return new C1648380st7(((GiftScope) objLIZJ4).getContext(), (DataCenter) C17W8.LIZIZ(context, DataCenter.class));
            case 241:
                GiftScope giftScope10 = (GiftScope) C17W8.LIZJ(context, FormatGiftPanelScope.class, "context");
                return new FormatGiftReceiverViewModel(giftScope10.getContext(), giftScope10.getDataCenter());
            case 242:
                return new FormatGiftTabViewModel(((GiftScope) C17W8.LIZJ(context, FormatGiftPanelScope.class, "context")).getContext());
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Undefined service index ");
                sb.append(serviceFactoryIndex);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
