package com.bytedance.android.livesdk.chatroom.ui;

import X.C071K;
import X.C071L;
import X.C07CO;
import X.C07FE;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1283204tP;
import X.C1646530sq8;
import X.C1865307Ce;
import X.C1875507Gc;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.common.utility.UIUtils;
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
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LandscapePicTypeSettingDialog extends Dialog implements C07FE {
    public static final C07CO Companion = new Object() { // from class: X.07CO
    };
    public final int DIALOG_WIDTH;
    public boolean isClickDismiss;
    public ImageView mAutoImageView;
    public LinearLayout mAutoLayout;
    public TextView mAutoTextView;
    public ImageView mEnlargeImageView;
    public LinearLayout mEnlargeLayout;
    public TextView mEnlargeTextView;
    public View mRootView;
    public ImageView mStretchImageView;
    public LinearLayout mStretchLayout;
    public TextView mStretchTextView;
    public final Function1<Integer, Unit> onClick;

    public void com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Function1<Integer, Unit> getOnClick() {
        return this.onClick;
    }

    @Override // X.C07FE
    public int getActualContentWidth() {
        return UtilityKotlinExtentionsKt.LJIIJ(252);
    }

    public final boolean isLandscapeScaleEnable() {
        return C1646530sq8.LIZ.getValue().LJIILIIL();
    }

    private final void clickDismissDialog() {
        if (C1646530sq8.LIZ.getValue().LJIIL()) {
            this.isClickDismiss = true;
            dismiss();
        }
    }

    private final void selectAuto() {
        LinearLayout linearLayout = this.mAutoLayout;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f0860e0);
        ImageView imageView = this.mAutoImageView;
        Intrinsics.checkNotNull(imageView);
        imageView.setBackgroundResource(R.drawable.__res_0x7f086c4a);
        TextView textView = this.mAutoTextView;
        Intrinsics.checkNotNull(textView);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061d71));
    }

    private final void selectEnlarge() {
        LinearLayout linearLayout = this.mEnlargeLayout;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f0860e0);
        ImageView imageView = this.mEnlargeImageView;
        Intrinsics.checkNotNull(imageView);
        imageView.setBackgroundResource(R.drawable.__res_0x7f086c4a);
        TextView textView = this.mEnlargeTextView;
        Intrinsics.checkNotNull(textView);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061d71));
    }

    private final void selectFillParent() {
        LinearLayout linearLayout = this.mStretchLayout;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f0860e0);
        ImageView imageView = this.mStretchImageView;
        Intrinsics.checkNotNull(imageView);
        imageView.setBackgroundResource(R.drawable.__res_0x7f086c4a);
        TextView textView = this.mStretchTextView;
        Intrinsics.checkNotNull(textView);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061d71));
    }

    private final void setClickListener() {
        LinearLayout linearLayout = this.mAutoLayout;
        Intrinsics.checkNotNull(linearLayout);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 598));
        LinearLayout linearLayout2 = this.mStretchLayout;
        Intrinsics.checkNotNull(linearLayout2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS40S0100000_2(this, 599));
        LinearLayout linearLayout3 = this.mEnlargeLayout;
        Intrinsics.checkNotNull(linearLayout3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new ACListenerS40S0100000_2(this, 600));
    }

    private final void unSelectAuto() {
        LinearLayout linearLayout = this.mAutoLayout;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setBackgroundResource(0);
        ImageView imageView = this.mAutoImageView;
        Intrinsics.checkNotNull(imageView);
        imageView.setBackgroundResource(0);
        TextView textView = this.mAutoTextView;
        Intrinsics.checkNotNull(textView);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061d66));
    }

    private final void unSelectEnlarge() {
        LinearLayout linearLayout = this.mEnlargeLayout;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setBackgroundResource(0);
        ImageView imageView = this.mEnlargeImageView;
        Intrinsics.checkNotNull(imageView);
        imageView.setBackgroundResource(0);
        TextView textView = this.mEnlargeTextView;
        Intrinsics.checkNotNull(textView);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061d66));
    }

    private final void unSelectFillParent() {
        LinearLayout linearLayout = this.mStretchLayout;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setBackgroundResource(0);
        ImageView imageView = this.mStretchImageView;
        Intrinsics.checkNotNull(imageView);
        imageView.setBackgroundResource(0);
        TextView textView = this.mStretchTextView;
        Intrinsics.checkNotNull(textView);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061d66));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (isLandscapeScaleEnable() && !this.isClickDismiss && C1646530sq8.LIZ.getValue().LJIIL()) {
            MatchRoomLandScapeAnimUtil.LIZ.LJI("LandscapePicTypeSettingDialog");
        }
        this.isClickDismiss = false;
        MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil = MatchRoomLandScapeAnimUtil.LIZ;
        matchRoomLandScapeAnimUtil.getClass();
        MatchRoomLandScapeAnimUtil.LJIIL("LandscapePicTypeSettingDialog");
        matchRoomLandScapeAnimUtil.resetState();
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void show() {
        if (C1646530sq8.LIZ.getValue().LJIIIZ()) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
            if (isLandscapeScaleEnable()) {
                MatchRoomLandScapeAnimUtil.LIZ.getClass();
                MatchRoomLandScapeAnimUtil.LJIJI("LandscapePicTypeSettingDialog", this, -1);
            }
        } else {
            if (isLandscapeScaleEnable()) {
                MatchRoomLandScapeAnimUtil.LIZ.getClass();
                MatchRoomLandScapeAnimUtil.LJIJI("LandscapePicTypeSettingDialog", this, -1);
            }
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        }
        setClickListener();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LandscapePicTypeSettingDialog landscapePicTypeSettingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(landscapePicTypeSettingDialog, false);
        }
        landscapePicTypeSettingDialog.com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LandscapePicTypeSettingDialog landscapePicTypeSettingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(landscapePicTypeSettingDialog, true);
        }
        landscapePicTypeSettingDialog.com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LandscapePicTypeSettingDialog landscapePicTypeSettingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(landscapePicTypeSettingDialog, false);
        }
        landscapePicTypeSettingDialog.com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_LandscapePicTypeSettingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        requestWindowFeature(1);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3e8c, (ViewGroup) null);
        this.mRootView = viewInflate;
        if (Build.VERSION.SDK_INT > 23) {
            Intrinsics.checkNotNull(viewInflate);
            viewInflate.setBackgroundResource(R.drawable.__res_0x7f086fe5);
        } else {
            Intrinsics.checkNotNull(viewInflate);
            viewInflate.setBackgroundResource(R.drawable.__res_0x7f0863a4);
        }
        View view = this.mRootView;
        Intrinsics.checkNotNull(view);
        setContentView(view);
        int i = this.DIALOG_WIDTH;
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            C071L c071l = C071K.LIZJ;
            c071l.LIZ();
            c071l.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, OpenOptimizeTakePhotoMaxH.OPTION_H);
            c071l.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setLayout((int) UIUtils.dip2Px(getContext(), i), -1);
            window.setGravity(8388613);
        }
        C1283204tP.LIZ(this);
        View view2 = this.mRootView;
        Intrinsics.checkNotNull(view2);
        this.mAutoLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.pc4);
        View view3 = this.mRootView;
        Intrinsics.checkNotNull(view3);
        this.mStretchLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ps5);
        View view4 = this.mRootView;
        Intrinsics.checkNotNull(view4);
        this.mEnlargeLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.phq);
        View view5 = this.mRootView;
        Intrinsics.checkNotNull(view5);
        this.mAutoImageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.mli);
        View view6 = this.mRootView;
        Intrinsics.checkNotNull(view6);
        this.mStretchImageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.nmm);
        View view7 = this.mRootView;
        Intrinsics.checkNotNull(view7);
        this.mEnlargeImageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.mxz);
        View view8 = this.mRootView;
        Intrinsics.checkNotNull(view8);
        this.mAutoTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._1qo_res_0x7f0ab461);
        View view9 = this.mRootView;
        Intrinsics.checkNotNull(view9);
        this.mStretchTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id._3bv_res_0x7f0abea3);
        View view10 = this.mRootView;
        Intrinsics.checkNotNull(view10);
        this.mEnlargeTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id._185_res_0x7f0ab744);
        setPictureTypeForUi(C1875507Gc.LIZ, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LandscapePicTypeSettingDialog(Context context, Function1<? super Integer, Unit> onClick) {
        super(context, R.style.__res_0x7f120ba2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.onClick = onClick;
        this.DIALOG_WIDTH = CameraPositionSearchWaitTime.DEFAULT;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setPictureTypeForUi(int r6, boolean r7) {
        /*
            r5 = this;
            if (r7 == 0) goto L5a
            kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> r1 = r5.onClick
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r1.invoke(r0)
            X.04YG r4 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r2 = 0
            r1 = 3
            r0 = 0
            com.bytedance.android.livesdk.chatroom.RoomContext r3 = X.C04YG.LIZLLL(r4, r0, r2, r1)
            if (r3 == 0) goto L2c
            X.0alE r2 = r3.c8
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext.z8
            r0 = 283(0x11b, float:3.97E-43)
            r0 = r1[r0]
            java.lang.Object r1 = r2.LIZ(r3, r0)
            X.04Zu r1 = (X.InterfaceC1162304Zu) r1
            if (r1 == 0) goto L2c
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
        L2c:
            int r0 = X.C1875507Gc.LIZ
            java.lang.String r3 = "LandscapePicTypeSettingManager setCurrentPicType "
            java.lang.String r2 = "SandwichBorderInfo"
            if (r6 != r0) goto L6c
            boolean r0 = X.C1875507Gc.LJ
            if (r0 != 0) goto L6c
            com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil r0 = com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil.LIZ
            r0.getClass()
            boolean r0 = com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil.LIZIZ
            if (r0 != 0) goto L6c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            r1.append(r6)
            java.lang.String r0 = " not need reset"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.d(r2, r0)
        L57:
            r5.clickDismissDialog()
        L5a:
            if (r6 == 0) goto Lab
            r0 = 1
            if (r6 == r0) goto La1
            r0 = 2
            if (r6 != r0) goto L6b
            r5.selectEnlarge()
            r5.unSelectAuto()
            r5.unSelectFillParent()
        L6b:
            return
        L6c:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            r1.append(r6)
            java.lang.String r0 = " , lastPicType  "
            r1.append(r0)
            int r0 = X.C1875507Gc.LIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.d(r2, r0)
            com.bytedance.android.livesdk.rxbus.RxBus r3 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
            X.04Mh r2 = new X.04Mh
            int r1 = X.C1875507Gc.LIZ
            boolean r0 = X.C1875507Gc.LJFF()
            r2.<init>(r1, r6, r0)
            r3.LIZ(r2)
            X.C1875507Gc.LIZ = r6
            if (r6 == 0) goto L57
            r0 = 0
            X.C1875507Gc.LIZJ = r0
            goto L57
        La1:
            r5.selectFillParent()
            r5.unSelectAuto()
            r5.unSelectEnlarge()
            return
        Lab:
            r5.selectAuto()
            r5.unSelectEnlarge()
            r5.unSelectFillParent()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.LandscapePicTypeSettingDialog.setPictureTypeForUi(int, boolean):void");
    }

    public static /* synthetic */ void setPictureTypeForUi$default(LandscapePicTypeSettingDialog landscapePicTypeSettingDialog, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        landscapePicTypeSettingDialog.setPictureTypeForUi(i, z);
    }
}
