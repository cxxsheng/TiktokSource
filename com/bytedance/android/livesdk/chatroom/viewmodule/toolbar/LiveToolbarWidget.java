package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import X.AbstractC1622330sD6;
import X.AbstractC290090BIm;
import X.C04LP;
import X.C04YE;
import X.C06H6;
import X.C06KA;
import X.C078P;
import X.C078V;
import X.C078W;
import X.C078X;
import X.C07BA;
import X.C07GU;
import X.C07YI;
import X.C07YK;
import X.C083A;
import X.C09VT;
import X.C09W8;
import X.C0A11;
import X.C1130704Nq;
import X.C1131004Nt;
import X.C1228620hy5;
import X.C1228630hy6;
import X.C1228640hy7;
import X.C1408710meY;
import X.C1460190nza;
import X.C1460470o02;
import X.C1461030o0w;
import X.C1461070o10;
import X.C1469950oFK;
import X.C1528505rs;
import X.C1539405td;
import X.C1576030r0Q;
import X.C1576390r10;
import X.C1577430r2g;
import X.C1596160rWt;
import X.C1604760rkl;
import X.C1606520rnb;
import X.C1611030rus;
import X.C1616910s4M;
import X.C1616930s4O;
import X.C1617020s4X;
import X.C1617190s4o;
import X.C1617210s4q;
import X.C1621630sBy;
import X.C1621960sCV;
import X.C1621980sCX;
import X.C1622030sCc;
import X.C1622200sCt;
import X.C1623170sES;
import X.C1625406Hx;
import X.C1630906Ka;
import X.C1634230sWI;
import X.C1671606Zr;
import X.C1673506aA;
import X.C1673606aB;
import X.C1674706aM;
import X.C1713006gX;
import X.C1808706vy;
import X.C1813906wo;
import X.C1817306xM;
import X.C1888507Lc;
import X.C1940607c9;
import X.C1GQ6;
import X.C1I8D;
import X.C2428109Wq;
import X.C289910BHu;
import X.C311760C3v;
import X.C535290KsG;
import X.C944720aaB;
import X.InterfaceC1162304Zu;
import X.InterfaceC1577440r2h;
import X.InterfaceC1577450r2i;
import X.InterfaceC1596740rXp;
import X.InterfaceC1604780rkn;
import X.InterfaceC1616940s4P;
import X.InterfaceC1617040s4Z;
import X.InterfaceC1618680s7D;
import X.InterfaceC1621920sCR;
import X.InterfaceC1621950sCU;
import X.InterfaceC1622060sCf;
import X.InterfaceC1623120sEN;
import X.InterfaceC1668106Yi;
import X.InterfaceC1702206en;
import X.InterfaceC1702506eq;
import X.InterfaceC918970Zue;
import Y.AConsumerS119S0100000_32;
import Y.AConsumerS189S0000000_32;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS199S0200000_32;
import Y.AObjectS511S0100000_32;
import Y.ARunnableS368S0100000_32;
import Y.ATListenerS628S0100000_22;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.FlexImageStruct;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.api.model.PreviewStatusInfo;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.commonui.LIVE_LANDSCAPE_OPT_CONFIG;
import com.bytedance.android.live.config.setting.ToolbarDynamicConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.AnchorMainPostOptUtils;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.room.api.experience.service.ILiveExpOptService;
import com.bytedance.android.live.room.api.panel.PanelCoverListener;
import com.bytedance.android.live.room.api.panel.PanelName;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.chatroom.viewmodel.IAnimationScheduler;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.BottomToolbarViewModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ErrorReason;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.stats.ToolbarLoadTimeStatsVM;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils.PaidLiveTicketSaleHelper;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.config.AnchorRoomLoadOptConfig;
import com.bytedance.android.livesdk.config.ENABLE_DYNAMIC_TOOLBAR_BUTTON;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.preview.merge.IPreviewClientComponentKey;
import com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarService;
import com.bytedance.android.livesdk.toolbarservice.utils.ToolbarRuleUtil;
import com.bytedance.android.livesdk.view.LivePlaceHolderView;
import com.bytedance.android.livesdk.widget.schedule.DelegateWidgetLoadTaskScheduler;
import com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomScene;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.ILiveEnterRoomBridgeExtKt;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IPreviewBridgeHost;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.livesdk.preview.merge.AbsMergeWidget;
import com.bytedance.livesdk.preview.merge.MergeDataContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.SingleSubject;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@PlayerViewControl(key = PlayerViewControl.KEY.LandscapeBottomToolBar, needDynamicControl = true, type = PlayerViewControl.Type.BOTTOM)
/* loaded from: classes27.dex */
public class LiveToolbarWidget extends RoomRecyclableWidget implements Observer<KVData>, OnMessageListener, InterfaceC1668106Yi, C1I8D, InterfaceC1621920sCR, C07GU, ILivePreviewBusinessBridge.Provider, IPreviewDynamicWidget, IPreviewBridgeHost {
    public Disposable guideAnimDp;
    public boolean isClearToolbarData;
    public C1228620hy5 mExpand;
    public C078W mGamePromoteBehavior;
    public C078W mPaidLiveTicketAnchorBehavior;
    public boolean mShouldShowKeyboard;
    public ViewGroup mToolbarContainer;
    public C078V mUnfoldedToolbarManager;
    public Map<ExtendedToolbarButton, View> mViewMap;
    public List<Runnable> mWidgetOptTasks;
    public ViewGroup maskContainer;
    public Disposable maskContainerGoneDisposable;
    public InterfaceC1616940s4P processService;
    public boolean skipClearForReload;
    public InterfaceC1622060sCf tbContext;
    public List<ToolbarButton> mUnfoldedList = new ArrayList();
    public Map<ToolbarButton, View> mCachedViewMap = new HashMap();
    public boolean isAnchor = false;
    public C1228630hy6 mExpandConfig = C1228640hy7.LIZ.getValue();
    public List<View> mVisiableViews = new ArrayList();
    public boolean isHideOther = false;
    public CompositeDisposable mWidgetTasks = new CompositeDisposable();
    public final String triggerGiftAnimationEventName = "triggerGiftItemAnimation";
    public boolean hasDoWithRoomEnter = false;
    public ILivePreviewBusinessBridge bridge = null;
    public CompositeDisposable previewOnReleaseCd = new CompositeDisposable();
    public C1606520rnb<Unit> previewOnShowEvent = new C1606520rnb<>((Object) null);
    public C1606520rnb<Unit> previewOnUnShowEvent = new C1606520rnb<>((Object) null);
    public final InterfaceC1596740rXp panelListener = new PanelCoverListener() { // from class: X.0rTL
        @Override // X.InterfaceC1596740rXp
        public final String getName() {
            return "LiveToolbarWidget";
        }

        @Override // X.InterfaceC1596740rXp
        public final View LIZIZ() {
            return this.LIZJ.contentView;
        }

        @Override // X.InterfaceC1596740rXp
        public final boolean LIZJ(C1596670rXi c1596670rXi) {
            if (c1596670rXi.LIZ != PanelName.RightCard) {
                return true;
            }
            return false;
        }
    };
    public InterfaceC1621950sCU<AbstractC1622330sD6> tbBottomRightContainer = null;
    public InterfaceC1621950sCU<AbstractC1622330sD6> tbPanelContainer = null;
    public final C1616910s4M layoutReloadABUtil = new C1616910s4M();

    public static /* synthetic */ void lambda$registerButtonDisableEvent$11(Throwable th) {
    }

    public static /* synthetic */ void lambda$registerButtonDisableEvent$9(Throwable th) {
    }

    @Override // com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public boolean isDefaultPreviewClientComponentOpen(MergeDataContext mergeDataContext, IRoom iRoom) {
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1621920sCR
    public ViewGroup getContainerView() {
        return this.mToolbarContainer;
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IPreviewBridgeHost
    public CompositeDisposable getOnReleaseCd() {
        return this.previewOnReleaseCd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doWithRoomEnter$4() {
        UIUtils.setViewVisibility(this.mToolbarContainer, 0);
    }

    @Override // com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public String getPreviewClientComponentKey() {
        return IPreviewClientComponentKey.INSTANCE.getPREVIEW_INTERACT_TOOLBAR();
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IPreviewBridgeHost
    public Observable<Unit> getVhSelectObservable() {
        return this.previewOnShowEvent.LIZIZ();
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IPreviewBridgeHost
    public Observable<Unit> getVhUnSelectObservable() {
        return this.previewOnUnShowEvent.LIZIZ;
    }

    public ILivePreviewBusinessBridge previewBridge() {
        return provide();
    }

    @Override // X.C1I8D
    public void startHideView() {
        translateButton(true);
    }

    @Override // X.C1I8D
    public void startShowView() {
        translateButton(false);
    }

    private boolean fixViewMapSingleton() {
        return new SettingKey<Boolean>() { // from class: X.080y
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue();
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        if (C1576390r10.LIZIZ()) {
            return R.layout.__res_0x7f0d4294;
        }
        return R.layout.__res_0x7f0d4290;
    }

    @Override // X.InterfaceC1621920sCR
    public LayoutInflater getLayoutInflate() {
        return LivePlaceHolderView.LIZ(LayoutInflater.from(this.context));
    }

    private void containerOnDestroy() {
        ViewGroup viewGroup;
        if (ToolbarDynamicConfig.useNewLoad(this.isAnchor) && (viewGroup = this.mToolbarContainer) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
    }

    private String getRoomId() {
        Room room;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null || (room = (Room) dataCenter.get("data_room", (String) null)) == null || room.getIdStr() == null) {
            return "";
        }
        return room.getIdStr();
    }

    private boolean isAnchorUsing() {
        if (this.mUnfoldedToolbarManager != null && fixViewMapSingleton() && !this.isAnchor) {
            return this.mUnfoldedToolbarManager.LJIILIIL;
        }
        return false;
    }

    private void prepareMutexHelper() {
        C1673506aA.LJFF().LJIIZILJ(new C078P(this.dataCenter));
        C1673506aA.LIZJ().LJIIZILJ(null);
    }

    private void tryReAddPreShowView() {
        if (C1622030sCc.LIZ() && C1131004Nt.LIZ(this.dataCenter) != null) {
            View viewCreateCustomView = createCustomView(1, ToolbarButton.COMMERCE);
            ViewGroup containerView = getContainerView();
            if (containerView != null) {
                containerView.addView(viewCreateCustomView);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onClear() {
        super.onClear();
        this.mWidgetTasks.clear();
        ALogger.i("LiveToolbarWidget", "onClear.");
        if (!this.isClearToolbarData && !isAnchorUsing()) {
            C1673506aA.LJ();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public void onMergeHolderSelect() {
        super.onMergeHolderSelect();
        if (getLoadedEnvironment() == AbsMergeWidget.MergeWidgetEnvironment.PREVIEW) {
            this.previewOnShowEvent.LIZJ(Unit.INSTANCE);
            this.previewOnUnShowEvent.LIZJ(null);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public void onMergeHolderUnSelect() {
        super.onMergeHolderUnSelect();
        if (getLoadedEnvironment() == AbsMergeWidget.MergeWidgetEnvironment.PREVIEW) {
            this.previewOnShowEvent.LIZJ(null);
            this.previewOnUnShowEvent.LIZJ(Unit.INSTANCE);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge.Provider
    public ILivePreviewBusinessBridge provide() {
        if (getLoadedEnvironment() == AbsMergeWidget.MergeWidgetEnvironment.PREVIEW && this.bridge == null) {
            this.bridge = ILiveEnterRoomBridgeExtKt.createPreviewDefaultBridge(this, ILiveEnterRoomScene.PreviewToolbar.INSTANCE);
        }
        return this.bridge;
    }

    private boolean shouldShowCouponPopupWindow() {
        String str = (String) this.dataCenter.get("data_enter_ecom_live_params", "");
        try {
            if (!TextUtils.isEmpty(str)) {
                return "live_preview_exchange_coupon".equals(Uri.parse(new JSONObject(str).optString("jump_schema")).getQueryParameter(Scene.SCENE_SERVICE));
            }
            return false;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.liv56", "shoscou1popwi", "org/json/JSONException", ProfileManager.VERSION);
            return false;
        }
    }

    public void configToolbarViews() {
        ((ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class)).recordTimeStamp("toolbar_config_views", "start");
        final LayoutInflater layoutInflaterLIZ = LivePlaceHolderView.LIZ(LayoutInflater.from(this.context));
        for (final int i = 0; i < this.mUnfoldedList.size(); i++) {
            AnchorMainPostOptUtils.post("configview", new Runnable() { // from class: X.0s4S
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$configToolbarViews$12(i, layoutInflaterLIZ);
                }
            });
        }
        ((ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class)).recordTimeStamp("toolbar_config_views", "end");
    }

    public void removeButtonsFromContainer() {
        if (isAnchorUsing()) {
            return;
        }
        for (ToolbarButton toolbarButton : this.mUnfoldedList) {
            C1673606aB c1673606aBLIZ = ExtendedToolbarButton.LIZ(toolbarButton);
            View view = this.mViewMap.get(c1673606aBLIZ);
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.mToolbarContainer, view);
                this.mUnfoldedToolbarManager.LJJIFFI(view, c1673606aBLIZ);
                reportGameCpToolbarError(toolbarButton, view);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public int supportClearScene() {
        boolean z;
        if (getLoadedEnvironment() == AbsMergeWidget.MergeWidgetEnvironment.PREVIEW) {
            z = true;
        } else {
            z = false;
        }
        if (C07YK.LIZ.getValue().booleanValue() && z && !this.isAnchor) {
            return 0;
        }
        if (C1228640hy7.LIZ.getValue().LIZ()) {
            return 53;
        }
        return 52;
    }

    private void initMaskContainerIfNeed() {
        if (this.maskContainer == null) {
            return;
        }
        if (C1576390r10.LIZJ((IRoom) this.dataCenter.get("data_room", (String) null), isScreenPortrait())) {
            ALogger.i("LiveToolbarWidget", "set maskContainer VISIBLE in initMaskContainerIfNeed");
            UIUtils.setViewVisibility(this.maskContainer, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.maskContainer);
            InterfaceC1577440r2h interfaceC1577440r2h = ((IToolbarService) ServiceManager.getService(IToolbarService.class)).toolbarUtil();
            int iLIZIZ = interfaceC1577440r2h.LIZIZ(this.dataCenter, isScreenPortrait());
            int iLIZ = interfaceC1577440r2h.LIZ(this.dataCenter, isScreenPortrait());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLoadIconCount = ");
            sb.append(iLIZIZ);
            sb.append(", maxSlot = ");
            sb.append(iLIZ);
            ALogger.i("LiveToolbarWidget", StringBuilderCache.release(sb));
            initMaskContainer(this.maskContainer, Math.min(iLIZIZ, iLIZ));
            return;
        }
        ALogger.i("LiveToolbarWidget", "set maskContainer GONE in initMaskContainerIfNeed");
        UIUtils.setViewVisibility(this.maskContainer, 8);
    }

    private void loadIndependentBehaviorsOnEnterRoom() {
        String str;
        if (this.dataCenter != null) {
            ALogger.i("LiveToolbarWidget", "loadIndependentBehaviorsOnEnterRoom.");
            long jUptimeMillis = SystemClock.uptimeMillis();
            this.mWidgetOptTasks = C1713006gX.LIZLLL().LJFF().LIZIZ(this.context, this.dataCenter);
            long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
            boolean z = this.isAnchor;
            C944720aaB c944720aaB = new C944720aaB("livesdk_toolbar_load_behavior_time", LiveTracingMonitor.EventModule.common);
            c944720aaB.LJIIIZ(jUptimeMillis2);
            c944720aaB.LJIILIIL(0);
            String str2 = ProfileManager.VERSION;
            if (!z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            c944720aaB.LJ("isAnchor", str);
            if (!NewCommonSlotOpt.LIZIZ()) {
                str2 = "0";
            }
            c944720aaB.LJ("optMode", str2);
            c944720aaB.LIZ().LIZ();
            AudienceVideoResolutionManager.LJIIJ(this.dataCenter, C1673506aA.LIZJ());
        }
        Widget.WidgetCallback widgetCallback = this.widgetCallback;
        if (widgetCallback != null && widgetCallback.getWidgetManager() != null) {
            enableSubWidgetManager();
        }
        C1673506aA.LJFF().LIZLLL(ToolbarButton.MORE, new C07BA(false));
    }

    private void prefetchCardCount() {
        ILiveAdService iLiveAdService;
        if (!LiveFlavorUtils.isDouyin) {
            return;
        }
        boolean zBooleanValue = ((Boolean) this.dataCenter.get("data_is_anchor")).booleanValue();
        this.isAnchor = zBooleanValue;
        if (!zBooleanValue) {
            return;
        }
        Room room = (Room) this.dataCenter.get("data_room", (String) null);
        String secUid = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getSecUid();
        C1461070o10 c1461070o10 = new C1461070o10();
        c1461070o10.LIZLLL(secUid);
        if (room != null) {
            c1461070o10.LIZJ(room.getIdStr());
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || (iLiveAdService = (ILiveAdService) liveService.liveAdService(ILiveAdService.class)) == null) {
            return;
        }
        iLiveAdService.getCardCount(c1461070o10, new C1461030o0w(this));
    }

    private void initTbArch() {
        InterfaceC1622060sCf interfaceC1622060sCf;
        if (!C1622200sCt.LIZ(this.dataCenter)) {
            return;
        }
        InterfaceC1622060sCf tbContext = ((IToolbarService) ServiceManager.getService(IToolbarService.class)).getTbContext(getRoomContext(), this.dataCenter);
        this.tbContext = tbContext;
        if (tbContext != null) {
            tbContext.XY0(new AObjectS511S0100000_32(this, 1));
        }
        InterfaceC1616940s4P interfaceC1616940s4PCreateDataProcessService = ((IToolbarService) ServiceManager.getService(IToolbarService.class)).createDataProcessService(getRoomContext(), this.dataCenter);
        this.processService = interfaceC1616940s4PCreateDataProcessService;
        if (interfaceC1616940s4PCreateDataProcessService != null && (interfaceC1622060sCf = this.tbContext) != null) {
            interfaceC1622060sCf.La0(interfaceC1616940s4PCreateDataProcessService);
        }
        if (this.tbBottomRightContainer == null && this.tbContext != null) {
            this.tbBottomRightContainer = ((IToolbarService) ServiceManager.getService(IToolbarService.class)).createTbContainer(C1621960sCV.LIZJ, this.tbContext, this, this.mToolbarContainer);
        }
        if (this.tbPanelContainer == null && this.tbContext != null) {
            this.tbPanelContainer = ((IToolbarService) ServiceManager.getService(IToolbarService.class)).createTbContainer(C1621980sCX.LIZJ, this.tbContext, this, this.mToolbarContainer);
        }
        InterfaceC1621950sCU<AbstractC1622330sD6> interfaceC1621950sCU = this.tbBottomRightContainer;
        if (interfaceC1621950sCU != null) {
            interfaceC1621950sCU.LIZJ(getRoomContext(), this.dataCenter);
        }
        InterfaceC1621950sCU<AbstractC1622330sD6> interfaceC1621950sCU2 = this.tbPanelContainer;
        if (interfaceC1621950sCU2 != null) {
            interfaceC1621950sCU2.LIZJ(getRoomContext(), this.dataCenter);
        }
        InterfaceC1616940s4P interfaceC1616940s4P = this.processService;
        if (interfaceC1616940s4P != null) {
            interfaceC1616940s4P.I1(getContext(), getRoomContext(), this.dataCenter);
        }
    }

    private void initToolbarStatus() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && dataCenter.has("data_live_broadcast_preview_info") && ((Boolean) this.dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue()) {
            PreviewStatusInfo previewStatusInfo = (PreviewStatusInfo) this.dataCenter.get("data_live_broadcast_preview_info", (String) new PreviewStatusInfo());
            C1460190nza c1460190nza = (C1460190nza) this.dataCenter.get("data_live_mini_app_commerce_status", (String) new C1460190nza());
            Room room = (Room) this.dataCenter.get("data_room", (String) null);
            if (previewStatusInfo != null) {
                c1460190nza.LIZ = previewStatusInfo.getHasMiniAppPermission();
                boolean z6 = true;
                if (previewStatusInfo.getMiniAppCount() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                c1460190nza.LJI = z;
                if (room != null && room.getOwner() != null && room.getOwner().isEnableShowCommerceSale()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c1460190nza.LIZIZ = z2;
                if (previewStatusInfo.getMixMiniAppCount() > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c1460190nza.LJIIIZ = z3;
                if (previewStatusInfo.getCommodityCount() > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                c1460190nza.LJIIJ = z4;
                c1460190nza.LJIIIIZZ = false;
                initPaidLiveTicketStatus(c1460190nza, room);
                c1460190nza.LIZLLL = previewStatusInfo.getHasWelfarePermission();
                RoomContext dataContext = getDataContext();
                if (previewStatusInfo.getWelfareProjectId() > 0 || (dataContext.Eo1().getValue() != null && dataContext.Eo1().getValue().isValid())) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                c1460190nza.LJIIL = z5;
                c1460190nza.LJFF = previewStatusInfo.getGroupPurchasePermission();
                if (previewStatusInfo.getGroupPurchaseCount() <= 0) {
                    z6 = false;
                }
                c1460190nza.LJIILJJIL = z6;
            }
            this.dataCenter.lambda$put$1("data_live_mini_app_commerce_status", c1460190nza);
        }
    }

    private void initEvents() {
        DataCenter dataCenter = this.dataCenter;
        dataCenter.observe("data_screen_record_is_open", this);
        dataCenter.observe("data_keyboard_status", this);
        dataCenter.observe("cmd_hide_other_toolbar", this);
        dataCenter.observe("data_media_introduction_showing", this);
        dataCenter.observe("data_broadcast_pause_state", this);
        dataCenter.observe("cmd_toolbar_visibility_controller", this);
        dataCenter.observe("cmd_toolbar_fast_start_live", this);
        dataCenter.observe("cmd_toolbar_reload", this);
        dataCenter.observe("data_live_mini_app_commerce_status", this);
        dataCenter.observe("data_is_hiding_landscape_buttons", this);
        dataCenter.observe("cmd_special_dialog_show", this);
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.TOOLBAR_ITEM_MESSAGE.getIntType(), this);
        }
        this.mWidgetTasks.add(this.mUnfoldedToolbarManager.LJII.subscribe(new AConsumerS119S0100000_32(this, 154)));
        registerButtonDisableEvent(C1673506aA.LIZJ());
        if (C1576390r10.LIZ((IRoom) this.dataCenter.get("data_room", (String) null), isScreenPortrait())) {
            RoomContext dataContext = getDataContext();
            if (C1674706aM.LIZ(this.dataCenter, dataContext) != null && C1674706aM.LIZ(this.dataCenter, dataContext).yl0().getValue() != null) {
                ALogger.i("LiveToolbarWidget", "subscribe ToolbarAndCommentShowCtrlManager onTotalWidgetReady");
                SingleSubject singleSubjectLIZJ = C1674706aM.LIZ(this.dataCenter, dataContext).yl0().getValue().LIZJ();
                Long value = C083A.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                this.mWidgetTasks.add(singleSubjectLIZJ.timeout(value.longValue(), TimeUnit.MILLISECONDS).doOnError(new AConsumerS189S0000000_32(0)).onErrorReturnItem(new C1576030r0Q()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32(this, 137)));
            }
        }
        C07YI c07yiLIZ = C1460470o02.LIZ(this.dataCenter, 0L);
        if (c07yiLIZ != null && isScreenPortrait()) {
            c07yiLIZ.Lx0(this.panelListener);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(PaidLiveTicketSaleHelper.LIZLLL);
        }
        Disposable disposable = PaidLiveTicketSaleHelper.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        PaidLiveTicketSaleHelper.LIZ = null;
        PaidLiveTicketSaleHelper.LIZIZ = null;
        PaidLiveTicketSaleHelper.LIZJ = null;
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.TOOLBAR_ITEM_MESSAGE.getIntType(), this);
        }
        List<Runnable> list = this.mWidgetOptTasks;
        if (list != null && !list.isEmpty()) {
            Iterator<Runnable> it = this.mWidgetOptTasks.iterator();
            while (it.hasNext()) {
                QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), it.next());
            }
        }
        this.mWidgetTasks.clear();
        this.previewOnReleaseCd.clear();
        this.dataCenter.removeObserver(this);
        removeButtonsFromContainer();
        this.mUnfoldedList.clear();
        this.hasDoWithRoomEnter = false;
        if (!this.isClearToolbarData && !this.skipClearForReload && !isAnchorUsing()) {
            C1673506aA.LIZIZ();
        }
        ((HashMap) C1616930s4O.LIZ).clear();
        C1623170sES.LIZIZ = true;
        containerOnDestroy();
        if (NewCommonSlotOpt.LIZIZ() && C1817306xM.LIZ(this.dataCenter) != null) {
            BottomToolbarViewModel bottomToolbarViewModelLIZ = C1817306xM.LIZ(this.dataCenter);
            boolean z = this.skipClearForReload;
            bottomToolbarViewModelLIZ.f.dispose();
            if (!z) {
                C1813906wo c1813906wo = bottomToolbarViewModelLIZ.g;
                int size = c1813906wo.a.size();
                for (int i = 0; i < size; i++) {
                    c1813906wo.a.valueAt(i).LJIILL();
                }
                c1813906wo.a.clear();
                Lazy lazy = ToolbarComponentCheckManager.LIZ;
                ToolbarComponentCheckManager.LIZJ(bottomToolbarViewModelLIZ.b);
            }
            ALogger.i("NewToolbarLog", "onRoomExit");
            InterfaceC1623120sEN interfaceC1623120sEN = bottomToolbarViewModelLIZ.i;
            if (interfaceC1623120sEN != null) {
                interfaceC1623120sEN.m21(z);
            }
        }
        InterfaceC1616940s4P interfaceC1616940s4P = this.processService;
        if (interfaceC1616940s4P != null) {
            getRoomContext();
            interfaceC1616940s4P.J1(this.dataCenter);
        }
        InterfaceC1621950sCU<AbstractC1622330sD6> interfaceC1621950sCU = this.tbBottomRightContainer;
        if (interfaceC1621950sCU != null) {
            getRoomContext();
            interfaceC1621950sCU.onUnload();
        }
        InterfaceC1621950sCU<AbstractC1622330sD6> interfaceC1621950sCU2 = this.tbPanelContainer;
        if (interfaceC1621950sCU2 != null) {
            getRoomContext();
            interfaceC1621950sCU2.onUnload();
        }
        InterfaceC1622060sCf interfaceC1622060sCf = this.tbContext;
        if (interfaceC1622060sCf != null) {
            interfaceC1622060sCf.Ok(this.skipClearForReload);
        }
        this.skipClearForReload = false;
        String roomId = getRoomId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unload.");
        sb.append(roomId);
        ALogger.i("LiveToolbarWidget", StringBuilderCache.release(sb));
        Disposable disposable2 = this.guideAnimDp;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.guideAnimDp.dispose();
        }
        C07YI c07yiLIZ = C1460470o02.LIZ(this.dataCenter, 0L);
        if (c07yiLIZ != null) {
            c07yiLIZ.P40(this.panelListener);
        }
    }

    public void prepareViewOnLoad() {
        if (AnchorRoomLoadOptConfig.openOpt() && this.isAnchor) {
            UIUtils.setViewVisibility(this.mToolbarContainer, 4);
        }
        ((ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class)).recordTimeStamp("widget_load_toolbar", "start");
        prefetchCardCount();
        initToolbarStatus();
        prepareMutexHelper();
        C1673506aA.LIZJ().LJJIII(this.dataCenter);
        initUnfoldedList(this.mUnfoldedList);
        if (!ToolbarDynamicConfig.useNewLoad(this.isAnchor)) {
            configToolbarViews();
        } else {
            tryReAddPreShowView();
        }
        String roomId = getRoomId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load.");
        sb.append(roomId);
        ALogger.i("LiveToolbarWidget", StringBuilderCache.release(sb));
        if (shouldShowCouponPopupWindow()) {
            this.dataCenter.lambda$put$1("coupon_pannel_already_show", Boolean.TRUE);
        }
        if (ToolbarLoadTimeStatsVM.Companion.LIZJ() > 0) {
            RoomContext dataContext = getDataContext();
            InterfaceC1617040s4Z interfaceC1617040s4ZLIZIZ = ToolbarLoadTimeStatsVM.Companion.LIZIZ(dataContext);
            interfaceC1617040s4ZLIZIZ.Oz0("toolbar_add_view_end");
            ((IRoomContextService) ServiceManager.getService(IRoomContextService.class)).getRoomDataContext(dataContext);
            if (interfaceC1617040s4ZLIZIZ.iD0()) {
                interfaceC1617040s4ZLIZIZ.recordStatus("EnterFinishWhenLoad");
            }
        }
        if (!C04LP.LIZ.getValue().booleanValue() && C06KA.LIZ.getValue().LJIIL() != 1) {
            if (!this.isAnchor && ToolbarLoadTimeStatsVM.Companion.LIZJ() >= 2) {
                ToolbarLoadTimeStatsVM.Companion.LIZ(autoDispose(), getDataContext(), new C04YE() { // from class: X.0s4V
                    @Override // X.C04YE, io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        this.a.lambda$prepareViewOnLoad$2((IRoom) obj);
                    }
                });
            } else {
                runWithRoomEntered(new C04YE() { // from class: X.0s4W
                    @Override // X.C04YE, io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        this.a.lambda$prepareViewOnLoad$3((Room) obj);
                    }
                });
            }
        } else {
            ToolbarLoadTimeStatsVM.Companion.LIZ(autoDispose(), getDataContext(), new C04YE() { // from class: X.0s4U
                @Override // X.C04YE, io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    this.a.lambda$prepareViewOnLoad$1((IRoom) obj);
                }
            });
            runWithRoomEntered(new C04YE() { // from class: X.0s4Q
                @Override // X.C04YE, io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    this.a.lambda$prepareViewOnLoad$3((Room) obj);
                }
            });
        }
        ((ILiveUxTracer) ServiceManager.getService(ILiveUxTracer.class)).recordTimeStamp("widget_load_toolbar", "end");
        ((InterfaceC918970Zue) ((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).registerJsEventSubscriber("triggerGiftItemAnimation").observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3(this, 373));
        if (RoomContext.xo1(this.dataCenter) != null) {
            RoomContext roomContextXo1 = RoomContext.xo1(this.dataCenter);
            ((InterfaceC1702506eq) roomContextXo1.p2.LIZ(roomContextXo1, MiddlewareRoomContext.z8[60])).LIZLLL(this);
        }
    }

    public void hideOtherView(boolean z) {
        hideVisibleView(z, this.mUnfoldedList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setMaskContainerGoneTimer$5(Long l) {
        ALogger.e("LiveToolbarWidget", "setMaskContainerGoneTimer time out");
        UIUtils.setViewVisibility(this.maskContainer, 8);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public void onMessage(IMessage iMessage) {
        if (iMessage instanceof C2428109Wq) {
            onToolbarItemMessage((C2428109Wq) iMessage);
        }
    }

    private void downLoadIcon(final C2428109Wq c2428109Wq) {
        new C1604760rkl().LIZ(C1596160rWt.LIZLLL(c2428109Wq.e.LIZIZ), new InterfaceC1604780rkn() { // from class: X.0s4T
            @Override // X.InterfaceC1604780rkn
            public final void LIZ() {
                this.LIZIZ.showBubbleOnToolbarIcon(c2428109Wq);
            }

            @Override // X.InterfaceC1604780rkn
            public final void LIZIZ() {
                this.LIZIZ.showBubbleOnToolbarIcon(c2428109Wq);
            }

            @Override // X.InterfaceC1604780rkn
            public final void LIZJ() {
                this.LIZIZ.showBubbleOnToolbarIcon(c2428109Wq);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initEvents$6(C078X c078x) {
        View view;
        if (c078x.LIZJ && (view = this.mCachedViewMap.get(c078x.LIZ)) != null) {
            ExtendedToolbarButton extendedToolbarButton = c078x.LIZ;
            if (extendedToolbarButton instanceof C1673606aB) {
                applyDynamicButtons(((C1673606aB) extendedToolbarButton).i, view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerButtonDisableEvent$8(C1671606Zr c1671606Zr) {
        View view = this.mViewMap.get(c1671606Zr.LIZ);
        if (view != null) {
            if (c1671606Zr.LIZIZ) {
                view.setAlpha(0.64f);
            } else {
                view.setAlpha(1.0f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onTotalWidgetReady(C1576030r0Q c1576030r0Q) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTotalWidgetReady, set contentView VISIBLE, ");
        sb.append(c1576030r0Q.toString());
        ALogger.i("LiveToolbarWidget", StringBuilderCache.release(sb));
        this.contentView.setVisibility(0);
    }

    public boolean canControlByPlayer(PlayerViewControl.KEY key) {
        return !((Boolean) this.dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue();
    }

    public boolean filterUnFoldToolbarButton(ToolbarButton toolbarButton) {
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null && currentClient.extraRenderController().LJIJJ() && toolbarButton == ToolbarButton.SWITCH_VIDEO_QUALITY) {
            return true;
        }
        return false;
    }

    private InterfaceC1577450r2i getToolbarInitLoadListener(Room room) {
        if (!C1576390r10.LIZJ(room, isScreenPortrait()) && !C1576390r10.LIZ(room, isScreenPortrait())) {
            return null;
        }
        ALogger.i("LiveToolbarWidget", "getToolbarInitLoadListener");
        return new C1577430r2g(this, room);
    }

    private void initAnimSuppress(final IAnimationScheduler iAnimationScheduler) {
        if (iAnimationScheduler == null) {
            return;
        }
        ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class);
        if (iLiveExpMiddlewareService != null && iLiveExpMiddlewareService.getSceneState(this.dataCenter, new C1611030rus() { // from class: X.0ruw
        }).LIZ()) {
            iAnimationScheduler.pg1(false);
        }
        this.guideAnimDp = ((ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class)).registerExpBizListener(new C1611030rus() { // from class: X.0ruw
        }, new C06H6() { // from class: X.07bS
            @Override // X.C06H6, X.InterfaceC1620800sAd
            public final boolean LIZ() {
                IAnimationScheduler iAnimationScheduler2 = iAnimationScheduler;
                if (iAnimationScheduler2 != null) {
                    iAnimationScheduler2.pg1(true);
                }
                return super.LIZ();
            }

            @Override // X.C06H6, X.InterfaceC1620800sAd
            public final boolean LIZJ() {
                IAnimationScheduler iAnimationScheduler2 = iAnimationScheduler;
                if (iAnimationScheduler2 != null) {
                    iAnimationScheduler2.pg1(false);
                }
                return super.LIZJ();
            }
        });
    }

    private void registerButtonDisableEvent(C078V c078v) {
        Disposable disposableSubscribe = this.mUnfoldedToolbarManager.LJIIIIZZ.subscribe(new AConsumerS119S0100000_32(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), new AConsumerS189S0000000_32(1));
        Disposable disposableSubscribe2 = c078v.LJIIIIZZ.subscribe(new AConsumerS119S0100000_32(c078v, 148), new AConsumerS189S0000000_32(2));
        this.mWidgetTasks.add(disposableSubscribe);
        this.mWidgetTasks.add(disposableSubscribe2);
    }

    @Override // X.C07GU
    public int getViewIndexById(int i) {
        ViewGroup containerView = getContainerView();
        if (containerView != null) {
            for (int i2 = 0; i2 < containerView.getChildCount(); i2++) {
                View childAt = containerView.getChildAt(i2);
                if (childAt != null) {
                    Object tag = childAt.getTag(R.id._1fl_res_0x7f0ab2a1);
                    if ((tag instanceof Integer) && ((Integer) tag).intValue() == i) {
                        return i2;
                    }
                }
            }
            return -1;
        }
        return -1;
    }

    public void initUnfoldedList(List<ToolbarButton> list) {
        C1713006gX.LIZLLL().LJFF().LIZLLL(this.dataCenter, list);
        Iterator<ToolbarButton> it = list.iterator();
        while (it.hasNext()) {
            if (filterUnFoldToolbarButton(it.next())) {
                it.remove();
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public void onEnterClear(int i) {
        if (i != 4 && i != 16 && i != 32) {
            if (i == 1 && !this.isAnchor && this.mExpand != null && this.mExpandConfig.LIZ()) {
                this.mExpand.LJIIIIZZ = true;
                return;
            }
            return;
        }
        View view = this.contentView;
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public void onExitClear(int i) {
        if (i != 4 && i != 16 && i != 32) {
            if (i == 1 && !this.isAnchor && this.mExpand != null && this.mExpandConfig.LIZ()) {
                this.mExpand.LJIIIIZZ = false;
                return;
            }
            return;
        }
        View view = this.contentView;
        if (view == null) {
            return;
        }
        view.setVisibility(0);
    }

    private void setMaskContainerGoneTimer(Room room) {
        ViewGroup viewGroup;
        if (C1576390r10.LIZJ(room, isScreenPortrait()) && (viewGroup = this.maskContainer) != null && viewGroup.getVisibility() != 8) {
            Long value = new SettingKey<Long>() { // from class: X.04W0
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Disposable disposableSubscribe = Observable.timer(value.longValue(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32(this, 153));
            this.maskContainerGoneDisposable = disposableSubscribe;
            this.mWidgetTasks.add(disposableSubscribe);
        }
    }

    private void translateButton(boolean z) {
        int iLIZJ;
        int iLIZJ2;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return;
        }
        Room room = (Room) dataCenter.get("data_room", (String) null);
        if (C1625406Hx.LIZ(this.dataCenter)) {
            View view = this.contentView;
            if (z) {
                iLIZJ2 = C1621630sBy.LIZJ(100.0f);
            } else {
                iLIZJ2 = C1621630sBy.LIZJ(0.0f);
            }
            translateY(view, iLIZJ2);
            return;
        }
        translateExceptVisibleButton(z, room);
        if (!room.isMergeVSRoom() && !VSMediaUIConfigHelper.LIZJ(this.dataCenter)) {
            return;
        }
        for (int i = 0; i < this.mToolbarContainer.getChildCount(); i++) {
            View childAt = this.mToolbarContainer.getChildAt(i);
            if (childAt.getTag() == ToolbarButton.VS_SELECT_EPISODE || childAt.getTag() == ToolbarButton.MULTI_CAMERA_LINKED_ROOM) {
                if (z) {
                    iLIZJ = C1621630sBy.LIZJ(100.0f);
                } else {
                    iLIZJ = C1621630sBy.LIZJ(0.0f);
                }
                translateY(childAt, iLIZJ);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onInit(Object... objArr) {
        ViewGroup viewGroup;
        this.mToolbarContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ej);
        this.maskContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.m_y_res_0x7f0a5977);
        if (new SettingKey<Boolean>() { // from class: X.080p
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && C1576390r10.LIZIZ() && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.sgq)) != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
        }
        if (C1808706vy.LIZIZ(Boolean.valueOf(this.isAnchor))) {
            LayoutParamExtensionsKt.LJIIJ(this.mToolbarContainer, C1621630sBy.LIZJ(38.0f));
        }
        if (!this.isAnchor && this.mExpandConfig.LIZ()) {
            this.mExpand = new C1228620hy5(this.mToolbarContainer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: doWithRoomEnter, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$prepareViewOnLoad$3(IRoom iRoom) {
        Room room = (Room) ModelXCastToKt.toModel(iRoom);
        if ((C04LP.LIZ.getValue().booleanValue() && room.isGameCPRoom()) || C1469950oFK.LIZ(room)) {
            if (this.hasDoWithRoomEnter) {
                return;
            } else {
                this.hasDoWithRoomEnter = true;
            }
        }
        loadIndependentBehaviorsOnEnterRoom();
        if (new SSettingKey<Boolean>() { // from class: X.0s4R
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() && room != null) {
            boolean zIsHasCommerceGoods = room.isHasCommerceGoods();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hasCommerceGoods=");
            sb.append(zIsHasCommerceGoods);
            ALogger.i("LiveToolbarWidget", StringBuilderCache.release(sb));
            if (zIsHasCommerceGoods) {
                this.dataCenter.lambda$put$1("cmd_specific_widget_loaded", ProfileManager.VERSION);
            }
        } else {
            this.dataCenter.lambda$put$1("cmd_specific_widget_loaded", ProfileManager.VERSION);
        }
        BottomToolbarViewModel bottomToolbarViewModelLIZ = C1817306xM.LIZ(this.dataCenter);
        if (!C1622200sCt.LIZ(this.dataCenter) && NewCommonSlotOpt.LIZIZ() && bottomToolbarViewModelLIZ != null && room != null) {
            C1617190s4o container = C1617190s4o.LIZ;
            Intrinsics.checkNotNullParameter(container, "container");
            InterfaceC1623120sEN interfaceC1623120sEN = bottomToolbarViewModelLIZ.i;
            if (interfaceC1623120sEN != null) {
                interfaceC1623120sEN.ow(container, this);
            }
            C1617210s4q container2 = C1617210s4q.LIZ;
            Intrinsics.checkNotNullParameter(container2, "container");
            InterfaceC1623120sEN interfaceC1623120sEN2 = bottomToolbarViewModelLIZ.i;
            if (interfaceC1623120sEN2 != null) {
                interfaceC1623120sEN2.ow(container2, null);
            }
            bottomToolbarViewModelLIZ.Yk1(room, getToolbarInitLoadListener(room));
            setMaskContainerGoneTimer(room);
        }
        if (C1622200sCt.LIZ(this.dataCenter)) {
            if (this.tbContext != null) {
                new C1813906wo().LJ(this.dataCenter, getContext(), this.tbContext.gn());
            }
            InterfaceC1616940s4P interfaceC1616940s4P = this.processService;
            if (interfaceC1616940s4P != null) {
                interfaceC1616940s4P.LJL(room);
            }
        }
        IAnimationScheduler.Companion companion = IAnimationScheduler.LLJILJIL;
        DataCenter dataCenter = this.dataCenter;
        companion.getClass();
        IAnimationScheduler iAnimationSchedulerLIZ = IAnimationScheduler.Companion.LIZ(dataCenter);
        initAnimSuppress(iAnimationSchedulerLIZ);
        if (IAnimationScheduler.Companion.LIZJ() && iAnimationSchedulerLIZ != null) {
            iAnimationSchedulerLIZ.Jk0();
        }
        if (AnchorRoomLoadOptConfig.openOpt() && this.isAnchor) {
            AnchorMainPostOptUtils.post("after_toolbar_load", new ARunnableS368S0100000_32(this, 3));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object... objArr) {
        ALogger.i("toolbar_widget", "onLoad");
        RoomContext dataContext = getDataContext();
        ToolbarLoadTimeStatsVM.Companion.LIZIZ(dataContext).Oz0("toolbar_start");
        this.skipClearForReload = false;
        C078V c078vLJFF = C1673506aA.LJFF();
        this.mUnfoldedToolbarManager = c078vLJFF;
        this.mViewMap = c078vLJFF.LIZJ;
        c078vLJFF.LJIIL = true;
        c078vLJFF.LJJIII(this.dataCenter);
        this.isAnchor = ((Boolean) this.dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue();
        initTbArch();
        initEvents();
        initMaskContainerIfNeed();
        View view = null;
        if (getLoadedEnvironment() == AbsMergeWidget.MergeWidgetEnvironment.PREVIEW) {
            prepareViewOnLoad();
        } else {
            C1GQ6 c1gq6 = new C1GQ6() { // from class: X.0s4N
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.prepareViewOnLoad();
                    LIZIZ(true);
                }

                {
                    super("toolbar_widget_load");
                }
            };
            if (dataContext != null) {
                if (C1539405td.LIZ.getValue().booleanValue()) {
                    if (C1576390r10.LIZ((IRoom) this.dataCenter.get("data_room", (String) null), isScreenPortrait())) {
                        ALogger.i("LiveToolbarWidget", "LiveToolbarWidget setWidgetVisible INVISIBLE");
                        UIUtils.setViewVisibility(this.contentView, 4);
                    } else {
                        UIUtils.setViewVisibility(this.contentView, 0);
                    }
                } else {
                    dataContext.qn1().LIZ(new AObjectS199S0200000_32(this, c1gq6, 1));
                }
            }
        }
        if (!this.isAnchor && this.mExpand != null && this.mExpandConfig.LIZ()) {
            C1228620hy5 c1228620hy5 = this.mExpand;
            boolean zBooleanValue = ((Boolean) this.dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue();
            c1228620hy5.LJIIIZ = zBooleanValue;
            if (c1228620hy5.LIZLLL.LIZ() && zBooleanValue) {
                Object parent = c1228620hy5.LIZ.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                }
                c1228620hy5.LIZJ = view;
                if (view != null) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS628S0100000_22(c1228620hy5, 3));
                }
                c1228620hy5.LJII.set(false);
                c1228620hy5.LIZ();
            }
        }
    }

    public void showBubbleOnToolbarIcon(C2428109Wq c2428109Wq) {
        ImageModel imageModel;
        C0A11 c0a11 = c2428109Wq.e;
        String str = c0a11.LIZ;
        Text text = c0a11.LIZIZ;
        ImageModel imageModel2 = null;
        if (text == C0A11.LJIIIZ) {
            text = null;
        }
        String str2 = c0a11.LIZJ;
        int i = c0a11.LIZLLL;
        FlexImageStruct flexImageStruct = c0a11.LJ;
        if (flexImageStruct != null && flexImageStruct.getUrlList() != null && c0a11.LJ.getUrlList().size() > 0) {
            imageModel = new ImageModel(c0a11.LJ.getUri(), c0a11.LJ.getUrlList());
        } else {
            imageModel = null;
        }
        ImageModel imageModel3 = c0a11.LJFF;
        if (imageModel3 != null && imageModel3.getUrls() != null && c0a11.LJFF.getUrls().size() > 0) {
            imageModel2 = c0a11.LJFF;
        }
        IconBubbleCommand iconBubbleCommand = new IconBubbleCommand(str, text, str2, i, imageModel, imageModel2, c2428109Wq.b, c2428109Wq.d, c2428109Wq.c, 1, c0a11.LJI, c0a11.LJII, c0a11.LJIIIIZZ);
        int i2 = c2428109Wq.a;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 6) {
                            if (i2 == 7) {
                                C1673506aA.LJFF().LIZLLL(ToolbarButton.PK, iconBubbleCommand);
                                return;
                            }
                            return;
                        }
                        C1673506aA.LJFF().LIZLLL(ToolbarButton.BROADCAST_EFFECT, iconBubbleCommand);
                        return;
                    }
                    C1673506aA.LJFF().LIZLLL(ToolbarButton.MORE, iconBubbleCommand);
                    return;
                }
                C1673506aA.LJFF().LIZLLL(ToolbarButton.INTERACT_GAME, iconBubbleCommand);
                return;
            }
            C1673506aA.LJFF().LIZLLL(ToolbarButton.FAST_GIFT, iconBubbleCommand);
            return;
        }
        C1673506aA.LJFF().LIZLLL(ToolbarButton.GIFT, iconBubbleCommand);
    }

    private void onToolbarItemMessage(C2428109Wq c2428109Wq) {
        long id;
        RoomContext dataContext = getDataContext();
        String userId = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr();
        if (dataContext != null) {
            id = dataContext.getRoom().getValue().getId();
        } else {
            id = 0;
        }
        int i = c2428109Wq.b;
        if (i == 1 || i == 2 || i == 3) {
            if (c2428109Wq.f != null) {
                SimpleDateFormat simpleDateFormat = C535290KsG.LIZ;
                String roomId = String.valueOf(id);
                C09VT behaviourParams = c2428109Wq.f;
                Intrinsics.checkNotNullParameter(userId, "userId");
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                Intrinsics.checkNotNullParameter(behaviourParams, "behaviourParams");
                try {
                    if (!C311760C3v.LIZ(behaviourParams.LIZIZ)) {
                        String str = behaviourParams.LIZ;
                        String str2 = C535290KsG.LIZ.format(new Date());
                        PluginProperty<Map<String, Map<String, Double>>> pluginProperty = LivePluginProperties.LIVE_TOOLBAR_ITEM_BUBBLE_RECORD;
                        Map<String, Map<String, Double>> mapLIZ = pluginProperty.LIZ();
                        Map<String, Double> map = mapLIZ.get(str);
                        if (map == null) {
                            Intrinsics.checkNotNull(mapLIZ);
                            HashMap map2 = new HashMap();
                            Intrinsics.checkNotNull(str2);
                            C535290KsG.LIZIZ(str, str2, userId, roomId, map2);
                            mapLIZ.put(str, map2);
                            pluginProperty.getClass();
                            C289910BHu.LJ(pluginProperty, mapLIZ);
                        } else {
                            for (C09W8 c09w8 : behaviourParams.LIZIZ) {
                                if (!C311760C3v.LIZ(c09w8.LIZ())) {
                                    long jLongValue = ((Number) ((ArrayList) c09w8.LIZ()).get(0)).longValue();
                                    int i2 = c09w8.LIZ;
                                    Intrinsics.checkNotNull(str2);
                                    Double d = map.get(C535290KsG.LIZ(i2, str, str2, userId, roomId));
                                    if (d != null && d.doubleValue() >= jLongValue) {
                                        return;
                                    }
                                }
                            }
                            Intrinsics.checkNotNull(mapLIZ);
                            Intrinsics.checkNotNull(str2);
                            C535290KsG.LIZIZ(str, str2, userId, roomId, map);
                            mapLIZ.put(str, map);
                            PluginProperty<Map<String, Map<String, Double>>> pluginProperty2 = LivePluginProperties.LIVE_TOOLBAR_ITEM_BUBBLE_RECORD;
                            pluginProperty2.getClass();
                            C289910BHu.LJ(pluginProperty2, mapLIZ);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.mes.mes29", "canact", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
            if (c2428109Wq.a != 4 && !C311760C3v.LIZ(C1596160rWt.LIZLLL(c2428109Wq.e.LIZIZ))) {
                downLoadIcon(c2428109Wq);
            } else {
                showBubbleOnToolbarIcon(c2428109Wq);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        Pair pair;
        Object first;
        if (kVData != null && kVData.getKey() != null && kVData.getData() != null) {
            String key = kVData.getKey();
            key.getClass();
            int i = 0;
            int i2 = 1;
            switch (key.hashCode()) {
                case -1755796428:
                    if (key.equals("cmd_hide_other_toolbar")) {
                        final boolean zBooleanValue = ((Boolean) kVData.getData(Boolean.FALSE)).booleanValue();
                        hideOtherView(zBooleanValue);
                        C1630906Ka.LIZ(Integer.valueOf(this.dataCenter.hashCode())).LIZIZ(new C1528505rs(zBooleanValue) { // from class: X.06EU
                        });
                        break;
                    }
                    break;
                case -1548871708:
                    if (key.equals("cmd_hide_in_douyin_commerce")) {
                        if (((Boolean) kVData.getData()).booleanValue()) {
                            this.contentView.setVisibility(4);
                            break;
                        } else {
                            this.contentView.setVisibility(0);
                            break;
                        }
                    }
                    break;
                case -968289056:
                    if (key.equals("cmd_toolbar_visibility_controller") && (pair = (Pair) kVData.getData()) != null && (first = pair.getFirst()) != ToolbarButton.GAME_GUESS.extended() && first != ToolbarButton.OPEN_PLATFORM_LYNX_GAME.extended()) {
                        int iIntValue = ((Integer) pair.getSecond()).intValue();
                        View view = this.mViewMap.get(first);
                        if (view != null) {
                            if (iIntValue == 0) {
                                UIUtils.setViewVisibility(view, 8);
                                this.mVisiableViews.add(view);
                                break;
                            } else {
                                this.mVisiableViews.remove(view);
                                break;
                            }
                        }
                    }
                    break;
                case -91258461:
                    if (key.equals("cmd_toolbar_fast_start_live")) {
                        boolean zBooleanValue2 = ((Boolean) kVData.getData()).booleanValue();
                        this.isClearToolbarData = zBooleanValue2;
                        if (zBooleanValue2) {
                            ALogger.i("LiveToolbarWidget", "onChange clear.");
                            C1673506aA.LJ();
                            break;
                        }
                    }
                    break;
                case 309908432:
                    if (key.equals("data_media_introduction_showing")) {
                        boolean zBooleanValue3 = ((Boolean) kVData.getData()).booleanValue();
                        View view2 = this.contentView;
                        if (zBooleanValue3) {
                            i = 4;
                        }
                        view2.setVisibility(i);
                        break;
                    }
                    break;
                case 436352130:
                    if (key.equals("cmd_toolbar_reload")) {
                        this.skipClearForReload = ((Boolean) kVData.getData()).booleanValue();
                        break;
                    }
                    break;
                case 912007817:
                    if (key.equals("cmd_special_dialog_show")) {
                        if (((Boolean) kVData.getData()).booleanValue()) {
                            this.contentView.setAlpha(0.5f);
                            break;
                        } else {
                            this.contentView.setAlpha(1.0f);
                            break;
                        }
                    }
                    break;
                case 919040494:
                    if (key.equals("data_live_mini_app_commerce_status") && this.isAnchor) {
                        C1460190nza c1460190nza = (C1460190nza) kVData.getData();
                        JsonObject jsonObject = new JsonObject();
                        if (c1460190nza.LIZJ() != 1) {
                            i2 = 2;
                        }
                        jsonObject.addProperty("anchor_has_promotion_games", Integer.valueOf(i2));
                        ((IBrowserService) ServiceManager.getService(IBrowserService.class)).registerOrNotifyState(new AbstractC290090BIm<JsonObject>() { // from class: X.0BIl
                        }, jsonObject);
                        NewCommonSlotOpt.LIZIZ();
                        break;
                    }
                    break;
                case 1060055221:
                    if (key.equals("data_keyboard_status")) {
                        if (((Boolean) kVData.getData()).booleanValue()) {
                            this.contentView.setVisibility(4);
                            break;
                        } else {
                            this.contentView.setVisibility(0);
                            this.mShouldShowKeyboard = false;
                            break;
                        }
                    }
                    break;
                case 1883240861:
                    if (key.equals("data_is_hiding_landscape_buttons") && C1617020s4X.LIZ.getValue().LJ() && !C1625406Hx.LIZ(this.dataCenter)) {
                        translateButton(((Boolean) kVData.getData()).booleanValue());
                        break;
                    }
                    break;
                case 1939188655:
                    if (key.equals("data_screen_record_is_open")) {
                        if (((Boolean) kVData.getData()).booleanValue() || this.mShouldShowKeyboard) {
                            i = 4;
                        }
                        this.contentView.setVisibility(i);
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$onLoad$0(C1GQ6 c1gq6, DelegateWidgetLoadTaskScheduler delegateWidgetLoadTaskScheduler) {
        delegateWidgetLoadTaskScheduler.scheduleP0WidgetLoadTask(c1gq6, new IWidgetVisibilityControl() { // from class: X.0r0g
            @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
            public final void setWidgetInVisible() {
                UIUtils.setViewVisibility(this.LIZ.contentView, 4);
                ALogger.i("LiveToolbarWidget", "LiveToolbarWidget setWidgetInVisible INVISIBLE");
            }

            @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
            public final void setWidgetVisible() {
                if (C1576390r10.LIZ((IRoom) this.LIZ.dataCenter.get("data_room", (String) null), this.LIZ.isScreenPortrait())) {
                    ALogger.i("LiveToolbarWidget", "LiveToolbarWidget setWidgetVisible INVISIBLE");
                    UIUtils.setViewVisibility(this.LIZ.contentView, 4);
                } else {
                    UIUtils.setViewVisibility(this.LIZ.contentView, 0);
                }
            }
        });
        return null;
    }

    @Override // X.InterfaceC1621920sCR
    public void putView2ToolbarManager(ToolbarButton toolbarButton, View view) {
        Map<ExtendedToolbarButton, View> map;
        if (toolbarButton != null && view != null && (map = this.mViewMap) != null) {
            map.put(toolbarButton.extended(), view);
        }
    }

    private void autoAddToFirstWhenError(ViewGroup viewGroup, View view) {
        if (C1408710meY.LIZ.getValue().booleanValue()) {
            viewGroup.addView(view, 0);
        }
    }

    public static void lambda$registerButtonDisableEvent$10(C078V c078v, C1671606Zr c1671606Zr) {
        View view = (View) ((HashMap) c078v.LIZJ).get(c1671606Zr.LIZ);
        if (view != null) {
            if (c1671606Zr.LIZIZ) {
                view.setAlpha(0.64f);
            } else {
                view.setAlpha(1.0f);
            }
        }
    }

    private void translateY(View view, int i) {
        if (view == null) {
            return;
        }
        view.animate().setDuration(200L).translationY(i).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$configToolbarViews$12(int i, LayoutInflater layoutInflater) {
        if (AnchorRoomLoadOptConfig.openOpt() && i >= this.mUnfoldedList.size()) {
            return;
        }
        ToolbarButton toolbarButton = this.mUnfoldedList.get(i);
        C1673606aB c1673606aBLIZ = ExtendedToolbarButton.LIZ(toolbarButton);
        c1673606aBLIZ.d = i;
        View viewConfigToView = configToView(layoutInflater, toolbarButton, this.mToolbarContainer);
        this.mViewMap.put(c1673606aBLIZ, viewConfigToView);
        ViewParent parent = viewConfigToView.getParent();
        if (parent instanceof ViewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, viewConfigToView);
        }
        this.mToolbarContainer.addView(viewConfigToView);
        this.mUnfoldedToolbarManager.LJJII(viewConfigToView, c1673606aBLIZ);
    }

    private void translateExceptVisibleButton(boolean z, Room room) {
        float f;
        if (LIVE_LANDSCAPE_OPT_CONFIG.INSTANCE.getValue().LIZ() && !room.isMediaRoom()) {
            for (int i = 0; i < this.mToolbarContainer.getChildCount(); i++) {
                View childAt = this.mToolbarContainer.getChildAt(i);
                if (childAt.getTag() == ToolbarButton.SWITCH_VIDEO_QUALITY) {
                    if (z) {
                        f = 100.0f;
                    } else {
                        f = 0.0f;
                    }
                    translateY(childAt, C1621630sBy.LIZJ(f));
                }
            }
        }
    }

    @Override // X.InterfaceC1621920sCR
    public View createCustomView(int i, ToolbarButton toolbarButton) {
        if (toolbarButton == null) {
            return null;
        }
        View viewConfigToView = configToView(getLayoutInflate(), toolbarButton, getContainerView());
        viewConfigToView.setTag(R.id._1fl_res_0x7f0ab2a1, Integer.valueOf(i));
        this.mViewMap.put(toolbarButton.extended(), viewConfigToView);
        return viewConfigToView;
    }

    private void applyDynamicButtons(ToolbarButton toolbarButton, View view) {
        if (ENABLE_DYNAMIC_TOOLBAR_BUTTON.INSTANCE.getValue().booleanValue() && this.mUnfoldedToolbarManager != null) {
            C078W c078wLJIILIIL = this.mUnfoldedToolbarManager.LJIILIIL(toolbarButton);
            if (c078wLJIILIIL instanceof InterfaceC1702206en) {
                InterfaceC1702206en interfaceC1702206en = (InterfaceC1702206en) c078wLJIILIIL;
                Maybe<String> title = interfaceC1702206en.getTitle();
                CompositeDisposable compositeDisposable = this.mWidgetTasks;
                Maybe<String> maybeObserveOn = title.observeOn(AndroidSchedulers.mainThread());
                Objects.requireNonNull(view);
                compositeDisposable.add(maybeObserveOn.subscribe(new AConsumerS119S0100000_32(view, 140)));
                this.mWidgetTasks.add(interfaceC1702206en.getIcon().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32(view, 146)));
            }
        }
    }

    private int getIndexOfId(int i, ViewGroup viewGroup) {
        List list = (List) new ToolbarRuleUtil.Rule(this.dataCenter).LIZJ.getValue();
        int iIndexOf = list.indexOf(Integer.valueOf(i));
        if (iIndexOf == -1) {
            return -1;
        }
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt != null) {
                Object tag = childAt.getTag(R.id._1fl_res_0x7f0ab2a1);
                if (tag instanceof Integer) {
                    int iIndexOf2 = list.indexOf(Integer.valueOf(((Integer) tag).intValue()));
                    if (iIndexOf2 > iIndexOf) {
                        return i2;
                    }
                    if (iIndexOf2 == iIndexOf) {
                    }
                }
                return -1;
            }
        }
        return viewGroup.getChildCount();
    }

    private void initMaskContainer(ViewGroup viewGroup, int i) {
        if (viewGroup == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add maskView, count: ");
        sb.append(i);
        ALogger.i("LiveToolbarWidget", StringBuilderCache.release(sb));
        if (i == 0) {
            UIUtils.setViewVisibility(viewGroup, 8);
            return;
        }
        while (i > 0) {
            View view = new View(this.context);
            view.setBackgroundResource(R.drawable.__res_0x7f086567);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(C1621630sBy.LIZJ(38.0f), C1621630sBy.LIZJ(38.0f));
            marginLayoutParams.setMargins(C1621630sBy.LIZJ(8.0f), 0, 0, 0);
            viewGroup.addView(view, marginLayoutParams);
            i--;
        }
    }

    private void initPaidLiveTicketStatus(C1460190nza c1460190nza, Room room) {
        PaidLiveData paidLiveData;
        if (room != null && (paidLiveData = room.paidLiveData) != null && paidLiveData.getTicketSession() != null) {
            this.dataCenter.lambda$put$1("data_paid_live_sell_ticket_id", String.valueOf(room.paidLiveData.getTicketSession().getTicketId()));
            c1460190nza.getClass();
            c1460190nza.LJII = false;
        }
        RoomContext dataContext = getDataContext();
        if (dataContext != null) {
            this.dataCenter.lambda$put$1("data_paid_live_sell_ticket_owner_id", ((Long) ((InterfaceC1162304Zu) dataContext.v6.LIZ(dataContext, MiddlewareRoomContext.z8[197])).getValue()).toString());
        }
    }

    @Override // X.InterfaceC1621920sCR
    public int attachToContainer(int i, View view) {
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
        }
        ViewGroup containerView = getContainerView();
        if (containerView != null) {
            int indexOfId = getIndexOfId(i, containerView);
            if (indexOfId != -1) {
                containerView.addView(view, indexOfId);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("add ");
                sb.append(i);
                sb.append(" view at ");
                sb.append(indexOfId);
                ALogger.i("LiveToolbarWidget", StringBuilderCache.release(sb));
                return indexOfId;
            }
            autoAddToFirstWhenError(containerView, view);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("add view error.");
            sb2.append(i);
            ALogger.e("LiveToolbarWidget", StringBuilderCache.release(sb2));
            return indexOfId;
        }
        ALogger.i("LiveToolbarWidget", "container is null error.");
        return 0;
    }

    public void hideVisibleView(boolean z, List<ToolbarButton> list) {
        if (z) {
            if (this.isHideOther) {
                return;
            }
            this.isHideOther = true;
            this.mVisiableViews.clear();
            for (ToolbarButton toolbarButton : list) {
                View view = this.mViewMap.get(ExtendedToolbarButton.LIZ(toolbarButton));
                if (view != null && toolbarButton != ToolbarButton.GAME_EXIT && toolbarButton != ToolbarButton.MORE && toolbarButton != ToolbarButton.GAME_GUESS && toolbarButton != ToolbarButton.OPEN_PLATFORM_LYNX_GAME && view.getVisibility() == 0) {
                    view.setVisibility(8);
                    this.mVisiableViews.add(view);
                }
            }
            return;
        }
        if (!this.isHideOther) {
            return;
        }
        this.isHideOther = false;
        for (View view2 : this.mVisiableViews) {
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
        this.mVisiableViews.clear();
    }

    private void reportGameCpToolbarError(ToolbarButton toolbarButton, View view) {
        String strName;
        InterfaceC1622060sCf interfaceC1622060sCf;
        InterfaceC1618680s7D interfaceC1618680s7DOc;
        C1888507Lc c1888507LcGa;
        int i;
        try {
            DataCenter dataCenter = this.dataCenter;
            Boolean bool = Boolean.FALSE;
            if (!((Boolean) dataCenter.get("data_gamecp_remove_toolbar_event", (String) bool)).booleanValue() && !((Boolean) this.dataCenter.get("data_has_orientation_change", (String) bool)).booleanValue() && ServiceManager.getService(IHostGameCP.class) != null && ((IHostGameCP) ServiceManager.getService(IHostGameCP.class)).getGameCpLiveService() != null) {
                if (getLoadedEnvironment() == AbsMergeWidget.MergeWidgetEnvironment.PREVIEW) {
                    strName = ILiveRoomControllerProvider.ProviderSource.PREVIEW.name();
                } else {
                    strName = ILiveRoomControllerProvider.ProviderSource.DEFAULT.name();
                }
                String strLIZ = C1130704Nq.LIZ(((Integer) this.dataCenter.get("room_controller_unique_key", (String) 0)).intValue(), getRoomId());
                Pair<Boolean, Boolean> pairIsGameCpToolbarShowSuccess = ((IHostGameCP) ServiceManager.getService(IHostGameCP.class)).getGameCpLiveService().isGameCpToolbarShowSuccess(getRoomId(), strLIZ, strName);
                boolean zBooleanValue = pairIsGameCpToolbarShowSuccess.getFirst().booleanValue();
                boolean zBooleanValue2 = pairIsGameCpToolbarShowSuccess.getSecond().booleanValue();
                if (zBooleanValue && !zBooleanValue2) {
                    Integer numValueOf = Integer.valueOf((int) toolbarButton.getId());
                    Object tag = view.getTag(R.id._1fl_res_0x7f0ab2a1);
                    if (tag instanceof Integer) {
                        numValueOf = (Integer) tag;
                    }
                    BottomToolbarViewModel bottomToolbarViewModelLIZ = C1817306xM.LIZ(this.dataCenter);
                    if (((bottomToolbarViewModelLIZ != null && (c1888507LcGa = bottomToolbarViewModelLIZ.Ga(numValueOf.intValue())) != null) || (C1622200sCt.LIZ(this.dataCenter) && (interfaceC1622060sCf = this.tbContext) != null && (interfaceC1618680s7DOc = interfaceC1622060sCf.oc()) != null && (c1888507LcGa = interfaceC1618680s7DOc.Ga(numValueOf.intValue())) != null)) && (i = c1888507LcGa.LIZ) == 5) {
                        C1940607c9.LIZ(String.valueOf(i), this.dataCenter, c1888507LcGa.LJIIJJI.LIZIZ, ErrorReason.REMOVE_GAMECP_TOOLBAR_VIEW_ON_UNLOAD.getValue(), "");
                        ((IHostGameCP) ServiceManager.getService(IHostGameCP.class)).getGameCpLiveService().sendGameCpToolbarCancelEvent(getRoomId(), strLIZ, strName);
                        this.dataCenter.lambda$put$1("data_gamecp_remove_toolbar_event", Boolean.TRUE);
                    }
                }
            }
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.liv56", "rgacptoo2er", "java/lang/ClassCastException", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1621920sCR
    public void onChildViewChanged(boolean z, int i, View view) {
        if (!this.isAnchor && this.mExpand != null && this.mExpandConfig.LIZ()) {
            this.mExpand.LIZ();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0124, code lost:
    
        if ((true ^ r0.isEmpty()) != false) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View configToView(android.view.LayoutInflater r18, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r19, android.view.ViewGroup r20) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget.configToView(android.view.LayoutInflater, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton, android.view.ViewGroup):android.view.View");
    }
}
