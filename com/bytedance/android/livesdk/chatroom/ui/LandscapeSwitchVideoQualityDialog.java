package com.bytedance.android.livesdk.chatroom.ui;

import X.C04YG;
import X.C07F3;
import X.C07FE;
import X.C07G3;
import X.C07G4;
import X.C07G5;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1505605oB;
import X.C1621630sBy;
import X.C1865307Ce;
import X.C1947207dD;
import X.C1948707dS;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.InterfaceC1162304Zu;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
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
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LandscapeSwitchVideoQualityDialog extends Dialog implements C07FE {
    public static final C07G3 Companion = new Object() { // from class: X.07G3
    };
    public C1947207dD adapter;
    public final DataCenter dataCenter;
    public final boolean isPortrait;
    public final int layoutId;
    public final float mContentMarginLeftDp;
    public float mShaddowWidthDp;
    public final float mWindowWidthDp;
    public final Room room;
    public final C07G5 switchResolutionDialogConfig;

    public void com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final int getLayoutId() {
        return this.layoutId;
    }

    public final C07G5 getSwitchResolutionDialogConfig() {
        return this.switchResolutionDialogConfig;
    }

    @Override // X.C07FE
    public int getActualContentWidth() {
        return (int) UtilityKotlinExtentionsKt.LJIIIZ(this.mWindowWidthDp);
    }

    public final int getFilterDisabledResolution() {
        return C1948707dS.LIZ.getValue().LIZLLL();
    }

    public final void refreshView() {
        C1947207dD c1947207dD = this.adapter;
        if (c1947207dD == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1947207dD = null;
        }
        c1947207dD.notifyDataSetChanged();
    }

    private final void changeListMargin() {
        if (findViewById(R.id.wpg) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = findViewById(R.id.wpg).getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = (int) UtilityKotlinExtentionsKt.LJIIIZ(this.mContentMarginLeftDp);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.wpg), layoutParams);
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
            marginLayoutParams.leftMargin = (int) UtilityKotlinExtentionsKt.LJIIIZ(this.mContentMarginLeftDp);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.wpg), marginLayoutParams);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        MatchRoomLandScapeAnimUtil.LIZ.LJI("LandscapeSwitchVideoQualityDialog");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL.T6.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[221])) != null) {
            interfaceC1162304Zu.setValue(Boolean.FALSE);
        }
        super.dismiss();
        C07F3.LIZLLL().LJFF();
    }

    @Override // android.app.Dialog
    public void show() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C07F3.LIZLLL().LIZ();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL.T6.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[221])) != null) {
            interfaceC1162304Zu.setValue(Boolean.TRUE);
        }
        MatchRoomLandScapeAnimUtil.LIZ.getClass();
        MatchRoomLandScapeAnimUtil.LJIJI("LandscapeSwitchVideoQualityDialog", this, -1);
        AudienceVideoResolutionManager.LIZ.getClass();
        AudienceVideoResolutionManager.LJIILLIIL(AudienceVideoResolutionManager.LIZLLL, "dialog_show");
    }

    private final void initView() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Room room = this.room;
        DataCenter dataCenter = this.dataCenter;
        AudienceVideoResolutionManager.LIZIZ();
        this.adapter = new C1947207dD(context, room, dataCenter, new ALambdaS887S0100000_3(this, 449), new ALambdaS834S0100000_3(this, 205));
        View viewFindViewById = findViewById(R.id.u___res_0x7f0a8bb0);
        viewFindViewById.setVisibility(0);
        LiveAccessibilityHelper.LIZIZ(viewFindViewById, "关闭", true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 601));
        findViewById(R.id.wpg).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0863a4));
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.wpg);
        C1947207dD c1947207dD = this.adapter;
        C1947207dD c1947207dD2 = null;
        if (c1947207dD == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1947207dD = null;
        }
        recyclerView.setAdapter(c1947207dD);
        ((RecyclerView) findViewById(R.id.wpg)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) findViewById(R.id.wpg)).addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.07G1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (this.a.getSwitchResolutionDialogConfig().LIZ()) {
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null && childAdapterPosition == adapter.getItemCount() - 1) {
                        outRect.bottom = 0;
                    } else {
                        outRect.bottom = UtilityKotlinExtentionsKt.LJIIJ(12);
                    }
                }
            }
        });
        if (!this.switchResolutionDialogConfig.LIZ()) {
            C1947207dD c1947207dD3 = this.adapter;
            if (c1947207dD3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                c1947207dD2 = c1947207dD3;
            }
            if (c1947207dD2.getItemCount() > 5) {
                UIUtils.updateLayoutMargin(findViewById(R.id.wpg), -3, (int) UtilityKotlinExtentionsKt.LJIIIZ(20.0f), -3, (int) UtilityKotlinExtentionsKt.LJIIIZ(20.0f));
            }
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LandscapeSwitchVideoQualityDialog landscapeSwitchVideoQualityDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(landscapeSwitchVideoQualityDialog, false);
        }
        landscapeSwitchVideoQualityDialog.com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LandscapeSwitchVideoQualityDialog landscapeSwitchVideoQualityDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(landscapeSwitchVideoQualityDialog, true);
        }
        landscapeSwitchVideoQualityDialog.com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LandscapeSwitchVideoQualityDialog landscapeSwitchVideoQualityDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(landscapeSwitchVideoQualityDialog, false);
        }
        landscapeSwitchVideoQualityDialog.com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapeSwitchVideoQualityDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        super.onCreate(bundle);
        View viewInflate = LayoutInflater.from(getContext()).inflate(this.layoutId, (ViewGroup) null);
        setContentView(viewInflate);
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
            window.setLayout((int) UIUtils.dip2Px(window.getContext(), this.mShaddowWidthDp), -1);
            window.setGravity(8388613);
            if (!PadConfigUtils.LIZJ()) {
                C1505605oB.LIZJ(window);
            }
        }
        MatchRoomLandScapeAnimUtil.LIZ.getClass();
        if (MatchRoomLandScapeAnimUtil.LIZIZ) {
            viewInflate.setBackgroundResource(0);
        } else {
            viewInflate.setBackgroundResource(R.drawable.__res_0x7f086581);
        }
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeSwitchVideoQualityDialog(Context context, Room room, DataCenter dataCenter) {
        boolean zBooleanValue;
        int i;
        Boolean bool;
        super(context, R.style.__res_0x7f120b7d);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        this.room = room;
        this.dataCenter = dataCenter;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.isPortrait = zBooleanValue;
        this.mWindowWidthDp = 244.0f;
        this.mShaddowWidthDp = 600.0f;
        this.mContentMarginLeftDp = 20.0f;
        C07G5 value = C07G4.LIZ.getValue();
        this.switchResolutionDialogConfig = value;
        if (value.LIZ()) {
            i = R.layout.__res_0x7f0d3ab8;
        } else {
            i = R.layout.__res_0x7f0d3ab7;
        }
        this.layoutId = i;
    }
}
