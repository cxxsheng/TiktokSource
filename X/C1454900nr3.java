package X;

import Y.AConsumerS134S0100000_47;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS232S0000000_19;
import Y.AFunctionS235S0000000_30;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.byted.cast.common.api.IBrowseListener;
import com.byted.cast.common.api.IConnectListener;
import com.byted.cast.common.api.ILogger;
import com.byted.cast.common.api.MirrorInfo;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IInitListener;
import com.byted.cast.common.source.IMirrorListener;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.source.Statistics;
import com.bytedance.android.live.broadcast.AnchorBizPanelService;
import com.bytedance.android.live.broadcast.BroadcastCastService;
import com.bytedance.android.live.broadcast.BroadcastCommonService;
import com.bytedance.android.live.broadcast.BroadcastEffectService;
import com.bytedance.android.live.broadcast.BroadcastStreamFragment;
import com.bytedance.android.live.broadcast.LiveGameDiscoverDialogFragment;
import com.bytedance.android.live.broadcast.VideoBroadcastStreamFragment;
import com.bytedance.android.live.broadcast.api.CheckRoomApi;
import com.bytedance.android.live.broadcast.api.IAnchorBizPanelService;
import com.bytedance.android.live.broadcast.api.IGameCPPreviewService;
import com.bytedance.android.live.broadcast.api.IXTBroadcastService;
import com.bytedance.android.live.broadcast.api.LiveForenoticeApi;
import com.bytedance.android.live.broadcast.api.interacttools.IBroadcastInteractToolsService;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.api.model.LiveToolbarMountType;
import com.bytedance.android.live.broadcast.api.model.MiniGame;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.broadcast.api.model.StartLiveVisibilityUserList;
import com.bytedance.android.live.broadcast.api.scope.BroadcastGlobalScope;
import com.bytedance.android.live.broadcast.api.scope.BroadcastOnlyGlobalScope;
import com.bytedance.android.live.broadcast.api.stable.AnchorStrategy;
import com.bytedance.android.live.broadcast.bgbroadcast.BgBroadcastServiceImpl;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.BgBrowseMirrorFragment;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.BgMirrorFragment;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategoryDialog;
import com.bytedance.android.live.broadcast.dialog.ForenoticeEntryDialog;
import com.bytedance.android.live.broadcast.dialog.ForenoticeSettingDialog;
import com.bytedance.android.live.broadcast.dialog.IllegalReviewDialog;
import com.bytedance.android.live.broadcast.dialog.PrivilegeSettingDetailDialog;
import com.bytedance.android.live.broadcast.floatview.BroadcastFloatWindowManager;
import com.bytedance.android.live.broadcast.floatview.BroadcastFloatWindowWidget;
import com.bytedance.android.live.broadcast.floatview.BroadcastVideoFloatWindowManager;
import com.bytedance.android.live.broadcast.minigame.BroadcastMiniGameInternalService;
import com.bytedance.android.live.broadcast.preview.ILiveCamera;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.api.StartLiveVisibilityApi;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityServiceWidget;
import com.bytedance.android.live.broadcast.preview.jsb.PaidPreviewVisibilityOptionsMethod;
import com.bytedance.android.live.broadcast.preview.ui.replay.ReplayToolbarVisibilitySettingBehavior;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;
import com.bytedance.android.live.broadcast.preview.widget.LiveCameraRenderWidget;
import com.bytedance.android.live.broadcast.preview.widget.LiveCameraRenderWidgetForOldLivecore;
import com.bytedance.android.live.broadcast.service.AnchorAnchorStatusPanelService;
import com.bytedance.android.live.broadcast.stream.AuthUtils;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.broadcast.utils.PauseCountdownHelper;
import com.bytedance.android.live.broadcast.utils.RoomEventReportHelper;
import com.bytedance.android.live.broadcast.widget.PreLiveSettingDialog;
import com.bytedance.android.live.broadcast.widget.StartLiveVisibilityTransformWidget;
import com.bytedance.android.live.broadcastgame.AnchorInteractToolsService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.CountDisplayUtil;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIVE_BROADCAST_STABLE_MODE_PUSH_INTERVAl;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.NewBroadcastSharedConfig;
import com.bytedance.android.livesdk.config.setting.NewShellFragmentConfig;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.config.FastStartLiveConfig;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.IFetchModelListener;
import com.ss.cast.plugin.dy.plugin.IPluginInstallCallback;
import com.ss.cast.plugin.dy.source.ISourceController;
import com.ss.cast.source.MirrorController;
import com.xiaomi.mipush.sdk.MiPushMessage;
import dagger.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS13S1500000_47;
import kotlin.jvm.internal.ALambdaS43S0500000_47;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* renamed from: X.0nr3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454900nr3 implements InterfaceC1454910nr4 {
    public final C1454900nr3 LIZ = this;
    public InterfaceC343270DRa<InterfaceC1447900nfl> LIZIZ;
    public InterfaceC343270DRa<InterfaceC1447700nfR> LIZJ;
    public InterfaceC343270DRa<C0PLW> LIZLLL;
    public InterfaceC343270DRa<InterfaceC1447920nfn> LJ;
    public InterfaceC343270DRa<InterfaceC1447940nfp> LJFF;
    public InterfaceC343270DRa<InterfaceC1447950nfq> LJI;
    public InterfaceC343270DRa<InterfaceC1447470nf4> LJII;
    public InterfaceC343270DRa<InterfaceC1447000neJ> LJIIIIZZ;
    public InterfaceC343270DRa<InterfaceC1450420njp> LJIIIZ;
    public InterfaceC343270DRa<C0QCN> LJIIJ;
    public InterfaceC343270DRa<InterfaceC672850QKq> LJIIJJI;
    public InterfaceC343270DRa<InterfaceC1447970nfs> LJIIL;
    public InterfaceC343270DRa<InterfaceC1440780nUH> LJIILIIL;
    public InterfaceC343270DRa<IAnchorBizPanelService> LJIILJJIL;
    public InterfaceC343270DRa<C06D1> LJIILL;
    public InterfaceC343270DRa<InterfaceC1447930nfo> LJIILLIIL;
    public InterfaceC343270DRa<IBroadcastInteractToolsService> LJIIZILJ;
    public InterfaceC343270DRa<IBroadcastMiniGameService> LJIJ;

    public final C1439690nSW LIZ() {
        return new C1439690nSW(this.LIZ);
    }

    public final C1455060nrJ LIZIZ() {
        return new C1455060nrJ(this.LIZ);
    }

    public final C1439740nSb LIZJ() {
        return new C1439740nSb(this.LIZ);
    }

    public C1454900nr3(final C1455510ns2 c1455510ns2, final C1455670nsI c1455670nsI, final C1455680nsJ c1455680nsJ, final C1455570ns8 c1455570ns8, final C1455530ns4 c1455530ns4, final C1455540ns5 c1455540ns5, final C1455660nsH c1455660nsH, final C1455630nsE c1455630nsE, final C1455520ns3 c1455520ns3, final C1455580ns9 c1455580ns9, final C1455590nsA c1455590nsA, final C1455600nsB c1455600nsB, final C1455640nsF c1455640nsF, final C1455610nsC c1455610nsC, final C1455620nsD c1455620nsD, final C1455500ns1 c1455500ns1, final C1455650nsG c1455650nsG) {
        this.LIZIZ = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1447900nfl>(c1455530ns4) { // from class: X.0nqy
            public final C1455530ns4 LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                Object broadcastCommonService;
                getClass();
                if (NewBroadcastSharedConfig.LIZ()) {
                    BroadcastOnlyGlobalScope.Companion companion = BroadcastOnlyGlobalScope.Companion;
                    ScopeManager.LIZ.getClass();
                    broadcastCommonService = ScopeManager.LJFF(companion, InterfaceC1447900nfl.class);
                    if (broadcastCommonService == null) {
                        broadcastCommonService = new BroadcastCommonService();
                    }
                } else {
                    broadcastCommonService = new BroadcastCommonService();
                }
                Preconditions.checkNotNullFromProvides(broadcastCommonService);
                return broadcastCommonService;
            }

            {
                this.LIZ = c1455530ns4;
            }
        });
        this.LIZJ = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1447700nfR>(c1455600nsB) { // from class: X.0nr7
            public final C1455600nsB LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                InterfaceC1447700nfR interfaceC1447700nfR = new InterfaceC1447700nfR() { // from class: X.0nbj
                    public C639520Ovz LIZ;
                    public C1443130nY4 LIZIZ;

                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0nY4] */
                    @Override // X.InterfaceC1447700nfR
                    public final IGameCPPreviewService getGameCPPreviewService() {
                        if (this.LIZIZ == null) {
                            this.LIZIZ = new IGameCPPreviewService() { // from class: X.0nY4
                                @Override // com.bytedance.android.live.broadcast.api.IGameCPPreviewService
                                public final LiveMode getPreviewLiveMode() {
                                    InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
                                    PreviewWidgetContext.H.getClass();
                                    PreviewWidgetContext previewWidgetContextLIZ = C303170Bnk.LIZ();
                                    if (previewWidgetContextLIZ != null && (interfaceC1162204ZtGl1 = previewWidgetContextLIZ.gl1()) != null) {
                                        return interfaceC1162204ZtGl1.getValue();
                                    }
                                    return null;
                                }

                                @Override // com.bytedance.android.live.broadcast.api.IGameCPPreviewService
                                public final Long getCategoryId() {
                                    LiveMode value;
                                    InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
                                    PreviewDataContext.c.getClass();
                                    StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
                                    if (startLiveViewModel != null && (interfaceC1162204ZtVl1 = startLiveViewModel.vl1()) != null) {
                                        value = interfaceC1162204ZtVl1.getValue();
                                    } else {
                                        value = null;
                                    }
                                    if (value != LiveMode.SCREEN_RECORD) {
                                        return null;
                                    }
                                    Long l = startLiveViewModel.kl1().getValue().categoryId;
                                    if (l == null) {
                                        return 0L;
                                    }
                                    return l;
                                }

                                @Override // com.bytedance.android.live.broadcast.api.IGameCPPreviewService
                                public final void setGameDetailCameraOperation(boolean z) {
                                    PreviewWidgetContext.H.getClass();
                                    PreviewWidgetContext previewWidgetContextLIZ = C303170Bnk.LIZ();
                                    if (previewWidgetContextLIZ != null) {
                                        ((InterfaceC1162304Zu) previewWidgetContextLIZ.v.LIZ(previewWidgetContextLIZ, PreviewWidgetContext.I[19])).setValue(Boolean.valueOf(z));
                                    }
                                }
                            };
                        }
                        return this.LIZIZ;
                    }

                    @Override // X.InterfaceC1447700nfR
                    public final C639520Ovz startLiveManager() {
                        if (this.LIZ == null) {
                            this.LIZ = new C639520Ovz();
                        }
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC1447700nfR
                    public final InterfaceC1453760npD createStartLiveFragment() {
                        InterfaceC1444590naQ interfaceC1444590naQ = (InterfaceC1444590naQ) C1445410nbk.LIZJ().LIZIZ().LIZ(InterfaceC1444590naQ.class);
                        if (interfaceC1444590naQ == null) {
                            return null;
                        }
                        return interfaceC1444590naQ.createStartLiveFragment();
                    }

                    @Override // X.InterfaceC1447700nfR
                    public final IXTBroadcastService getXTBroadcastService() {
                        IXTBroadcastService iXTBroadcastService = (IXTBroadcastService) C1445410nbk.LIZJ().LIZIZ().LIZ(IXTBroadcastService.class);
                        if (iXTBroadcastService == null) {
                            return null;
                        }
                        return iXTBroadcastService;
                    }

                    @Override // X.InterfaceC1447700nfR
                    public final void LJ(Context context) {
                        if (context == null) {
                            return;
                        }
                        PrivilegeSettingDetailDialog.open(context, "live_room");
                    }

                    @Override // X.InterfaceC1447700nfR
                    public final void openPreviewSettingDialog(Context context) {
                        if (context != null && (context instanceof FragmentActivity)) {
                            new PreLiveSettingDialog().show(((FragmentActivity) context).getSupportFragmentManager(), "PreLiveSettingDialog");
                        }
                    }

                    @Override // X.InterfaceC1447700nfR
                    public final Observable<String> LIZLLL(ScheduledSettingInfo scheduledSettingInfo) {
                        boolean z;
                        LiveForenoticeApi liveForenoticeApi = (LiveForenoticeApi) LiveClient.get().getService(LiveForenoticeApi.class);
                        boolean masterSwitch = scheduledSettingInfo.getMasterSwitch();
                        boolean profileSwitch = scheduledSettingInfo.getProfileSwitch();
                        String anchorScheduledTime = scheduledSettingInfo.getAnchorScheduledTime();
                        int anchorScheduledDays = scheduledSettingInfo.getAnchorScheduledDays();
                        if (scheduledSettingInfo.getPushSwitch() == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return liveForenoticeApi.updateSchedule(masterSwitch, profileSwitch, anchorScheduledTime, anchorScheduledDays, z).map(new AFunctionS235S0000000_30(0));
                    }

                    @Override // X.InterfaceC1447700nfR
                    public final void downloadRequirements(List<String> list) {
                        try {
                            if (DownloadableModelSupport.isInitialized() && list != null) {
                                DownloadableModelSupport.getInstance().fetchResourcesNeededByRequirements((String[]) list.toArray(new String[list.size()]), (IFetchModelListener) null);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bro15", "dowreq5", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }

                    @Override // X.InterfaceC1447700nfR
                    public final void removeToolbarComponent(int i) {
                        PreviewDataContext.c.getClass();
                        StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
                        if (startLiveViewModel != null) {
                            ((HashMap) ((InterfaceC1162304Zu) startLiveViewModel.u4.LIZ(startLiveViewModel, StartLiveViewModel.B4[94])).getValue()).remove(Integer.valueOf(i));
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("removeToolbarComponent: ");
                            sb.append(i);
                            ALogger.i("BroadcastPreviewService", StringBuilderCache.release(sb));
                        }
                    }

                    @Override // X.InterfaceC1447700nfR
                    public final Observable<Integer> updateBroadcastRoomHashTag(C1445430nbm c1445430nbm) {
                        C1445410nbk.LIZJ().LIZ().getClass();
                        return C1420870myA.LIZ().updateRoomHashTag(c1445430nbm.LIZ, c1445430nbm.LIZIZ, c1445430nbm.LIZJ, c1445430nbm.LIZLLL).map(new AFunctionS232S0000000_19(0));
                    }

                    @Override // X.InterfaceC1447700nfR
                    public final C1451910nmE createCoverController(Fragment fragment, Room room) {
                        return new C1451910nmE(fragment, room);
                    }

                    @Override // X.InterfaceC1447700nfR
                    public final void openCategoryDialog(Context context, DataCenter dataCenter) {
                        PreviewCategoryDialog.Companion.getClass();
                        Intrinsics.checkNotNullParameter(context, "context");
                        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
                        if (fragmentActivityLIZIZ != null) {
                            PreviewCategoryDialog previewCategoryDialog = new PreviewCategoryDialog();
                            previewCategoryDialog.dataCenter = dataCenter;
                            FragmentManager supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                            previewCategoryDialog.show(supportFragmentManager, "enter_from_more_panel");
                        }
                    }

                    @Override // X.InterfaceC1447700nfR
                    public final void openVideoCategoryDialog(Context context, String str) {
                        PreviewCategoryDialog.Companion.getClass();
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (C1295704vQ.LIZIZ(context) != null) {
                            PreviewCategoryDialog previewCategoryDialog = new PreviewCategoryDialog();
                            Context contextLIZJ = ActivityUtil.LIZJ(context, false);
                            Intrinsics.checkNotNull(contextLIZJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            FragmentManager supportFragmentManager = ((FragmentActivity) contextLIZJ).getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                            previewCategoryDialog.show(supportFragmentManager, "enter_from_live_end");
                            if (!Intrinsics.areEqual(str, "") && str != null) {
                                try {
                                    previewCategoryDialog.setSelectedCategoryId(Long.valueOf(Long.parseLong(str)));
                                    return;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.cat.ui.pre176", "op", "java/lang/Exception", ProfileManager.VERSION);
                                    previewCategoryDialog.setSelectedCategoryId(0L);
                                    return;
                                }
                            }
                            previewCategoryDialog.setSelectedCategoryId(0L);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC1447700nfR
                    public final void mountToolbarComponent(int i, LiveToolbarMountType liveToolbarMountType) {
                        PreviewDataContext.c.getClass();
                        StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
                        if (startLiveViewModel != null) {
                            try {
                                long jCurrentTimeMillis = (System.currentTimeMillis() + startLiveViewModel.hl1().getValue().longValue()) / 1000;
                                HashMap map = (HashMap) ((InterfaceC1162204Zt) startLiveViewModel.u4.LIZ(startLiveViewModel, StartLiveViewModel.B4[94])).getValue();
                                if (map != null) {
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add("toolbar_pre_mount");
                                    arrayList.add(i + "_" + liveToolbarMountType.getValue());
                                    arrayList.add(String.valueOf(jCurrentTimeMillis));
                                    map.put(Integer.valueOf(i), arrayList);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bro15", "moutoo2com2", "java/lang/Exception", ProfileManager.VERSION);
                                ALogger.e("BroadcastPreviewService", "mountToolbarComponent error : " + i + "_" + liveToolbarMountType.getValue() + e);
                            }
                        }
                    }

                    @Override // X.InterfaceC1447700nfR
                    public final C1445710ncE LIZJ(WidgetManager widgetManager, FastStartLiveConfig fastStartLiveConfig, PreviewWidgetContext previewWidgetContext) {
                        C1445710ncE c1445710ncE = new C1445710ncE(fastStartLiveConfig);
                        widgetManager.setWidgetConfigHandler(new C1441510nVS(previewWidgetContext, null));
                        widgetManager.load(c1445710ncE);
                        return c1445710ncE;
                    }

                    @Override // X.InterfaceC1447700nfR
                    public final void LIZ(Room room, LiveMode liveMode, MiniGame miniGame) {
                        Boolean bool = Boolean.FALSE;
                        C1445700ncD.LIZLLL(null, room, liveMode, null, null, null, null, null, null, null, null, null, null, null, 0L, bool, miniGame, null, null, null, null, null, bool, "minigame");
                    }

                    @Override // X.InterfaceC1447700nfR
                    public final void LIZIZ(Fragment fragment, LiveMode liveMode, String str, C1419490mvw c1419490mvw, InterfaceC1419550mw2 interfaceC1419550mw2) {
                        FragmentActivity activity = fragment.getActivity();
                        if (activity == null) {
                            return;
                        }
                        C1419520mvz.LIZ(activity, fragment, liveMode, str, c1419490mvw, interfaceC1419550mw2);
                    }

                    @Override // X.InterfaceC1447700nfR
                    public final void checkAndRequestBroadcastPermission(FragmentActivity fragmentActivity, LiveMode liveMode, String str, C1419490mvw c1419490mvw, InterfaceC1419550mw2 interfaceC1419550mw2) {
                        C1419520mvz.LIZ(fragmentActivity, fragmentActivity, liveMode, str, c1419490mvw, interfaceC1419550mw2);
                    }

                    @Override // X.InterfaceC1447700nfR
                    public final void openForenoticeDialog(Context context, boolean z, boolean z2, ScheduledSettingInfo scheduledSettingInfo, InterfaceC1448630ngw interfaceC1448630ngw, int i, String str) {
                        if (z) {
                            ForenoticeEntryDialog.open(context, true, i, scheduledSettingInfo, str, interfaceC1448630ngw);
                        } else if (z2) {
                            ForenoticeEntryDialog.open(context, false, i, scheduledSettingInfo, str, interfaceC1448630ngw);
                        } else {
                            ForenoticeSettingDialog.open(context, i, scheduledSettingInfo, str, interfaceC1448630ngw);
                        }
                    }
                };
                Preconditions.checkNotNullFromProvides(interfaceC1447700nfR);
                return interfaceC1447700nfR;
            }

            {
                this.LIZ = c1455600nsB;
            }
        });
        this.LIZLLL = C548560LWp.LIZ(new InterfaceC343630DSk<C0PLW>(c1455600nsB) { // from class: X.0nrF
            public final C1455600nsB LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                C2213081Bcl c2213081Bcl = new C2213081Bcl();
                Preconditions.checkNotNullFromProvides(c2213081Bcl);
                return c2213081Bcl;
            }

            {
                this.LIZ = c1455600nsB;
            }
        });
        this.LJ = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1447920nfn>(c1455610nsC) { // from class: X.0nqz
            public final C1455610nsC LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                InterfaceC1447920nfn interfaceC1447920nfn = new InterfaceC1447920nfn() { // from class: X.0nhV
                    @Override // X.InterfaceC1447920nfn
                    public final void LJ() {
                    }

                    @Override // X.InterfaceC1447920nfn
                    public final void LJFF() {
                    }

                    @Override // X.InterfaceC1447920nfn
                    public final Map<String, String> getRestartContinueLogExtra() {
                        return C1447710nfS.LIZIZ;
                    }

                    @Override // X.InterfaceC1447920nfn
                    public final Room getRestartContinueRoom() {
                        return C1447710nfS.LIZ;
                    }

                    @Override // X.InterfaceC1447920nfn
                    public final Class<? extends Widget> getStartLiveVisibilityTransformWidgetClass() {
                        return StartLiveVisibilityTransformWidget.class;
                    }

                    @Override // X.InterfaceC1447920nfn
                    public final Observable<C1449230nhu<Room>> LIZ() {
                        return C1447710nfS.LIZ();
                    }

                    @Override // X.InterfaceC1447920nfn
                    public final Observable<C12M5<Room>> fetchContinueRoomWithPb() {
                        return C1447710nfS.LIZIZ();
                    }

                    @Override // X.InterfaceC1447920nfn
                    public final C647720PLz LJII(InterfaceC639450Ovs liveStream) {
                        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
                        return new C647720PLz(liveStream);
                    }

                    @Override // X.InterfaceC1447920nfn
                    public final PauseCountdownHelper LJIIIZ(DataCenter dataCenter) {
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        return new PauseCountdownHelper(dataCenter);
                    }

                    @Override // X.InterfaceC1447920nfn
                    public final void exitStableModel(String from) {
                        Intrinsics.checkNotNullParameter(from, "from");
                        C1448990nhW.LIZ(from);
                    }

                    @Override // X.InterfaceC1447920nfn
                    public final C1456020nsr getStableManager(DataCenter dataCenter) {
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        return new C1456020nsr(dataCenter);
                    }

                    @Override // X.InterfaceC1447920nfn
                    public final void openStableModeDialog(String from) {
                        Intrinsics.checkNotNullParameter(from, "from");
                        C1448990nhW.LIZIZ(from);
                    }

                    @Override // X.InterfaceC1447920nfn
                    public final void handleAnchorPerformanceLevel(int i) {
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtVn1;
                        Room currentRoom;
                        int i2;
                        InterfaceC1162204Zt<Integer> interfaceC1162204ZtCm1;
                        Integer value;
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtVn12;
                        if (i != 0) {
                            if (i != 3) {
                                if (i == 4) {
                                    C1447710nfS.LIZLLL();
                                    return;
                                }
                                return;
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Long lLIZ = LivePluginProperties.LIVE_LAST_START_LIVE_TIMESTAMP.LIZ();
                            Intrinsics.checkNotNullExpressionValue(lLIZ, "getValue(...)");
                            if (jCurrentTimeMillis - lLIZ.longValue() < LIVE_BROADCAST_STABLE_MODE_PUSH_INTERVAl.INSTANCE.getValue().longValue() * 1000) {
                                return;
                            }
                            PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_BROADCAST_STABLE_MODE_PUSH_TIMESTAMP;
                            Long lLIZ2 = pluginProperty.LIZ();
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            Intrinsics.checkNotNull(lLIZ2);
                            if (jCurrentTimeMillis2 - lLIZ2.longValue() < new SSettingKey<Long>() { // from class: X.04VF
                            }.getValue().longValue() * 1000) {
                                return;
                            }
                            C04YG c04yg = RoomContext.R9;
                            RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
                            if ((roomContextLIZLLL != null && (interfaceC1162204ZtVn12 = roomContextLIZLLL.vn1()) != null && interfaceC1162204ZtVn12.getValue().booleanValue()) || (currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom()) == null || currentRoom.visibilityRange == 11) {
                                return;
                            }
                            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                            if (roomContextLIZLLL2 != null && (interfaceC1162204ZtCm1 = roomContextLIZLLL2.cm1()) != null && (value = interfaceC1162204ZtCm1.getValue()) != null && (value.intValue() == 1 || value.intValue() == 2 || value.intValue() == 3)) {
                                return;
                            }
                            C289910BHu.LJ(pluginProperty, Long.valueOf(System.currentTimeMillis()));
                            if (C1455840nsZ.LIZ()) {
                                i2 = 14;
                            } else {
                                i2 = 7;
                            }
                            IHostAction iHostAction = (IHostAction) ServiceManager.LJIIJ(IHostAction.class);
                            PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_STABLE_MODE_PUSH_FIRST_TIME;
                            if (!pluginProperty2.LIZ().booleanValue()) {
                                i2 = 6;
                            }
                            iHostAction.showInnerPush(i2);
                            Boolean boolLIZ = pluginProperty2.LIZ();
                            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
                            C1448990nhW.LIZ = boolLIZ.booleanValue();
                            C289910BHu.LJ(pluginProperty2, Boolean.FALSE);
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("anchor_capability_status", "low");
                            linkedHashMap.put("capability_issue", "stuck");
                            C1448200ngF.LIZIZ("", "  capability_issue", linkedHashMap);
                            return;
                        }
                        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                        if (roomContextLIZLLL3 == null || (interfaceC1162204ZtVn1 = roomContextLIZLLL3.vn1()) == null || !interfaceC1162204ZtVn1.getValue().booleanValue()) {
                            return;
                        }
                        ToastUtil.centerToast(C1449000nhX.LIZ.getValue().LIZIZ());
                        C1448990nhW.LIZ("");
                    }

                    @Override // X.InterfaceC1447920nfn
                    public final C1452260nmn LJIIIIZZ(long j, DataCenter dataCenter) {
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        return new C1452260nmn(j, dataCenter);
                    }

                    @Override // X.InterfaceC1447920nfn
                    public final IllegalReviewDialog LIZIZ(Context context, AbstractC1450820nkT presenter) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(presenter, "presenter");
                        IllegalReviewDialog illegalReviewDialogNewInstance = IllegalReviewDialog.newInstance(context, (C1461640o1v) presenter);
                        Intrinsics.checkNotNullExpressionValue(illegalReviewDialogNewInstance, "newInstance(...)");
                        return illegalReviewDialogNewInstance;
                    }

                    @Override // X.InterfaceC1447920nfn
                    public final void LIZJ(Context context, String config) {
                        Activity activity;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(config, "config");
                        Intent intent = new Intent(context, (Class<?>) ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getHostActivity(24));
                        intent.putExtra("extra_start_live_restart", true);
                        intent.putExtra("extra_start_live_restart_config", config);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                            activity.overridePendingTransition(0, 0);
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:6:0x0022 A[PHI: r0
                      0x0022: PHI (r0v3 X.0nhZ) = (r0v2 X.0nhZ), (r0v10 X.0nhZ) binds: [B:3:0x000b, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // X.InterfaceC1447920nfn
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final androidx.fragment.app.Fragment LIZLLL(X.InterfaceC15942065x r5, android.os.Bundle r6) {
                        /*
                            r4 = this;
                            java.lang.Class<X.0nhZ> r0 = X.InterfaceC1449020nhZ.class
                            java.util.concurrent.ConcurrentHashMap<java.lang.Class, java.lang.Object> r3 = X.C0UXA.LIZ
                            java.lang.Object r0 = r3.get(r0)
                            X.0nhZ r0 = (X.InterfaceC1449020nhZ) r0
                            r2 = 0
                            if (r0 != 0) goto L22
                            java.lang.String r0 = "com.bytedance.android.live.broadcast.XTMediaService"
                            java.lang.Class r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)
                            java.lang.Object[] r0 = new java.lang.Object[r2]
                            X.C624702Pa.LJIIJ(r1, r0)
                            java.lang.Class<X.0nhZ> r0 = X.InterfaceC1449020nhZ.class
                            java.lang.Object r0 = r3.get(r0)
                            X.0nhZ r0 = (X.InterfaceC1449020nhZ) r0
                            if (r0 == 0) goto L28
                        L22:
                            androidx.fragment.app.Fragment r0 = r0.LIZ()
                            if (r0 != 0) goto L2d
                        L28:
                            androidx.fragment.app.Fragment r0 = new androidx.fragment.app.Fragment
                            r0.<init>()
                        L2d:
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1448980nhV.LIZLLL(X.065x, android.os.Bundle):androidx.fragment.app.Fragment");
                    }

                    @Override // X.InterfaceC1447920nfn
                    public final void enterStableModel(boolean z, String from) {
                        Room currentRoom;
                        String string;
                        String str;
                        InterfaceC1702406ep<InterfaceC1455860nsb> interfaceC1702406epDl1;
                        InterfaceC1455860nsb value;
                        String anchorId;
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtVn1;
                        Intrinsics.checkNotNullParameter(from, "from");
                        ALogger.i("AnchorStableMode", "enterStableMode");
                        if (C1455840nsZ.LIZ() && z && C1448990nhW.LIZ) {
                            C1448990nhW.LIZ = false;
                            ALogger.i("AnchorStableMode", "openStableModeDialog");
                            C1448990nhW.LIZIZ("push");
                            return;
                        }
                        C04YG c04yg = RoomContext.R9;
                        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
                        if (roomContextLIZLLL != null && (interfaceC1162204ZtVn1 = roomContextLIZLLL.vn1()) != null) {
                            interfaceC1162204ZtVn1.setValue(Boolean.TRUE);
                        }
                        if (!C1455840nsZ.LIZ()) {
                            ToastUtil.centerToast(C1449000nhX.LIZ.getValue().LIZ());
                        }
                        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                        if (iLinkServiceExternal != null) {
                            iLinkServiceExternal.updateStableMode(true);
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
                        if (iLiveRoomService != null) {
                            currentRoom = iLiveRoomService.getCurrentRoom();
                        } else {
                            currentRoom = null;
                        }
                        String str2 = "";
                        if (currentRoom == null || (string = Long.valueOf(currentRoom.getId()).toString()) == null) {
                            string = "";
                        }
                        linkedHashMap.put("room_id", string);
                        if (currentRoom != null && (anchorId = currentRoom.getAnchorId()) != null) {
                            str2 = anchorId;
                        }
                        linkedHashMap.put("anchor_id", str2);
                        linkedHashMap.put("anchor_capability_status", "low");
                        linkedHashMap.put("capability_issue", "stuck");
                        linkedHashMap.put("capability_button_action", "on");
                        linkedHashMap.put("button_type", "stable_mode");
                        if (z) {
                            str = "capability_issue_push";
                        } else {
                            str = "capability_panel";
                        }
                        linkedHashMap.put("event_page", str);
                        if (C1455840nsZ.LIZ() && from.length() > 0) {
                            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                            if (roomContextLIZLLL2 != null && (interfaceC1702406epDl1 = roomContextLIZLLL2.dl1()) != null && (value = interfaceC1702406epDl1.getValue()) != null) {
                                value.Yt0(AnchorStrategy.StableMode);
                            }
                            linkedHashMap.put("event_page", from);
                        }
                        C2359291HGy.LIZLLL().sendLog("livesdk_live_capability_button_click", linkedHashMap, C274780Aj3.class);
                    }

                    @Override // X.InterfaceC1447920nfn
                    public final C1461640o1v LJI(long j, Context context, InterfaceC1447900nfl commonService) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(commonService, "commonService");
                        return new C1461640o1v(j, commonService);
                    }

                    @Override // X.InterfaceC1447920nfn
                    public final C1450070njG createLiveBroadcastFragment(C0QK2 c0qk2, InterfaceC15942065x interfaceC15942065x, Bundle bundle) {
                        Boolean boolValueOf;
                        if (bundle != null) {
                            boolValueOf = Boolean.valueOf(bundle.getBoolean("intent.extra.is_media", false));
                        } else {
                            boolValueOf = null;
                        }
                        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putBundle(MiPushMessage.KEY_EXTRA, bundle);
                            C1450110njK c1450110njK = new C1450110njK();
                            c1450110njK.setArguments(bundle2);
                            c1450110njK.k = c0qk2;
                            c1450110njK.l = c0qk2.Fe();
                            c1450110njK.g = interfaceC15942065x;
                            return c1450110njK;
                        }
                        Bundle bundle3 = new Bundle();
                        bundle3.putBundle(MiPushMessage.KEY_EXTRA, bundle);
                        C1450070njG c1450070njG = new C1450070njG();
                        c1450070njG.setArguments(bundle3);
                        c1450070njG.k = c0qk2;
                        c1450070njG.l = c0qk2.Fe();
                        c1450070njG.g = interfaceC15942065x;
                        return c1450070njG;
                    }

                    @Override // X.InterfaceC1447920nfn
                    public final Observable<C941030aUE<Object>> reportRoomEvent(int i, long j, int i2, String extra) {
                        Intrinsics.checkNotNullParameter(extra, "extra");
                        return RoomEventReportHelper.LIZ(i, j, i2, extra);
                    }
                };
                Preconditions.checkNotNullFromProvides(interfaceC1447920nfn);
                return interfaceC1447920nfn;
            }

            {
                this.LIZ = c1455610nsC;
            }
        });
        this.LJFF = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1447940nfp>(c1455670nsI) { // from class: X.0nr2
            public final C1455670nsI LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                InterfaceC1447940nfp interfaceC1447940nfp = new InterfaceC1447940nfp() { // from class: X.0ngA
                    @Override // X.InterfaceC1447940nfp
                    public final Intent LIZJ() {
                        return BgBroadcastServiceImpl.getProjectionIntent();
                    }

                    @Override // X.InterfaceC1447940nfp
                    public final BgBroadcastServiceImpl createBgBroadcastBinder() {
                        return new BgBroadcastServiceImpl();
                    }

                    @Override // X.InterfaceC1447940nfp
                    public final Observable<C1449230nhu<Room>> checkGameRoomState() {
                        String str = LivePluginProperties.LIVE_ANCHOR_RESOLUTION_KEY.LIZ().get("SCREEN_RECORD");
                        if (str == null) {
                            str = "";
                        }
                        if (str.length() == 0) {
                            AnchorVideoResolutionManager.LIZ.getClass();
                            str = AnchorVideoResolutionManager.LJII;
                        }
                        if (str.length() == 0) {
                            return null;
                        }
                        return ((CheckRoomApi) LiveBroadcastBaseClient.LIZ(CheckRoomApi.class)).checkRoomState(str).subscribeOn(Schedulers.io());
                    }

                    @Override // X.InterfaceC1447940nfp
                    public final void LIZIZ(Intent intent) {
                        BgBroadcastServiceImpl.setProjectionIntent(intent);
                    }

                    @Override // X.InterfaceC1447940nfp
                    public final void LIZ(final long j) {
                        C1457430nv8.z = j;
                        MainThreadPostUtils.LJ(new Runnable() { // from class: X.0nuY
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC1162204Zt<String> interfaceC1162204ZtAl1;
                                C1457080nuZ c1457080nuZLIZ = C1452940nnt.LIZ();
                                if (c1457080nuZLIZ != null && (interfaceC1162204ZtAl1 = c1457080nuZLIZ.al1()) != null) {
                                    String douyinChineseDisplayCount = CountDisplayUtil.getDouyinChineseDisplayCount(j);
                                    Intrinsics.checkNotNullExpressionValue(douyinChineseDisplayCount, "getDouyinChineseDisplayCount(...)");
                                    interfaceC1162204ZtAl1.setValue(douyinChineseDisplayCount);
                                }
                            }
                        });
                    }

                    @Override // X.InterfaceC1447940nfp
                    public final BgBrowseMirrorFragment createBgBrowseFragment(Bundle bundle) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putBundle(MiPushMessage.KEY_EXTRA, bundle);
                        BgBrowseMirrorFragment bgBrowseMirrorFragment = new BgBrowseMirrorFragment();
                        bgBrowseMirrorFragment.setArguments(bundle2);
                        return bgBrowseMirrorFragment;
                    }

                    @Override // X.InterfaceC1447940nfp
                    public final BgMirrorFragment createBgMirrorFragment(Bundle bundle) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putBundle(MiPushMessage.KEY_EXTRA, bundle);
                        BgMirrorFragment bgMirrorFragment = new BgMirrorFragment();
                        bgMirrorFragment.setArguments(bundle2);
                        return bgMirrorFragment;
                    }

                    @Override // X.InterfaceC1447940nfp
                    public final C1450730nkK createBgBroadcastFragment(C0QK2 c0qk2, Bundle bundle) {
                        int i = C1450730nkK.x1;
                        Bundle bundle2 = new Bundle();
                        bundle2.putBundle(MiPushMessage.KEY_EXTRA, bundle);
                        C1450730nkK c1450730nkK = new C1450730nkK();
                        c1450730nkK.setArguments(bundle2);
                        c1450730nkK.Q = c0qk2;
                        return c1450730nkK;
                    }
                };
                Preconditions.checkNotNullFromProvides(interfaceC1447940nfp);
                return interfaceC1447940nfp;
            }

            {
                this.LIZ = c1455670nsI;
            }
        });
        this.LJI = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1447950nfq>(c1455570ns8) { // from class: X.0nrD
            public final C1455570ns8 LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                BroadcastCastService broadcastCastService = new BroadcastCastService();
                Preconditions.checkNotNullFromProvides(broadcastCastService);
                return broadcastCastService;
            }

            {
                this.LIZ = c1455570ns8;
            }
        });
        this.LJII = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1447470nf4>(c1455580ns9) { // from class: X.0nrE
            public final C1455580ns9 LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                InterfaceC1447470nf4 interfaceC1447470nf4 = new InterfaceC1447470nf4() { // from class: X.0QK7
                    @Override // X.InterfaceC1447470nf4
                    public final C0HI1 LIZ() {
                        return new C0HI1();
                    }

                    @Override // X.InterfaceC1447470nf4
                    public final String getAuthString(String roomId) {
                        Intrinsics.checkNotNullParameter(roomId, "roomId");
                        return AuthUtils.LIZ(roomId);
                    }

                    @Override // X.InterfaceC1447470nf4
                    public final C04YA createBroadcastStreamFragment(C0QK2 bridge, LiveMode liveMode, StreamUrlExtra streamUrlExtra, String str, Bundle extraParams) {
                        Intrinsics.checkNotNullParameter(bridge, "bridge");
                        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
                        Intrinsics.checkNotNullParameter(streamUrlExtra, "streamUrlExtra");
                        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
                        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
                        if (NewStartLiveFragmentConfig.LIZ(liveMode)) {
                            Bundle bundle = new Bundle();
                            if (NewShellFragmentConfig.LIZ()) {
                                bundle.putAll(extraParams);
                            }
                            VideoBroadcastStreamFragment videoBroadcastStreamFragment = new VideoBroadcastStreamFragment();
                            videoBroadcastStreamFragment.setArguments(bundle);
                            videoBroadcastStreamFragment.d = bridge;
                            videoBroadcastStreamFragment.e = liveMode;
                            videoBroadcastStreamFragment.f = streamUrlExtra;
                            videoBroadcastStreamFragment.g = str;
                            return videoBroadcastStreamFragment;
                        }
                        Bundle bundle2 = new Bundle();
                        if (NewShellFragmentConfig.LIZ()) {
                            bundle2.putAll(extraParams);
                        }
                        BroadcastStreamFragment broadcastStreamFragment = new BroadcastStreamFragment();
                        broadcastStreamFragment.setArguments(bundle2);
                        broadcastStreamFragment.d = bridge;
                        broadcastStreamFragment.e = liveMode;
                        broadcastStreamFragment.f = streamUrlExtra;
                        broadcastStreamFragment.g = str;
                        return broadcastStreamFragment;
                    }
                };
                Preconditions.checkNotNullFromProvides(interfaceC1447470nf4);
                return interfaceC1447470nf4;
            }

            {
                this.LIZ = c1455580ns9;
            }
        });
        this.LJIIIIZZ = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1447000neJ>(c1455620nsD) { // from class: X.0nr0
            public final C1455620nsD LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                C1446430ndO c1446430ndO = new C1446430ndO();
                Preconditions.checkNotNullFromProvides(c1446430ndO);
                return c1446430ndO;
            }

            {
                this.LIZ = c1455620nsD;
            }
        });
        this.LJIIIZ = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1450420njp>(c1455660nsH) { // from class: X.0nrH
            public final C1455660nsH LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                InterfaceC1450420njp interfaceC1450420njp = new InterfaceC1450420njp() { // from class: X.0nsS
                    @Override // X.InterfaceC1450420njp
                    public final BroadcastVideoFloatWindowManager LIZJ() {
                        Lazy<BroadcastVideoFloatWindowManager> lazy = BroadcastVideoFloatWindowManager.LIZLLL;
                        return BroadcastVideoFloatWindowManager.Companion.LIZ();
                    }

                    @Override // X.InterfaceC1450420njp
                    public final BroadcastFloatWindowManager broadcastFloatWindowManager() {
                        Lazy<BroadcastFloatWindowManager> lazy = BroadcastFloatWindowManager.LJIIIZ;
                        return BroadcastFloatWindowManager.Companion.LIZ();
                    }

                    @Override // X.InterfaceC1450420njp
                    public final BroadcastFloatWindowWidget LIZ(Room room) {
                        Intrinsics.checkNotNullParameter(room, "room");
                        return new BroadcastFloatWindowWidget(room);
                    }

                    @Override // X.InterfaceC1450420njp
                    public final C1457610nvQ LIZIZ(Room room, InterfaceC639450Ovs liveStream, Context context, C1450410njo callback, DataCenter dataCenter) {
                        Intrinsics.checkNotNullParameter(room, "room");
                        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        return new C1457610nvQ(room, liveStream, context, callback, dataCenter);
                    }
                };
                Preconditions.checkNotNullFromProvides(interfaceC1450420njp);
                return interfaceC1450420njp;
            }

            {
                this.LIZ = c1455660nsH;
            }
        });
        this.LJIIJ = C548560LWp.LIZ(new InterfaceC343630DSk<C0QCN>(c1455540ns5) { // from class: X.0nr5
            public final C1455540ns5 LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, C0QCN.class);
                if (objLJFF == null) {
                    objLJFF = new BroadcastEffectService();
                }
                Preconditions.checkNotNullFromProvides(objLJFF);
                return objLJFF;
            }

            {
                this.LIZ = c1455540ns5;
            }
        });
        this.LJIIJJI = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC672850QKq>(c1455640nsF) { // from class: X.0nrG
            public final C1455640nsF LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                InterfaceC672850QKq interfaceC672850QKq = new InterfaceC672850QKq() { // from class: X.0QKp
                    public ILiveCamera LIZ;
                    public InterfaceC1445070nbC LIZIZ;

                    @Override // X.InterfaceC672850QKq
                    public final ILiveCamera LIZ() {
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC672850QKq
                    public final InterfaceC1445070nbC LJ() {
                        return this.LIZIZ;
                    }

                    @Override // X.InterfaceC672850QKq
                    public final void release() {
                        this.LIZ = null;
                        this.LIZIZ = null;
                    }

                    @Override // X.InterfaceC672850QKq
                    public final C1439605dX LIZLLL() {
                        C1439605dX c1439605dX = new C1439605dX();
                        this.LIZIZ = c1439605dX;
                        Intrinsics.checkNotNull(c1439605dX, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.preview.widget.LivePreviewBackgroundWidget");
                        return c1439605dX;
                    }

                    @Override // X.InterfaceC672850QKq
                    public final void LIZIZ(C1445100nbF inBackgroundWidget) {
                        Intrinsics.checkNotNullParameter(inBackgroundWidget, "inBackgroundWidget");
                        this.LIZIZ = inBackgroundWidget;
                    }

                    @Override // X.InterfaceC672850QKq
                    public final void LJFF(C672780QKj inLiveCamera) {
                        Intrinsics.checkNotNullParameter(inLiveCamera, "inLiveCamera");
                        this.LIZ = inLiveCamera;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v3, types: [com.bytedance.android.live.broadcast.preview.widget.LiveCameraRenderWidget] */
                    /* JADX WARN: Type inference failed for: r1v4, types: [X.0Ou5] */
                    @Override // X.InterfaceC672850QKq
                    public final Widget LIZJ(int i, int i2, int i3) {
                        LiveCameraRenderWidgetForOldLivecore liveCameraRenderWidgetForOldLivecore;
                        if (i != 1) {
                            if (i != 2) {
                                liveCameraRenderWidgetForOldLivecore = new C638340Ou5();
                            } else {
                                liveCameraRenderWidgetForOldLivecore = new LiveCameraRenderWidget(i2, i3);
                            }
                        } else {
                            liveCameraRenderWidgetForOldLivecore = new LiveCameraRenderWidgetForOldLivecore(i2, i3);
                        }
                        this.LIZ = liveCameraRenderWidgetForOldLivecore;
                        Intrinsics.checkNotNull(liveCameraRenderWidgetForOldLivecore, "null cannot be cast to non-null type com.bytedance.ies.sdk.widgets.Widget");
                        return liveCameraRenderWidgetForOldLivecore;
                    }
                };
                Preconditions.checkNotNullFromProvides(interfaceC672850QKq);
                return interfaceC672850QKq;
            }

            {
                this.LIZ = c1455640nsF;
            }
        });
        this.LJIIL = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1447970nfs>(c1455630nsE) { // from class: X.0nr9
            public final C1455630nsE LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                InterfaceC1447970nfs interfaceC1447970nfs = new InterfaceC1447970nfs() { // from class: X.0nrA
                    @Override // X.InterfaceC1447970nfs
                    public final void LJJLIIJ(Context context, Bundle bundle) {
                        FragmentActivity fragmentActivityLIZIZ;
                        FragmentManager supportFragmentManager;
                        if (context != null && (fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context)) != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
                            LiveGameDiscoverDialogFragment.Companion.getClass();
                            LiveGameDiscoverDialogFragment liveGameDiscoverDialogFragment = new LiveGameDiscoverDialogFragment();
                            liveGameDiscoverDialogFragment.setArguments(bundle);
                            liveGameDiscoverDialogFragment.show(supportFragmentManager, "LiveGameDiscoverDialogFragment");
                        }
                    }
                };
                Preconditions.checkNotNullFromProvides(interfaceC1447970nfs);
                return interfaceC1447970nfs;
            }

            {
                this.LIZ = c1455630nsE;
            }
        });
        this.LJIILIIL = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1440780nUH>(c1455650nsG) { // from class: X.0nr1
            public final C1455650nsG LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                InterfaceC1440780nUH interfaceC1440780nUH = new InterfaceC1440780nUH() { // from class: X.0nUA
                    public Pair<Integer, PreviewVisibilityServiceWidget> LIZ;

                    @Override // X.InterfaceC1440780nUH
                    public final void release() {
                        this.LIZ = null;
                    }

                    @Override // X.InterfaceC1440780nUH
                    public final PaidPreviewVisibilityOptionsMethod getPaidPreviewVisibilityOptionsMethod() {
                        return new PaidPreviewVisibilityOptionsMethod();
                    }

                    {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("BroadcastStartLiveVisibilityService[");
                        sb.append(hashCode());
                        sb.append(']');
                        StringBuilderCache.release(sb);
                    }

                    @Override // X.InterfaceC1440780nUH
                    public final View LIZLLL() {
                        PreviewVisibilityServiceWidget second;
                        View view;
                        Pair<Integer, PreviewVisibilityServiceWidget> pair = this.LIZ;
                        if (pair == null || (second = pair.getSecond()) == null || (view = second.w) == null) {
                            return null;
                        }
                        ViewParent parent = view.getParent();
                        if (parent != null && (parent instanceof ViewGroup)) {
                            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
                        }
                        second.Eh(second.x, false);
                        Disposable disposableSubscribe = new C945200aax(view).throttleFirst(1000L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS94S0100000_6(second, 10));
                        if (disposableSubscribe != null) {
                            IPreviewWidget.DefaultImpls.LIZ(second, disposableSubscribe);
                        }
                        second.v = true;
                        return view;
                    }

                    @Override // X.InterfaceC1440780nUH
                    public final void LIZ(Fragment fragment) {
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        C183Q.LIZ(StartLiveVisibilityContext.class, C183P.LIZIZ(fragment, null).LIZ(StartLiveVisibilityContext.class));
                    }

                    @Override // X.InterfaceC1440780nUH
                    public final Observable<C941030aUE<StartLiveVisibilityUserList>> LIZJ(int i) {
                        StartLiveVisibilityApi startLiveVisibilityApi = (StartLiveVisibilityApi) LiveBroadcastBaseClient.LIZ(StartLiveVisibilityApi.class);
                        Integer value = C1408880mep.LIZ.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        int iIntValue = value.intValue();
                        StartLiveVisibilityApi.LIZ.getClass();
                        Observable<C941030aUE<StartLiveVisibilityUserList>> visibleList = startLiveVisibilityApi.getVisibleList(0, iIntValue, i, "create_room", C1440720nUB.LIZ(i));
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        Observable observableCompose = visibleList.compose(new C945080aal());
                        Intrinsics.checkNotNullExpressionValue(observableCompose, "compose(...)");
                        return observableCompose;
                    }

                    @Override // X.InterfaceC1440780nUH
                    public final Widget LJ(int i) {
                        Pair<Integer, PreviewVisibilityServiceWidget> pair = this.LIZ;
                        if (pair != null) {
                            if (pair.getFirst().intValue() != i) {
                                this.LIZ = new Pair<>(Integer.valueOf(i), new PreviewVisibilityServiceWidget());
                            }
                            return pair.getSecond();
                        }
                        Pair<Integer, PreviewVisibilityServiceWidget> pair2 = new Pair<>(Integer.valueOf(i), new PreviewVisibilityServiceWidget());
                        this.LIZ = pair2;
                        return pair2.getSecond();
                    }

                    @Override // X.InterfaceC1440780nUH
                    public final ReplayToolbarVisibilitySettingBehavior LIZIZ(Context context, Episode episode) {
                        if (context == null || episode == null) {
                            return null;
                        }
                        return new ReplayToolbarVisibilitySettingBehavior(context, episode);
                    }
                };
                Preconditions.checkNotNullFromProvides(interfaceC1440780nUH);
                return interfaceC1440780nUH;
            }

            {
                this.LIZ = c1455650nsG;
            }
        });
        this.LJIILJJIL = C548560LWp.LIZ(new InterfaceC343630DSk<IAnchorBizPanelService>(c1455510ns2) { // from class: X.0nrB
            public final C1455510ns2 LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                AnchorBizPanelService anchorBizPanelService = new AnchorBizPanelService();
                Preconditions.checkNotNullFromProvides(anchorBizPanelService);
                return anchorBizPanelService;
            }

            {
                this.LIZ = c1455510ns2;
            }
        });
        this.LJIILL = C548560LWp.LIZ(new InterfaceC343630DSk<C06D1>(c1455500ns1) { // from class: X.0nr8
            public final C1455500ns1 LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                AnchorAnchorStatusPanelService anchorAnchorStatusPanelService = new AnchorAnchorStatusPanelService();
                Preconditions.checkNotNullFromProvides(anchorAnchorStatusPanelService);
                return anchorAnchorStatusPanelService;
            }

            {
                this.LIZ = c1455500ns1;
            }
        });
        this.LJIILLIIL = C548560LWp.LIZ(new InterfaceC343630DSk<InterfaceC1447930nfo>(c1455680nsJ) { // from class: X.0nrI
            public final C1455680nsJ LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                InterfaceC1447930nfo interfaceC1447930nfo = new InterfaceC1447930nfo() { // from class: X.1Bdj
                    public final C2213691Bdk LIZ = new C2213691Bdk();
                    public final C2213721Bdn LIZIZ = new C2213721Bdn();
                    public final C2213711Bdm LIZJ = new C2213711Bdm();
                    public final C2213701Bdl LIZLLL = new C2213701Bdl();
                    public final C2213731Bdo LJ = new C2213731Bdo();

                    @Override // X.InterfaceC1447930nfo
                    public final void stopBrowseMirror() throws JSONException {
                        ISourceController iSourceController;
                        MirrorController mirrorController;
                        C2213701Bdl c2213701Bdl = this.LIZLLL;
                        if (c2213701Bdl != null && c2213701Bdl.LIZLLL && (iSourceController = c2213701Bdl.LIZIZ) != null && (mirrorController = iSourceController.getMirrorController()) != null) {
                            mirrorController.stopMirror("ByteLink");
                        }
                    }

                    @Override // X.InterfaceC1447930nfo
                    public final String getDeviceNum(String version) {
                        Intrinsics.checkNotNullParameter(version, "version");
                        if ("new".equals(version)) {
                            return this.LIZLLL.LJIILL;
                        }
                        return this.LIZ.LJJIFFI;
                    }

                    @Override // X.InterfaceC1447930nfo
                    public final ArrayList<String> getDeviceNumList(String version) {
                        Intrinsics.checkNotNullParameter(version, "version");
                        if ("new".equals(version)) {
                            return this.LIZLLL.LJIILLIIL;
                        }
                        return this.LIZ.LJJII;
                    }

                    @Override // X.InterfaceC1447930nfo
                    public final boolean isWiredCasting(String version) {
                        Intrinsics.checkNotNullParameter(version, "version");
                        if ("new".equals(version)) {
                            return this.LIZIZ.LJFF;
                        }
                        return this.LIZ.LJII;
                    }

                    @Override // X.InterfaceC1447930nfo
                    public final void LIZ(String version) {
                        Intrinsics.checkNotNullParameter(version, "version");
                        if ("new".equals(version)) {
                            ISourceController iSourceController = this.LIZLLL.LIZIZ;
                            if (iSourceController != null) {
                                iSourceController.stopBrowse();
                                return;
                            }
                            return;
                        }
                        ISourceController iSourceController2 = this.LIZ.LIZIZ;
                        if (iSourceController2 == null) {
                            return;
                        }
                        iSourceController2.stopBrowse();
                    }

                    @Override // X.InterfaceC1447930nfo
                    public final void stopPoll(String version) {
                        Intrinsics.checkNotNullParameter(version, "version");
                        if ("new".equals(version)) {
                            Disposable disposable = this.LIZLLL.LJIIJJI;
                            if (disposable != null) {
                                disposable.dispose();
                                return;
                            }
                            return;
                        }
                        Disposable disposable2 = this.LIZ.LJIJJLI;
                        if (disposable2 != null) {
                            disposable2.dispose();
                        }
                    }

                    @Override // X.InterfaceC1447930nfo
                    public final void stopWirelessMirror(String version) throws JSONException {
                        ISourceController iSourceController;
                        MirrorController mirrorController;
                        ISourceController iSourceController2;
                        MirrorController mirrorController2;
                        Intrinsics.checkNotNullParameter(version, "version");
                        if ("new".equals(version)) {
                            C2213711Bdm c2213711Bdm = this.LIZJ;
                            if (c2213711Bdm != null && c2213711Bdm.LIZLLL && (iSourceController2 = c2213711Bdm.LIZIZ) != null && (mirrorController2 = iSourceController2.getMirrorController()) != null) {
                                mirrorController2.stopMirror("ByteLink");
                                return;
                            }
                            return;
                        }
                        C2213691Bdk c2213691Bdk = this.LIZ;
                        if (c2213691Bdk == null || !c2213691Bdk.LJ || (iSourceController = c2213691Bdk.LIZIZ) == null || (mirrorController = iSourceController.getMirrorController()) == null) {
                            return;
                        }
                        mirrorController.stopMirror("ByteLink");
                    }

                    @Override // X.InterfaceC1447930nfo
                    public final void LIZIZ(InterfaceC2213791Bdu interfaceC2213791Bdu) {
                        ISourceController iSourceController;
                        boolean z;
                        final C2213731Bdo c2213731Bdo = this.LJ;
                        c2213731Bdo.getClass();
                        if (!C442650HHg.LIZIZ()) {
                            if (!C301480Bl1.LIZ.getValue().booleanValue() && !C634370Ong.LIZ.getValue().booleanValue() && !C301350Bko.LIZ.getValue().booleanValue()) {
                                return;
                            }
                            ALogger.i("BroadcastPlugin", "installPlugin");
                            IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
                            final IPluginInstallCallback iPluginInstallCallback = null;
                            if (iHostPlugin == null || (iSourceController = (ISourceController) iHostPlugin.getOrNull(ISourceController.class)) == null) {
                                return;
                            }
                            if (c2213731Bdo.LIZIZ == null) {
                                c2213731Bdo.LIZIZ = iSourceController;
                            }
                            if (interfaceC2213791Bdu != null) {
                                c2213731Bdo.LIZ = new WeakReference<>(interfaceC2213791Bdu);
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("preload usb:[");
                            sb.append((Object) null);
                            sb.append("] proxy:[");
                            InterfaceC2213791Bdu interfaceC2213791Bdu2 = c2213731Bdo.LIZ.get();
                            if (interfaceC2213791Bdu2 == null || !interfaceC2213791Bdu2.LIZLLL()) {
                                interfaceC2213791Bdu2 = null;
                            }
                            if (interfaceC2213791Bdu2 != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            sb.append(z);
                            sb.append(']');
                            ALogger.i("BroadcastPlugin", StringBuilderCache.release(sb));
                            if (c2213731Bdo.LIZJ) {
                                ALogger.i("BroadcastPlugin", "init ByteCast plugin success, quick install");
                                return;
                            }
                            InterfaceC2213791Bdu interfaceC2213791Bdu3 = c2213731Bdo.LIZ.get();
                            if (interfaceC2213791Bdu3 != null && interfaceC2213791Bdu3.LIZLLL() && Intrinsics.areEqual(interfaceC2213791Bdu3.LJFF(), Boolean.FALSE)) {
                                return;
                            }
                            final long jElapsedRealtime = SystemClock.elapsedRealtime();
                            iSourceController.installAndLoaded(true, new IPluginInstallCallback() { // from class: X.1Bds
                                @Override // com.ss.cast.plugin.dy.plugin.IPluginInstallCallback
                                public final void onSuccess(String str, boolean z2) {
                                    String str2;
                                    c2213731Bdo.getClass();
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("init ByteCast plugin success, ");
                                    if (z2) {
                                        str2 = "just preload";
                                    } else {
                                        str2 = "start initSdk";
                                    }
                                    sb2.append(str2);
                                    ALogger.i("BroadcastPlugin", StringBuilderCache.release(sb2));
                                    c2213731Bdo.LIZJ = true;
                                    PluginProperty<Boolean> pluginProperty = LivePluginProperties.LJJIJIIJIL;
                                    Boolean bool = Boolean.TRUE;
                                    pluginProperty.getClass();
                                    C289910BHu.LJ(pluginProperty, bool);
                                    IPluginInstallCallback iPluginInstallCallback2 = iPluginInstallCallback;
                                    if (iPluginInstallCallback2 != null) {
                                        iPluginInstallCallback2.onSuccess(str, z2);
                                    }
                                    String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                                    c2213731Bdo.getClass();
                                    C2213731Bdo.LIZ("success", strValueOf);
                                }

                                @Override // com.ss.cast.plugin.dy.plugin.IPluginInstallCallback
                                public final void onFailed(String str, boolean z2, int i) {
                                    String str2;
                                    c2213731Bdo.getClass();
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("init ByteCast plugin fail[");
                                    sb2.append(i);
                                    sb2.append("], ");
                                    if (z2) {
                                        str2 = "just preload";
                                    } else {
                                        str2 = "start initSdk";
                                    }
                                    sb2.append(str2);
                                    ALogger.i("BroadcastPlugin", StringBuilderCache.release(sb2));
                                    c2213731Bdo.LIZJ = false;
                                    PluginProperty<Boolean> pluginProperty = LivePluginProperties.LJJIJIIJIL;
                                    Boolean bool = Boolean.FALSE;
                                    pluginProperty.getClass();
                                    C289910BHu.LJ(pluginProperty, bool);
                                    IPluginInstallCallback iPluginInstallCallback2 = iPluginInstallCallback;
                                    if (iPluginInstallCallback2 != null) {
                                        iPluginInstallCallback2.onFailed(str, z2, i);
                                    }
                                    String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                                    c2213731Bdo.getClass();
                                    C2213731Bdo.LIZ("fail", strValueOf);
                                }
                            });
                        }
                    }

                    @Override // X.InterfaceC1447930nfo
                    public final void tryInitBrowseCastService(InterfaceC2213791Bdu interfaceC2213791Bdu) {
                        IHostPlugin iHostPlugin;
                        final ISourceController iSourceController;
                        boolean z;
                        final C2213701Bdl c2213701Bdl = this.LIZLLL;
                        c2213701Bdl.getClass();
                        if (!C442650HHg.LIZIZ()) {
                            ALogger.i("BroadcastBrowseCast", "tryInitWirelessCastService");
                            if (C301480Bl1.LIZ.getValue().booleanValue() && (iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class)) != null && (iSourceController = (ISourceController) iHostPlugin.getOrNull(ISourceController.class)) != null) {
                                if (c2213701Bdl.LIZIZ == null) {
                                    c2213701Bdl.LIZIZ = iSourceController;
                                }
                                if (interfaceC2213791Bdu != null) {
                                    c2213701Bdl.LIZ = new WeakReference<>(interfaceC2213791Bdu);
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("preload usb:[");
                                sb.append((Object) null);
                                sb.append("] proxy:[");
                                boolean z2 = true;
                                if (c2213701Bdl.LIZIZ() != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                sb.append(z);
                                sb.append(']');
                                ALogger.i("BroadcastBrowseCast", StringBuilderCache.release(sb));
                                c2213701Bdl.LIZJ(iSourceController, true, null);
                                if (c2213701Bdl.LIZIZ() != null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("installAndInitWirelessSdk sdk:[");
                                    sb2.append(c2213701Bdl.LIZLLL);
                                    sb2.append("] proxy:[");
                                    if (c2213701Bdl.LIZIZ() == null) {
                                        z2 = false;
                                    }
                                    sb2.append(z2);
                                    sb2.append(']');
                                    ALogger.i("BroadcastBrowseCast", StringBuilderCache.release(sb2));
                                    if (!c2213701Bdl.LIZLLL) {
                                        c2213701Bdl.LIZJ(iSourceController, false, new IPluginInstallCallback() { // from class: X.1BdF
                                            @Override // com.ss.cast.plugin.dy.plugin.IPluginInstallCallback
                                            public final void onSuccess(String str, boolean z3) {
                                                Integer numValueOf;
                                                IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
                                                Config.Builder builder = new Config.Builder();
                                                builder.setLocalProtocols("ByteLink");
                                                String serverDeviceId = null;
                                                if (iHostContext != null) {
                                                    numValueOf = Integer.valueOf(iHostContext.appId());
                                                } else {
                                                    numValueOf = null;
                                                }
                                                builder.setAppId(String.valueOf(numValueOf));
                                                c2213701Bdl.getClass();
                                                builder.setProjectId("382639c5-7bbc-485a-9a72-8b892310adfd");
                                                if (iHostContext != null) {
                                                    serverDeviceId = iHostContext.getServerDeviceId();
                                                }
                                                builder.setDeviceId(String.valueOf(serverDeviceId));
                                                builder.setLogger(new ILogger() { // from class: X.1BdE
                                                    @Override // com.byted.cast.common.api.ILogger
                                                    public final void onDebug(String str2, String str3) {
                                                    }

                                                    @Override // com.byted.cast.common.api.ILogger
                                                    public final void onVerbose(String str2, String str3) {
                                                    }

                                                    @Override // com.byted.cast.common.api.ILogger
                                                    public final void onError(String str2, String str3) {
                                                        if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                                            ALogger.i(str2, str3);
                                                        }
                                                    }

                                                    @Override // com.byted.cast.common.api.ILogger
                                                    public final void onInfo(String str2, String str3) {
                                                        if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                                            ALogger.i(str2, str3);
                                                        }
                                                    }

                                                    @Override // com.byted.cast.common.api.ILogger
                                                    public final void onWarn(String str2, String str3) {
                                                        if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                                            ALogger.i(str2, str3);
                                                        }
                                                    }

                                                    @Override // com.byted.cast.common.api.ILogger
                                                    public final void onError(String str2, String str3, Throwable th) {
                                                        if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                                            ALogger.i(str2, str3);
                                                        }
                                                    }
                                                });
                                                Config configBuild = builder.build();
                                                Intrinsics.checkNotNullExpressionValue(configBuild, "build(...)");
                                                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                                                ISourceController iSourceController2 = iSourceController;
                                                Application applicationLIZ = C442650HHg.LIZ();
                                                final C2213701Bdl c2213701Bdl2 = c2213701Bdl;
                                                final ISourceController iSourceController3 = iSourceController;
                                                iSourceController2.init(applicationLIZ, configBuild, new IInitListener() { // from class: X.1Bda
                                                    @Override // com.byted.cast.common.config.IInitListener
                                                    public final /* synthetic */ void onError(int i, String str2) {
                                                        IInitListener.CC.$default$onError(this, i, str2);
                                                    }

                                                    @Override // com.byted.cast.common.config.IInitListener
                                                    public final void onSuccess() {
                                                        c2213701Bdl2.getClass();
                                                        ALogger.i("BroadcastBrowseCast", "init ByteCast sdk success");
                                                        ToastUtil.showDebugToast("无线SDK 初始化成功");
                                                        final C2213701Bdl c2213701Bdl3 = c2213701Bdl2;
                                                        ISourceController iSourceController4 = iSourceController3;
                                                        c2213701Bdl3.getClass();
                                                        MirrorController mirrorController = iSourceController4.getMirrorController();
                                                        if (mirrorController != null) {
                                                            mirrorController.setMirrorListener(new IMirrorListener() { // from class: X.1Bdh
                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                public final /* synthetic */ void onConnectFailed(ServiceInfo serviceInfo, int i, String str2) {
                                                                    IConnectListener.CC.$default$onConnectFailed(this, serviceInfo, i, str2);
                                                                }

                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                public final /* synthetic */ void onConnected(ServiceInfo serviceInfo) {
                                                                    IConnectListener.CC.$default$onConnected(this, serviceInfo);
                                                                }

                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                public final /* synthetic */ void onConnecting(ServiceInfo serviceInfo) {
                                                                    IConnectListener.CC.$default$onConnecting(this, serviceInfo);
                                                                }

                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                public final /* synthetic */ void onDisconnected(ServiceInfo serviceInfo, int i, String str2) {
                                                                    IConnectListener.CC.$default$onDisconnected(this, serviceInfo, i, str2);
                                                                }

                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                public final /* synthetic */ void onDisconnecting(ServiceInfo serviceInfo) {
                                                                    IConnectListener.CC.$default$onDisconnecting(this, serviceInfo);
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final void onInfo(int i, int i2, int i3, String str2) {
                                                                }

                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                public final /* synthetic */ void onInfo(ServiceInfo serviceInfo, int i, String str2) {
                                                                    IConnectListener.CC.$default$onInfo(this, serviceInfo, i, str2);
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final boolean onInvite(String str2, int i) {
                                                                    return false;
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final /* synthetic */ boolean onInvite(String str2, int i, String str3) {
                                                                    return IMirrorListener.CC.$default$onInvite(this, str2, i, str3);
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final void onMirrorModeChange(int i) {
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final void onStart(int i) {
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final boolean onStartMirrorAuthorization() {
                                                                    return false;
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final void onStatistics(Statistics stat) {
                                                                    Intrinsics.checkNotNullParameter(stat, "stat");
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final void onStop(int i) {
                                                                }

                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                public final void onConnect(ServiceInfo serviceInfo, int i) {
                                                                    Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
                                                                    if (serviceInfo.protocols == "ByteLink" && Intrinsics.areEqual(serviceInfo.manufacture, "browse")) {
                                                                        C2213701Bdl c2213701Bdl4 = c2213701Bdl3;
                                                                        c2213701Bdl4.LJ = true;
                                                                        c2213701Bdl4.LJFF = true;
                                                                        StringBuilder sb3 = StringBuilderCache.get();
                                                                        sb3.append("onConnect: serviceInfo:");
                                                                        sb3.append(serviceInfo);
                                                                        sb3.append(", extra:");
                                                                        sb3.append(i);
                                                                        ALogger.i("BroadcastBrowseCast", StringBuilderCache.release(sb3));
                                                                        ToastUtil.showDebugToast("Android无线已连接");
                                                                        InterfaceC2213791Bdu interfaceC2213791BduLIZIZ = c2213701Bdl3.LIZIZ();
                                                                        if (interfaceC2213791BduLIZIZ != null) {
                                                                            interfaceC2213791BduLIZIZ.LJ("connected");
                                                                        }
                                                                        String str2 = serviceInfo.name;
                                                                        if (str2 != null) {
                                                                            c2213701Bdl3.LJIILL = str2;
                                                                        }
                                                                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                                                        c2213701Bdl3.getClass();
                                                                        String strValueOf = String.valueOf(jElapsedRealtime2 - 0);
                                                                        c2213701Bdl3.getClass();
                                                                        C2213701Bdl.LIZLLL("browse", "browse_onconnect", "", strValueOf);
                                                                        c2213701Bdl3.LJIILIIL = true;
                                                                    }
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener, com.byted.cast.common.api.IConnectListener
                                                                public final void onError(ServiceInfo serviceInfo, int i, String str2) {
                                                                    String str3;
                                                                    IMirrorListener.CC.$default$onError(this, serviceInfo, i, str2);
                                                                    if (serviceInfo != null) {
                                                                        str3 = serviceInfo.protocols;
                                                                    } else {
                                                                        str3 = null;
                                                                    }
                                                                    if (Intrinsics.areEqual(str3, "ByteLink")) {
                                                                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                                                        c2213701Bdl3.getClass();
                                                                        String strValueOf = String.valueOf(jElapsedRealtime2 - 0);
                                                                        C2213701Bdl c2213701Bdl4 = c2213701Bdl3;
                                                                        StringBuilder sb3 = StringBuilderCache.get();
                                                                        sb3.append("");
                                                                        sb3.append(i);
                                                                        String strRelease = StringBuilderCache.release(sb3);
                                                                        c2213701Bdl4.getClass();
                                                                        C2213701Bdl.LIZLLL("browse", "browse_onerror", strRelease, strValueOf);
                                                                    }
                                                                }

                                                                /* JADX WARN: Removed duplicated region for block: B:37:0x00f3  */
                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                /*
                                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                                    To view partially-correct add '--show-bad-code' argument
                                                                */
                                                                public final void onDisconnect(com.byted.cast.common.source.ServiceInfo r12, int r13, int r14) {
                                                                    /*
                                                                        Method dump skipped, instructions count: 369
                                                                        To view this dump add '--comments-level debug' option
                                                                    */
                                                                    throw new UnsupportedOperationException("Method not decompiled: X.C2213661Bdh.onDisconnect(com.byted.cast.common.source.ServiceInfo, int, int):void");
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final void onError(int i, int i2, int i3, String msg) {
                                                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                                                    c2213701Bdl3.getClass();
                                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                                    sb3.append("IMirrorListener onError: id:");
                                                                    sb3.append(i);
                                                                    sb3.append(", what:");
                                                                    sb3.append(i2);
                                                                    sb3.append(", extra:");
                                                                    sb3.append(i3);
                                                                    sb3.append(", msg:");
                                                                    sb3.append(msg);
                                                                    ALogger.i("BroadcastBrowseCast", StringBuilderCache.release(sb3));
                                                                }
                                                            });
                                                        }
                                                        ToastUtil.showDebugToast("无线SDK addBrowseListener");
                                                        final C2213701Bdl c2213701Bdl4 = c2213701Bdl2;
                                                        ISourceController iSourceController5 = iSourceController3;
                                                        c2213701Bdl4.getClass();
                                                        iSourceController5.setBrowseResultListener(new IBrowseListener() { // from class: X.1BdY
                                                            @Override // com.byted.cast.common.api.IBrowseListener
                                                            public final /* synthetic */ void onBrowseInvalidDevice(int i, List list) {
                                                                IBrowseListener.CC.$default$onBrowseInvalidDevice(this, i, list);
                                                            }

                                                            @Override // com.byted.cast.common.api.IBrowseListener
                                                            public final /* synthetic */ void onError(int i, String str2) {
                                                                IBrowseListener.CC.$default$onError(this, i, str2);
                                                            }

                                                            @Override // com.byted.cast.common.api.IBrowseListener
                                                            public final void onBrowse(int i, List<ServiceInfo> list) {
                                                                if (i == 17100001 && list != null && !list.isEmpty()) {
                                                                    C2213701Bdl c2213701Bdl5 = c2213701Bdl4;
                                                                    if (c2213701Bdl5.LJIILIIL) {
                                                                        return;
                                                                    }
                                                                    c2213701Bdl5.LJIILLIIL.clear();
                                                                    c2213701Bdl4.LJIIZILJ.clear();
                                                                    ServiceInfo serviceInfo = (ServiceInfo) CollectionsKt___CollectionsKt.first((List) list);
                                                                    c2213701Bdl4.LJIILJJIL.put("width", Integer.valueOf(serviceInfo.width));
                                                                    c2213701Bdl4.LJIILJJIL.put("height", Integer.valueOf(serviceInfo.height));
                                                                    c2213701Bdl4.LJIILJJIL.put("fps", Integer.valueOf(serviceInfo.fps));
                                                                    c2213701Bdl4.LJIILJJIL.put("ip", serviceInfo.ip);
                                                                    c2213701Bdl4.LJIILJJIL.put("portMirror", Integer.valueOf(serviceInfo.portMirror));
                                                                    c2213701Bdl4.LJIILJJIL.put("audioScale", Integer.valueOf(serviceInfo.micScale));
                                                                    c2213701Bdl4.LJIILJJIL.put("bitrate", Integer.valueOf(serviceInfo.bitrate));
                                                                    c2213701Bdl4.LJIILJJIL.put("serverMode", Integer.valueOf(serviceInfo.serverMode));
                                                                    C2213701Bdl c2213701Bdl6 = c2213701Bdl4;
                                                                    int i2 = 0;
                                                                    for (ServiceInfo serviceInfo2 : list) {
                                                                        if (!C1020003s3.LIZIZ(serviceInfo2.name) && serviceInfo2.sinkPC == 1) {
                                                                            HashMap<String, Object> map = new HashMap<>();
                                                                            map.put("width", Integer.valueOf(serviceInfo2.width));
                                                                            map.put("height", Integer.valueOf(serviceInfo2.height));
                                                                            map.put("fps", Integer.valueOf(serviceInfo2.fps));
                                                                            map.put("ip", serviceInfo2.ip);
                                                                            map.put("portMirror", Integer.valueOf(serviceInfo2.portMirror));
                                                                            map.put("audioScale", Integer.valueOf(serviceInfo2.micScale));
                                                                            map.put("bitrate", Integer.valueOf(serviceInfo2.bitrate));
                                                                            map.put("serverMode", Integer.valueOf(serviceInfo2.serverMode));
                                                                            map.put("deviceNum", serviceInfo2.name);
                                                                            c2213701Bdl6.LJIIZILJ.add(map);
                                                                            c2213701Bdl6.LJIILLIIL.add(serviceInfo2.name);
                                                                            i2++;
                                                                        }
                                                                    }
                                                                    if (i2 == 0) {
                                                                        return;
                                                                    }
                                                                    InterfaceC2213791Bdu interfaceC2213791BduLIZIZ = c2213701Bdl4.LIZIZ();
                                                                    if (interfaceC2213791BduLIZIZ != null) {
                                                                        interfaceC2213791BduLIZIZ.LJ("browse");
                                                                    }
                                                                    C2213701Bdl c2213701Bdl7 = c2213701Bdl4;
                                                                    c2213701Bdl7.LJIIL = true;
                                                                    c2213701Bdl7.LJIJ = true;
                                                                    Disposable disposable = c2213701Bdl7.LJIIJJI;
                                                                    if (disposable != null) {
                                                                        disposable.dispose();
                                                                    }
                                                                }
                                                            }
                                                        });
                                                        c2213701Bdl2.LIZLLL = true;
                                                        String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                                                        c2213701Bdl2.getClass();
                                                        C2213701Bdl.LIZLLL("browse", "browse_init", "success", strValueOf);
                                                    }

                                                    @Override // com.byted.cast.common.config.IInitListener
                                                    public final void onFail(int i, String str2, Exception exc) {
                                                        c2213701Bdl2.getClass();
                                                        StringBuilder sb3 = StringBuilderCache.get();
                                                        sb3.append("init ByteCast sdk fail, code:");
                                                        sb3.append(i);
                                                        sb3.append(", msg:");
                                                        sb3.append(str2);
                                                        ALogger.i("BroadcastBrowseCast", StringBuilderCache.release(sb3));
                                                        c2213701Bdl2.getClass();
                                                        String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                                                        c2213701Bdl2.getClass();
                                                        C2213701Bdl.LIZLLL("browse", "browse_init", "success", strValueOf);
                                                    }
                                                });
                                            }

                                            @Override // com.ss.cast.plugin.dy.plugin.IPluginInstallCallback
                                            public final void onFailed(String str, boolean z3, int i) {
                                                c2213701Bdl.getClass();
                                            }
                                        });
                                    }
                                }
                            }
                        }
                    }

                    @Override // X.InterfaceC1447930nfo
                    public final void tryInitWirelessCastService(InterfaceC2213791Bdu interfaceC2213791Bdu) {
                        IHostPlugin iHostPlugin;
                        final ISourceController iSourceController;
                        boolean z;
                        final C2213711Bdm c2213711Bdm = this.LIZJ;
                        c2213711Bdm.getClass();
                        if (!C442650HHg.LIZIZ()) {
                            ALogger.i("BroadcastWirelessCast", "tryInitWirelessCastService");
                            if (C301480Bl1.LIZ.getValue().booleanValue() && (iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class)) != null && (iSourceController = (ISourceController) iHostPlugin.getOrNull(ISourceController.class)) != null) {
                                if (c2213711Bdm.LIZIZ == null) {
                                    c2213711Bdm.LIZIZ = iSourceController;
                                }
                                if (interfaceC2213791Bdu != null) {
                                    c2213711Bdm.LIZ = new WeakReference<>(interfaceC2213791Bdu);
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("preload usb:[");
                                sb.append((Object) null);
                                sb.append("] proxy:[");
                                boolean z2 = true;
                                if (c2213711Bdm.LIZIZ() != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                sb.append(z);
                                sb.append(']');
                                ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb));
                                c2213711Bdm.LIZJ(iSourceController, true, null);
                                if (c2213711Bdm.LIZIZ() != null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("installAndInitWirelessSdk sdk:[");
                                    sb2.append(c2213711Bdm.LIZLLL);
                                    sb2.append("] proxy:[");
                                    if (c2213711Bdm.LIZIZ() == null) {
                                        z2 = false;
                                    }
                                    sb2.append(z2);
                                    sb2.append(']');
                                    ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb2));
                                    if (!c2213711Bdm.LIZLLL) {
                                        c2213711Bdm.LIZJ(iSourceController, false, new IPluginInstallCallback() { // from class: X.1BdG
                                            @Override // com.ss.cast.plugin.dy.plugin.IPluginInstallCallback
                                            public final void onSuccess(String str, boolean z3) {
                                                Integer numValueOf;
                                                IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
                                                Config.Builder builder = new Config.Builder();
                                                builder.setLocalProtocols("ByteLink");
                                                String serverDeviceId = null;
                                                if (iHostContext != null) {
                                                    numValueOf = Integer.valueOf(iHostContext.appId());
                                                } else {
                                                    numValueOf = null;
                                                }
                                                builder.setAppId(String.valueOf(numValueOf));
                                                c2213711Bdm.getClass();
                                                builder.setProjectId("382639c5-7bbc-485a-9a72-8b892310adfd");
                                                if (iHostContext != null) {
                                                    serverDeviceId = iHostContext.getServerDeviceId();
                                                }
                                                builder.setDeviceId(String.valueOf(serverDeviceId));
                                                builder.setLogger(new ILogger() { // from class: X.1BdH
                                                    @Override // com.byted.cast.common.api.ILogger
                                                    public final void onDebug(String str2, String str3) {
                                                    }

                                                    @Override // com.byted.cast.common.api.ILogger
                                                    public final void onVerbose(String str2, String str3) {
                                                    }

                                                    @Override // com.byted.cast.common.api.ILogger
                                                    public final void onError(String str2, String str3) {
                                                        if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                                            ALogger.i(str2, str3);
                                                        }
                                                    }

                                                    @Override // com.byted.cast.common.api.ILogger
                                                    public final void onInfo(String str2, String str3) {
                                                        if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                                            ALogger.i(str2, str3);
                                                        }
                                                    }

                                                    @Override // com.byted.cast.common.api.ILogger
                                                    public final void onWarn(String str2, String str3) {
                                                        if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                                            ALogger.i(str2, str3);
                                                        }
                                                    }

                                                    @Override // com.byted.cast.common.api.ILogger
                                                    public final void onError(String str2, String str3, Throwable th) {
                                                        if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                                            ALogger.i(str2, str3);
                                                        }
                                                    }
                                                });
                                                Config configBuild = builder.build();
                                                Intrinsics.checkNotNullExpressionValue(configBuild, "build(...)");
                                                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                                                ISourceController iSourceController2 = iSourceController;
                                                Application applicationLIZ = C442650HHg.LIZ();
                                                final C2213711Bdm c2213711Bdm2 = c2213711Bdm;
                                                final ISourceController iSourceController3 = iSourceController;
                                                iSourceController2.init(applicationLIZ, configBuild, new IInitListener() { // from class: X.1Bde
                                                    @Override // com.byted.cast.common.config.IInitListener
                                                    public final /* synthetic */ void onError(int i, String str2) {
                                                        IInitListener.CC.$default$onError(this, i, str2);
                                                    }

                                                    @Override // com.byted.cast.common.config.IInitListener
                                                    public final void onSuccess() {
                                                        c2213711Bdm2.getClass();
                                                        ALogger.i("BroadcastWirelessCast", "init ByteCast sdk success");
                                                        ToastUtil.showDebugToast("无线SDK 初始化成功");
                                                        final C2213711Bdm c2213711Bdm3 = c2213711Bdm2;
                                                        ISourceController iSourceController4 = iSourceController3;
                                                        c2213711Bdm3.getClass();
                                                        MirrorController mirrorController = iSourceController4.getMirrorController();
                                                        if (mirrorController != null) {
                                                            mirrorController.setMirrorListener(new IMirrorListener() { // from class: X.1Bdi
                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                public final /* synthetic */ void onConnectFailed(ServiceInfo serviceInfo, int i, String str2) {
                                                                    IConnectListener.CC.$default$onConnectFailed(this, serviceInfo, i, str2);
                                                                }

                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                public final /* synthetic */ void onConnected(ServiceInfo serviceInfo) {
                                                                    IConnectListener.CC.$default$onConnected(this, serviceInfo);
                                                                }

                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                public final /* synthetic */ void onConnecting(ServiceInfo serviceInfo) {
                                                                    IConnectListener.CC.$default$onConnecting(this, serviceInfo);
                                                                }

                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                public final /* synthetic */ void onDisconnected(ServiceInfo serviceInfo, int i, String str2) {
                                                                    IConnectListener.CC.$default$onDisconnected(this, serviceInfo, i, str2);
                                                                }

                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                public final /* synthetic */ void onDisconnecting(ServiceInfo serviceInfo) {
                                                                    IConnectListener.CC.$default$onDisconnecting(this, serviceInfo);
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final void onInfo(int i, int i2, int i3, String str2) {
                                                                }

                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                public final /* synthetic */ void onInfo(ServiceInfo serviceInfo, int i, String str2) {
                                                                    IConnectListener.CC.$default$onInfo(this, serviceInfo, i, str2);
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final boolean onInvite(String str2, int i) {
                                                                    return false;
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final /* synthetic */ boolean onInvite(String str2, int i, String str3) {
                                                                    return IMirrorListener.CC.$default$onInvite(this, str2, i, str3);
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final void onMirrorModeChange(int i) {
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final void onStart(int i) {
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final boolean onStartMirrorAuthorization() {
                                                                    return false;
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final void onStatistics(Statistics stat) {
                                                                    Intrinsics.checkNotNullParameter(stat, "stat");
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final void onStop(int i) {
                                                                }

                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                public final void onConnect(ServiceInfo serviceInfo, int i) {
                                                                    Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
                                                                    if (serviceInfo.protocols == "ByteLink" && Intrinsics.areEqual(serviceInfo.manufacture, "wireless")) {
                                                                        C2213711Bdm c2213711Bdm4 = c2213711Bdm3;
                                                                        c2213711Bdm4.LJ = true;
                                                                        c2213711Bdm4.LJI = true;
                                                                        StringBuilder sb3 = StringBuilderCache.get();
                                                                        sb3.append("onConnect: serviceInfo:");
                                                                        sb3.append(serviceInfo);
                                                                        sb3.append(", extra:");
                                                                        sb3.append(i);
                                                                        ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb3));
                                                                        ToastUtil.showDebugToast("Android无线已连接");
                                                                        InterfaceC2213791Bdu interfaceC2213791BduLIZIZ = c2213711Bdm3.LIZIZ();
                                                                        if (interfaceC2213791BduLIZIZ != null) {
                                                                            interfaceC2213791BduLIZIZ.LJ("connected");
                                                                        }
                                                                        String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - c2213711Bdm3.LJIIIZ);
                                                                        c2213711Bdm3.getClass();
                                                                        C2213711Bdm.LIZLLL("wireless", "wireless_onconnect", "", strValueOf);
                                                                        c2213711Bdm3.LJFF = true;
                                                                    }
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener, com.byted.cast.common.api.IConnectListener
                                                                public final void onError(ServiceInfo serviceInfo, int i, String str2) {
                                                                    String str3;
                                                                    IMirrorListener.CC.$default$onError(this, serviceInfo, i, str2);
                                                                    if (serviceInfo != null) {
                                                                        str3 = serviceInfo.protocols;
                                                                    } else {
                                                                        str3 = null;
                                                                    }
                                                                    if (Intrinsics.areEqual(str3, "ByteLink")) {
                                                                        String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - c2213711Bdm3.LJIIIZ);
                                                                        C2213711Bdm c2213711Bdm4 = c2213711Bdm3;
                                                                        StringBuilder sb3 = StringBuilderCache.get();
                                                                        sb3.append("");
                                                                        sb3.append(i);
                                                                        String strRelease = StringBuilderCache.release(sb3);
                                                                        c2213711Bdm4.getClass();
                                                                        C2213711Bdm.LIZLLL("wireless", "wireless_onerror", strRelease, strValueOf);
                                                                    }
                                                                }

                                                                /* JADX WARN: Removed duplicated region for block: B:34:0x00e2  */
                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                /*
                                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                                    To view partially-correct add '--show-bad-code' argument
                                                                */
                                                                public final void onDisconnect(com.byted.cast.common.source.ServiceInfo r12, int r13, int r14) {
                                                                    /*
                                                                        Method dump skipped, instructions count: 342
                                                                        To view this dump add '--comments-level debug' option
                                                                    */
                                                                    throw new UnsupportedOperationException("Method not decompiled: X.C2213671Bdi.onDisconnect(com.byted.cast.common.source.ServiceInfo, int, int):void");
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final void onError(int i, int i2, int i3, String msg) {
                                                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                                                    c2213711Bdm3.getClass();
                                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                                    sb3.append("IMirrorListener onError: id:");
                                                                    sb3.append(i);
                                                                    sb3.append(", what:");
                                                                    sb3.append(i2);
                                                                    sb3.append(", extra:");
                                                                    sb3.append(i3);
                                                                    sb3.append(", msg:");
                                                                    sb3.append(msg);
                                                                    ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb3));
                                                                }
                                                            });
                                                        }
                                                        c2213711Bdm2.LIZLLL = true;
                                                        String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                                                        c2213711Bdm2.getClass();
                                                        C2213711Bdm.LIZLLL("wireless", "wireless_init", "success", strValueOf);
                                                    }

                                                    @Override // com.byted.cast.common.config.IInitListener
                                                    public final void onFail(int i, String str2, Exception exc) {
                                                        c2213711Bdm2.getClass();
                                                        StringBuilder sb3 = StringBuilderCache.get();
                                                        sb3.append("init ByteCast sdk fail, code:");
                                                        sb3.append(i);
                                                        sb3.append(", msg:");
                                                        sb3.append(str2);
                                                        ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb3));
                                                        c2213711Bdm2.getClass();
                                                        String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                                                        c2213711Bdm2.getClass();
                                                        C2213711Bdm.LIZLLL("wireless", "wireless_init", "success", strValueOf);
                                                    }
                                                });
                                            }

                                            @Override // com.ss.cast.plugin.dy.plugin.IPluginInstallCallback
                                            public final void onFailed(String str, boolean z3, int i) {
                                                c2213711Bdm.getClass();
                                            }
                                        });
                                    }
                                }
                            }
                        }
                    }

                    @Override // X.InterfaceC1447930nfo
                    public final void startBrowse(String version) {
                        Intrinsics.checkNotNullParameter(version, "version");
                        if ("new".equals(version)) {
                            C2213701Bdl c2213701Bdl = this.LIZLLL;
                            c2213701Bdl.getClass();
                            if (C301350Bko.LIZ.getValue().booleanValue() && c2213701Bdl.LIZLLL) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("before invoke startBrowse, sourceController: ");
                                sb.append(c2213701Bdl.LIZIZ);
                                ALogger.i("BroadcastBrowseCast", StringBuilderCache.release(sb));
                                c2213701Bdl.LJIJ = false;
                                ISourceController iSourceController = c2213701Bdl.LIZIZ;
                                if (iSourceController != null) {
                                    iSourceController.startBrowse();
                                }
                                c2213701Bdl.LJIIIIZZ = SystemClock.elapsedRealtime();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("after invoke startBrowse, sourceController: ");
                                sb2.append(c2213701Bdl.LIZIZ);
                                ALogger.i("BroadcastBrowseCast", StringBuilderCache.release(sb2));
                                c2213701Bdl.LJIIL = true;
                                c2213701Bdl.LJIIJ = 0;
                                c2213701Bdl.LJIIJJI = Observable.timer(60L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(c2213701Bdl, 4), 1));
                                return;
                            }
                            return;
                        }
                        C2213691Bdk c2213691Bdk = this.LIZ;
                        c2213691Bdk.getClass();
                        if (!C301350Bko.LIZ.getValue().booleanValue() || !c2213691Bdk.LJ) {
                            return;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("before invoke startBrowse, sourceController: ");
                        sb3.append(c2213691Bdk.LIZIZ);
                        ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb3));
                        c2213691Bdk.LJJIIJ = false;
                        ISourceController iSourceController2 = c2213691Bdk.LIZIZ;
                        if (iSourceController2 != null) {
                            iSourceController2.startBrowse();
                        }
                        c2213691Bdk.LJIIZILJ = SystemClock.elapsedRealtime();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("after invoke startBrowse, sourceController: ");
                        sb4.append(c2213691Bdk.LIZIZ);
                        ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb4));
                        c2213691Bdk.LJIL = true;
                        Observable.timer(60L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(c2213691Bdk, 7), 3));
                    }

                    @Override // X.InterfaceC1447930nfo
                    public final void tryInitCastService(Intent intent, InterfaceC2213791Bdu interfaceC2213791Bdu) {
                        IHostPlugin iHostPlugin;
                        final ISourceController iSourceController;
                        boolean z;
                        IHostPlugin iHostPlugin2;
                        final ISourceController iSourceController2;
                        final C2213691Bdk c2213691Bdk = this.LIZ;
                        c2213691Bdk.getClass();
                        if (!C442650HHg.LIZIZ()) {
                            C634370Ong c634370Ong = C634370Ong.LIZ;
                            boolean z2 = true;
                            if (c634370Ong.getValue().booleanValue() && intent == null) {
                                ALogger.i("BroadcastWirelessCast", "tryInitWirelessCastService");
                                if (C301480Bl1.LIZ.getValue().booleanValue() && (iHostPlugin2 = (IHostPlugin) ServiceManager.getService(IHostPlugin.class)) != null && (iSourceController2 = (ISourceController) iHostPlugin2.getOrNull(ISourceController.class)) != null) {
                                    if (c2213691Bdk.LIZIZ == null) {
                                        c2213691Bdk.LIZIZ = iSourceController2;
                                    }
                                    if (interfaceC2213791Bdu != null) {
                                        c2213691Bdk.LIZ = new WeakReference<>(interfaceC2213791Bdu);
                                    }
                                    c2213691Bdk.LJ(iSourceController2);
                                    if (c2213691Bdk.LIZJ() != null) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("installAndInitWirelessSdk sdk:[");
                                        sb.append(c2213691Bdk.LJ);
                                        sb.append("] proxy:[");
                                        if (c2213691Bdk.LIZJ() == null) {
                                            z2 = false;
                                        }
                                        sb.append(z2);
                                        sb.append(']');
                                        ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb));
                                        if (!c2213691Bdk.LJ) {
                                            c2213691Bdk.LIZLLL(iSourceController2, false, new IPluginInstallCallback() { // from class: X.1BdI
                                                @Override // com.ss.cast.plugin.dy.plugin.IPluginInstallCallback
                                                public final void onSuccess(String str, boolean z3) {
                                                    Integer numValueOf;
                                                    IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
                                                    Config.Builder builder = new Config.Builder();
                                                    builder.setLocalProtocols("ByteLink");
                                                    String serverDeviceId = null;
                                                    if (iHostContext != null) {
                                                        numValueOf = Integer.valueOf(iHostContext.appId());
                                                    } else {
                                                        numValueOf = null;
                                                    }
                                                    builder.setAppId(String.valueOf(numValueOf));
                                                    c2213691Bdk.getClass();
                                                    builder.setProjectId("382639c5-7bbc-485a-9a72-8b892310adfd");
                                                    if (iHostContext != null) {
                                                        serverDeviceId = iHostContext.getServerDeviceId();
                                                    }
                                                    builder.setDeviceId(String.valueOf(serverDeviceId));
                                                    builder.setLogger(new ILogger() { // from class: X.1BdN
                                                        @Override // com.byted.cast.common.api.ILogger
                                                        public final void onDebug(String str2, String str3) {
                                                        }

                                                        @Override // com.byted.cast.common.api.ILogger
                                                        public final void onVerbose(String str2, String str3) {
                                                        }

                                                        @Override // com.byted.cast.common.api.ILogger
                                                        public final void onError(String str2, String str3) {
                                                            if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                                                ALogger.i(str2, str3);
                                                            }
                                                        }

                                                        @Override // com.byted.cast.common.api.ILogger
                                                        public final void onInfo(String str2, String str3) {
                                                            if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                                                ALogger.i(str2, str3);
                                                            }
                                                        }

                                                        @Override // com.byted.cast.common.api.ILogger
                                                        public final void onWarn(String str2, String str3) {
                                                            if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                                                ALogger.i(str2, str3);
                                                            }
                                                        }

                                                        @Override // com.byted.cast.common.api.ILogger
                                                        public final void onError(String str2, String str3, Throwable th) {
                                                            if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                                                ALogger.i(str2, str3);
                                                            }
                                                        }
                                                    });
                                                    Config configBuild = builder.build();
                                                    Intrinsics.checkNotNullExpressionValue(configBuild, "build(...)");
                                                    final long jElapsedRealtime = SystemClock.elapsedRealtime();
                                                    ISourceController iSourceController3 = iSourceController2;
                                                    Application applicationLIZ = C442650HHg.LIZ();
                                                    final C2213691Bdk c2213691Bdk2 = c2213691Bdk;
                                                    final ISourceController iSourceController4 = iSourceController2;
                                                    iSourceController3.init(applicationLIZ, configBuild, new IInitListener() { // from class: X.1Bdb
                                                        @Override // com.byted.cast.common.config.IInitListener
                                                        public final /* synthetic */ void onError(int i, String str2) {
                                                            IInitListener.CC.$default$onError(this, i, str2);
                                                        }

                                                        @Override // com.byted.cast.common.config.IInitListener
                                                        public final void onSuccess() {
                                                            c2213691Bdk2.getClass();
                                                            ALogger.i("BroadcastWirelessCast", "init ByteCast sdk success");
                                                            ToastUtil.showDebugToast("无线SDK 初始化成功");
                                                            C2213691Bdk c2213691Bdk3 = c2213691Bdk2;
                                                            ISourceController iSourceController5 = iSourceController4;
                                                            c2213691Bdk3.getClass();
                                                            MirrorController mirrorController = iSourceController5.getMirrorController();
                                                            if (mirrorController != null) {
                                                                mirrorController.setMirrorListener(new C2213651Bdg(c2213691Bdk3, iSourceController5));
                                                            }
                                                            ToastUtil.showDebugToast("无线SDK addBrowseListener");
                                                            final C2213691Bdk c2213691Bdk4 = c2213691Bdk2;
                                                            ISourceController iSourceController6 = iSourceController4;
                                                            c2213691Bdk4.getClass();
                                                            iSourceController6.setBrowseResultListener(new IBrowseListener() { // from class: X.1BdZ
                                                                @Override // com.byted.cast.common.api.IBrowseListener
                                                                public final /* synthetic */ void onBrowseInvalidDevice(int i, List list) {
                                                                    IBrowseListener.CC.$default$onBrowseInvalidDevice(this, i, list);
                                                                }

                                                                @Override // com.byted.cast.common.api.IBrowseListener
                                                                public final /* synthetic */ void onError(int i, String str2) {
                                                                    IBrowseListener.CC.$default$onError(this, i, str2);
                                                                }

                                                                @Override // com.byted.cast.common.api.IBrowseListener
                                                                public final void onBrowse(int i, List<ServiceInfo> list) {
                                                                    if (i == 17100001 && list != null && !list.isEmpty()) {
                                                                        C2213691Bdk c2213691Bdk5 = c2213691Bdk4;
                                                                        c2213691Bdk5.LJJIIJ = true;
                                                                        Disposable disposable = c2213691Bdk5.LJIJJLI;
                                                                        if (disposable != null) {
                                                                            disposable.dispose();
                                                                        }
                                                                        C2213691Bdk c2213691Bdk6 = c2213691Bdk4;
                                                                        if (c2213691Bdk6.LJJ) {
                                                                            return;
                                                                        }
                                                                        c2213691Bdk6.LJJII.clear();
                                                                        c2213691Bdk4.LJJIII.clear();
                                                                        ServiceInfo serviceInfo = (ServiceInfo) CollectionsKt___CollectionsKt.first((List) list);
                                                                        c2213691Bdk4.LJJI.put("width", Integer.valueOf(serviceInfo.width));
                                                                        c2213691Bdk4.LJJI.put("height", Integer.valueOf(serviceInfo.height));
                                                                        c2213691Bdk4.LJJI.put("fps", Integer.valueOf(serviceInfo.fps));
                                                                        c2213691Bdk4.LJJI.put("ip", serviceInfo.ip);
                                                                        c2213691Bdk4.LJJI.put("portMirror", Integer.valueOf(serviceInfo.portMirror));
                                                                        c2213691Bdk4.LJJI.put("audioScale", Integer.valueOf(serviceInfo.micScale));
                                                                        c2213691Bdk4.LJJI.put("bitrate", Integer.valueOf(serviceInfo.bitrate));
                                                                        c2213691Bdk4.LJJI.put("serverMode", Integer.valueOf(serviceInfo.serverMode));
                                                                        C2213691Bdk c2213691Bdk7 = c2213691Bdk4;
                                                                        for (ServiceInfo serviceInfo2 : list) {
                                                                            if (!C1020003s3.LIZIZ(serviceInfo2.name)) {
                                                                                HashMap<String, Object> map = new HashMap<>();
                                                                                map.put("width", Integer.valueOf(serviceInfo2.width));
                                                                                map.put("height", Integer.valueOf(serviceInfo2.height));
                                                                                map.put("fps", Integer.valueOf(serviceInfo2.fps));
                                                                                map.put("ip", serviceInfo2.ip);
                                                                                map.put("portMirror", Integer.valueOf(serviceInfo2.portMirror));
                                                                                map.put("audioScale", Integer.valueOf(serviceInfo2.micScale));
                                                                                map.put("bitrate", Integer.valueOf(serviceInfo2.bitrate));
                                                                                map.put("serverMode", Integer.valueOf(serviceInfo2.serverMode));
                                                                                map.put("deviceNum", serviceInfo2.name);
                                                                                c2213691Bdk7.LJJIII.add(map);
                                                                                c2213691Bdk7.LJJII.add(serviceInfo2.name);
                                                                            }
                                                                        }
                                                                        InterfaceC2213791Bdu interfaceC2213791BduLIZJ = c2213691Bdk4.LIZJ();
                                                                        if (interfaceC2213791BduLIZJ != null) {
                                                                            interfaceC2213791BduLIZJ.LJ("browse");
                                                                        }
                                                                        c2213691Bdk4.LJIL = true;
                                                                    }
                                                                }
                                                            });
                                                            c2213691Bdk2.LJ = true;
                                                            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                                                            c2213691Bdk2.getClass();
                                                            C2213691Bdk.LJII("wireless", "wireless_init", "success", strValueOf);
                                                        }

                                                        @Override // com.byted.cast.common.config.IInitListener
                                                        public final void onFail(int i, String str2, Exception exc) {
                                                            c2213691Bdk2.getClass();
                                                            StringBuilder sb2 = StringBuilderCache.get();
                                                            sb2.append("init ByteCast sdk fail, code:");
                                                            sb2.append(i);
                                                            sb2.append(", msg:");
                                                            sb2.append(str2);
                                                            ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb2));
                                                            c2213691Bdk2.getClass();
                                                            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                                                            c2213691Bdk2.getClass();
                                                            C2213691Bdk.LJII("wireless", "wireless_init", "success", strValueOf);
                                                        }
                                                    });
                                                }

                                                @Override // com.ss.cast.plugin.dy.plugin.IPluginInstallCallback
                                                public final void onFailed(String str, boolean z3, int i) {
                                                    c2213691Bdk.getClass();
                                                }
                                            });
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("tryInitWiredCastService intent[");
                            sb2.append(intent);
                            sb2.append(']');
                            ALogger.i("BroadcastWiredCast", StringBuilderCache.release(sb2));
                            c2213691Bdk.LJIILLIIL = SystemClock.elapsedRealtime();
                            if (!c634370Ong.getValue().booleanValue() || (iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class)) == null || (iSourceController = (ISourceController) iHostPlugin.getOrNull(ISourceController.class)) == null) {
                                return;
                            }
                            if (c2213691Bdk.LIZIZ == null) {
                                c2213691Bdk.LIZIZ = iSourceController;
                            }
                            if (intent != null) {
                                c2213691Bdk.LJIILJJIL = intent;
                            }
                            if (interfaceC2213791Bdu != null) {
                                c2213691Bdk.LIZ = new WeakReference<>(interfaceC2213791Bdu);
                            }
                            final Intent intent2 = c2213691Bdk.LJIILJJIL;
                            if (intent2 != null && c2213691Bdk.LIZJ() != null) {
                                if (c2213691Bdk.LIZJ() == null) {
                                    return;
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("installAndInitWiredSdk sdk:[");
                                sb3.append(c2213691Bdk.LIZLLL);
                                sb3.append("] connect:[");
                                sb3.append(c2213691Bdk.LJFF);
                                sb3.append("] proxy:[");
                                if (c2213691Bdk.LIZJ() != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                sb3.append(z);
                                sb3.append(']');
                                ALogger.i("BroadcastWiredCast", StringBuilderCache.release(sb3));
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("isSdkInit:");
                                sb4.append(c2213691Bdk.LIZLLL);
                                sb4.append(", isConnected:");
                                sb4.append(c2213691Bdk.LJFF);
                                sb4.append(", isCasting:");
                                sb4.append(c2213691Bdk.LJII);
                                ToastUtil.showDebugToast(StringBuilderCache.release(sb4));
                                if (c2213691Bdk.LIZLLL) {
                                    if (!c2213691Bdk.LJFF) {
                                        InterfaceC2213791Bdu interfaceC2213791BduLIZJ = c2213691Bdk.LIZJ();
                                        if (interfaceC2213791BduLIZJ == null) {
                                            return;
                                        }
                                        interfaceC2213791BduLIZJ.LJI(intent2);
                                        return;
                                    }
                                    if (c2213691Bdk.LJII) {
                                        return;
                                    }
                                    c2213691Bdk.LJIIIIZZ = true;
                                    if (c2213691Bdk.LJIIJ) {
                                        ToastUtil.showDebugToast("请先取消无线投屏，再进行有线投屏");
                                        return;
                                    } else {
                                        c2213691Bdk.LJFF(10011);
                                        return;
                                    }
                                }
                                c2213691Bdk.LIZLLL(iSourceController, false, new IPluginInstallCallback() { // from class: X.1BdJ
                                    @Override // com.ss.cast.plugin.dy.plugin.IPluginInstallCallback
                                    public final void onSuccess(String str, boolean z3) {
                                        Integer numValueOf;
                                        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
                                        Config.Builder builder = new Config.Builder();
                                        builder.setLocalProtocols("UsbSource");
                                        String serverDeviceId = null;
                                        if (iHostContext != null) {
                                            numValueOf = Integer.valueOf(iHostContext.appId());
                                        } else {
                                            numValueOf = null;
                                        }
                                        builder.setAppId(String.valueOf(numValueOf));
                                        c2213691Bdk.getClass();
                                        builder.setProjectId("540e96ff-7e8d-4176-9cf4-3dcf1a41db50");
                                        if (iHostContext != null) {
                                            serverDeviceId = iHostContext.getServerDeviceId();
                                        }
                                        builder.setDeviceId(String.valueOf(serverDeviceId));
                                        builder.setLogger(new ILogger() { // from class: X.1BdM
                                            @Override // com.byted.cast.common.api.ILogger
                                            public final void onDebug(String str2, String str3) {
                                            }

                                            @Override // com.byted.cast.common.api.ILogger
                                            public final void onVerbose(String str2, String str3) {
                                            }

                                            @Override // com.byted.cast.common.api.ILogger
                                            public final void onError(String str2, String str3) {
                                                if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                                    ALogger.i(str2, str3);
                                                }
                                            }

                                            @Override // com.byted.cast.common.api.ILogger
                                            public final void onInfo(String str2, String str3) {
                                                if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                                    ALogger.i(str2, str3);
                                                }
                                            }

                                            @Override // com.byted.cast.common.api.ILogger
                                            public final void onWarn(String str2, String str3) {
                                                if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                                    ALogger.i(str2, str3);
                                                }
                                            }

                                            @Override // com.byted.cast.common.api.ILogger
                                            public final void onError(String str2, String str3, Throwable th) {
                                                if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                                    ALogger.i(str2, str3);
                                                }
                                            }
                                        });
                                        Config configBuild = builder.build();
                                        Intrinsics.checkNotNullExpressionValue(configBuild, "build(...)");
                                        final long jElapsedRealtime = SystemClock.elapsedRealtime();
                                        ISourceController iSourceController3 = iSourceController;
                                        Application applicationLIZ = C442650HHg.LIZ();
                                        final C2213691Bdk c2213691Bdk2 = c2213691Bdk;
                                        final ISourceController iSourceController4 = iSourceController;
                                        final Intent intent3 = intent2;
                                        iSourceController3.init(applicationLIZ, configBuild, new IInitListener() { // from class: X.1Bdc
                                            @Override // com.byted.cast.common.config.IInitListener
                                            public final /* synthetic */ void onError(int i, String str2) {
                                                IInitListener.CC.$default$onError(this, i, str2);
                                            }

                                            @Override // com.byted.cast.common.config.IInitListener
                                            public final void onSuccess() {
                                                c2213691Bdk2.getClass();
                                                ALogger.i("BroadcastWiredCast", "init ByteCast sdk success");
                                                ToastUtil.showDebugToast("有线SDK 初始化成功");
                                                C2213691Bdk c2213691Bdk3 = c2213691Bdk2;
                                                ISourceController iSourceController5 = iSourceController4;
                                                c2213691Bdk3.getClass();
                                                MirrorController mirrorController = iSourceController5.getMirrorController();
                                                if (mirrorController != null) {
                                                    mirrorController.setMirrorListener(new C2213651Bdg(c2213691Bdk3, iSourceController5));
                                                }
                                                InterfaceC2213791Bdu interfaceC2213791BduLIZJ2 = c2213691Bdk2.LIZJ();
                                                if (interfaceC2213791BduLIZJ2 != null) {
                                                    interfaceC2213791BduLIZJ2.LJI(intent3);
                                                }
                                                c2213691Bdk2.LIZLLL = true;
                                                String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                                                c2213691Bdk2.getClass();
                                                C2213691Bdk.LJII("wired", "wired_init", "success", strValueOf);
                                            }

                                            @Override // com.byted.cast.common.config.IInitListener
                                            public final void onFail(int i, String str2, Exception exc) {
                                                c2213691Bdk2.getClass();
                                                StringBuilder sb5 = StringBuilderCache.get();
                                                sb5.append("init ByteCast sdk fail, code:");
                                                sb5.append(i);
                                                sb5.append(", msg:");
                                                sb5.append(str2);
                                                ALogger.i("BroadcastWiredCast", StringBuilderCache.release(sb5));
                                                c2213691Bdk2.getClass();
                                                String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                                                c2213691Bdk2.getClass();
                                                C2213691Bdk.LJII("wired", "wired_init", "fail", strValueOf);
                                            }
                                        });
                                    }

                                    @Override // com.ss.cast.plugin.dy.plugin.IPluginInstallCallback
                                    public final void onFailed(String str, boolean z3, int i) {
                                        c2213691Bdk.getClass();
                                    }
                                });
                                return;
                            }
                            c2213691Bdk.LJ(iSourceController);
                        }
                    }

                    @Override // X.InterfaceC1447930nfo
                    public final void tryInitWiredCastService(Intent intent, InterfaceC2213791Bdu interfaceC2213791Bdu) {
                        IHostPlugin iHostPlugin;
                        final ISourceController iSourceController;
                        boolean z;
                        boolean z2;
                        final C2213721Bdn c2213721Bdn = this.LIZIZ;
                        c2213721Bdn.getClass();
                        if (!C442650HHg.LIZIZ()) {
                            C634370Ong c634370Ong = C634370Ong.LIZ;
                            if (c634370Ong.getValue().booleanValue()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("tryInitWiredCastService intent[");
                                sb.append(intent);
                                sb.append(']');
                                ALogger.i("BroadcastWiredCast", StringBuilderCache.release(sb));
                                c2213721Bdn.LJIIIZ = SystemClock.elapsedRealtime();
                                if (c634370Ong.getValue().booleanValue() && (iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class)) != null && (iSourceController = (ISourceController) iHostPlugin.getOrNull(ISourceController.class)) != null) {
                                    if (c2213721Bdn.LIZIZ == null) {
                                        c2213721Bdn.LIZIZ = iSourceController;
                                    }
                                    if (intent != null) {
                                        c2213721Bdn.LJIIIIZZ = intent;
                                    }
                                    if (interfaceC2213791Bdu != null) {
                                        c2213721Bdn.LIZ = new WeakReference<>(interfaceC2213791Bdu);
                                    }
                                    final Intent intent2 = c2213721Bdn.LJIIIIZZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("preload usb:[");
                                    sb2.append(c2213721Bdn.LJIIIIZZ);
                                    sb2.append("] proxy:[");
                                    if (c2213721Bdn.LIZIZ() != null) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    sb2.append(z);
                                    sb2.append(']');
                                    ALogger.i("BroadcastWiredCast", StringBuilderCache.release(sb2));
                                    c2213721Bdn.LIZJ(iSourceController, true, null);
                                    if (c2213721Bdn.LIZIZ() != null) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("installAndInitWiredSdk sdk:[");
                                        sb3.append(c2213721Bdn.LIZLLL);
                                        sb3.append("] connect:[");
                                        sb3.append(c2213721Bdn.LJ);
                                        sb3.append("] proxy:[");
                                        if (c2213721Bdn.LIZIZ() != null) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        sb3.append(z2);
                                        sb3.append(']');
                                        ALogger.i("BroadcastWiredCast", StringBuilderCache.release(sb3));
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("isSdkInit:");
                                        sb4.append(c2213721Bdn.LIZLLL);
                                        sb4.append(", isConnected:");
                                        sb4.append(c2213721Bdn.LJ);
                                        sb4.append(", isCasting:");
                                        sb4.append(c2213721Bdn.LJFF);
                                        ToastUtil.showDebugToast(StringBuilderCache.release(sb4));
                                        if (c2213721Bdn.LIZLLL) {
                                            if (intent2 != null) {
                                                if (!c2213721Bdn.LJ) {
                                                    InterfaceC2213791Bdu interfaceC2213791BduLIZIZ = c2213721Bdn.LIZIZ();
                                                    if (interfaceC2213791BduLIZIZ != null) {
                                                        interfaceC2213791BduLIZIZ.LJI(intent2);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                if (c2213721Bdn.LJFF) {
                                                    return;
                                                }
                                                c2213721Bdn.LJI = true;
                                                c2213721Bdn.LIZLLL();
                                                return;
                                            }
                                            return;
                                        }
                                        c2213721Bdn.LIZJ(iSourceController, false, new IPluginInstallCallback() { // from class: X.1BdK
                                            @Override // com.ss.cast.plugin.dy.plugin.IPluginInstallCallback
                                            public final void onSuccess(String str, boolean z3) {
                                                Integer numValueOf;
                                                IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
                                                Config.Builder builder = new Config.Builder();
                                                builder.setLocalProtocols("UsbSource");
                                                String serverDeviceId = null;
                                                if (iHostContext != null) {
                                                    numValueOf = Integer.valueOf(iHostContext.appId());
                                                } else {
                                                    numValueOf = null;
                                                }
                                                builder.setAppId(String.valueOf(numValueOf));
                                                c2213721Bdn.getClass();
                                                builder.setProjectId("540e96ff-7e8d-4176-9cf4-3dcf1a41db50");
                                                if (iHostContext != null) {
                                                    serverDeviceId = iHostContext.getServerDeviceId();
                                                }
                                                builder.setDeviceId(String.valueOf(serverDeviceId));
                                                builder.setLogger(new ILogger() { // from class: X.1BdL
                                                    @Override // com.byted.cast.common.api.ILogger
                                                    public final void onDebug(String str2, String str3) {
                                                    }

                                                    @Override // com.byted.cast.common.api.ILogger
                                                    public final void onVerbose(String str2, String str3) {
                                                    }

                                                    @Override // com.byted.cast.common.api.ILogger
                                                    public final void onError(String str2, String str3) {
                                                        if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                                            ALogger.i(str2, str3);
                                                        }
                                                    }

                                                    @Override // com.byted.cast.common.api.ILogger
                                                    public final void onInfo(String str2, String str3) {
                                                        if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                                            ALogger.i(str2, str3);
                                                        }
                                                    }

                                                    @Override // com.byted.cast.common.api.ILogger
                                                    public final void onWarn(String str2, String str3) {
                                                        if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                                            ALogger.i(str2, str3);
                                                        }
                                                    }

                                                    @Override // com.byted.cast.common.api.ILogger
                                                    public final void onError(String str2, String str3, Throwable th) {
                                                        if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                                            ALogger.i(str2, str3);
                                                        }
                                                    }
                                                });
                                                Config configBuild = builder.build();
                                                Intrinsics.checkNotNullExpressionValue(configBuild, "build(...)");
                                                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                                                ISourceController iSourceController2 = iSourceController;
                                                Application applicationLIZ = C442650HHg.LIZ();
                                                final C2213721Bdn c2213721Bdn2 = c2213721Bdn;
                                                final ISourceController iSourceController3 = iSourceController;
                                                final Intent intent3 = intent2;
                                                iSourceController2.init(applicationLIZ, configBuild, new IInitListener() { // from class: X.1Bdd
                                                    @Override // com.byted.cast.common.config.IInitListener
                                                    public final /* synthetic */ void onError(int i, String str2) {
                                                        IInitListener.CC.$default$onError(this, i, str2);
                                                    }

                                                    @Override // com.byted.cast.common.config.IInitListener
                                                    public final void onSuccess() {
                                                        InterfaceC2213791Bdu interfaceC2213791BduLIZIZ2;
                                                        c2213721Bdn2.getClass();
                                                        ALogger.i("BroadcastWiredCast", "init ByteCast sdk success");
                                                        ToastUtil.showDebugToast("有线SDK 初始化成功");
                                                        final C2213721Bdn c2213721Bdn3 = c2213721Bdn2;
                                                        final ISourceController iSourceController4 = iSourceController3;
                                                        c2213721Bdn3.getClass();
                                                        MirrorController mirrorController = iSourceController4.getMirrorController();
                                                        if (mirrorController != null) {
                                                            mirrorController.setMirrorListener(new IMirrorListener() { // from class: X.1Bdf
                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                public final /* synthetic */ void onConnectFailed(ServiceInfo serviceInfo, int i, String str2) {
                                                                    IConnectListener.CC.$default$onConnectFailed(this, serviceInfo, i, str2);
                                                                }

                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                public final /* synthetic */ void onConnected(ServiceInfo serviceInfo) {
                                                                    IConnectListener.CC.$default$onConnected(this, serviceInfo);
                                                                }

                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                public final /* synthetic */ void onConnecting(ServiceInfo serviceInfo) {
                                                                    IConnectListener.CC.$default$onConnecting(this, serviceInfo);
                                                                }

                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                public final /* synthetic */ void onDisconnected(ServiceInfo serviceInfo, int i, String str2) {
                                                                    IConnectListener.CC.$default$onDisconnected(this, serviceInfo, i, str2);
                                                                }

                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                public final /* synthetic */ void onDisconnecting(ServiceInfo serviceInfo) {
                                                                    IConnectListener.CC.$default$onDisconnecting(this, serviceInfo);
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final void onInfo(int i, int i2, int i3, String str2) {
                                                                }

                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                public final /* synthetic */ void onInfo(ServiceInfo serviceInfo, int i, String str2) {
                                                                    IConnectListener.CC.$default$onInfo(this, serviceInfo, i, str2);
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final boolean onInvite(String str2, int i) {
                                                                    return false;
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final /* synthetic */ boolean onInvite(String str2, int i, String str3) {
                                                                    return IMirrorListener.CC.$default$onInvite(this, str2, i, str3);
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final void onMirrorModeChange(int i) {
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final void onStart(int i) {
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final boolean onStartMirrorAuthorization() {
                                                                    return false;
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final void onStatistics(Statistics stat) {
                                                                    Intrinsics.checkNotNullParameter(stat, "stat");
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final void onStop(int i) {
                                                                }

                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                public final void onConnect(ServiceInfo serviceInfo, int i) {
                                                                    Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
                                                                    if (serviceInfo.protocols == "UsbSource") {
                                                                        C2213721Bdn c2213721Bdn4 = c2213721Bdn3;
                                                                        c2213721Bdn4.LJ = true;
                                                                        c2213721Bdn4.LIZLLL = true;
                                                                        ALogger.i("BroadcastWiredCast", "IMirrorListener onConnect");
                                                                        ToastUtil.showDebugToast("Android有线已连接");
                                                                        MirrorInfo mirrorInfo = new MirrorInfo();
                                                                        mirrorInfo.setVirtualDisplayWidth(serviceInfo.width);
                                                                        mirrorInfo.setVirtualDisplayHeight(serviceInfo.height);
                                                                        mirrorInfo.setVideoSrc(0);
                                                                        ServiceInfo serviceInfo2 = new ServiceInfo();
                                                                        serviceInfo2.portMirror = 3342;
                                                                        mirrorInfo.setServiceInfo(serviceInfo2);
                                                                        MirrorController mirrorController2 = iSourceController4.getMirrorController();
                                                                        if (mirrorController2 != null) {
                                                                            mirrorController2.setMirrorInfo(mirrorInfo);
                                                                        }
                                                                        C2213721Bdn c2213721Bdn5 = c2213721Bdn3;
                                                                        c2213721Bdn5.LJI = true;
                                                                        c2213721Bdn5.LIZLLL();
                                                                        String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - c2213721Bdn3.LJIIIZ);
                                                                        c2213721Bdn3.getClass();
                                                                        C2213721Bdn.LJ("wired", "wired_usb_drive_onconnect", "", strValueOf);
                                                                    }
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener, com.byted.cast.common.api.IConnectListener
                                                                public final void onError(ServiceInfo serviceInfo, int i, String str2) {
                                                                    String str3;
                                                                    IMirrorListener.CC.$default$onError(this, serviceInfo, i, str2);
                                                                    if (serviceInfo != null) {
                                                                        str3 = serviceInfo.protocols;
                                                                    } else {
                                                                        str3 = null;
                                                                    }
                                                                    if (Intrinsics.areEqual(str3, "UsbSource")) {
                                                                        String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - c2213721Bdn3.LJIIIZ);
                                                                        C2213721Bdn c2213721Bdn4 = c2213721Bdn3;
                                                                        StringBuilder sb5 = StringBuilderCache.get();
                                                                        sb5.append("");
                                                                        sb5.append(i);
                                                                        String strRelease = StringBuilderCache.release(sb5);
                                                                        c2213721Bdn4.getClass();
                                                                        C2213721Bdn.LJ("wired", "wired_onerror", strRelease, strValueOf);
                                                                    }
                                                                }

                                                                /* JADX WARN: Removed duplicated region for block: B:21:0x0093  */
                                                                @Override // com.byted.cast.common.api.IConnectListener
                                                                /*
                                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                                    To view partially-correct add '--show-bad-code' argument
                                                                */
                                                                public final void onDisconnect(com.byted.cast.common.source.ServiceInfo r13, int r14, int r15) throws org.json.JSONException {
                                                                    /*
                                                                        Method dump skipped, instructions count: 259
                                                                        To view this dump add '--comments-level debug' option
                                                                    */
                                                                    throw new UnsupportedOperationException("Method not decompiled: X.C2213641Bdf.onDisconnect(com.byted.cast.common.source.ServiceInfo, int, int):void");
                                                                }

                                                                @Override // com.byted.cast.common.source.IMirrorListener
                                                                public final void onError(int i, int i2, int i3, String msg) {
                                                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                                                    c2213721Bdn3.getClass();
                                                                    StringBuilder sb5 = StringBuilderCache.get();
                                                                    sb5.append("IMirrorListener onError: id:");
                                                                    sb5.append(i);
                                                                    sb5.append(", what:");
                                                                    sb5.append(i2);
                                                                    sb5.append(", extra:");
                                                                    sb5.append(i3);
                                                                    sb5.append(", msg:");
                                                                    sb5.append(msg);
                                                                    ALogger.i("BroadcastWiredCast", StringBuilderCache.release(sb5));
                                                                }
                                                            });
                                                        }
                                                        if (intent3 != null && (interfaceC2213791BduLIZIZ2 = c2213721Bdn2.LIZIZ()) != null) {
                                                            interfaceC2213791BduLIZIZ2.LJI(intent3);
                                                        }
                                                        c2213721Bdn2.LIZLLL = true;
                                                        String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                                                        c2213721Bdn2.getClass();
                                                        C2213721Bdn.LJ("wired", "wired_init", "success", strValueOf);
                                                    }

                                                    @Override // com.byted.cast.common.config.IInitListener
                                                    public final void onFail(int i, String str2, Exception exc) {
                                                        c2213721Bdn2.getClass();
                                                        StringBuilder sb5 = StringBuilderCache.get();
                                                        sb5.append("init ByteCast sdk fail, code:");
                                                        sb5.append(i);
                                                        sb5.append(", msg:");
                                                        sb5.append(str2);
                                                        ALogger.i("BroadcastWiredCast", StringBuilderCache.release(sb5));
                                                        c2213721Bdn2.getClass();
                                                        String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                                                        c2213721Bdn2.getClass();
                                                        C2213721Bdn.LJ("wired", "wired_init", "fail", strValueOf);
                                                    }
                                                });
                                            }

                                            @Override // com.ss.cast.plugin.dy.plugin.IPluginInstallCallback
                                            public final void onFailed(String str, boolean z3, int i) {
                                                c2213721Bdn.getClass();
                                            }
                                        });
                                    }
                                }
                            }
                        }
                    }

                    /* JADX WARN: Type inference failed for: r1v20, types: [T, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r1v50, types: [T, java.lang.Object] */
                    @Override // X.InterfaceC1447930nfo
                    public final void startWirelessMirror(HashMap<String, Object> config, String version) {
                        MirrorController mirrorController;
                        MirrorController mirrorController2;
                        MirrorController mirrorController3;
                        MirrorController mirrorController4;
                        Intrinsics.checkNotNullParameter(config, "config");
                        Intrinsics.checkNotNullParameter(version, "version");
                        if ("new".equals(version)) {
                            C2213711Bdm c2213711Bdm = this.LIZJ;
                            c2213711Bdm.getClass();
                            if (c2213711Bdm.LIZLLL) {
                                c2213711Bdm.LJIIIZ = SystemClock.elapsedRealtime();
                                MirrorInfo mirrorInfo = new MirrorInfo();
                                Object obj = config.get("width");
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                                mirrorInfo.setVirtualDisplayWidth(((Integer) obj).intValue());
                                Object obj2 = config.get("height");
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                                mirrorInfo.setVirtualDisplayHeight(((Integer) obj2).intValue());
                                mirrorInfo.enableEncodeSizeToScreen(true);
                                mirrorInfo.setVideoSrc(0);
                                if (Intrinsics.areEqual(config.get("audioEnable"), Boolean.TRUE)) {
                                    mirrorInfo.setAudioSource(1);
                                    ISourceController iSourceController = c2213711Bdm.LIZIZ;
                                    if (iSourceController != null && (mirrorController4 = iSourceController.getMirrorController()) != null) {
                                        mirrorController4.setAudioMixScale(0);
                                    }
                                } else {
                                    mirrorInfo.setAudioSource(1);
                                    ISourceController iSourceController2 = c2213711Bdm.LIZIZ;
                                    if (iSourceController2 != null && (mirrorController3 = iSourceController2.getMirrorController()) != null) {
                                        mirrorController3.setAudioMixScale(100);
                                    }
                                }
                                mirrorInfo.enableAudioMix(true);
                                mirrorInfo.setResolutionLevel(-1);
                                Object obj3 = config.get("width");
                                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                                mirrorInfo.setEncodeWidth(((Integer) obj3).intValue());
                                Object obj4 = config.get("height");
                                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                                mirrorInfo.setEncodeHeight(((Integer) obj4).intValue());
                                Object obj5 = config.get("fps");
                                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Int");
                                mirrorInfo.setFps(((Integer) obj5).intValue());
                                Object obj6 = config.get("bitrate");
                                Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Int");
                                int iIntValue = ((Integer) obj6).intValue();
                                if (iIntValue != 0) {
                                    mirrorInfo.setBitrate(iIntValue);
                                }
                                Object obj7 = config.get("serverMode");
                                Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Int");
                                mirrorInfo.setServerMode(((Integer) obj7).intValue());
                                ServiceInfo serviceInfo = new ServiceInfo();
                                Object obj8 = config.get("portMirror");
                                Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.Int");
                                serviceInfo.portMirror = ((Integer) obj8).intValue();
                                serviceInfo.protocols = "ByteLink";
                                serviceInfo.manufacture = "wireless";
                                String str = Build.MODEL;
                                if (str == null) {
                                    str = "";
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str);
                                sb.append("-screen");
                                serviceInfo.name = StringBuilderCache.release(sb);
                                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                ?? r1 = config.get("ip");
                                Intrinsics.checkNotNull(r1, "null cannot be cast to non-null type java.util.LinkedList<kotlin.String>");
                                objectRef.element = r1;
                                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                                c2213711Bdm.LJII = false;
                                c2213711Bdm.LJIIJ = 0;
                                Observable<Long> observableInterval = Observable.interval(0L, 5L, TimeUnit.SECONDS);
                                final ALambdaS931S0100000_47 aLambdaS931S0100000_47 = new ALambdaS931S0100000_47(c2213711Bdm, 6);
                                observableInterval.takeWhile(new Predicate(aLambdaS931S0100000_47) { // from class: X.1Bdw
                                    public final /* synthetic */ Function1 a;

                                    {
                                        Intrinsics.checkNotNullParameter(aLambdaS931S0100000_47, "function");
                                        this.a = aLambdaS931S0100000_47;
                                    }

                                    @Override // io.reactivex.functions.Predicate
                                    public final /* synthetic */ boolean test(Object obj9) {
                                        return ((Boolean) this.a.invoke(obj9)).booleanValue();
                                    }
                                }).subscribeOn(Schedulers.io()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS43S0500000_47(c2213711Bdm, (C2213711Bdm) objectRef2, (Ref.ObjectRef<String>) objectRef, (Ref.ObjectRef<LinkedList<String>>) serviceInfo, (ServiceInfo) mirrorInfo, (MirrorInfo) 0), 2));
                                return;
                            }
                            return;
                        }
                        C2213691Bdk c2213691Bdk = this.LIZ;
                        c2213691Bdk.getClass();
                        if (!c2213691Bdk.LJ) {
                            return;
                        }
                        c2213691Bdk.LJIILL = SystemClock.elapsedRealtime();
                        MirrorInfo mirrorInfo2 = new MirrorInfo();
                        Object obj9 = config.get("width");
                        Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.Int");
                        mirrorInfo2.setVirtualDisplayWidth(((Integer) obj9).intValue());
                        Object obj10 = config.get("height");
                        Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.Int");
                        mirrorInfo2.setVirtualDisplayHeight(((Integer) obj10).intValue());
                        mirrorInfo2.enableEncodeSizeToScreen(true);
                        mirrorInfo2.setVideoSrc(0);
                        if (Intrinsics.areEqual(config.get("audioEnable"), Boolean.TRUE)) {
                            mirrorInfo2.setAudioSource(1);
                            ISourceController iSourceController3 = c2213691Bdk.LIZIZ;
                            if (iSourceController3 != null && (mirrorController2 = iSourceController3.getMirrorController()) != null) {
                                mirrorController2.setAudioMixScale(0);
                            }
                        } else {
                            mirrorInfo2.setAudioSource(1);
                            ISourceController iSourceController4 = c2213691Bdk.LIZIZ;
                            if (iSourceController4 != null && (mirrorController = iSourceController4.getMirrorController()) != null) {
                                mirrorController.setAudioMixScale(100);
                            }
                        }
                        mirrorInfo2.enableAudioMix(true);
                        mirrorInfo2.setResolutionLevel(-1);
                        Object obj11 = config.get("width");
                        Intrinsics.checkNotNull(obj11, "null cannot be cast to non-null type kotlin.Int");
                        mirrorInfo2.setEncodeWidth(((Integer) obj11).intValue());
                        Object obj12 = config.get("height");
                        Intrinsics.checkNotNull(obj12, "null cannot be cast to non-null type kotlin.Int");
                        mirrorInfo2.setEncodeHeight(((Integer) obj12).intValue());
                        Object obj13 = config.get("fps");
                        Intrinsics.checkNotNull(obj13, "null cannot be cast to non-null type kotlin.Int");
                        mirrorInfo2.setFps(((Integer) obj13).intValue());
                        Object obj14 = config.get("bitrate");
                        Intrinsics.checkNotNull(obj14, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue2 = ((Integer) obj14).intValue();
                        if (iIntValue2 != 0) {
                            mirrorInfo2.setBitrate(iIntValue2);
                        }
                        Object obj15 = config.get("serverMode");
                        Intrinsics.checkNotNull(obj15, "null cannot be cast to non-null type kotlin.Int");
                        mirrorInfo2.setServerMode(((Integer) obj15).intValue());
                        ServiceInfo serviceInfo2 = new ServiceInfo();
                        Object obj16 = config.get("portMirror");
                        Intrinsics.checkNotNull(obj16, "null cannot be cast to non-null type kotlin.Int");
                        serviceInfo2.portMirror = ((Integer) obj16).intValue();
                        serviceInfo2.protocols = "ByteLink";
                        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                        ?? r12 = config.get("ip");
                        Intrinsics.checkNotNull(r12, "null cannot be cast to non-null type java.util.LinkedList<kotlin.String>");
                        objectRef3.element = r12;
                        Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                        c2213691Bdk.LJIIJJI = false;
                        c2213691Bdk.LJIJI = 0;
                        Observable.interval(0L, 5L, TimeUnit.SECONDS).takeWhile(new C2213821Bdx(new ALambdaS931S0100000_47(c2213691Bdk, 9))).subscribeOn(Schedulers.io()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS43S0500000_47(c2213691Bdk, (C2213691Bdk) objectRef4, (Ref.ObjectRef<String>) objectRef3, (Ref.ObjectRef<LinkedList<String>>) serviceInfo2, (ServiceInfo) mirrorInfo2, (MirrorInfo) 1), 3));
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v110, types: [T, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r0v111, types: [T, java.util.ArrayList] */
                    /* JADX WARN: Type inference failed for: r0v40, types: [T, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r0v41, types: [T, java.util.ArrayList] */
                    @Override // X.InterfaceC1447930nfo
                    public final void startWirelessBrowse(String config, String version) {
                        MirrorController mirrorController;
                        MirrorController mirrorController2;
                        Intrinsics.checkNotNullParameter(config, "config");
                        Intrinsics.checkNotNullParameter(version, "version");
                        String str = "";
                        if ("new".equals(version)) {
                            C2213701Bdl c2213701Bdl = this.LIZLLL;
                            c2213701Bdl.getClass();
                            if (c2213701Bdl.LIZLLL && !c2213701Bdl.LJIILIIL) {
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                c2213701Bdl.LJIIIZ = jElapsedRealtime;
                                C2213701Bdl.LIZLLL("browse", "start_browse_mirror", "", String.valueOf(jElapsedRealtime - c2213701Bdl.LJIIIIZZ));
                                c2213701Bdl.LJIILL = config;
                                Iterator<HashMap<String, Object>> it = c2213701Bdl.LJIIZILJ.iterator();
                                while (it.hasNext()) {
                                    HashMap<String, Object> next = it.next();
                                    if (Intrinsics.areEqual(next.get("deviceNum"), config)) {
                                        Object obj = next.get("width");
                                        if (obj != null) {
                                            c2213701Bdl.LJIILJJIL.put("width", obj);
                                        }
                                        Object obj2 = next.get("height");
                                        if (obj2 != null) {
                                            c2213701Bdl.LJIILJJIL.put("height", obj2);
                                        }
                                        Object obj3 = next.get("fps");
                                        if (obj3 != null) {
                                            c2213701Bdl.LJIILJJIL.put("fps", obj3);
                                        }
                                        Object obj4 = next.get("ip");
                                        if (obj4 != null) {
                                            c2213701Bdl.LJIILJJIL.put("ip", obj4);
                                        }
                                        Object obj5 = next.get("portMirror");
                                        if (obj5 != null) {
                                            c2213701Bdl.LJIILJJIL.put("portMirror", obj5);
                                        }
                                        Object obj6 = next.get("audioSource");
                                        if (obj6 != null) {
                                            c2213701Bdl.LJIILJJIL.put("audioEnable", obj6);
                                        }
                                        Object obj7 = next.get("bitrate");
                                        if (obj7 != null) {
                                            c2213701Bdl.LJIILJJIL.put("bitrate", obj7);
                                        }
                                        Object obj8 = next.get("serverMode");
                                        if (obj8 != null) {
                                            c2213701Bdl.LJIILJJIL.put("serverMode", obj8);
                                        }
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("browse device:");
                                        sb.append(next);
                                        sb.append(", deviceInfo:");
                                        sb.append(c2213701Bdl.LJIILJJIL);
                                        ALogger.i("BroadcastBrowseCast", StringBuilderCache.release(sb));
                                    }
                                }
                                MirrorInfo mirrorInfo = new MirrorInfo();
                                Object obj9 = c2213701Bdl.LJIILJJIL.get("width");
                                Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.Int");
                                mirrorInfo.setVirtualDisplayWidth(((Integer) obj9).intValue());
                                Object obj10 = c2213701Bdl.LJIILJJIL.get("height");
                                Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.Int");
                                mirrorInfo.setVirtualDisplayHeight(((Integer) obj10).intValue());
                                mirrorInfo.enableEncodeSizeToScreen(true);
                                mirrorInfo.setVideoSrc(0);
                                mirrorInfo.setAudioSource(1);
                                ISourceController iSourceController = c2213701Bdl.LIZIZ;
                                if (iSourceController != null && (mirrorController2 = iSourceController.getMirrorController()) != null) {
                                    Object obj11 = c2213701Bdl.LJIILJJIL.get("audioScale");
                                    Intrinsics.checkNotNull(obj11, "null cannot be cast to non-null type kotlin.Int");
                                    mirrorController2.setAudioMixScale(((Integer) obj11).intValue());
                                }
                                mirrorInfo.enableAudioMix(true);
                                mirrorInfo.setResolutionLevel(-1);
                                Object obj12 = c2213701Bdl.LJIILJJIL.get("width");
                                Intrinsics.checkNotNull(obj12, "null cannot be cast to non-null type kotlin.Int");
                                mirrorInfo.setEncodeWidth(((Integer) obj12).intValue());
                                Object obj13 = c2213701Bdl.LJIILJJIL.get("height");
                                Intrinsics.checkNotNull(obj13, "null cannot be cast to non-null type kotlin.Int");
                                mirrorInfo.setEncodeHeight(((Integer) obj13).intValue());
                                Object obj14 = c2213701Bdl.LJIILJJIL.get("fps");
                                Intrinsics.checkNotNull(obj14, "null cannot be cast to non-null type kotlin.Int");
                                mirrorInfo.setFps(((Integer) obj14).intValue());
                                Object obj15 = c2213701Bdl.LJIILJJIL.get("bitrate");
                                Intrinsics.checkNotNull(obj15, "null cannot be cast to non-null type kotlin.Int");
                                int iIntValue = ((Integer) obj15).intValue();
                                if (iIntValue != 0) {
                                    mirrorInfo.setBitrate(iIntValue);
                                }
                                Object obj16 = c2213701Bdl.LJIILJJIL.get("serverMode");
                                Intrinsics.checkNotNull(obj16, "null cannot be cast to non-null type kotlin.Int");
                                mirrorInfo.setServerMode(((Integer) obj16).intValue());
                                ServiceInfo serviceInfo = new ServiceInfo();
                                Object obj17 = c2213701Bdl.LJIILJJIL.get("portMirror");
                                Intrinsics.checkNotNull(obj17, "null cannot be cast to non-null type kotlin.Int");
                                serviceInfo.portMirror = ((Integer) obj17).intValue();
                                serviceInfo.protocols = "ByteLink";
                                serviceInfo.manufacture = "browse";
                                String str2 = Build.MODEL;
                                if (str2 != null) {
                                    str = str2;
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(str);
                                sb2.append("-screen");
                                serviceInfo.name = StringBuilderCache.release(sb2);
                                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                objectRef.element = c2213701Bdl.LJIILJJIL.get("ip");
                                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                                ?? arrayList = new ArrayList();
                                objectRef2.element = arrayList;
                                arrayList.clear();
                                T t2 = objectRef.element;
                                if (t2 != 0) {
                                    ((ArrayList) objectRef2.element).add(t2);
                                }
                                c2213701Bdl.LJI = false;
                                c2213701Bdl.LJIIJ = 0;
                                Observable<Long> observableInterval = Observable.interval(0L, 5L, TimeUnit.SECONDS);
                                final ALambdaS931S0100000_47 aLambdaS931S0100000_47 = new ALambdaS931S0100000_47(c2213701Bdl, 5);
                                observableInterval.takeWhile(new Predicate(aLambdaS931S0100000_47) { // from class: X.1Bdv
                                    public final /* synthetic */ Function1 a;

                                    {
                                        Intrinsics.checkNotNullParameter(aLambdaS931S0100000_47, "function");
                                        this.a = aLambdaS931S0100000_47;
                                    }

                                    @Override // io.reactivex.functions.Predicate
                                    public final /* synthetic */ boolean test(Object obj18) {
                                        return ((Boolean) this.a.invoke(obj18)).booleanValue();
                                    }
                                }).subscribeOn(Schedulers.io()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS13S1500000_47(c2213701Bdl, (C2213701Bdl) objectRef, (Ref.ObjectRef<String>) objectRef2, (Ref.ObjectRef<ArrayList<String>>) serviceInfo, (ServiceInfo) config, (String) mirrorInfo, (MirrorInfo) 0), 1));
                                return;
                            }
                            return;
                        }
                        C2213691Bdk c2213691Bdk = this.LIZ;
                        c2213691Bdk.getClass();
                        if (c2213691Bdk.LJ && !c2213691Bdk.LJJ) {
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                            c2213691Bdk.LJIJ = jElapsedRealtime2;
                            C2213691Bdk.LJII("browse", "start_browse_mirror", "", String.valueOf(jElapsedRealtime2 - c2213691Bdk.LJIIZILJ));
                            c2213691Bdk.LJJIFFI = config;
                            Iterator<HashMap<String, Object>> it2 = c2213691Bdk.LJJIII.iterator();
                            while (it2.hasNext()) {
                                HashMap<String, Object> next2 = it2.next();
                                if (Intrinsics.areEqual(next2.get("deviceNum"), config)) {
                                    Object obj18 = next2.get("width");
                                    if (obj18 != null) {
                                        c2213691Bdk.LJJI.put("width", obj18);
                                    }
                                    Object obj19 = next2.get("height");
                                    if (obj19 != null) {
                                        c2213691Bdk.LJJI.put("height", obj19);
                                    }
                                    Object obj20 = next2.get("fps");
                                    if (obj20 != null) {
                                        c2213691Bdk.LJJI.put("fps", obj20);
                                    }
                                    Object obj21 = next2.get("ip");
                                    if (obj21 != null) {
                                        c2213691Bdk.LJJI.put("ip", obj21);
                                    }
                                    Object obj22 = next2.get("portMirror");
                                    if (obj22 != null) {
                                        c2213691Bdk.LJJI.put("portMirror", obj22);
                                    }
                                    Object obj23 = next2.get("audioSource");
                                    if (obj23 != null) {
                                        c2213691Bdk.LJJI.put("audioEnable", obj23);
                                    }
                                    Object obj24 = next2.get("bitrate");
                                    if (obj24 != null) {
                                        c2213691Bdk.LJJI.put("bitrate", obj24);
                                    }
                                    Object obj25 = next2.get("serverMode");
                                    if (obj25 != null) {
                                        c2213691Bdk.LJJI.put("serverMode", obj25);
                                    }
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("browse device:");
                                    sb3.append(next2);
                                    sb3.append(", deviceInfo:");
                                    sb3.append(c2213691Bdk.LJJI);
                                    ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb3));
                                }
                            }
                            MirrorInfo mirrorInfo2 = new MirrorInfo();
                            Object obj26 = c2213691Bdk.LJJI.get("width");
                            Intrinsics.checkNotNull(obj26, "null cannot be cast to non-null type kotlin.Int");
                            mirrorInfo2.setVirtualDisplayWidth(((Integer) obj26).intValue());
                            Object obj27 = c2213691Bdk.LJJI.get("height");
                            Intrinsics.checkNotNull(obj27, "null cannot be cast to non-null type kotlin.Int");
                            mirrorInfo2.setVirtualDisplayHeight(((Integer) obj27).intValue());
                            mirrorInfo2.enableEncodeSizeToScreen(true);
                            mirrorInfo2.setVideoSrc(0);
                            mirrorInfo2.setAudioSource(1);
                            ISourceController iSourceController2 = c2213691Bdk.LIZIZ;
                            if (iSourceController2 != null && (mirrorController = iSourceController2.getMirrorController()) != null) {
                                Object obj28 = c2213691Bdk.LJJI.get("audioScale");
                                Intrinsics.checkNotNull(obj28, "null cannot be cast to non-null type kotlin.Int");
                                mirrorController.setAudioMixScale(((Integer) obj28).intValue());
                            }
                            mirrorInfo2.enableAudioMix(true);
                            mirrorInfo2.setResolutionLevel(-1);
                            Object obj29 = c2213691Bdk.LJJI.get("width");
                            Intrinsics.checkNotNull(obj29, "null cannot be cast to non-null type kotlin.Int");
                            mirrorInfo2.setEncodeWidth(((Integer) obj29).intValue());
                            Object obj30 = c2213691Bdk.LJJI.get("height");
                            Intrinsics.checkNotNull(obj30, "null cannot be cast to non-null type kotlin.Int");
                            mirrorInfo2.setEncodeHeight(((Integer) obj30).intValue());
                            Object obj31 = c2213691Bdk.LJJI.get("fps");
                            Intrinsics.checkNotNull(obj31, "null cannot be cast to non-null type kotlin.Int");
                            mirrorInfo2.setFps(((Integer) obj31).intValue());
                            Object obj32 = c2213691Bdk.LJJI.get("bitrate");
                            Intrinsics.checkNotNull(obj32, "null cannot be cast to non-null type kotlin.Int");
                            int iIntValue2 = ((Integer) obj32).intValue();
                            if (iIntValue2 != 0) {
                                mirrorInfo2.setBitrate(iIntValue2);
                            }
                            Object obj33 = c2213691Bdk.LJJI.get("serverMode");
                            Intrinsics.checkNotNull(obj33, "null cannot be cast to non-null type kotlin.Int");
                            mirrorInfo2.setServerMode(((Integer) obj33).intValue());
                            ServiceInfo serviceInfo2 = new ServiceInfo();
                            Object obj34 = c2213691Bdk.LJJI.get("portMirror");
                            Intrinsics.checkNotNull(obj34, "null cannot be cast to non-null type kotlin.Int");
                            serviceInfo2.portMirror = ((Integer) obj34).intValue();
                            serviceInfo2.protocols = "ByteLink";
                            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                            objectRef3.element = c2213691Bdk.LJJI.get("ip");
                            Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                            ?? arrayList2 = new ArrayList();
                            objectRef4.element = arrayList2;
                            arrayList2.clear();
                            T t3 = objectRef3.element;
                            if (t3 != 0) {
                                ((ArrayList) objectRef4.element).add(t3);
                            }
                            c2213691Bdk.LJIIL = false;
                            c2213691Bdk.LJIJJ = 0;
                            c2213691Bdk.LJIJJLI = Observable.interval(0L, 5L, TimeUnit.SECONDS).takeWhile(new C2213821Bdx(new ALambdaS931S0100000_47(c2213691Bdk, 8))).subscribeOn(Schedulers.io()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS13S1500000_47(c2213691Bdk, (C2213691Bdk) objectRef3, (Ref.ObjectRef<String>) objectRef4, (Ref.ObjectRef<ArrayList<String>>) serviceInfo2, (ServiceInfo) config, (String) mirrorInfo2, (MirrorInfo) 1), 3));
                        }
                    }

                    @Override // X.InterfaceC1447930nfo
                    public final void onActivityResult(int i, int i2, Intent intent, String type) {
                        InterfaceC2213791Bdu interfaceC2213791BduLIZJ;
                        MirrorController mirrorController;
                        Application applicationLIZ;
                        MirrorController mirrorController2;
                        MirrorController mirrorController3;
                        MirrorController mirrorController4;
                        Application applicationLIZ2;
                        MirrorController mirrorController5;
                        MirrorController mirrorController6;
                        Integer numValueOf;
                        MirrorController mirrorController7;
                        MirrorController mirrorController8;
                        MirrorController mirrorController9;
                        Application applicationLIZ3;
                        MirrorController mirrorController10;
                        MirrorController mirrorController11;
                        Integer numValueOf2;
                        MirrorController mirrorController12;
                        MirrorController mirrorController13;
                        MirrorController mirrorController14;
                        Application applicationLIZ4;
                        MirrorController mirrorController15;
                        MirrorController mirrorController16;
                        Integer numValueOf3;
                        MirrorController mirrorController17;
                        MirrorController mirrorController18;
                        Intrinsics.checkNotNullParameter(type, "type");
                        if ("wired".equals(type)) {
                            C2213721Bdn c2213721Bdn = this.LIZIZ;
                            c2213721Bdn.getClass();
                            if (i == 10011) {
                                if (C301590BlC.LIZ.getValue().booleanValue() && intent != null && (numValueOf3 = Integer.valueOf(intent.getIntExtra("auth_result", -1))) != null && numValueOf3.intValue() == 1) {
                                    ISourceController iSourceController = c2213721Bdn.LIZIZ;
                                    if (iSourceController != null && (mirrorController18 = iSourceController.getMirrorController()) != null) {
                                        mirrorController18.setMediaProjection(null);
                                    }
                                    if (c2213721Bdn.LIZJ && c2213721Bdn.LIZLLL && c2213721Bdn.LJ) {
                                        try {
                                            ISourceController iSourceController2 = c2213721Bdn.LIZIZ;
                                            if (iSourceController2 != null && (mirrorController17 = iSourceController2.getMirrorController()) != null) {
                                                mirrorController17.startMirror("UsbSource");
                                            }
                                            c2213721Bdn.LJFF = true;
                                            C2213721Bdn.LJ("wired", "wired_record_permission_coexist", "", "");
                                            return;
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.byt1.bro9", "oacres", "java/lang/Exception", ProfileManager.VERSION);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                if (i2 == -1 && intent != null) {
                                    if (c2213721Bdn.LJI) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("realToCastWired data:");
                                        sb.append(intent);
                                        ALogger.i("BroadcastWiredCast", StringBuilderCache.release(sb));
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("start to cast isConnect:[");
                                        sb2.append(c2213721Bdn.LJ);
                                        sb2.append(']');
                                        ALogger.i("BroadcastWiredCast", StringBuilderCache.release(sb2));
                                        if (c2213721Bdn.LIZJ && c2213721Bdn.LIZLLL && c2213721Bdn.LJ && (applicationLIZ4 = C442650HHg.LIZ()) != null) {
                                            try {
                                                Object systemService = applicationLIZ4.getSystemService("media_projection");
                                                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
                                                MediaProjection mediaProjectionLIZ = C2213721Bdn.LIZ((MediaProjectionManager) systemService, intent);
                                                c2213721Bdn.LJII = mediaProjectionLIZ;
                                                if (mediaProjectionLIZ != null) {
                                                    mediaProjectionLIZ.registerCallback(new MediaProjection.Callback() { // from class: X.1Bdz
                                                        @Override // android.media.projection.MediaProjection.Callback
                                                        public final void onStop() {
                                                            super.onStop();
                                                        }
                                                    }, null);
                                                }
                                                ISourceController iSourceController3 = c2213721Bdn.LIZIZ;
                                                if (iSourceController3 != null && (mirrorController16 = iSourceController3.getMirrorController()) != null) {
                                                    mirrorController16.setMediaProjection(c2213721Bdn.LJII);
                                                }
                                                ISourceController iSourceController4 = c2213721Bdn.LIZIZ;
                                                if (iSourceController4 != null && (mirrorController15 = iSourceController4.getMirrorController()) != null) {
                                                    mirrorController15.startMirror("UsbSource");
                                                }
                                                c2213721Bdn.LJFF = true;
                                                C2213721Bdn.LJ("wired", "wired_onconnect", "", String.valueOf(SystemClock.elapsedRealtime() - c2213721Bdn.LJIIIZ));
                                            } catch (Exception e2) {
                                                CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.byt1.bro9", "rea1tcas", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                        C2213721Bdn.LJ("wired", "wired_record_permission_dialog_click", "agree_record_permission", String.valueOf(SystemClock.elapsedRealtime() - c2213721Bdn.LJIIIZ));
                                        return;
                                    }
                                    return;
                                }
                                if (c2213721Bdn.LJI) {
                                    if (c2213721Bdn.LIZJ && c2213721Bdn.LIZLLL && c2213721Bdn.LJ) {
                                        C2213721Bdn.LJ("wired", "wired_record_permission_dialog_click", "disagree_record_permission", "");
                                    } else {
                                        return;
                                    }
                                }
                                try {
                                    ISourceController iSourceController5 = c2213721Bdn.LIZIZ;
                                    if (iSourceController5 != null && (mirrorController14 = iSourceController5.getMirrorController()) != null) {
                                        mirrorController14.setMediaProjection(null);
                                        return;
                                    }
                                    return;
                                } catch (Exception e3) {
                                    CatcherTrace.reportThrowable(e3, "c.b.a.l.bro.byt1.bro9", "oacres", "java/lang/Exception", ProfileManager.VERSION);
                                    return;
                                }
                            }
                            return;
                        }
                        if ("wireless".equals(type)) {
                            C2213711Bdm c2213711Bdm = this.LIZJ;
                            c2213711Bdm.getClass();
                            if (i == 10012) {
                                if (C301590BlC.LIZ.getValue().booleanValue() && intent != null && (numValueOf2 = Integer.valueOf(intent.getIntExtra("auth_result", -1))) != null && numValueOf2.intValue() == 1) {
                                    ISourceController iSourceController6 = c2213711Bdm.LIZIZ;
                                    if (iSourceController6 != null && (mirrorController13 = iSourceController6.getMirrorController()) != null) {
                                        mirrorController13.setMediaProjection(null);
                                    }
                                    if (c2213711Bdm.LIZJ && c2213711Bdm.LIZLLL) {
                                        try {
                                            ISourceController iSourceController7 = c2213711Bdm.LIZIZ;
                                            if (iSourceController7 != null && (mirrorController12 = iSourceController7.getMirrorController()) != null) {
                                                mirrorController12.startMirror("ByteLink");
                                            }
                                            C2213711Bdm.LIZLLL("wireless", "wireless_record_permission_coexist", "", "");
                                            return;
                                        } catch (Exception e4) {
                                            CatcherTrace.reportThrowable(e4, "c.b.a.l.bro.byt1.bro12", "oacres", "java/lang/Exception", ProfileManager.VERSION);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                if (i2 == -1 && intent != null) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("realToCastWireless data:");
                                    sb3.append(intent);
                                    ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb3));
                                    ALogger.i("BroadcastWirelessCast", "start to cast");
                                    ALogger.i("BroadcastWirelessCast", "isInstalled:" + c2213711Bdm.LIZJ + ", isWirelessSdkInit:" + c2213711Bdm.LIZLLL);
                                    if (c2213711Bdm.LIZJ && c2213711Bdm.LIZLLL && (applicationLIZ3 = C442650HHg.LIZ()) != null) {
                                        try {
                                            ALogger.i("BroadcastWirelessCast", "start setMediaProjection");
                                            Object systemService2 = applicationLIZ3.getSystemService("media_projection");
                                            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
                                            MediaProjection mediaProjectionLIZ2 = C2213711Bdm.LIZ((MediaProjectionManager) systemService2, intent);
                                            c2213711Bdm.LJIIIIZZ = mediaProjectionLIZ2;
                                            if (mediaProjectionLIZ2 != null) {
                                                mediaProjectionLIZ2.registerCallback(new MediaProjection.Callback() { // from class: X.1Be0
                                                    @Override // android.media.projection.MediaProjection.Callback
                                                    public final void onStop() {
                                                        super.onStop();
                                                    }
                                                }, null);
                                            }
                                            ALogger.i("BroadcastWirelessCast", "start setMediaProjection:" + c2213711Bdm.LJIIIIZZ);
                                            ISourceController iSourceController8 = c2213711Bdm.LIZIZ;
                                            if (iSourceController8 != null && (mirrorController11 = iSourceController8.getMirrorController()) != null) {
                                                mirrorController11.setMediaProjection(c2213711Bdm.LJIIIIZZ);
                                            }
                                            ISourceController iSourceController9 = c2213711Bdm.LIZIZ;
                                            if (iSourceController9 != null && (mirrorController10 = iSourceController9.getMirrorController()) != null) {
                                                mirrorController10.startMirror("ByteLink");
                                            }
                                        } catch (Exception e5) {
                                            CatcherTrace.reportThrowable(e5, "c.b.a.l.bro.byt1.bro12", "rea1tcaswir", "java/lang/Exception", ProfileManager.VERSION);
                                            StringBuilder sb4 = new StringBuilder("setMediaProjection catch message:");
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                                            sb4.append(Unit.INSTANCE);
                                            ALogger.i("BroadcastWirelessCast", sb4.toString());
                                        }
                                    }
                                    C2213711Bdm.LIZLLL("wireless", "wireless_record_permission_dialog_click", "agree_record_permission", String.valueOf(SystemClock.elapsedRealtime() - c2213711Bdm.LJIIIZ));
                                    return;
                                }
                                if (c2213711Bdm.LJFF) {
                                    if (c2213711Bdm.LIZJ && c2213711Bdm.LIZLLL) {
                                        C2213711Bdm.LIZLLL("wireless", "wireless_record_permission_dialog_click", "disagree_record_permission", "");
                                    } else {
                                        return;
                                    }
                                }
                                try {
                                    ISourceController iSourceController10 = c2213711Bdm.LIZIZ;
                                    if (iSourceController10 != null && (mirrorController9 = iSourceController10.getMirrorController()) != null) {
                                        mirrorController9.setMediaProjection(null);
                                    }
                                } catch (Exception e6) {
                                    CatcherTrace.reportThrowable(e6, "c.b.a.l.bro.byt1.bro12", "oacres", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                InterfaceC2213791Bdu interfaceC2213791BduLIZIZ = c2213711Bdm.LIZIZ();
                                if (interfaceC2213791BduLIZIZ != null) {
                                    interfaceC2213791BduLIZIZ.LJ("deny");
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if ("browse".equals(type)) {
                            C2213701Bdl c2213701Bdl = this.LIZLLL;
                            c2213701Bdl.getClass();
                            if (i == 10013) {
                                if (C301590BlC.LIZ.getValue().booleanValue() && intent != null && (numValueOf = Integer.valueOf(intent.getIntExtra("auth_result", -1))) != null && numValueOf.intValue() == 1) {
                                    ISourceController iSourceController11 = c2213701Bdl.LIZIZ;
                                    if (iSourceController11 != null && (mirrorController8 = iSourceController11.getMirrorController()) != null) {
                                        mirrorController8.setMediaProjection(null);
                                    }
                                    if (c2213701Bdl.LIZJ && c2213701Bdl.LIZLLL) {
                                        try {
                                            ISourceController iSourceController12 = c2213701Bdl.LIZIZ;
                                            if (iSourceController12 != null && (mirrorController7 = iSourceController12.getMirrorController()) != null) {
                                                mirrorController7.startMirror("ByteLink");
                                            }
                                            C2213701Bdl.LIZLLL("browse", "browse_record_permission_coexist", "", "");
                                            return;
                                        } catch (Exception e7) {
                                            CatcherTrace.reportThrowable(e7, "c.b.a.l.bro.byt1.bro6", "oacres", "java/lang/Exception", ProfileManager.VERSION);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                if (i2 == -1 && intent != null) {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("realToCastBrowse data:");
                                    sb5.append(intent);
                                    ALogger.i("BroadcastBrowseCast", StringBuilderCache.release(sb5));
                                    ALogger.i("BroadcastBrowseCast", "start to cast");
                                    ALogger.i("BroadcastBrowseCast", "isInstalled:" + c2213701Bdl.LIZJ + ", isWirelessSdkInit:" + c2213701Bdl.LIZLLL);
                                    if (c2213701Bdl.LIZJ && c2213701Bdl.LIZLLL && (applicationLIZ2 = C442650HHg.LIZ()) != null) {
                                        try {
                                            ALogger.i("BroadcastBrowseCast", "start setMediaProjection");
                                            Object systemService3 = applicationLIZ2.getSystemService("media_projection");
                                            Intrinsics.checkNotNull(systemService3, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
                                            MediaProjection mediaProjectionLIZ3 = C2213701Bdl.LIZ((MediaProjectionManager) systemService3, intent);
                                            c2213701Bdl.LJII = mediaProjectionLIZ3;
                                            if (mediaProjectionLIZ3 != null) {
                                                mediaProjectionLIZ3.registerCallback(new MediaProjection.Callback() { // from class: X.1Bdy
                                                    @Override // android.media.projection.MediaProjection.Callback
                                                    public final void onStop() {
                                                        super.onStop();
                                                    }
                                                }, null);
                                            }
                                            ALogger.i("BroadcastBrowseCast", "start setMediaProjection:" + c2213701Bdl.LJII);
                                            ISourceController iSourceController13 = c2213701Bdl.LIZIZ;
                                            if (iSourceController13 != null && (mirrorController6 = iSourceController13.getMirrorController()) != null) {
                                                mirrorController6.setMediaProjection(c2213701Bdl.LJII);
                                            }
                                            ISourceController iSourceController14 = c2213701Bdl.LIZIZ;
                                            if (iSourceController14 != null && (mirrorController5 = iSourceController14.getMirrorController()) != null) {
                                                mirrorController5.startMirror("ByteLink");
                                            }
                                        } catch (Exception e8) {
                                            CatcherTrace.reportThrowable(e8, "c.b.a.l.bro.byt1.bro6", "rea1tcaswir", "java/lang/Exception", ProfileManager.VERSION);
                                            StringBuilder sb6 = new StringBuilder("setMediaProjection catch message:");
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
                                            sb6.append(Unit.INSTANCE);
                                            ALogger.i("BroadcastBrowseCast", sb6.toString());
                                        }
                                    }
                                    C2213701Bdl.LIZLLL("browse", "browse_record_permission_dialog_click", "agree_record_permission", String.valueOf(SystemClock.elapsedRealtime() - c2213701Bdl.LJIIIZ));
                                    return;
                                }
                                if (c2213701Bdl.LJIIL) {
                                    if (c2213701Bdl.LIZJ && c2213701Bdl.LIZLLL) {
                                        C2213701Bdl.LIZLLL("browse", "browse_record_permission_dialog_click", "disagree_record_permission", "");
                                    } else {
                                        return;
                                    }
                                }
                                try {
                                    ISourceController iSourceController15 = c2213701Bdl.LIZIZ;
                                    if (iSourceController15 != null && (mirrorController4 = iSourceController15.getMirrorController()) != null) {
                                        mirrorController4.setMediaProjection(null);
                                    }
                                } catch (Exception e9) {
                                    CatcherTrace.reportThrowable(e9, "c.b.a.l.bro.byt1.bro6", "oacres", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                InterfaceC2213791Bdu interfaceC2213791BduLIZIZ2 = c2213701Bdl.LIZIZ();
                                if (interfaceC2213791BduLIZIZ2 != null) {
                                    interfaceC2213791BduLIZIZ2.LJ("deny");
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if ("old".equals(type)) {
                            C2213691Bdk c2213691Bdk = this.LIZ;
                            c2213691Bdk.getClass();
                            if (i != 10011 && i != 10012 && i != 10013) {
                                return;
                            }
                            if (i2 == -1 && intent != null) {
                                if (c2213691Bdk.LJIIIIZZ && i == 10011) {
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append("realToCastWired data:");
                                    sb7.append(intent);
                                    ALogger.i("BroadcastWiredCast", StringBuilderCache.release(sb7));
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append("start to cast isConnect:[");
                                    sb8.append(c2213691Bdk.LJFF);
                                    sb8.append(']');
                                    ALogger.i("BroadcastWiredCast", StringBuilderCache.release(sb8));
                                    if (c2213691Bdk.LIZJ && c2213691Bdk.LIZLLL && c2213691Bdk.LJFF && (applicationLIZ = C442650HHg.LIZ()) != null) {
                                        try {
                                            Object systemService4 = applicationLIZ.getSystemService("media_projection");
                                            Intrinsics.checkNotNull(systemService4, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
                                            MediaProjection mediaProjectionLIZ4 = C2213691Bdk.LIZ((MediaProjectionManager) systemService4, intent);
                                            c2213691Bdk.LJIILIIL = mediaProjectionLIZ4;
                                            if (mediaProjectionLIZ4 != null) {
                                                mediaProjectionLIZ4.registerCallback(new MediaProjection.Callback() { // from class: X.1Be2
                                                    @Override // android.media.projection.MediaProjection.Callback
                                                    public final void onStop() {
                                                        super.onStop();
                                                    }
                                                }, null);
                                            }
                                            ISourceController iSourceController16 = c2213691Bdk.LIZIZ;
                                            if (iSourceController16 != null && (mirrorController3 = iSourceController16.getMirrorController()) != null) {
                                                mirrorController3.setMediaProjection(c2213691Bdk.LJIILIIL);
                                            }
                                            ISourceController iSourceController17 = c2213691Bdk.LIZIZ;
                                            if (iSourceController17 != null && (mirrorController2 = iSourceController17.getMirrorController()) != null) {
                                                mirrorController2.startMirror("UsbSource");
                                            }
                                            c2213691Bdk.LJII = true;
                                            try {
                                                try {
                                                    C2213691Bdk.LJII("wired", "wired_onconnect", "", String.valueOf(SystemClock.elapsedRealtime() - c2213691Bdk.LJIILLIIL));
                                                } catch (Exception e10) {
                                                    e = e10;
                                                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.byt1.bro5", "rea1tcas", "java/lang/Exception", ProfileManager.VERSION);
                                                    C2213691Bdk.LJII("wired", "wired_record_permission_dialog_click", "agree_record_permission", String.valueOf(SystemClock.elapsedRealtime() - c2213691Bdk.LJIILLIIL));
                                                    return;
                                                }
                                            } catch (Exception e11) {
                                                e = e11;
                                            }
                                        } catch (Exception e12) {
                                            e = e12;
                                        }
                                    }
                                    C2213691Bdk.LJII("wired", "wired_record_permission_dialog_click", "agree_record_permission", String.valueOf(SystemClock.elapsedRealtime() - c2213691Bdk.LJIILLIIL));
                                    return;
                                }
                                if (i == 10012) {
                                    StringBuilder sb9 = StringBuilderCache.get();
                                    sb9.append("realToCastWireless data:");
                                    sb9.append(intent);
                                    ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb9));
                                    c2213691Bdk.LJI(intent);
                                    C2213691Bdk.LJII("wireless", "wireless_record_permission_dialog_click", "agree_record_permission", String.valueOf(SystemClock.elapsedRealtime() - c2213691Bdk.LJIILL));
                                    return;
                                }
                                if (i == 10013) {
                                    StringBuilder sb10 = StringBuilderCache.get();
                                    sb10.append("realToCastBrowse data:");
                                    sb10.append(intent);
                                    ALogger.i("BroadcastWirelessCast", StringBuilderCache.release(sb10));
                                    c2213691Bdk.LJI(intent);
                                    C2213691Bdk.LJII("browse", "browse_record_permission_dialog_click", "agree_record_permission", String.valueOf(SystemClock.elapsedRealtime() - c2213691Bdk.LJIJ));
                                    return;
                                }
                                return;
                            }
                            if (c2213691Bdk.LJIIIIZZ) {
                                if (c2213691Bdk.LIZJ && c2213691Bdk.LIZLLL && c2213691Bdk.LJFF) {
                                    C2213691Bdk.LJII("wired", "wired_record_permission_dialog_click", "disagree_record_permission", "");
                                } else {
                                    return;
                                }
                            }
                            if (c2213691Bdk.LJIIIZ) {
                                if (c2213691Bdk.LIZJ && c2213691Bdk.LJ) {
                                    C2213691Bdk.LJII("wireless", "wireless_record_permission_dialog_click", "disagree_record_permission", "");
                                } else {
                                    return;
                                }
                            }
                            if (c2213691Bdk.LJIL) {
                                if (c2213691Bdk.LIZJ && !c2213691Bdk.LJ) {
                                    C2213691Bdk.LJII("browse", "browse_record_permission_dialog_click", "disagree_record_permission", "");
                                } else {
                                    return;
                                }
                            }
                            try {
                                ISourceController iSourceController18 = c2213691Bdk.LIZIZ;
                                if (iSourceController18 != null && (mirrorController = iSourceController18.getMirrorController()) != null) {
                                    mirrorController.setMediaProjection(null);
                                }
                            } catch (Exception e13) {
                                CatcherTrace.reportThrowable(e13, "c.b.a.l.bro.byt1.bro5", "oacres", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            if (i == 10012) {
                                InterfaceC2213791Bdu interfaceC2213791BduLIZJ2 = c2213691Bdk.LIZJ();
                                if (interfaceC2213791BduLIZJ2 != null) {
                                    interfaceC2213791BduLIZJ2.LJ("deny");
                                    return;
                                }
                                return;
                            }
                            if (i == 10013 && (interfaceC2213791BduLIZJ = c2213691Bdk.LIZJ()) != null) {
                                interfaceC2213791BduLIZJ.LJ("deny");
                            }
                        }
                    }
                };
                Preconditions.checkNotNullFromProvides(interfaceC1447930nfo);
                return interfaceC1447930nfo;
            }

            {
                this.LIZ = c1455680nsJ;
            }
        });
        this.LJIIZILJ = C548560LWp.LIZ(new InterfaceC343630DSk<IBroadcastInteractToolsService>(c1455520ns3) { // from class: X.0nrC
            public final C1455520ns3 LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                AnchorInteractToolsService anchorInteractToolsService = new AnchorInteractToolsService();
                Preconditions.checkNotNullFromProvides(anchorInteractToolsService);
                return anchorInteractToolsService;
            }

            {
                this.LIZ = c1455520ns3;
            }
        });
        this.LJIJ = C548560LWp.LIZ(new InterfaceC343630DSk<IBroadcastMiniGameService>(c1455590nsA) { // from class: X.0nr6
            public final C1455590nsA LIZ;

            @Override // X.InterfaceC343270DRa
            public final Object get() {
                getClass();
                BroadcastMiniGameInternalService broadcastMiniGameInternalService = new BroadcastMiniGameInternalService();
                Preconditions.checkNotNullFromProvides(broadcastMiniGameInternalService);
                return broadcastMiniGameInternalService;
            }

            {
                this.LIZ = c1455590nsA;
            }
        });
    }
}
