package com.bytedance.android.live.broadcastgame.opengame.panel;

import X.C02OV;
import X.C02OW;
import X.C04YG;
import X.C1254720ieB;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1456670ntu;
import X.C1464590o6g;
import X.C1465310o7q;
import X.C1476380oPh;
import X.C1476900oQX;
import X.C1621630sBy;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.DialogInterfaceOnDismissListenerC826280WMt;
import X.InterfaceC1162204Zt;
import X.InterfaceC1466620o9x;
import X.InterfaceC1476330oPc;
import X.InterfaceC1476740oQH;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS714S0100000_30;
import android.animation.IntEvaluator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.broadcastgame.opengame.service.CommercialService;
import com.bytedance.android.live.broadcastgame.opengame.view.PanelTopRightButtonView;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.config.LIVE_OPEN_PLATFORM_FIXED_HEIGHT_WINDOW;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS142S0110000_30;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class OpenPanel extends Dialog implements InterfaceC1476330oPc, C02OW<InterfaceC1466620o9x> {
    public static final C1476900oQX Companion = new Object() { // from class: X.0oQX
    };
    public final /* synthetic */ C1476380oPh<InterfaceC1466620o9x> $$delegate_0;
    public DialogInterface.OnDismissListener dismissListener;
    public LiveDoubleColorBallAnimationView doubleBallLoadingLayout;
    public ViewGroup doubleBallLoadingLayoutBg;
    public ViewGroup hybridContainer;
    public final DialogInterface.OnDismissListener innerDismissListener;
    public boolean isDialogShowed;
    public boolean isDismissed;
    public TextView loadingStateView;
    public View.OnClickListener onReloadBtnClickListener;
    public ValueAnimator panelAnimation;
    public PanelType panelType;
    public final PluginContext pluginContext;
    public final InterfaceC1476740oQH provider;
    public TextView retryBtn;
    public ViewGroup retryLayout;
    public View rootView;
    public final ShowTipsHelper showTipsHelper;
    public ViewGroup topMessageContainer;
    public ViewGroup topRightBtnContainer;
    public PanelTopRightButtonView topRightBtnView;
    public int windowGravity;

    public void com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog, X.InterfaceC1476330oPc
    public void hide() {
        com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // X.C02OW
    public void registerListener(InterfaceC1466620o9x listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.$$delegate_0.registerListener(listener);
    }

    public void com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel__hide$___twin___() {
        fakeHide();
    }

    @Override // android.app.Dialog, android.content.DialogInterface, X.InterfaceC1476330oPc
    public void dismiss() {
        super.dismiss();
    }

    @Override // X.InterfaceC1476330oPc
    public ViewGroup getContentView() {
        return this.hybridContainer;
    }

    @Override // X.InterfaceC1476330oPc
    public OpenPanelType getOpenPanelType() {
        return OpenPanelType.OPEN_PANEL;
    }

    @Override // X.InterfaceC1476330oPc
    public PanelType getPanelType() {
        return this.panelType;
    }

    public final PluginContext getPluginContext() {
        return this.pluginContext;
    }

    @Override // X.InterfaceC1476330oPc
    public Window getContentWindow() {
        return getWindow();
    }

    @Override // X.C02OW
    public List<InterfaceC1466620o9x> getListeners() {
        return this.$$delegate_0.a;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        InterfaceC1466620o9x interfaceC1466620o9xM294getLifecycleDelegate = m294getLifecycleDelegate();
        if (interfaceC1466620o9xM294getLifecycleDelegate != null) {
            interfaceC1466620o9xM294getLifecycleDelegate.onPanelCancel();
        }
    }

    public void com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        this.provider.isLandscape();
    }

    @Override // X.InterfaceC1476330oPc
    public Context getCurContext() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public int getLandscapeWidth() {
        return (int) (getLandscapeHeight() / 0.92f);
    }

    /* renamed from: getLifecycleDelegate, reason: merged with bridge method [inline-methods] */
    public InterfaceC1466620o9x m294getLifecycleDelegate() {
        return this.$$delegate_0.b;
    }

    @Override // X.InterfaceC1476330oPc
    public ViewGroup getTopRightBtnContainer() {
        ViewGroup viewGroup = this.topRightBtnContainer;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topRightBtnContainer");
            return null;
        }
        return viewGroup;
    }

    @Override // X.InterfaceC1476330oPc
    public void hideDoubleBallLoading() {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS861S0100000_30(this, 381));
    }

    public void internalDestroy() {
        InterfaceC1466620o9x interfaceC1466620o9xM294getLifecycleDelegate = m294getLifecycleDelegate();
        if (interfaceC1466620o9xM294getLifecycleDelegate != null) {
            interfaceC1466620o9xM294getLifecycleDelegate.onPanelInternalDestroy();
        }
        removeAllListeners();
    }

    @Override // android.app.Dialog, X.InterfaceC1476330oPc
    public boolean isShowing() {
        if (super.isShowing() && this.isDialogShowed) {
            return true;
        }
        return false;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        InterfaceC1466620o9x interfaceC1466620o9xM294getLifecycleDelegate = m294getLifecycleDelegate();
        if (interfaceC1466620o9xM294getLifecycleDelegate != null) {
            interfaceC1466620o9xM294getLifecycleDelegate.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.panelAnimation;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        super.onDetachedFromWindow();
    }

    public void removeAllListeners() {
        ((ArrayList) this.$$delegate_0.a).clear();
    }

    @Override // X.InterfaceC1476330oPc
    public void showDoubleBallLoading() {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS861S0100000_30(this, 383));
    }

    private final void fakeHide() {
        if (!this.isDialogShowed) {
            return;
        }
        this.isDialogShowed = false;
        this.showTipsHelper.LIZ();
        UtilityKotlinExtentionsKt.LJIIZILJ(100L, false, false, new ALambdaS861S0100000_30(this, 380));
    }

    private final void restoreFakeHide() {
        if (this.isDialogShowed) {
            return;
        }
        this.isDialogShowed = true;
        UtilityKotlinExtentionsKt.LJIIZILJ(100L, false, false, new ALambdaS861S0100000_30(this, 382));
    }

    @Override // X.InterfaceC1476330oPc
    public void init() {
        C1465310o7q.LJFF("OpenPanel", "init panel");
        super.create();
    }

    @Override // X.InterfaceC1476330oPc
    public void showLoadFail() {
        hideDoubleBallLoading();
        ViewGroup viewGroup = this.retryLayout;
        TextView textView = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryLayout");
            viewGroup = null;
        }
        UtilityKotlinExtentionsKt.LJIL(viewGroup);
        TextView textView2 = this.retryBtn;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryBtn");
        } else {
            textView = textView2;
        }
        UtilityKotlinExtentionsKt.LJIL(textView);
    }

    private final int getLandscapeHeight() {
        int screenHeight = (int) (UIUtils.getScreenHeight(getContext()) - UIUtils.dip2Px(getContext(), 40.0f));
        if (screenHeight <= 0) {
            return (int) UIUtils.dip2Px(getContext(), 300.0f);
        }
        return screenHeight;
    }

    @Override // X.InterfaceC1476330oPc
    public void onExitSingleLiveCast() {
        if (LIVE_OPEN_PLATFORM_FIXED_HEIGHT_WINDOW.INSTANCE.getValue().booleanValue()) {
            Window window = getWindow();
            if (window != null) {
                window.setLayout(-1, this.panelType.getHeight());
            }
        } else {
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setLayout(-1, -2);
            }
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setBackgroundDrawable(new ColorDrawable());
        }
        updateDialogBackground(true);
    }

    @Override // android.app.Dialog, X.InterfaceC1476330oPc
    public void show() {
        WindowManager.LayoutParams attributes;
        Window window = getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.width = -1;
            View view = this.rootView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view = null;
            }
            withViewAttach(view, new ALambdaS555S0200000_30(this, attributes, 44));
        }
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        restoreFakeHide();
        this.showTipsHelper.LIZIZ();
        trackPanelTypeShow();
    }

    private final void trackPanelTypeShow() {
        String ownerUserIdString;
        C1464590o6g pluginInfo;
        InterfaceC1162204Zt<Room> room;
        Room value;
        String strValueOf = String.valueOf(this.pluginContext.getRoomId());
        boolean zIsAnchor = this.pluginContext.isAnchor();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.pluginContext.getDataCenter(), 0L, 2);
        String str = null;
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        String strValueOf2 = String.valueOf(ownerUserIdString);
        String idString = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString();
        String strValueOf3 = String.valueOf(this.pluginContext.getPluginInfo().LIZ);
        String strLIZIZ = this.pluginContext.getPluginInfo().LIZIZ(this.pluginContext.isAnchor());
        String strLJ = ((BootInfoService) this.pluginContext.getService(BootInfoService.class)).LJ();
        PluginContext pluginContext = this.pluginContext;
        if (pluginContext != null && (pluginInfo = pluginContext.getPluginInfo()) != null) {
            str = pluginInfo.LIZIZ;
        }
        C1456670ntu.LIZJ(strValueOf, strValueOf2, idString, strValueOf3, strLIZIZ, strLJ, str, zIsAnchor);
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.dismissListener = onDismissListener;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    @Override // X.InterfaceC1476330oPc
    public void setOnReloadClick(View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.onReloadBtnClickListener = clickListener;
    }

    @Override // X.InterfaceC1476330oPc
    public void setTopRightTheme(boolean z) {
        PanelTopRightButtonView panelTopRightButtonView = this.topRightBtnView;
        if (panelTopRightButtonView != null) {
            panelTopRightButtonView.setTopRightTheme(z);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(OpenPanel openPanel) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(openPanel, false);
        }
        openPanel.com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel__hide$___twin___();
    }

    public static void com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(OpenPanel openPanel) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(openPanel, true);
        }
        openPanel.com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel__onStart$___twin___();
    }

    public static void com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(OpenPanel openPanel) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(openPanel, false);
        }
        openPanel.com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel__onStop$___twin___();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C02OW
    public void bindDelegate(InterfaceC1466620o9x delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.$$delegate_0.b = delegate;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    @Override // X.InterfaceC1476330oPc
    public void addTopMessageView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup viewGroup = this.topMessageContainer;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topMessageContainer");
            viewGroup = null;
        }
        viewGroup.addView(view);
    }

    @Override // X.InterfaceC1476330oPc
    public void addTopRightBtnView(View view) {
        PanelTopRightButtonView panelTopRightButtonView;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup viewGroup = null;
        if ((view instanceof PanelTopRightButtonView) && (panelTopRightButtonView = (PanelTopRightButtonView) view) != null) {
            this.topRightBtnView = panelTopRightButtonView;
        }
        ViewGroup viewGroup2 = this.topRightBtnContainer;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topRightBtnContainer");
        } else {
            viewGroup = viewGroup2;
        }
        viewGroup.addView(view);
    }

    public void unRegisterListener(InterfaceC1466620o9x listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1476380oPh<InterfaceC1466620o9x> c1476380oPh = this.$$delegate_0;
        if (((ArrayList) c1476380oPh.getListeners()).contains(listener)) {
            ((ArrayList) c1476380oPh.getListeners()).remove(listener);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    @Override // X.InterfaceC1476330oPc
    public void handleRoundedCorner(boolean z) {
        if (z) {
            View viewFindViewById = findViewById(R.id.kwr);
            viewFindViewById.setClipToOutline(true);
            viewFindViewById.setOutlineProvider(new ViewOutlineProvider() { // from class: X.049m
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    if (view != null) {
                        float fLIZIZ = C1621630sBy.LIZIZ(12.0f);
                        Rect rect = new Rect();
                        view.getGlobalVisibleRect(rect);
                        Rect rect2 = new Rect(0, 0, rect.right - rect.left, (int) ((rect.bottom - rect.top) + fLIZIZ));
                        if (outline != null) {
                            outline.setRoundRect(rect2, fLIZIZ);
                        }
                    }
                }
            });
            this.hybridContainer = (ViewGroup) viewFindViewById;
            return;
        }
        ViewGroup viewGroup = this.hybridContainer;
        if (viewGroup != null) {
            viewGroup.setClipToOutline(false);
        }
        ViewGroup viewGroup2 = this.hybridContainer;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setOutlineProvider(null);
    }

    @Override // X.InterfaceC1476330oPc
    public void onEnterSingleLiveCast(Bitmap background) {
        Intrinsics.checkNotNullParameter(background, "background");
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new BitmapDrawable(window.getContext().getResources(), background));
        }
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        view.setBackground(null);
    }

    @Override // X.InterfaceC1476330oPc
    public void setTopMessageViewVisibility(int i) {
        ViewGroup viewGroup = null;
        if (i == 0) {
            ViewGroup viewGroup2 = this.topMessageContainer;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topMessageContainer");
            } else {
                viewGroup = viewGroup2;
            }
            UIUtils.setViewVisibility(viewGroup, 0);
            return;
        }
        ViewGroup viewGroup3 = this.topMessageContainer;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topMessageContainer");
        } else {
            viewGroup = viewGroup3;
        }
        UIUtils.setViewVisibility(viewGroup, 8);
    }

    @Override // X.InterfaceC1476330oPc
    public void setTopRightBtnVisibility(int i) {
        ViewGroup viewGroup = null;
        if (i == 0) {
            ViewGroup viewGroup2 = this.topRightBtnContainer;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topRightBtnContainer");
            } else {
                viewGroup = viewGroup2;
            }
            UIUtils.setViewVisibility(viewGroup, 0);
            return;
        }
        ViewGroup viewGroup3 = this.topRightBtnContainer;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topRightBtnContainer");
        } else {
            viewGroup = viewGroup3;
        }
        UIUtils.setViewVisibility(viewGroup, 8);
    }

    public final void updateConsumeEventState(boolean z) {
        Window window = getWindow();
        if (window != null) {
            if (z) {
                Window window2 = getWindow();
                if (window2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 32);
                }
                Window window3 = getWindow();
                if (window3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window3, 8);
                }
                setCanceledOnTouchOutside(true);
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 32, 32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 8, 8);
            setCanceledOnTouchOutside(false);
        }
    }

    @Override // X.InterfaceC1476330oPc
    public void updateDialogBackground(boolean z) {
        View view = null;
        if (z) {
            View view2 = this.rootView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                view = view2;
            }
            view.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08640c));
            return;
        }
        View view3 = this.rootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            view = view3;
        }
        view.setBackground(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK));
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    public void adjustPosition(int i) {
        Window window;
        if ((i == 80 || i == 17) && i != this.windowGravity && (window = getWindow()) != null) {
            if (!this.isDialogShowed) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                attributes.y = getMoveY(context, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getMeasuredHeight(), i);
                View view = this.rootView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    view = null;
                }
                withViewAttach(view, new ALambdaS555S0200000_30(this, attributes, 43));
            }
            window.setGravity(i);
            this.windowGravity = i;
        }
    }

    @Override // X.InterfaceC1476330oPc
    public void setPanelType(PanelType type) {
        Window window;
        Intrinsics.checkNotNullParameter(type, "type");
        this.panelType = type;
        CommercialService commercialService = (CommercialService) this.pluginContext.getService(CommercialService.class);
        PanelType panelType = this.panelType;
        commercialService.getClass();
        Intrinsics.checkNotNullParameter(panelType, "<set-?>");
        commercialService.b = panelType;
        int height = type.getHeight();
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, height);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        if (LIVE_OPEN_PLATFORM_FIXED_HEIGHT_WINDOW.INSTANCE.getValue().booleanValue() && (window = getWindow()) != null) {
            window.setLayout(-1, height);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1465310o7q.LJFF("OpenPanel", "onCreate");
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 512, 512);
        }
        setContentView(R.layout.__res_0x7f0d3fff);
        this.rootView = findViewById(R.id.jr6);
        setPanelType(this.panelType);
        handleRoundedCorner(true);
        this.loadingStateView = (TextView) findViewById(R.id.y0d);
        this.retryLayout = (ViewGroup) findViewById(R.id.pys);
        this.doubleBallLoadingLayout = (LiveDoubleColorBallAnimationView) findViewById(R.id.ga__res_0x7f0a2d33);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.ga__res_0x7f0a2d34);
        this.doubleBallLoadingLayoutBg = viewGroup;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("doubleBallLoadingLayoutBg");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new View.OnClickListener() { // from class: X.04eb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1191404eb.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1191404eb viewOnClickListenerC1191404eb, View view) {
                String simpleName;
                viewOnClickListenerC1191404eb.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1191404eb.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.pa.OpenPanel$onCreate$2", "com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        TextView textView = (TextView) findViewById(R.id.v6n);
        this.retryBtn = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryBtn");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 277));
        ViewGroup viewGroup3 = (ViewGroup) findViewById(R.id._00b_res_0x7f0aaf9f);
        this.topRightBtnContainer = viewGroup3;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topRightBtnContainer");
            viewGroup3 = null;
        }
        viewGroup3.setVisibility(8);
        ViewGroup viewGroup4 = (ViewGroup) findViewById(R.id._0zl_res_0x7f0aaf81);
        this.topMessageContainer = viewGroup4;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topMessageContainer");
        } else {
            viewGroup2 = viewGroup4;
        }
        viewGroup2.setVisibility(8);
        showDoubleBallLoading();
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, this.innerDismissListener);
        InterfaceC1466620o9x interfaceC1466620o9xM294getLifecycleDelegate = m294getLifecycleDelegate();
        if (interfaceC1466620o9xM294getLifecycleDelegate != null) {
            interfaceC1466620o9xM294getLifecycleDelegate.onPanelCreate();
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_opengame_panel_OpenPanel_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        super.setOnDismissListener(onDismissListener);
    }

    public final void withViewAttach(View view, Function0<Unit> function0) {
        if (ViewCompat.isAttachedToWindow(view)) {
            function0.invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenPanel(PluginContext pluginContext, InterfaceC1476740oQH provider, PanelType panelType) {
        super(pluginContext.getContext(), R.style.__res_0x7f120c30);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        this.$$delegate_0 = new C1476380oPh<>();
        this.pluginContext = pluginContext;
        this.provider = provider;
        this.panelType = panelType;
        C02OV.LIZ(this, InterfaceC1466620o9x.class);
        this.windowGravity = 80;
        this.showTipsHelper = new ShowTipsHelper(pluginContext, new ALambdaS861S0100000_30(this, 384), new ALambdaS861S0100000_30(this, 386));
        this.innerDismissListener = new ADListenerS714S0100000_30(this, 10);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getMoveY(android.content.Context r9, int r10, int r11) {
        /*
            r8 = this;
            boolean r0 = com.bytedance.android.live.core.utils.ScreenUtils.checkDeviceHasNavigationBar(r9)
            r7 = 0
            if (r0 == 0) goto L20
            int r6 = com.bytedance.android.live.core.utils.ScreenUtils.getNavBarHeight()
        Lb:
            android.view.Window r0 = r8.getWindow()
            r2 = 1
            if (r0 == 0) goto L22
            android.view.WindowManager$LayoutParams r0 = r0.getAttributes()
            if (r0 == 0) goto L22
            int r1 = r0.height
            r0 = -1
            if (r1 != r0) goto L22
            int r10 = r10 + r6
            int r0 = -r10
            return r0
        L20:
            r6 = 0
            goto Lb
        L22:
            r0 = 17
            if (r11 != r0) goto L27
            r7 = 1
        L27:
            int r1 = com.bytedance.common.utility.UIUtils.getScreenHeight(r9)
            r4 = 4608083138725491507(0x3ff3333333333333, double:1.2)
            if (r7 == 0) goto L48
            if (r10 <= 0) goto L40
            int r1 = r1 >> r2
        L35:
            int r10 = r10 >> r2
            int r1 = r1 + r10
        L37:
            double r2 = (double) r1
        L38:
            double r2 = r2 * r4
            double r0 = (double) r6
            double r2 = r2 + r0
            int r0 = (int) r2
            if (r7 != 0) goto L3f
            int r0 = -r0
        L3f:
            return r0
        L40:
            int r1 = r1 >> r2
            com.bytedance.android.live.broadcastgame.opengame.panel.PanelType r0 = r8.panelType
            int r10 = r0.getHeight()
            goto L35
        L48:
            if (r10 <= 0) goto L4c
            double r2 = (double) r10
            goto L38
        L4c:
            int r1 = r1 >> r2
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.opengame.panel.OpenPanel.getMoveY(android.content.Context, int, int):int");
    }

    public final void performPanelAnimation(final int i, final int i2, boolean z) {
        ValueAnimator duration;
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.panelAnimation;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.panelAnimation) != null) {
            valueAnimator.cancel();
        }
        this.panelAnimation = ValueAnimator.ofInt(1, 60);
        final IntEvaluator intEvaluator = new IntEvaluator();
        ValueAnimator valueAnimator3 = this.panelAnimation;
        if (valueAnimator3 != null) {
            valueAnimator3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.live.broadcastgame.opengame.panel.OpenPanel.performPanelAnimation.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    WindowManager.LayoutParams attributes;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Window window = OpenPanel.this.getWindow();
                    if (window != null && (attributes = window.getAttributes()) != null) {
                        IntEvaluator intEvaluator2 = intEvaluator;
                        int i3 = i;
                        int i4 = i2;
                        OpenPanel openPanel = OpenPanel.this;
                        Integer numEvaluate = intEvaluator2.evaluate(it.getAnimatedFraction(), Integer.valueOf(i3), Integer.valueOf(i4));
                        Intrinsics.checkNotNullExpressionValue(numEvaluate, "evaluate(...)");
                        attributes.y = numEvaluate.intValue();
                        View view = openPanel.rootView;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rootView");
                            view = null;
                        }
                        openPanel.withViewAttach(view, new ALambdaS539S0200000_14(openPanel, attributes, 22));
                    }
                }
            });
        }
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        withViewAttach(view, new ALambdaS142S0110000_30(this, z, 0));
        ValueAnimator valueAnimator4 = this.panelAnimation;
        if (valueAnimator4 != null) {
            valueAnimator4.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        ValueAnimator valueAnimator5 = this.panelAnimation;
        if (valueAnimator5 != null && (duration = valueAnimator5.setDuration(200L)) != null) {
            duration.start();
        }
    }
}
