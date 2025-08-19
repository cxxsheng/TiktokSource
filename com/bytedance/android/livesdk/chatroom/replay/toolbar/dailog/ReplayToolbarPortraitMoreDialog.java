package com.bytedance.android.livesdk.chatroom.replay.toolbar.dailog;

import X.AnonymousClass0701;
import X.C06RT;
import X.C06Y0;
import X.C071K;
import X.C078V;
import X.C078W;
import X.C07BA;
import X.C07C0;
import X.C07CS;
import X.C07F3;
import X.C0XNL;
import X.C1254790ieI;
import X.C1283204tP;
import X.C1503405np;
import X.C1606010rmm;
import X.C1621630sBy;
import X.C1673506aA;
import X.C1673606aB;
import X.C1701906ek;
import X.C1704806fD;
import X.C1711606gJ;
import X.C1721806hx;
import X.C1737006kP;
import X.C1737106kQ;
import X.C1737206kR;
import X.C1738006kZ;
import X.C1741306l6;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C847640X6x;
import Y.ACListenerS41S0100000_3;
import Y.AObjectS732S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayAdaptiveDialogUIState;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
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
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ReplayToolbarPortraitMoreDialog extends CommonBottomDialog implements View.OnClickListener, Observer<KVData> {
    public View mBackground;
    public boolean mClickDismiss;
    public List<ToolbarButton> mConfigList;
    public ConstraintLayout mContainer;
    public DataCenter mDataCenter;
    public CompositeDisposable mDialogTasks;
    public GridLayout mGridLayout;
    public List<ToolbarButton> mInteractList;
    public RecyclerView mInteractRecyclerView;
    public String mTitle;
    public TextView mTitleView;
    public C078V mToolbarManager;
    public Map<ExtendedToolbarButton, View> mViewMap;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayToolbarPortraitMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        C07F3.LIZLLL().LJI("MORE");
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        DataCenter dataCenter = this.mDataCenter;
        return ((C1738006kZ) C1711606gJ.LIZ(C1738006kZ.class)).LJIJ();
    }

    private void adjustStatusBar() {
        Window window;
        if (!C1503405np.LIZIZ || !C1503405np.LIZJ || (window = getWindow()) == null) {
            return;
        }
        C071K.LIZJ.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
        if (C1503405np.LIZJ()) {
            window.setStatusBarColor(0);
        } else {
            window.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.mDialogTasks.clear();
        C1673506aA.LJFF().LIZLLL(ToolbarButton.MORE, new C07BA(false));
        this.mToolbarManager.LJJIIZI(false);
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.07CK] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.07C8] */
    private void initInteractRecyclerView() {
        int iLIZJ;
        C06Y0.LIZ(this.mDataCenter).getClass();
        if (!PadConfigUtils.LIZJ() && !FoldScreenUtils.LJ()) {
            iLIZJ = C847640X6x.LJFF();
        } else {
            iLIZJ = C1621630sBy.LIZJ(375.0f);
        }
        final int iLIZJ2 = (iLIZJ - C1621630sBy.LIZJ(39.0f)) / 5;
        final List<ToolbarButton> list = this.mInteractList;
        final C078V c078v = this.mToolbarManager;
        final ?? r8 = new Function0() { // from class: X.07CK
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(iLIZJ2);
            }
        };
        final ?? r9 = new Function3() { // from class: X.07C8
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return this.a.lambda$initInteractRecyclerView$2((ToolbarButton) obj, (View) obj2, (TextView) obj3);
            }
        };
        final AObjectS732S0100000_3 aObjectS732S0100000_3 = new AObjectS732S0100000_3(this, 0);
        final AObjectS732S0100000_3 aObjectS732S0100000_32 = new AObjectS732S0100000_3(this, 1);
        RecyclerView.Adapter<C07C0> adapter = new RecyclerView.Adapter<C07C0>(list, c078v, this, r8, r9, aObjectS732S0100000_3, aObjectS732S0100000_32) { // from class: X.07Bk
            public final List<ToolbarButton> a;
            public final C078V b;
            public final View.OnClickListener c;
            public final Function0<Integer> d;
            public final Function3<ToolbarButton, View, TextView, Unit> e;
            public final Function2<View, ExtendedToolbarButton, Unit> f;
            public final Function2<ExtendedToolbarButton, View, Unit> g;
            public final float h;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d42d5, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C07C0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                Drawable background;
                Drawable drawableMutate;
                View view;
                C07C0 holder = (C07C0) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C1673706aC c1673706aC = ExtendedToolbarButton.g;
                ToolbarButton toolbarButton = this.a.get(i);
                c1673706aC.getClass();
                C1673606aB c1673606aBLIZ = C1673706aC.LIZ(toolbarButton);
                C078W c078wLJIIL = this.b.LJIIL(c1673606aBLIZ);
                Intrinsics.checkNotNullExpressionValue(c078wLJIIL, "getBehavior(...)");
                ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
                Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
                layoutParams.width = this.d.invoke().intValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.itemView, layoutParams);
                View view2 = holder.e;
                if (view2 != null) {
                    view2.setVisibility(4);
                }
                View view3 = holder.d;
                if (view3 != null) {
                    view3.setAlpha(1.0f);
                }
                if (c1673606aBLIZ.b == ExtendedToolbarButton.HighLightMode.FALSE && (view = holder.d) != null) {
                    view.setAlpha(0.5f);
                }
                View view4 = holder.a;
                TextView textView = holder.b;
                if (view4 != null && textView != null) {
                    this.e.invoke(c1673606aBLIZ.i, view4, textView);
                }
                View view5 = holder.c;
                if (view5 != null) {
                    this.f.invoke(view5, c1673606aBLIZ);
                }
                if (this.b.LJIJ(c1673606aBLIZ)) {
                    View view6 = holder.a;
                    if (view6 != null) {
                        view6.setAlpha(this.h);
                    }
                    TextView textView2 = holder.b;
                    if (textView2 != null) {
                        textView2.setAlpha(this.h);
                    }
                    View view7 = holder.c;
                    if (view7 != null) {
                        view7.setAlpha(0.0f);
                    }
                }
                if (c078wLJIIL instanceof C07CS) {
                    ((C07CS) c078wLJIIL).P8();
                } else {
                    View view8 = holder.a;
                    if (view8 != null && (background = view8.getBackground()) != null && (drawableMutate = background.mutate()) != null) {
                        drawableMutate.setColorFilter(-15329245, PorterDuff.Mode.SRC_ATOP);
                    }
                }
                holder.itemView.setTag(c1673606aBLIZ);
                Function2<ExtendedToolbarButton, View, Unit> function2 = this.g;
                View itemView = holder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                function2.invoke(c1673606aBLIZ, itemView);
                this.b.LJJII(holder.itemView, c1673606aBLIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, this.c);
            }

            {
                Intrinsics.checkNotNullParameter(list, "data");
                Intrinsics.checkNotNullParameter(c078v, "toolbarManager");
                Intrinsics.checkNotNullParameter(this, "onClickListener");
                Intrinsics.checkNotNullParameter(r8, "itemWidth");
                Intrinsics.checkNotNullParameter(r9, "renderLocalIcon");
                Intrinsics.checkNotNullParameter(aObjectS732S0100000_3, "renderIconRedDot");
                Intrinsics.checkNotNullParameter(aObjectS732S0100000_32, "viewMapAddView");
                this.a = list;
                this.b = c078v;
                this.c = this;
                this.d = r8;
                this.e = r9;
                this.f = aObjectS732S0100000_3;
                this.g = aObjectS732S0100000_32;
                this.h = 0.64f;
            }
        };
        this.mInteractRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.mInteractRecyclerView.setAdapter(adapter);
        if (this.mInteractList.isEmpty()) {
            this.mInteractRecyclerView.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() throws Throwable {
        int iLIZJ;
        super.onAttachedToWindow();
        C06Y0.LIZ(this.mDataCenter).getClass();
        if (!PadConfigUtils.LIZJ() && !FoldScreenUtils.LJ()) {
            iLIZJ = C847640X6x.LJFF();
        } else {
            iLIZJ = C1621630sBy.LIZJ(375.0f);
        }
        int iLIZJ2 = (iLIZJ - C1621630sBy.LIZJ(39.0f)) / 5;
        TextView textView = this.mTitleView;
        if (textView != null) {
            textView.setText(this.mTitle);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.mGridLayout);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        for (ToolbarButton toolbarButton : this.mConfigList) {
            if (!dynamicIntercept(toolbarButton)) {
                loadToolbarButton(iLIZJ2, layoutInflaterFrom, ExtendedToolbarButton.LIZ(toolbarButton), this.mGridLayout, R.layout.__res_0x7f0d42d6, true);
            }
        }
        initInteractRecyclerView();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, X.C06QI
    public void show() {
        if (getWindow() != null) {
            Window window = getWindow();
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(getWindow(), ViewCompat.MEASURED_STATE_MASK);
        }
        adjustStatusBar();
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayToolbarPortraitMoreDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C07F3.LIZLLL().LIZIZ(this, "MORE");
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_live_toolbarmore_dialog_dismiss", this);
        }
        DataCenter dataCenter2 = this.mDataCenter;
        if (dataCenter2 != null) {
            C1721806hx.LIZ(dataCenter2).LIZLLL("more_panel_show", null, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        dismiss();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayToolbarPortraitMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(CommonBottomDialog commonBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayToolbarPortraitMoreDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(CommonBottomDialog commonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayToolbarPortraitMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonBottomDialog);
        C1254790ieI.LIZ(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayToolbarPortraitMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(CommonBottomDialog commonBottomDialog) {
        Intrinsics.checkNotNull(commonBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(commonBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(commonBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayToolbarPortraitMoreDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayToolbarPortraitMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(CommonBottomDialog commonBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayToolbarPortraitMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonBottomDialog);
        } else {
            ModalEventMonitor.record(3, commonBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayToolbarPortraitMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonBottomDialog);
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        if (kVData != null && TextUtils.equals(kVData.getKey(), "cmd_live_toolbarmore_dialog_dismiss")) {
            dismiss();
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayToolbarPortraitMoreDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(CommonBottomDialog commonBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayToolbarPortraitMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(commonBottomDialog);
        if (commonBottomDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((commonBottomDialog instanceof BottomSheetDialog) || (commonBottomDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (commonBottomDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(commonBottomDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayToolbarPortraitMoreDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(CommonBottomDialog commonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayToolbarPortraitMoreDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonBottomDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((commonBottomDialog instanceof Dialog) && commonBottomDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(commonBottomDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (commonBottomDialog instanceof Dialog) && commonBottomDialog != null) {
                c2252541CzJ.LJIIIIZZ(commonBottomDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (commonBottomDialog instanceof Dialog) && commonBottomDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(commonBottomDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (commonBottomDialog instanceof Dialog) && commonBottomDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(commonBottomDialog));
        }
    }

    private boolean dynamicIntercept(ToolbarButton toolbarButton) {
        if (toolbarButton == ToolbarButton.COMMENT) {
            DataCenter dataCenter = this.mDataCenter;
            Boolean bool = Boolean.FALSE;
            if (((Boolean) dataCenter.get("data_room_comment_received", (String) bool)).booleanValue() && ((Boolean) this.mDataCenter.get("data_room_audio_comment_anchor_show", (String) bool)).booleanValue()) {
                return false;
            }
            return true;
        }
        if (toolbarButton == ToolbarButton.AUDIO_COMMENT) {
            return !((Boolean) this.mDataCenter.get("data_room_audio_comment_anchor_show", (String) Boolean.FALSE)).booleanValue();
        }
        if (toolbarButton != ToolbarButton.VS_CAST_SCREEN && toolbarButton != ToolbarButton.REPLAY_CAST_SCREEN) {
            if (toolbarButton != ToolbarButton.VS_VERTICAL_RESOLUTION) {
                return false;
            }
            return C1704806fD.LIZ(this.mDataCenter);
        }
        if (AnonymousClass0701.LIZIZ().castScreenMode(this.mDataCenter) == null || !AnonymousClass0701.LIZIZ().castScreenMode(this.mDataCenter).getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    public void com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayToolbarPortraitMoreDialog__onClick$___twin___(View view) {
        C1673606aB c1673606aB;
        if ((view.getTag() instanceof C1673606aB) && (c1673606aB = (C1673606aB) view.getTag()) != null) {
            C078W c078wLJIIL = this.mToolbarManager.LJIIL(c1673606aB);
            if (this.mToolbarManager.LJIJ(c1673606aB)) {
                String strLJIILJJIL = this.mToolbarManager.LJIILJJIL(c1673606aB);
                if (!TextUtils.isEmpty(strLJIILJJIL)) {
                    C1741306l6.LIZIZ(strLJIILJJIL, 0);
                    return;
                }
                return;
            }
            if (c078wLJIIL != null) {
                c078wLJIIL.onClick(view);
                AnonymousClass0701.LJJI().LJIIJ(c1673606aB.LJFF());
                renderIconRedDot(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot), c1673606aB);
                ToolbarButton toolbarButton = c1673606aB.i;
                if (toolbarButton != ToolbarButton.REVERSE_CAMERA && toolbarButton != ToolbarButton.REVERSE_MIRROR && toolbarButton != ToolbarButton.AUDIO_TOGGLE && toolbarButton != ToolbarButton.ANCHOR_BACKTRACK && toolbarButton != ToolbarButton.AUDIENCE_RECORD && toolbarButton != ToolbarButton.VS_RECORD_PORTAIT_DAMAKU_ENABLE && this.mClickDismiss) {
                    dismiss();
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        CoordinatorLayout.LayoutParams layoutParams;
        super.onCreate(bundle);
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.container);
        this.mContainer = constraintLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, this);
        this.mGridLayout = (GridLayout) findViewById(R.id.j8y);
        this.mInteractRecyclerView = (RecyclerView) findViewById(R.id.l2__res_0x7f0a5169);
        this.mTitleView = (TextView) findViewById(R.id.rjr);
        this.mBackground = findViewById(R.id.bw9);
        C1737206kR c1737206kR = (C1737206kR) C1711606gJ.LIZ(C1738006kZ.class);
        View bottomSheetView = getBottomSheetView();
        c1737206kR.getClass();
        if (bottomSheetView != null) {
            ViewGroup.LayoutParams layoutParams2 = bottomSheetView.getLayoutParams();
            CoordinatorLayout.LayoutParams layoutParams3 = null;
            if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
                int i = C1737106kQ.LIZ[c1737206kR.LJIILLIIL().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
                            ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        ((ViewGroup.MarginLayoutParams) layoutParams).width = c1737206kR.LJIILL();
                        ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
                        layoutParams.gravity = 8388613;
                    }
                } else {
                    ((ViewGroup.MarginLayoutParams) layoutParams).width = c1737206kR.LJIILL() + (UtilityKotlinExtentionsKt.LIZJ(20) * 2);
                    ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
                    layoutParams.gravity = 5;
                }
                layoutParams3 = layoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bottomSheetView, layoutParams3);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getBottomSheetView(), new ACListenerS41S0100000_3(this, 129));
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
        }
        C1737206kR c1737206kR2 = (C1737206kR) C1711606gJ.LIZ(C1738006kZ.class);
        c1737206kR2.getClass();
        int i2 = C1737006kP.LIZ[c1737206kR2.LJIILLIIL().ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                C1283204tP.LIZ(this);
            }
        } else if (c1737206kR2.LJ()) {
            C1283204tP.LIZ(this);
        }
        C1711606gJ.LIZ(ReplayAdaptiveDialogUIState.class).getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$initInteractRecyclerView$3(View view, ExtendedToolbarButton extendedToolbarButton) {
        renderIconRedDot(view, extendedToolbarButton);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$initInteractRecyclerView$4(ExtendedToolbarButton extendedToolbarButton, View view) {
        this.mViewMap.put(extendedToolbarButton, view);
        return Unit.INSTANCE;
    }

    public static void com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayToolbarPortraitMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ReplayToolbarPortraitMoreDialog replayToolbarPortraitMoreDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayToolbarPortraitMoreDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(replayToolbarPortraitMoreDialog, view);
        } else {
            OperateMonitor.onClick(view, replayToolbarPortraitMoreDialog.getClass().getName());
            com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayToolbarPortraitMoreDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(replayToolbarPortraitMoreDialog, view);
        }
    }

    public static void com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayToolbarPortraitMoreDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ReplayToolbarPortraitMoreDialog replayToolbarPortraitMoreDialog, View view) {
        String simpleName;
        replayToolbarPortraitMoreDialog.com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayToolbarPortraitMoreDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(replayToolbarPortraitMoreDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.to.dailog.ReplayToolbarPortraitMoreDialog", "com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayToolbarPortraitMoreDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private void renderIconRedDot(View view, ExtendedToolbarButton extendedToolbarButton) {
        int i;
        if (view != null && !TextUtils.isEmpty(extendedToolbarButton.LJFF())) {
            boolean zShowRedDot = this.mToolbarManager.LJIIL(extendedToolbarButton).showRedDot();
            boolean zLIZJ = AnonymousClass0701.LJJI().LIZJ(extendedToolbarButton.LJFF());
            int i2 = 8;
            if (!zShowRedDot && !zLIZJ) {
                i = 8;
            } else {
                i = 0;
            }
            view.setVisibility(i);
            if (extendedToolbarButton instanceof ExtendedToolbarButton.NetworkIcon) {
                ExtendedToolbarButton.NetworkIcon networkIcon = (ExtendedToolbarButton.NetworkIcon) extendedToolbarButton;
                if (networkIcon.k && !AnonymousClass0701.LJJI().LIZLLL(networkIcon.LJFF())) {
                    i2 = 0;
                }
                view.setVisibility(i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$initInteractRecyclerView$2(ToolbarButton toolbarButton, View view, TextView textView) {
        renderLocalIcon(toolbarButton, view, textView);
        return Unit.INSTANCE;
    }

    private void rendVSExtend(ToolbarButton toolbarButton, View view, TextView textView) {
        C1701906ek vsToolbarExtendProperty;
        Integer num;
        if (toolbarButton.getVsToolbarExtendProperty() != null && (num = (vsToolbarExtendProperty = toolbarButton.getVsToolbarExtendProperty()).LIZJ) != null && num.intValue() > 0) {
            view.setBackgroundResource(vsToolbarExtendProperty.LIZJ.intValue());
        }
    }

    private void renderLocalIcon(ToolbarButton toolbarButton, View view, TextView textView) {
        if (toolbarButton.getDrawableFolded() != 0) {
            view.setBackgroundResource(toolbarButton.getDrawableFolded());
        }
        if (toolbarButton.getTitleId() != 0) {
            IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
            String strLJJIII = C1621630sBy.LJJIII(toolbarButton.getTitleId());
            if (iMiddlewareHostApp != null) {
                strLJJIII = iMiddlewareHostApp.replaceBrand(toolbarButton.getTitleId());
            }
            textView.setText(strLJJIII);
        }
        rendVSExtend(toolbarButton, view, textView);
    }

    public ReplayToolbarPortraitMoreDialog(Context context, List<ToolbarButton> list, List<ToolbarButton> list2, String str, int i, DataCenter dataCenter) {
        super(context, i);
        this.mTitle = "";
        this.mClickDismiss = true;
        this.mDialogTasks = new CompositeDisposable();
        C06RT c06rtLIZJ = C1673506aA.LIZJ();
        this.mToolbarManager = c06rtLIZJ;
        this.mConfigList = list;
        this.mInteractList = list2;
        this.mViewMap = c06rtLIZJ.LIZJ;
        this.mTitle = str;
        this.mDataCenter = dataCenter;
    }

    private void loadToolbarButton(int i, LayoutInflater layoutInflater, C1673606aB c1673606aB, GridLayout gridLayout, int i2, boolean z) throws Throwable {
        int i3;
        C078W c078wLJIIL = this.mToolbarManager.LJIIL(c1673606aB);
        if (c078wLJIIL == null) {
            return;
        }
        C1711606gJ.LIZ(C1738006kZ.class);
        int i4 = 0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, i2, gridLayout, false);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            float f = C1606010rmm.LIZ.getApplicationContext().getResources().getDisplayMetrics().density;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (gridLayout.getChildCount() < gridLayout.getColumnCount()) {
                i3 = 0;
            } else {
                i3 = (int) ((f * 16.0f) + 0.5f);
            }
            marginLayoutParams.topMargin = i3;
        }
        layoutParams.width = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.icon);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ob2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.red_dot);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dj);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kzg);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            if (!z) {
                i4 = 4;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(i4);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setAlpha(1.0f);
            if (c1673606aB.b == ExtendedToolbarButton.HighLightMode.FALSE) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setAlpha(0.5f);
            }
        }
        renderLocalIcon(c1673606aB.i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, textView);
        renderIconRedDot(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, c1673606aB);
        if (this.mToolbarManager.LJIJ(c1673606aB)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.64f);
            textView.setAlpha(0.64f);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(0.0f);
        }
        if (c078wLJIIL instanceof C07CS) {
            ((C07CS) c078wLJIIL).P8();
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getBackground().mutate().setColorFilter(-15329245, PorterDuff.Mode.SRC_ATOP);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(c1673606aB);
        gridLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.mViewMap.put(c1673606aB, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.mToolbarManager.LJJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1673606aB);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
    }
}
