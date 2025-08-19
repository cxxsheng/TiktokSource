package com.bytedance.android.livesdk.chatroom.ui;

import X.C05RV;
import X.C06QD;
import X.C078V;
import X.C07A3;
import X.C07C6;
import X.C07CT;
import X.C07F3;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1621630sBy;
import X.C1860007Ad;
import X.C1863207Bj;
import X.C1863407Bl;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.InterfaceC18578079h;
import Y.AConsumerS91S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils.RedDotHelper;
import com.bytedance.android.livesdk.utils.IDataCenterInject;
import com.bytedance.android.livesdk.widget.CustomShaderRectView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class LandscapeTopMoreDialog extends Dialog implements IDataCenterInject, InterfaceC18578079h, C07CT, Observer<KVData> {
    public final int backgroundForNewStyle;
    public final Lazy compositeDispose$delegate;
    public DataCenter dataCenter;
    public int gridSpanCount;
    public int itemLayoutId;
    public boolean mIsAnchor;
    public Stack<ExtendedToolbarButton> mNeedHideConfigList;
    public Disposable mTempStateAreaDataDisposable;
    public final PublishSubject<List<ExtendedToolbarButton>> mTempStateAreaDataSubject;
    public int mToolbarManagerType;
    public long maxCountOfTempStateArea;
    public C1863207Bj stableAreaAdapter;
    public final List<ToolbarButton> stableStateAreaConfigList;
    public C1863207Bj tempAreaAdapter;
    public final List<ExtendedToolbarButton> tempStateAreaConfigList;

    public void com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // X.InterfaceC18578079h
    public /* bridge */ /* synthetic */ void reloadTempStateArea() {
    }

    public void clearAllDisposable() {
        getCompositeDispose().clear();
    }

    @Override // X.InterfaceC18578079h
    public void onUnload() {
        Disposable disposable = this.mTempStateAreaDataDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private final CompositeDisposable getCompositeDispose() {
        return (CompositeDisposable) this.compositeDispose$delegate.getValue();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        C07F3.LIZLLL().LJFF();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        clearAllDisposable();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    private final void adjustDivider() {
        View viewFindViewById = findViewById(R.id.divider);
        if (viewFindViewById != null) {
            TimonTransmit.android_view_View_post(viewFindViewById, new Runnable() { // from class: X.07Bt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    float f = 2;
                    ((CustomShaderRectView) this.a.findViewById(R.id.divider)).updateShader(new LinearGradient(0.0f, this.a.findViewById(R.id.divider).getMeasuredHeight() / f, this.a.findViewById(R.id.divider).getMeasuredWidth(), this.a.findViewById(R.id.divider).getMeasuredHeight() / f, new int[]{ViewCompat.MEASURED_SIZE_MASK, 872415231, 872415231}, new float[]{0.0f, 0.15f, 1.0f}, Shader.TileMode.CLAMP));
                }
            });
        }
    }

    private final int getRealSpanCount() {
        int size = this.stableStateAreaConfigList.size();
        int i = this.gridSpanCount;
        if (size <= i) {
            return this.stableStateAreaConfigList.size();
        }
        return i;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C07F3.LIZLLL().LIZ();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_predictor_more_entrance_shwo", Boolean.TRUE);
        }
    }

    private final void changeButtonListMargin() {
        if (findViewById(R.id.ywz) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = findViewById(R.id.ywz).getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            calculateListMargin((ViewGroup.MarginLayoutParams) layoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.ywz), layoutParams);
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
            calculateListMargin(marginLayoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.ywz), marginLayoutParams);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.z_l), findViewById(R.id.ywz).getLayoutParams());
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        boolean zBooleanValue;
        Boolean bool;
        super.onAttachedToWindow();
        adjustDivider();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.mIsAnchor = zBooleanValue;
        if (C07C6.LIZ(zBooleanValue)) {
            C1863207Bj c1863207Bj = this.stableAreaAdapter;
            if (c1863207Bj != null && C07C6.LIZ(c1863207Bj.f)) {
                c1863207Bj.g.clear();
                RedDotHelper.LIZIZ(c1863207Bj.c, c1863207Bj.h, c1863207Bj.g);
            }
            C1863207Bj c1863207Bj2 = this.stableAreaAdapter;
            if (c1863207Bj2 != null) {
                c1863207Bj2.notifyDataSetChanged();
            }
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observe("cmd_live_toolbarmore_dialog_dismiss", this);
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            C1860007Ad.LIZJ(dataCenter3, false);
        }
    }

    private final void initView() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1863207Bj c1863207Bj = new C1863207Bj(context, C06QD.LIZ(this.stableStateAreaConfigList), this.mToolbarManagerType, this.itemLayoutId, new ALambdaS887S0100000_3(this, 450));
        this.stableAreaAdapter = c1863207Bj;
        c1863207Bj.f = this.mIsAnchor;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C1863207Bj c1863207Bj2 = new C1863207Bj(context2, this.tempStateAreaConfigList, this.mToolbarManagerType, this.itemLayoutId, this, new ALambdaS887S0100000_3(this, 451));
        c1863207Bj2.f = this.mIsAnchor;
        c1863207Bj2.j = 32;
        c1863207Bj2.i = 32;
        c1863207Bj2.k = true;
        this.tempAreaAdapter = c1863207Bj2;
        changeButtonListMargin();
        ((RecyclerView) findViewById(R.id.ywz)).addItemDecoration(new C05RV(this.gridSpanCount));
        ((RecyclerView) findViewById(R.id.ywz)).setAdapter(this.stableAreaAdapter);
        ((RecyclerView) findViewById(R.id.ywz)).setLayoutManager(new GridLayoutManager(getContext(), getRealSpanCount()));
        ((RecyclerView) findViewById(R.id.z_l)).addItemDecoration(new C05RV(this.gridSpanCount));
        ((RecyclerView) findViewById(R.id.z_l)).setAdapter(this.tempAreaAdapter);
        ((RecyclerView) findViewById(R.id.z_l)).setLayoutManager(new GridLayoutManager(getContext(), getRealSpanCount()));
    }

    @Override // X.InterfaceC18578079h
    public void setTempAreaStateMaxCount(long j) {
        this.maxCountOfTempStateArea = j;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public void autoDispose(Disposable receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
    }

    @Override // com.bytedance.android.livesdk.utils.IDataCenterInject
    public void setDataCenter(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.dataCenter = dataCenter;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LandscapeTopMoreDialog landscapeTopMoreDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(landscapeTopMoreDialog, false);
        }
        landscapeTopMoreDialog.com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LandscapeTopMoreDialog landscapeTopMoreDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(landscapeTopMoreDialog, true);
        }
        landscapeTopMoreDialog.com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LandscapeTopMoreDialog landscapeTopMoreDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(landscapeTopMoreDialog, false);
        }
        landscapeTopMoreDialog.com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog__onStop$___twin___();
    }

    @Override // X.C07CT
    public void addDisposable(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        getCompositeDispose().add(d);
    }

    public void removeDisposable(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        getCompositeDispose().remove(d);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    private final void calculateListMargin(ViewGroup.MarginLayoutParams marginLayoutParams) {
        int size = this.stableStateAreaConfigList.size();
        if (size != 1 && size != 2) {
            marginLayoutParams.rightMargin = UtilityKotlinExtentionsKt.LJIIJ(20);
        } else {
            marginLayoutParams.rightMargin = UtilityKotlinExtentionsKt.LJIIJ(45);
        }
    }

    @Override // X.InterfaceC18578079h
    public void addTempAreaStateIcon(ExtendedToolbarButton.NetworkIcon tempAreaStateItem) {
        Intrinsics.checkNotNullParameter(tempAreaStateItem, "tempAreaStateItem");
        if (C1863407Bl.LIZLLL(this.tempStateAreaConfigList, tempAreaStateItem)) {
            return;
        }
        List<ExtendedToolbarButton> list = this.tempStateAreaConfigList;
        C1863407Bl.LIZIZ(list, tempAreaStateItem);
        list.add(0, tempAreaStateItem);
        this.mTempStateAreaDataSubject.onNext(this.tempStateAreaConfigList);
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        if (kVData != null && TextUtils.equals(kVData.getKey(), "cmd_live_toolbarmore_dialog_dismiss")) {
            dismiss();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        final Window window;
        final View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super.onWindowFocusChanged(z);
        if (z && (window = getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Runnable() { // from class: X.04Of
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Window window2 = window;
                    if (window2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 201327616);
                    }
                    View view = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                    int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(view) | 4;
                    C071K.LIZJ.LIZ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(view, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 1024 | 2 | 512);
                }
            });
        }
    }

    @Override // X.InterfaceC18578079h
    public void refreshTempAreaState(List<? extends ExtendedToolbarButton.NetworkIcon> tempAreaStateData) {
        Intrinsics.checkNotNullParameter(tempAreaStateData, "tempAreaStateData");
        C1863407Bl.LIZ(this.tempStateAreaConfigList);
        this.mNeedHideConfigList.clear();
        this.tempStateAreaConfigList.addAll(tempAreaStateData);
        this.mTempStateAreaDataSubject.onNext(this.tempStateAreaConfigList);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeTopMoreDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    private final void render(List<ExtendedToolbarButton> list) {
        C1863207Bj c1863207Bj;
        if (!list.isEmpty() && (c1863207Bj = this.tempAreaAdapter) != null) {
            Intrinsics.checkNotNull(c1863207Bj);
            if (C1863407Bl.LJ(list, c1863207Bj.h)) {
                UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.divider));
                UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.z_l));
                C1863207Bj c1863207Bj2 = this.tempAreaAdapter;
                if (c1863207Bj2 != null) {
                    c1863207Bj2.c = list;
                }
                C1863207Bj c1863207Bj3 = this.tempAreaAdapter;
                if (c1863207Bj3 != null) {
                    c1863207Bj3.notifyDataSetChanged();
                    return;
                }
                return;
            }
        }
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.divider));
        UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.z_l));
    }

    public final void onTempAreaDataChanged(List<ExtendedToolbarButton> list) {
        C1863207Bj c1863207Bj = this.tempAreaAdapter;
        if (c1863207Bj != null) {
            Intrinsics.checkNotNull(c1863207Bj);
            C1863407Bl.LIZJ(list, c1863207Bj.h);
            C1863407Bl.LJFF(list, this.maxCountOfTempStateArea, this.mNeedHideConfigList);
            Intrinsics.checkNotNullParameter(list, "<this>");
            Collections.sort(list, C07A3.a);
            C1863207Bj c1863207Bj2 = this.tempAreaAdapter;
            Intrinsics.checkNotNull(c1863207Bj2);
            C078V toolbarManager = c1863207Bj2.h;
            Intrinsics.checkNotNullParameter(toolbarManager, "toolbarManager");
            for (ExtendedToolbarButton extendedToolbarButton : list) {
                View view = (View) ((HashMap) toolbarManager.LIZJ).get(extendedToolbarButton);
                if (view != null) {
                    toolbarManager.LJJIFFI(view, extendedToolbarButton);
                    ((HashMap) toolbarManager.LIZJ).remove(extendedToolbarButton);
                }
            }
            render(list);
        }
    }

    @Override // X.InterfaceC18578079h
    public void removeTempAreaStateIcon(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        int i = -1;
        for (ExtendedToolbarButton extendedToolbarButton : this.tempStateAreaConfigList) {
            i++;
            if ((extendedToolbarButton instanceof ExtendedToolbarButton.NetworkIcon) && Intrinsics.areEqual(((ExtendedToolbarButton.NetworkIcon) extendedToolbarButton).l, id)) {
                this.tempStateAreaConfigList.remove(extendedToolbarButton);
                C1863207Bj c1863207Bj = this.tempAreaAdapter;
                if (c1863207Bj != null) {
                    c1863207Bj.notifyItemRemoved(i);
                }
                if (!this.mNeedHideConfigList.isEmpty()) {
                    if (this.mNeedHideConfigList.contains(extendedToolbarButton)) {
                        this.mNeedHideConfigList.remove(extendedToolbarButton);
                    } else if (this.tempStateAreaConfigList.size() <= this.maxCountOfTempStateArea) {
                        this.mNeedHideConfigList.clear();
                    } else {
                        this.mNeedHideConfigList.pop();
                    }
                }
                this.mTempStateAreaDataSubject.onNext(this.tempStateAreaConfigList);
                return;
            }
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        Boolean bool;
        super.onCreate(bundle);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d39ef, (ViewGroup) null);
        viewInflate.setBackground(C1621630sBy.LJIIJJI(this.backgroundForNewStyle));
        boolean zBooleanValue = false;
        viewInflate.setPadding(UtilityKotlinExtentionsKt.LJIIJ(0), viewInflate.getPaddingTop(), UtilityKotlinExtentionsKt.LJIIJ(0), viewInflate.getPaddingBottom());
        setContentView(viewInflate);
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
            window.setLayout(-2, -1);
            window.setGravity(8388613);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        }
        this.mIsAnchor = zBooleanValue;
        initView();
        this.mTempStateAreaDataDisposable = RxUtilKt.LJ(this.mTempStateAreaDataSubject).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 452), ReportExperiment.MASK_REPORT), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(ReportExperiment.MASK_REPORT), ReportExperiment.MASK_REPORT));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LandscapeTopMoreDialog(Context context, List<ExtendedToolbarButton> tempStateAreaConfigList, List<? extends ToolbarButton> stableStateAreaConfigList) {
        int i;
        super(context, R.style.__res_0x7f120b7d);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tempStateAreaConfigList, "tempStateAreaConfigList");
        Intrinsics.checkNotNullParameter(stableStateAreaConfigList, "stableStateAreaConfigList");
        this.tempStateAreaConfigList = tempStateAreaConfigList;
        this.stableStateAreaConfigList = stableStateAreaConfigList;
        this.gridSpanCount = 3;
        PublishSubject<List<ExtendedToolbarButton>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.mTempStateAreaDataSubject = publishSubjectCreate;
        this.maxCountOfTempStateArea = 16L;
        this.mNeedHideConfigList = new Stack<>();
        this.compositeDispose$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(173));
        int size = stableStateAreaConfigList.size();
        if (size != 1) {
            if (size != 2) {
                i = R.drawable.__res_0x7f0863a4;
            } else {
                i = R.drawable.__res_0x7f0863a9;
            }
        } else {
            i = R.drawable.__res_0x7f0863a8;
        }
        this.backgroundForNewStyle = i;
    }

    @Override // X.InterfaceC18578079h
    public void updateTempAreaStateIcon(long j, String iconUrl, String iconName, String iconDescription) {
        C1863207Bj c1863207Bj;
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(iconName, "iconName");
        Intrinsics.checkNotNullParameter(iconDescription, "iconDescription");
        int iLJI = C1863407Bl.LJI(String.valueOf(j), iconUrl, iconName, iconDescription, this.tempStateAreaConfigList);
        if (iLJI >= 0 && iLJI < this.tempStateAreaConfigList.size() && (c1863207Bj = this.tempAreaAdapter) != null) {
            c1863207Bj.notifyItemChanged(iLJI);
        }
    }
}
