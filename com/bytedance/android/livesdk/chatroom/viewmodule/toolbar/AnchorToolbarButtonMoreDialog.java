package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import X.AbstractC18532077n;
import X.C06RT;
import X.C071K;
import X.C077Q;
import X.C077S;
import X.C078V;
import X.C078W;
import X.C07B0;
import X.C07BA;
import X.C07C6;
import X.C07CD;
import X.C07CH;
import X.C07CJ;
import X.C07CX;
import X.C07F3;
import X.C0XNL;
import X.C1254790ieI;
import X.C1486070ofK;
import X.C1552705vm;
import X.C1566205xx;
import X.C1621630sBy;
import X.C1673506aA;
import X.C1673606aB;
import X.C1768406pT;
import X.C1768506pU;
import X.C1771906q2;
import X.C1803506v8;
import X.C1806106vY;
import X.C1806206vZ;
import X.C1807106vi;
import X.C1807406vl;
import X.C18507076o;
import X.C18523077e;
import X.C18527077i;
import X.C1860007Ad;
import X.C1864707By;
import X.C1865307Ce;
import X.C1875007Fx;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C289910BHu;
import X.InterfaceC1443380nYT;
import X.InterfaceC18594079x;
import X.InterfaceC269820Ab3;
import Y.AConsumerS91S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.ui.RedDotView;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarAudioCommentBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils.RedDotHelper;
import com.bytedance.android.livesdk.common.LiveViewStub;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.reddot.RedDotDelegate;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.DialogUIHelper;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IFloatWindowDegradeManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AnchorToolbarButtonMoreDialog extends CommonStandardBottomDialog implements View.OnClickListener, InterfaceC18594079x, Observer<KVData> {
    public final float DISABLED_ALPHA;
    public final String TAG;
    public final TreeSet<RedDotDelegate> allRedDotDelegate;
    public ArrayList<C1806206vZ> buttonList;
    public final C1864707By configListener;
    public boolean giftIconisShowing;
    public final AbstractC18532077n layoutStrategy;
    public ViewGroup mContainer;
    public DataCenter mDataCenter;
    public final CompositeDisposable mDialogTasks;
    public GridLayout mGridLayout;
    public GridLayout mInteractGridLayout;
    public final boolean mIsAnchor;
    public Room mRoom;
    public TextView mTitleView;
    public final C078V mToolbarManager;
    public final Map<ToolbarButton, Integer> mappingRule;
    public long releaseId;
    public ToolbarDisableController toolbarDisableController;

    public int getItemContainerViewId() {
        return R.id.dj;
    }

    public int getItemDescViewId() {
        return R.id.kz1;
    }

    public int getItemIconViewId() {
        return R.id.icon;
    }

    public int getItemRedDotViewId() {
        return R.id.red_dot;
    }

    public int getItemTitleViewId() {
        return R.id.ob2;
    }

    public void onButtonLoaded() {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AnchorToolbarButtonMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    private final void initDialogUI() {
        DialogUIHelper.INSTANCE.updateUI(true, new ALambdaS834S0100000_3(this, 266));
    }

    private final boolean isBroadcastPaused() {
        BroadcastPauseEvent broadcastPauseEvent;
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null && (broadcastPauseEvent = (BroadcastPauseEvent) dataCenter.get("data_broadcast_pause_state", (String) null)) != null) {
            int i = broadcastPauseEvent.LIZ;
            if (i == 1 || i == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final void trackShowLog() {
        C078W c078wLJIIL;
        Iterator<C1806206vZ> it = this.buttonList.iterator();
        while (it.hasNext()) {
            C1806206vZ next = it.next();
            C078V c078v = this.mToolbarManager;
            if (c078v != null) {
                c078wLJIIL = c078v.LJIIL(next.a);
            } else {
                c078wLJIIL = null;
            }
            if (c078wLJIIL instanceof C07CX) {
                ((C07CX) c078wLJIIL).onShow();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (C07C6.LIZIZ(this.mIsAnchor)) {
            PluginProperty<Long> pluginProperty = C07B0.LIZ;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, -1L);
            C1673506aA.LJFF().LIZLLL(ToolbarButton.MORE, new C07BA(false));
        }
        C07F3.LIZLLL().LJI("MORE");
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            return this.layoutStrategy.LIZ(dataCenter);
        }
        if (C18523077e.LIZ.getValue().booleanValue()) {
            return R.layout.__res_0x7f0d3a3e;
        }
        return R.layout.__res_0x7f0d3a3d;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            C1860007Ad.LIZJ(dataCenter, !isLandscape());
        }
        loadAllToolbarButton();
        IFloatWindowDegradeManager iFloatWindowDegradeManager = (IFloatWindowDegradeManager) ServiceManager.getService(IFloatWindowDegradeManager.class);
        if (iFloatWindowDegradeManager != null) {
            iFloatWindowDegradeManager.checkDegradeForNative("more_panel");
        }
        DataCenter dataCenter2 = this.mDataCenter;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("data_anchor_more_dialog_show", Boolean.TRUE);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, android.app.Dialog
    public void show() {
        Window window = getWindow();
        if (window != null) {
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window2, ViewCompat.MEASURED_STATE_MASK);
        }
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            C1860007Ad.LIZ(dataCenter, getWindow());
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AnchorToolbarButtonMoreDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C07F3.LIZLLL().LIZIZ(this, "MORE");
        onDialogShow();
    }

    private final void loadAllToolbarButton() {
        GridLayout gridLayout;
        ArrayList<C1806206vZ> arrayList = this.buttonList;
        ArrayList arrayList2 = new ArrayList();
        Iterator<C1806206vZ> it = arrayList.iterator();
        while (it.hasNext()) {
            ToolbarButton toolbarButtonLIZ = it.next().LIZ();
            if (toolbarButtonLIZ != null) {
                arrayList2.add(toolbarButtonLIZ);
            }
        }
        List<ToolbarButton> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        adaptiveToolbarsDisable(this.buttonList);
        initRedDotSet(this.buttonList);
        final int itemWidth = getItemWidth(4);
        final LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        ViewGroup viewGroup = this.mContainer;
        if (viewGroup == null) {
            return;
        }
        GridLayout gridLayout2 = this.mGridLayout;
        if (gridLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(gridLayout2);
        }
        if (!this.layoutStrategy.LIZJ(mutableList, viewGroup, new Function2<ToolbarButton, GridLayout, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AnchorToolbarButtonMoreDialog$loadAllToolbarButton$result$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(ToolbarButton toolbarButton, GridLayout gridLayout3) {
                C1806206vZ next;
                ToolbarButton toolbarButton2 = toolbarButton;
                GridLayout gridLayout4 = gridLayout3;
                Intrinsics.checkNotNullParameter(toolbarButton2, "toolbarButton");
                Iterator<C1806206vZ> it2 = this.this$0.buttonList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (next.LIZ() == toolbarButton2) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1806206vZ c1806206vZ = next;
                if (c1806206vZ != null) {
                    this.this$0.loadToolbarButton(itemWidth, layoutInflaterFrom, c1806206vZ, gridLayout4);
                }
                return Unit.INSTANCE;
            }
        }) && (gridLayout = this.mGridLayout) != null) {
            Iterator<C1806206vZ> it2 = this.buttonList.iterator();
            while (it2.hasNext()) {
                loadToolbarButton(itemWidth, layoutInflaterFrom, it2.next(), gridLayout);
            }
        }
        onButtonLoaded();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        IScreenRotateService iScreenRotateService;
        this.mDialogTasks.clear();
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        C078V c078v = this.mToolbarManager;
        if (c078v != null) {
            c078v.LJJIIZI(false);
        }
        if (C1552705vm.LIZ.getValue().intValue() > 0 && (iScreenRotateService = (IScreenRotateService) ServiceManager.getService(IScreenRotateService.class)) != null) {
            iScreenRotateService.unregisterOnConfigChanged(this.mDataCenter, this.configListener);
        }
        super.onDetachedFromWindow();
        IFloatWindowDegradeManager iFloatWindowDegradeManager = (IFloatWindowDegradeManager) ServiceManager.getService(IFloatWindowDegradeManager.class);
        if (iFloatWindowDegradeManager != null) {
            iFloatWindowDegradeManager.checkRecoverForNative("more_panel", "dismiss");
        }
        DataCenter dataCenter2 = this.mDataCenter;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("data_anchor_more_dialog_show", Boolean.FALSE);
        }
    }

    private final void onCreateView() {
        Window window;
        int iMax;
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.container);
        this.mContainer = viewGroup;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, this);
        }
        ViewGroup viewGroup2 = this.mContainer;
        if (viewGroup2 != null) {
            viewGroup2.setImportantForAccessibility(2);
        }
        this.mGridLayout = (GridLayout) findViewById(R.id.j8y);
        findViewById(R.id.divider);
        this.mInteractGridLayout = (GridLayout) findViewById(R.id.l11);
        this.mTitleView = (TextView) findViewById(R.id.rjr);
        if (C1552705vm.LIZ.getValue().intValue() > 0) {
            IScreenRotateService iScreenRotateService = (IScreenRotateService) ServiceManager.getService(IScreenRotateService.class);
            if (iScreenRotateService != null) {
                iScreenRotateService.registerOnConfigChanged(this.mDataCenter, this.configListener);
            }
            if (this.buttonList.size() > 12) {
                if (new SSettingKey<Boolean>() { // from class: X.07CC
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    iMax = UtilityKotlinExtentionsKt.LJIIJ(484);
                } else {
                    iMax = Math.max(UtilityKotlinExtentionsKt.LJIIJ(300), C1621630sBy.LJIL() / 2);
                }
                ViewGroup viewGroup3 = this.mContainer;
                if (viewGroup3 != null) {
                    LayoutParamExtensionsKt.LJIIJ(viewGroup3, iMax);
                }
            }
        }
        if (getWindow() != null && (window = getWindow()) != null) {
            window.setDimAmount(0.0f);
        }
        initDialogUI();
    }

    public void onDialogShow() {
        String str;
        trackShowLog();
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_live_toolbarmore_dialog_dismiss", this);
        }
        String str2 = "tool_panel";
        if (!isButtonExisted(ToolbarButton.DOU_PLUS_PROMOTE) && !isButtonExisted(ToolbarButton.DOU_PLUS_PROMOTE_AUDIENCE) && ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
            if (this.mIsAnchor) {
                str = "tool_panel";
            } else {
                str = "share_panel";
            }
            AwemePaasTargetUtilsKt.call(new C07CH(str, 0, "10001", "未知原因"));
        }
        if (!((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
            AwemePaasTargetUtilsKt.call(new C07CH("share_panel", 0, "10000", "用户未登录"));
        }
        if (!isButtonExisted(ToolbarButton.REN_QI_BAO) && C077Q.LIZJ(this.mDataCenter) && ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
            if (!this.mIsAnchor) {
                str2 = "share_panel";
            }
            C1803506v8.LIZ(0, str2, "10001", "未知原因");
        }
        if (C077Q.LIZJ(this.mDataCenter) && !((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
            C1803506v8.LIZ(0, "share_panel", "10000", "用户未登录");
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AnchorToolbarButtonMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AnchorToolbarButtonMoreDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AnchorToolbarButtonMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonStandardBottomDialog);
        C1254790ieI.LIZ(commonStandardBottomDialog);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        onCreateView();
    }

    public final void setToolbarDisableController(ToolbarDisableController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.toolbarDisableController = controller;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AnchorToolbarButtonMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        Intrinsics.checkNotNull(commonStandardBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(commonStandardBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(commonStandardBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AnchorToolbarButtonMoreDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AnchorToolbarButtonMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(CommonStandardBottomDialog commonStandardBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AnchorToolbarButtonMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonStandardBottomDialog);
        } else {
            ModalEventMonitor.record(3, commonStandardBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AnchorToolbarButtonMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonStandardBottomDialog);
        }
    }

    private final void forceHideRedDotForMedia(View view) {
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null && DataCenterExtensionsKt.isBroadcastMedia(dataCenter)) {
            view.setVisibility(8);
        }
    }

    private final ArrayList<ExtendedToolbarButton> getExtendButtonList(List<C1806206vZ> list) {
        ArrayList<ExtendedToolbarButton> arrayList = new ArrayList<>();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1806206vZ) it.next()).a);
        }
        return arrayList;
    }

    private final int getItemWidth(int i) {
        if (PadConfigUtils.LIZJ()) {
            return (int) (UIUtils.dip2Px(getContext(), 375.0f) / i);
        }
        return C1621630sBy.LJJI() / i;
    }

    private final void initRedDotSet(ArrayList<C1806206vZ> arrayList) {
        if (C07C6.LIZ(this.mIsAnchor)) {
            this.allRedDotDelegate.clear();
            RedDotHelper.LIZIZ(getExtendButtonList(arrayList), this.mToolbarManager, this.allRedDotDelegate);
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        if (kVData != null && TextUtils.equals(kVData.getKey(), "cmd_live_toolbarmore_dialog_dismiss")) {
            dismiss();
        }
    }

    @Override // com.bytedance.android.livesdk.utils.IDataCenterInject
    public void setDataCenter(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.mDataCenter = dataCenter;
        this.mRoom = (Room) dataCenter.get("data_room", (String) null);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AnchorToolbarButtonMoreDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AnchorToolbarButtonMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(commonStandardBottomDialog);
        if (commonStandardBottomDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((commonStandardBottomDialog instanceof BottomSheetDialog) || (commonStandardBottomDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (commonStandardBottomDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(commonStandardBottomDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(commonStandardBottomDialog);
    }

    private final void adaptiveToolbarsDisable(List<C1806206vZ> list) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isPaused:");
        sb.append(isBroadcastPaused());
        ALogger.i(str, StringBuilderCache.release(sb));
        C078V c078v = this.mToolbarManager;
        if (c078v != null) {
            if (isBroadcastPaused()) {
                ArrayList<ExtendedToolbarButton> extendButtonList = getExtendButtonList(list);
                ToolbarDisableController toolbarDisableController = this.toolbarDisableController;
                if (toolbarDisableController != null) {
                    toolbarDisableController.LIZ(c078v, extendButtonList, AFLambdaS355S0000000_3.get$arr$(384));
                    return;
                }
                return;
            }
            ToolbarDisableController toolbarDisableController2 = this.toolbarDisableController;
            if (toolbarDisableController2 == null) {
                return;
            }
            toolbarDisableController2.LIZIZ(c078v);
        }
    }

    private final int getItemLayoutId(ExtendedToolbarButton extendedToolbarButton) {
        if (!DataCenterExtensionsKt.isBroadcastVideo(this.mDataCenter) && !DataCenterExtensionsKt.isBroadcastAudio(this.mDataCenter) && !DataCenterExtensionsKt.isBroadcastScreenRecord(this.mDataCenter) && !DataCenterExtensionsKt.isBroadcastThirdParty(this.mDataCenter) && !DataCenterExtensionsKt.isBroadcastMedia(this.mDataCenter)) {
            return R.layout.__res_0x7f0d4218;
        }
        return R.layout.__res_0x7f0d4211;
    }

    private final void initGiftRedDot(View view) {
        if (C07C6.LIZIZ(this.mIsAnchor) && (view instanceof RedDotView)) {
            ((RedDotView) view).LJIIIIZZ(new RedDot("more_gift", -1, 2, 4, -1), null, null, Boolean.valueOf(this.mIsAnchor));
        }
    }

    private final boolean isButtonExisted(ToolbarButton toolbarButton) {
        Iterator<C1806206vZ> it = this.buttonList.iterator();
        while (it.hasNext()) {
            ExtendedToolbarButton extendedToolbarButton = it.next().a;
            if ((extendedToolbarButton instanceof C1673606aB) && ((C1673606aB) extendedToolbarButton).i == toolbarButton) {
                return true;
            }
        }
        return false;
    }

    private final void revertGiftIconImage(View view) {
        if (view instanceof HSImageView) {
            view.setBackgroundResource(0);
            if (new SSettingKey<Boolean>() { // from class: X.07CB
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                ((SimpleDraweeView) view).setImageResource(R.drawable.__res_0x7f0869b1);
            } else {
                ((SimpleDraweeView) view).setImageResource(R.drawable.__res_0x7f0869af);
            }
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AnchorToolbarButtonMoreDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AnchorToolbarButtonMoreDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonStandardBottomDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(commonStandardBottomDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
                c2252541CzJ.LJIIIIZZ(commonStandardBottomDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(commonStandardBottomDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(commonStandardBottomDialog));
        }
    }

    public void com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AnchorToolbarButtonMoreDialog__onClick$___twin___(final View view) {
        Object tag;
        final C1806206vZ c1806206vZ;
        final ExtendedToolbarButton extendedToolbarButton;
        final C078W c078wLJIIL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String str;
        C078V c078v;
        Long lValueOf = null;
        String strLJIILJJIL = null;
        if (view != null) {
            tag = view.getTag();
        } else {
            tag = null;
        }
        if ((tag instanceof C1806206vZ) && (c1806206vZ = (C1806206vZ) tag) != null && (extendedToolbarButton = c1806206vZ.a) != null) {
            if (isBroadcastPaused() && (c078v = this.mToolbarManager) != null && c078v.LJIJ(extendedToolbarButton)) {
                ToastUtil.centerToast(R.string.__res_0x7f1191fe);
                return;
            }
            C078V c078v2 = this.mToolbarManager;
            if (c078v2 != null) {
                c078wLJIIL = c078v2.LJIIL(extendedToolbarButton);
            } else {
                c078wLJIIL = null;
            }
            C078V c078v3 = this.mToolbarManager;
            if (c078v3 != null && c078v3.LJIJ(extendedToolbarButton)) {
                C078V c078v4 = this.mToolbarManager;
                if (c078v4 != null) {
                    strLJIILJJIL = c078v4.LJIILJJIL(extendedToolbarButton);
                }
                if (!TextUtils.isEmpty(strLJIILJJIL)) {
                    ToastUtil.centerToast(strLJIILJJIL);
                    return;
                }
                return;
            }
            C1807106vi c1807106vi = c1806206vZ.k;
            if (c1807106vi != null && c1807106vi.LIZ()) {
                C1807106vi c1807106vi2 = c1806206vZ.k;
                if (c1807106vi2 != null) {
                    str = c1807106vi2.LIZIZ;
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    ToastUtil.centerToast(str);
                }
            }
            if (c078wLJIIL != null) {
                if (C07C6.LIZ(this.mIsAnchor)) {
                    if (view != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, getItemRedDotViewId());
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof RedDotView) {
                        ((RedDotView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).LJ();
                    }
                }
                if (C07C6.LIZIZ(this.mIsAnchor) && Intrinsics.areEqual(extendedToolbarButton.LJFF(), "BROADCAST_GIFT") && this.releaseId > 0) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof RedDotView) {
                        ((RedDotView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).LJ();
                    }
                }
                if (C07CD.LIZ.getValue().booleanValue()) {
                    HashMap<ToolbarButton, Integer> map = C077S.LIZ;
                    HashMap<ToolbarButton, Integer> map2 = C077S.LIZ;
                    Set<ToolbarButton> setKeySet = map2.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    if (CollectionsKt___CollectionsKt.contains(setKeySet, c1806206vZ.LIZ())) {
                        if (new SSettingKey<Boolean>() { // from class: X.07CF
                            {
                                Boolean bool = Boolean.TRUE;
                            }
                        }.getValue().booleanValue()) {
                            setCanceledOnTouchOutside(false);
                            setCancelable(false);
                        }
                        IMiddlewareBroadcastService iMiddlewareBroadcastService = (IMiddlewareBroadcastService) ServiceManager.getService(IMiddlewareBroadcastService.class);
                        if (iMiddlewareBroadcastService != null) {
                            Context context = view.getContext();
                            if (map2.get(c1806206vZ.LIZ()) != null) {
                                lValueOf = Long.valueOf(r0.intValue());
                            }
                            iMiddlewareBroadcastService.checkToolbarPermission(context, lValueOf, "live_detail", new InterfaceC269820Ab3() { // from class: X.07C5
                                @Override // X.InterfaceC269820Ab3
                                public final void LIZ(boolean z) {
                                    if (z) {
                                        c078wLJIIL.onClick(view);
                                    }
                                    this.clickFunc(extendedToolbarButton, view, c1806206vZ, c078wLJIIL);
                                }
                            });
                            return;
                        }
                        return;
                    }
                }
                c078wLJIIL.onClick(view);
                clickFunc(extendedToolbarButton, view, c1806206vZ, c078wLJIIL);
            }
        }
    }

    public static void com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AnchorToolbarButtonMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnchorToolbarButtonMoreDialog anchorToolbarButtonMoreDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AnchorToolbarButtonMoreDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anchorToolbarButtonMoreDialog, view);
        } else {
            OperateMonitor.onClick(view, anchorToolbarButtonMoreDialog.getClass().getName());
            com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AnchorToolbarButtonMoreDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anchorToolbarButtonMoreDialog, view);
        }
    }

    private final void initRedDotView(View view, C1806206vZ c1806206vZ) {
        RedDotDelegate redDotDelegate;
        if (C07C6.LIZ(this.mIsAnchor) && (view instanceof RedDotView) && (redDotDelegate = c1806206vZ.a.e) != null) {
            ((RedDotView) view).LJIIJ(redDotDelegate, Boolean.FALSE);
        }
    }

    private final boolean isListEqual(List<C1806206vZ> list, List<C1806206vZ> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!Intrinsics.areEqual(list.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // X.InterfaceC18594079x
    public void updateButton(List<C1806206vZ> list, boolean z) {
        if (list != null && (!list.isEmpty())) {
            if (isListEqual(this.buttonList, list)) {
                ALogger.i("AbsAudienceToolbarButtonMoreDialog", "all button same");
                return;
            }
            this.buttonList.clear();
            this.buttonList.addAll(list);
            if (z && isShowing()) {
                loadAllToolbarButton();
            }
        }
    }

    public static void com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AnchorToolbarButtonMoreDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnchorToolbarButtonMoreDialog anchorToolbarButtonMoreDialog, View view) {
        String simpleName;
        anchorToolbarButtonMoreDialog.com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AnchorToolbarButtonMoreDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(anchorToolbarButtonMoreDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.AnchorToolbarButtonMoreDialog", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_AnchorToolbarButtonMoreDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.07By] */
    public AnchorToolbarButtonMoreDialog(Context context, boolean z) {
        super(context, z, true, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "AbsAudienceToolbarButtonMoreDialog";
        this.buttonList = new ArrayList<>();
        this.allRedDotDelegate = new TreeSet<>();
        this.layoutStrategy = C18527077i.LIZ(Panel.MORE);
        C06RT c06rtLIZJ = C1673506aA.LIZJ();
        Intrinsics.checkNotNullExpressionValue(c06rtLIZJ, "folded(...)");
        this.mToolbarManager = c06rtLIZJ;
        this.mIsAnchor = true;
        this.mDialogTasks = new CompositeDisposable();
        this.releaseId = -1L;
        this.configListener = new C07CJ() { // from class: X.07By
            @Override // X.C07CJ, X.C07N6
            public final void LIZIZ(int i) {
                ALogger.i(this.LIZ.TAG, "onFoldScreenChange");
                try {
                    this.LIZ.dismiss();
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vie2.to.AnchorToolbarButtonMoreDialog$configListener$1", "onFoldScreenChange", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
        this.mappingRule = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(ToolbarButton.BGM, 3001), TuplesKt.to(ToolbarButton.FNA_GROUP, 3002), TuplesKt.to(ToolbarButton.FAN_GROUP_MANAGE, 3002), TuplesKt.to(ToolbarButton.COMMENT, 3003), TuplesKt.to(ToolbarButton.ADVANCE_ANNOUNCEMENT, 3007), TuplesKt.to(ToolbarButton.BROADCAST_INFO, 3051), TuplesKt.to(ToolbarButton.SHARE, 3053), TuplesKt.to(ToolbarButton.RECORD, 3056), TuplesKt.to(ToolbarButton.PUBLIC_SCREEN_SELECTED_MESSAGE, 3057), TuplesKt.to(ToolbarButton.PUBLIC_SCREEN_CONFIG, 3058), TuplesKt.to(ToolbarButton.BROADCAST_PAUSE, 3059), TuplesKt.to(ToolbarButton.BROADCAST_ADMIN, 3103), TuplesKt.to(ToolbarButton.STABLE_MODE, 3060), TuplesKt.to(ToolbarButton.MANAGE, 3104), TuplesKt.to(ToolbarButton.ANCHOR_CHAT_CHANNEL, 3061), TuplesKt.to(ToolbarButton.PUBLIC_SCREEN_AI_HELPER, 3062));
        this.DISABLED_ALPHA = 0.64f;
    }

    public final void clickFunc(ExtendedToolbarButton extendedToolbarButton, View view, C1806206vZ c1806206vZ, C078W c078w) {
        String string;
        ToolbarButton toolbarButton;
        C1806106vY.LIZ.LIZIZ(extendedToolbarButton.LJFF());
        renderIconRedDot(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot), extendedToolbarButton, null, c1806206vZ.LIZ(), c078w);
        InterfaceC1443380nYT broadcastDotManager = ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).getBroadcastDotManager();
        Integer num = this.mappingRule.get(c1806206vZ.LIZ());
        if (num == null || (string = num.toString()) == null) {
            string = "";
        }
        broadcastDotManager.LIZJ("room_toolbar_anchor_more", string);
        if (extendedToolbarButton instanceof C1807406vl) {
            dismiss();
            return;
        }
        if (c078w instanceof C1768406pT) {
            if (!((C1768406pT) c078w).d) {
                return;
            }
            dismiss();
            return;
        }
        if (c078w instanceof C1768506pU) {
            if (!((C1768506pU) c078w).e) {
                return;
            }
            dismiss();
        } else {
            if (c078w instanceof C1771906q2) {
                return;
            }
            if ((!(extendedToolbarButton instanceof C1673606aB) || (toolbarButton = ((C1673606aB) extendedToolbarButton).i) == ToolbarButton.REVERSE_CAMERA || toolbarButton == ToolbarButton.REVERSE_MIRROR || toolbarButton == ToolbarButton.AUDIO_TOGGLE || ((c078w instanceof ToolbarAudioCommentBehavior) && !((ToolbarAudioCommentBehavior) c078w).e)) && !(extendedToolbarButton instanceof ExtendedToolbarButton.NetworkIcon)) {
                return;
            }
            dismiss();
        }
    }

    public final void loadToolbarButton(int i, LayoutInflater layoutInflater, C1806206vZ c1806206vZ, GridLayout gridLayout) {
        ExtendedToolbarButton extendedToolbarButtonExtended;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        C1807106vi c1807106vi;
        Map<ExtendedToolbarButton, View> map;
        int i2;
        List<String> list;
        String str;
        RedDotDelegate redDotDelegate;
        ToolbarButton toolbarButtonLIZ = c1806206vZ.LIZ();
        if (toolbarButtonLIZ == null || (extendedToolbarButtonExtended = toolbarButtonLIZ.extended()) == null || this.mToolbarManager.LJIIL(extendedToolbarButtonExtended) == null) {
            return;
        }
        int itemLayoutId = getItemLayoutId(extendedToolbarButtonExtended);
        if ((Intrinsics.areEqual(extendedToolbarButtonExtended.LJFF(), "ANCHOR_BACKTRACK") || Intrinsics.areEqual(extendedToolbarButtonExtended.LJFF(), "RECORD_COMBINE")) && this.mIsAnchor) {
            itemLayoutId = R.layout.__res_0x7f0d4210;
        }
        if (C07C6.LIZIZ(this.mIsAnchor) && Intrinsics.areEqual(extendedToolbarButtonExtended.LJFF(), "BROADCAST_GIFT")) {
            itemLayoutId = R.layout.__res_0x7f0d4212;
        }
        if (Intrinsics.areEqual(extendedToolbarButtonExtended.LJFF(), "LIVE_IM_ENTRANCE_MORE")) {
            itemLayoutId = R.layout.__res_0x7f0d42fb;
        }
        if (layoutInflater != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, itemLayoutId, gridLayout, false)) != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
            Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
            layoutParams.width = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, getItemIconViewId());
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, getItemTitleViewId());
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, getItemRedDotViewId());
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, getItemContainerViewId());
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, getItemDescViewId());
            DialogUIHelper.INSTANCE.updateUI(true, new ALambdaS528S0200000_3(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, textView, 20));
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(c1806206vZ.c);
            }
            if (textView != null) {
                textView.setText(c1806206vZ.g);
                textView.setAccessibilityDelegate(C1875007Fx.LIZ);
            }
            if (C07C6.LIZIZ(this.mIsAnchor) && Intrinsics.areEqual(extendedToolbarButtonExtended.LJFF(), "BROADCAST_GIFT") && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                initGiftRedDot(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
            if (C07C6.LIZIZ(this.mIsAnchor) && Intrinsics.areEqual(extendedToolbarButtonExtended.LJFF(), "BROADCAST_GIFT") && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof RedDotView) && (redDotDelegate = extendedToolbarButtonExtended.e) != null) {
                ((RedDotView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).LJIIJ(redDotDelegate, Boolean.valueOf(this.mIsAnchor));
            }
            if (c1806206vZ.b && (list = c1806206vZ.d) != null && (!list.isEmpty())) {
                CompositeDisposable compositeDisposable = this.mDialogTasks;
                List<String> list2 = c1806206vZ.d;
                if (list2 == null || (str = list2.get(0)) == null) {
                    str = "";
                }
                compositeDisposable.add(C18507076o.LIZ(str).toMaybe().observeOn(AndroidSchedulers.mainThread()).doOnError(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 597), 372)).LJIIIZ().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 74), 372)));
            }
            if (textView2 != null) {
                if (!TextUtils.isEmpty(c1806206vZ.i)) {
                    UtilityKotlinExtentionsKt.LJIL(textView2);
                    textView2.setText(c1806206vZ.i);
                } else {
                    UtilityKotlinExtentionsKt.LJIJI(textView2);
                }
            }
            if (c1806206vZ.e && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ImageView imageView = new ImageView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext());
                if (c1806206vZ.f) {
                    i2 = R.drawable.__res_0x7f086bf6;
                } else {
                    i2 = R.drawable.__res_0x7f086bf5;
                }
                imageView.setBackgroundResource(i2);
                LiveViewStub liveViewStub = (LiveViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.k1v);
                if (liveViewStub != null) {
                    liveViewStub.inflateWithView(imageView);
                }
            }
            initRedDotView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, c1806206vZ);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                renderIconRedDot(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, c1806206vZ.a, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c1806206vZ.LIZ(), this.mToolbarManager.LJIIL(extendedToolbarButtonExtended));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setAlpha(1.0f);
            }
            C078V c078v = this.mToolbarManager;
            if ((c078v != null && c078v.LJIJ(c1806206vZ.a)) || ((c1807106vi = c1806206vZ.k) != null && c1807106vi.LIZ())) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(this.DISABLED_ALPHA);
                }
                if (textView != null) {
                    textView.setAlpha(this.DISABLED_ALPHA);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(0.0f);
                }
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(c1806206vZ);
            if (gridLayout != null) {
                gridLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            C078V c078v2 = this.mToolbarManager;
            if (c078v2 != null && (map = c078v2.LIZJ) != null) {
                ((HashMap) map).put(c1806206vZ.a, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            C078V c078v3 = this.mToolbarManager;
            if (c078v3 != null) {
                c078v3.LJJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1806206vZ.a);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void renderIconRedDot(android.view.View r11, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton r12, android.view.View r13, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r14, X.C078W r15) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AnchorToolbarButtonMoreDialog.renderIconRedDot(android.view.View, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton, android.view.View, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton, X.078W):void");
    }
}
