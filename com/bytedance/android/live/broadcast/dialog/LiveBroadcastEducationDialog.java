package com.bytedance.android.live.broadcast.dialog;

import X.C07M3;
import X.C07M6;
import X.C07M7;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2359291HGy;
import X.C818860VxZ;
import Y.ACListenerS16S0200000_2;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.ui.LiveRoundImageView;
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
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveBroadcastEducationDialog extends Dialog {
    public TextView bottomButton;
    public TextView contentText;
    public C07M6 mBackPressedListener;
    public C07M7 mOutsideTouchListener;
    public final C07M3 parameter;
    public View rootView;
    public long startShowTime;
    public TextView titleText;
    public TextView topButton;
    public LiveRoundImageView topImage;
    public RelativeLayout topImageContainer;

    public void com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final void setOnDialogOutsideTouchListener(C07M7 c07m7) {
    }

    public final C07M3 getParameter() {
        return this.parameter;
    }

    public final long getStartShowTime() {
        return this.startShowTime;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
    }

    public final LiveRoundImageView getTopImage() {
        RelativeLayout relativeLayout = this.topImageContainer;
        Intrinsics.checkNotNull(relativeLayout);
        relativeLayout.setVisibility(0);
        return this.topImage;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(window.getAttributes());
            layoutParams.width = (int) getContext().getResources().getDimension(R.dimen.__res_0x7f070d55);
            layoutParams.height = -2;
            window.setAttributes(layoutParams);
        }
        this.startShowTime = System.currentTimeMillis();
    }

    private final void setupViews() {
        this.topImageContainer = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id._0yo_res_0x7f0aaf5b);
        this.topImage = (LiveRoundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.top_image);
        this.titleText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.wfg);
        this.contentText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.wfb);
        this.topButton = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.hje);
        this.bottomButton = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.hjd);
    }

    public final void setStartShowTime(long j) {
        this.startShowTime = j;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LiveBroadcastEducationDialog liveBroadcastEducationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveBroadcastEducationDialog, false);
        }
        liveBroadcastEducationDialog.com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog__hide$___twin___();
    }

    public static void com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LiveBroadcastEducationDialog liveBroadcastEducationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveBroadcastEducationDialog, true);
        }
        liveBroadcastEducationDialog.com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LiveBroadcastEducationDialog liveBroadcastEducationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveBroadcastEducationDialog, false);
        }
        liveBroadcastEducationDialog.com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog__onStop$___twin___();
    }

    public final void updateTopButton(CharSequence msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        TextView textView = this.topButton;
        if (textView != null) {
            textView.setText(msg);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (1 == event.getAction()) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            isOutOfBounds(context, event);
        }
        return super.onTouchEvent(event);
    }

    public final void updateMessage(CharSequence charSequence) {
        TextView textView;
        TextView textView2 = this.contentText;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        if (!TextUtils.isEmpty(charSequence) && (textView = this.contentText) != null) {
            textView.setVisibility(0);
        }
    }

    public final void updateTitle(CharSequence charSequence) {
        TextView textView;
        TextView textView2 = this.titleText;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        if (!TextUtils.isEmpty(charSequence) && (textView = this.titleText) != null) {
            textView.setVisibility(0);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_LiveBroadcastEducationDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    private final void initEvents(C07M3 c07m3) {
        TextView textView = this.titleText;
        if (textView != null) {
            textView.setText(c07m3.LIZJ);
        }
        if (TextUtils.isEmpty(c07m3.LIZJ)) {
            TextView textView2 = this.titleText;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else {
            TextView textView3 = this.titleText;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
        }
        TextView textView4 = this.contentText;
        if (textView4 != null) {
            textView4.setText(c07m3.LIZLLL);
        }
        TextView textView5 = this.contentText;
        if (textView5 != null) {
            textView5.setGravity(0);
        }
        if (TextUtils.isEmpty(c07m3.LIZLLL)) {
            TextView textView6 = this.contentText;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
        } else {
            TextView textView7 = this.contentText;
            if (textView7 != null) {
                textView7.setVisibility(0);
            }
        }
        TextView textView8 = this.topButton;
        if (textView8 != null) {
            textView8.setText(c07m3.LJ);
        }
        TextView textView9 = this.topButton;
        if (textView9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView9, new ACListenerS16S0200000_2(c07m3, this, 51));
        }
        TextView textView10 = this.bottomButton;
        if (textView10 != null) {
            textView10.setText(c07m3.LJI);
        }
        TextView textView11 = this.bottomButton;
        if (textView11 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView11, new ACListenerS16S0200000_2(c07m3, this, 52));
        }
        if (c07m3.LIZIZ != null) {
            RelativeLayout relativeLayout = this.topImageContainer;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            LiveRoundImageView liveRoundImageView = this.topImage;
            if (liveRoundImageView != null) {
                liveRoundImageView.setImageDrawable(c07m3.LIZIZ);
            }
        }
        setCanceledOnTouchOutside(c07m3.LJIIJ);
        setCancelable(c07m3.LJIIIZ);
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, null);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, c07m3.LJIIIIZZ);
        setOnShowListener(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveBroadcastEducationDialog(Context context, C07M3 parameter) {
        super(context, R.style.__res_0x7f120bfa);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        this.parameter = parameter;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3944, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.rootView = viewInflate;
        setContentView(viewInflate);
        setupViews();
        initEvents(parameter);
    }

    public final void dismiss(String dismissType, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(dismissType, "dismissType");
        dismiss();
        HashMap map2 = new HashMap();
        map2.put("jump_type", dismissType);
        map2.put("duration", String.valueOf(System.currentTimeMillis() - this.startShowTime));
        if (map != null) {
            map2.putAll(map);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_violate_learn_pop_duration", map2, new Object[0]);
    }

    private final boolean isOutOfBounds(Context context, MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int scaledWindowTouchSlop = ViewConfiguration.get(context).getScaledWindowTouchSlop();
        if (getWindow() == null) {
            return true;
        }
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window) == null) {
            return true;
        }
        Window window2 = getWindow();
        Intrinsics.checkNotNull(window2);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        int i = -scaledWindowTouchSlop;
        if (x < i || y < i || x > viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth() + scaledWindowTouchSlop || y > viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight() + scaledWindowTouchSlop) {
            return true;
        }
        return false;
    }
}
