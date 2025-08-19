package com.bytedance.android.livesdk.chatroom.replay.toolbar.dailog;

import X.AbstractC1711206gF;
import X.AnonymousClass0701;
import X.C05RV;
import X.C06QD;
import X.C07F3;
import X.C07FE;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1283204tP;
import X.C1621630sBy;
import X.C1669806Yz;
import X.C1704406f9;
import X.C1709706g0;
import X.C1721806hx;
import X.C1735906kE;
import X.C1737206kR;
import X.C1738006kZ;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.InterfaceC1712106gO;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayAdaptiveDialogUIState;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.view.actionsheet.ReplayActionSheet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import java.util.List;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayLandscapeTopMoreDialog extends Dialog implements C07FE {
    public RecyclerView.Adapter<?> adapter;
    public DataCenter dataCenter;
    public int gridSpanCount;
    public int itemLayoutId;
    public int mToolbarManagerType;
    public final List<ToolbarButton> supportButtons;

    public void com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        ((ReplayAdaptiveDialogUIState) ReplayRoomFragmentScopeUtil.LIZ(ReplayAdaptiveDialogUIState.class)).LJIILL("ReplayLandscapeTopMoreDialog");
        super.dismiss();
        C07F3.LIZLLL().LJFF();
    }

    @Override // X.C07FE
    public int getActualContentWidth() {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1738006kZ.class);
        Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
        abstractC1711206gFLIZ.getClass();
        return UtilityKotlinExtentionsKt.LIZJ(375);
    }

    private final void initView() {
        InterfaceC1712106gO interfaceC1712106gOLJJI = AnonymousClass0701.LJJI();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.adapter = interfaceC1712106gOLJJI.LIZIZ(this.mToolbarManagerType, this.itemLayoutId, context, C06QD.LIZ(this.supportButtons), new ALambdaS886S0100000_2(this, 77));
        ((RecyclerView) findViewById(R.id.cuu)).addItemDecoration(new C05RV(this.gridSpanCount));
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.cuu);
        RecyclerView.Adapter<?> adapter = this.adapter;
        if (adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            adapter = null;
        }
        recyclerView.setAdapter(adapter);
        Context context2 = getContext();
        int size = this.supportButtons.size();
        int size2 = this.gridSpanCount;
        if (size <= size2) {
            size2 = this.supportButtons.size();
        }
        ((RecyclerView) findViewById(R.id.cuu)).setLayoutManager(new GridLayoutManager(context2, size2));
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C07F3.LIZLLL().LIZ();
        this.dataCenter.lambda$put$1("data_predictor_more_entrance_shwo", Boolean.TRUE);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            C1721806hx.LIZ(dataCenter).LIZLLL("more_panel_show", null, new Object[0]);
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(ReplayAdaptiveDialogUIState.class);
        abstractC1711206gFLIZ.getClass();
        if (abstractC1711206gFLIZ.LJIIIIZZ() && abstractC1711206gFLIZ.LJ()) {
            MatchRoomLandScapeAnimUtil.LIZ.getClass();
            MatchRoomLandScapeAnimUtil.LJIJI("ReplayLandscapeTopMoreDialog", this, -1);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ReplayLandscapeTopMoreDialog replayLandscapeTopMoreDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(replayLandscapeTopMoreDialog, false);
        }
        replayLandscapeTopMoreDialog.com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ReplayLandscapeTopMoreDialog replayLandscapeTopMoreDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(replayLandscapeTopMoreDialog, true);
        }
        replayLandscapeTopMoreDialog.com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ReplayLandscapeTopMoreDialog replayLandscapeTopMoreDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(replayLandscapeTopMoreDialog, false);
        }
        replayLandscapeTopMoreDialog.com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    private final void calculateListMargin(ViewGroup.MarginLayoutParams marginLayoutParams) {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1738006kZ.class);
        int size = this.supportButtons.size();
        int iLIZJ = 0;
        if (!abstractC1711206gFLIZ.LJ() || !abstractC1711206gFLIZ.LIZLLL()) {
            if (size != 1 && size != 2) {
                iLIZJ = UtilityKotlinExtentionsKt.LIZJ(30);
            } else {
                iLIZJ = UtilityKotlinExtentionsKt.LIZJ(45);
            }
        }
        marginLayoutParams.rightMargin = iLIZJ;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_toolbar_dailog_ReplayLandscapeTopMoreDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        Integer numValueOf;
        boolean z;
        Drawable drawableLIZ;
        super.onCreate(bundle);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        View viewInflate = layoutInflaterFrom.inflate(((C1738006kZ) ReplayRoomFragmentScopeUtil.LIZ(C1738006kZ.class)).LJIJ(), (ViewGroup) null);
        setContentView(viewInflate);
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1709706g0.class);
        int size = this.supportButtons.size();
        if (!abstractC1711206gFLIZ.LJII() || !abstractC1711206gFLIZ.LJFF()) {
            if (size != 1) {
                if (size != 2) {
                    numValueOf = Integer.valueOf(R.drawable.__res_0x7f0863a4);
                } else {
                    numValueOf = Integer.valueOf(R.drawable.__res_0x7f0863a9);
                }
            } else {
                numValueOf = Integer.valueOf(R.drawable.__res_0x7f0863a8);
            }
            if (numValueOf != null) {
                viewInflate.setBackground(C1621630sBy.LJIIJJI(numValueOf.intValue()));
            }
        }
        viewInflate.setPadding(UtilityKotlinExtentionsKt.LIZJ(0), viewInflate.getPaddingTop(), UtilityKotlinExtentionsKt.LIZJ(0), viewInflate.getPaddingBottom());
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
            window.setLayout(-2, -1);
            window.setGravity(8388613);
        }
        C1283204tP.LIZ(this);
        initView();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f8__res_0x7f0a2c3e);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 580));
        }
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        if (C1704406f9.LIZIZ(dataCenter) != null) {
            AbstractC1711206gF abstractC1711206gFLIZ2 = ReplayRoomFragmentScopeUtil.LIZ(C1738006kZ.class);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            abstractC1711206gFLIZ2.getClass();
            int screenHeight = UIUtils.getScreenHeight(context);
            int screenWidth = UIUtils.getScreenWidth(context);
            if (Math.max(screenHeight, screenWidth) * 9 > Math.min(screenHeight, screenWidth) * 16) {
                z = true;
            } else {
                z = false;
            }
            if ((!abstractC1711206gFLIZ2.LJ() || !abstractC1711206gFLIZ2.LIZLLL()) && (!abstractC1711206gFLIZ2.LJII() || !abstractC1711206gFLIZ2.LJFF())) {
                if (z) {
                    ReplayActionSheet.Companion.getClass();
                    drawableLIZ = C1735906kE.LIZ(2);
                } else {
                    ReplayActionSheet.Companion.getClass();
                    drawableLIZ = C1735906kE.LIZ(1);
                }
                if (drawableLIZ != null) {
                    viewInflate.setBackground(drawableLIZ);
                }
            }
            int iLJIILL = ((C1737206kR) ReplayRoomFragmentScopeUtil.LIZ(C1738006kZ.class)).LJIILL();
            Intrinsics.checkNotNull(viewInflate);
            C1669806Yz.LJFF(viewInflate, iLJIILL);
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setLayout(iLJIILL, -1);
            }
        }
        AbstractC1711206gF abstractC1711206gFLIZ3 = ReplayRoomFragmentScopeUtil.LIZ(ReplayAdaptiveDialogUIState.class);
        getWindow();
        abstractC1711206gFLIZ3.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ReplayLandscapeTopMoreDialog(Context context, List<? extends ToolbarButton> supportButtons, DataCenter dataCenter) {
        super(context, R.style.__res_0x7f120b7d);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(supportButtons, "supportButtons");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.supportButtons = supportButtons;
        this.dataCenter = dataCenter;
        this.gridSpanCount = 3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReplayLandscapeTopMoreDialog(Context mContext, List<? extends ToolbarButton> mFoldedList, DataCenter mDataCenter, int i, int i2, int i3) {
        this(mContext, mFoldedList, mDataCenter);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mFoldedList, "mFoldedList");
        Intrinsics.checkNotNullParameter(mDataCenter, "mDataCenter");
        this.gridSpanCount = i;
        this.mToolbarManagerType = i2;
        this.itemLayoutId = i3;
    }
}
