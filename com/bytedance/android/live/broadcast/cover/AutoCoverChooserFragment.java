package com.bytedance.android.live.broadcast.cover;

import X.C07F3;
import X.C1254790ieI;
import X.C1444670naY;
import X.C1774606qT;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2359291HGy;
import X.C289910BHu;
import X.C297850BfA;
import X.C298000BfP;
import X.C298030BfS;
import X.C298040BfT;
import X.InterfaceC1162204Zt;
import X.InterfaceC298010BfQ;
import X.ViewOnClickListenerC945140aar;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS535S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AutoCoverChooserFragment extends AppCompatDialog {
    public static final C298030BfS Companion = new Object() { // from class: X.0BfS
    };
    public ViewOnClickListenerC945140aar controller;
    public ImageModel coverImageModel;
    public boolean hasUploadAvatar;
    public boolean isCheck;
    public boolean isViewValid;
    public String localImagePath;
    public StartLiveViewModel mStartLiveViewModel;

    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3bae;
    }

    public final ViewOnClickListenerC945140aar getController() {
        return this.controller;
    }

    public final StartLiveViewModel getMStartLiveViewModel() {
        return this.mStartLiveViewModel;
    }

    public final boolean isViewValid() {
        return this.isViewValid;
    }

    public final void cancelAutoCover() {
        this.hasUploadAvatar = true;
        updateAutoCoverSwitchBg();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isViewValid = false;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        C07F3.LIZLLL().LJFF();
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_live_broadcast_cover_AutoCoverChooserFragment_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C07F3.LIZLLL().LIZ();
        resetCoverImg();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isViewValid = true;
        C2359291HGy.LIZLLL().sendLog("livesdk_live_cover_panel_show", reportArgs(), new Object[0]);
    }

    private final void initListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._3v0_res_0x7f0ac1d4), new ACListenerS40S0100000_2(this, 178));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.anp), new ACListenerS40S0100000_2(this, 179));
    }

    private final void resetCoverImg() {
        ((SimpleDraweeView) findViewById(R.id.fb__res_0x7f0a270e)).setImageResource(R.drawable.__res_0x7f086531);
        findViewById(R.id.fb__res_0x7f0a270e).setBackgroundResource(R.drawable.__res_0x7f0865fe);
        if (!StringUtils.isEmpty(this.localImagePath)) {
            ImageLoader.LJIJJLI((HSImageView) findViewById(R.id.fb__res_0x7f0a270e), this.localImagePath);
        } else {
            ImageLoader.LJFF((HSImageView) findViewById(R.id.fb__res_0x7f0a270e), this.coverImageModel);
        }
    }

    public final Map<String, String> reportArgs() {
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        StartLiveViewModel startLiveViewModel = this.mStartLiveViewModel;
        if (startLiveViewModel != null && (interfaceC1162204ZtVl1 = startLiveViewModel.vl1()) != null) {
            value = interfaceC1162204ZtVl1.getValue();
        } else {
            value = null;
        }
        linkedHashMap.put("live_type", C1444670naY.LIZJ(value));
        linkedHashMap.put("user_id", C1444670naY.LIZ());
        return linkedHashMap;
    }

    public final void onClickAutoCoverSwitch() {
        if (this.hasUploadAvatar) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.HAS_SHOW_GUIDE_AUTO_COVER_DIALOG;
            if (!pluginProperty.LIZ().booleanValue()) {
                C1774606qT.LIZIZ().LIZ();
                LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 4);
                C297850BfA c297850BfA = builder.LIZ;
                c297850BfA.LIZ = 6;
                builder.LIZ.LJFF = LayoutInflater.from(c297850BfA.LIZIZ).inflate(R.layout.__res_0x7f0d3937, (ViewGroup) null);
                builder.LIZIZ(0, R.string.__res_0x7f1190bc, new ACListenerS535S0100000_6(this, 6));
                builder.LIZIZ(1, R.string.__res_0x7f1190ba, new DialogInterface.OnClickListener() { // from class: X.0BfR
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                builder.LIZ.LJIIIIZZ = new DialogInterface.OnDismissListener() { // from class: X.0BfO
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        C1774606qT.LIZIZ().LIZLLL();
                    }
                };
                builder.LJII();
                C289910BHu.LJ(pluginProperty, Boolean.TRUE);
                return;
            }
        }
        this.isCheck = !this.isCheck;
        updateAutoCoverSwitchBg();
    }

    public final void updateAutoCoverSwitchBg() {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtYl1;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtYl12;
        if (this.isCheck) {
            View viewFindViewById = findViewById(R.id.a___res_0x7f0a0ce8);
            if (viewFindViewById != null) {
                viewFindViewById.setBackground(getContext().getResources().getDrawable(R.drawable.__res_0x7f085ffe));
            }
            StartLiveViewModel startLiveViewModel = this.mStartLiveViewModel;
            if (startLiveViewModel != null && (interfaceC1162204ZtYl12 = startLiveViewModel.yl1()) != null) {
                interfaceC1162204ZtYl12.setValue(1L);
            }
            ViewOnClickListenerC945140aar viewOnClickListenerC945140aar = this.controller;
            if (viewOnClickListenerC945140aar != null) {
                viewOnClickListenerC945140aar.LJIIIIZZ(1L);
                return;
            }
            return;
        }
        View viewFindViewById2 = findViewById(R.id.a___res_0x7f0a0ce8);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setBackground(getContext().getResources().getDrawable(R.drawable.__res_0x7f085fff));
        }
        StartLiveViewModel startLiveViewModel2 = this.mStartLiveViewModel;
        if (startLiveViewModel2 != null && (interfaceC1162204ZtYl1 = startLiveViewModel2.yl1()) != null) {
            interfaceC1162204ZtYl1.setValue(2L);
        }
        ViewOnClickListenerC945140aar viewOnClickListenerC945140aar2 = this.controller;
        if (viewOnClickListenerC945140aar2 == null) {
            return;
        }
        viewOnClickListenerC945140aar2.LJIIIIZZ(2L);
    }

    private final void initView() {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtYl1;
        boolean z = true;
        findViewById(R.id.a___res_0x7f0a0ce8).setClickable(true);
        StartLiveViewModel startLiveViewModel = this.mStartLiveViewModel;
        if (startLiveViewModel == null || (interfaceC1162204ZtYl1 = startLiveViewModel.yl1()) == null || interfaceC1162204ZtYl1.getValue().longValue() != 1) {
            z = false;
        }
        this.isCheck = z;
        updateAutoCoverSwitchBg();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.a___res_0x7f0a0ce8), new ACListenerS40S0100000_2(this, 180));
        ViewGroup.LayoutParams layoutParams = findViewById(R.id.fb__res_0x7f0a270e).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.height = ScreenUtils.getScreenWidth();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.fb__res_0x7f0a270e), layoutParams2);
        View viewFindViewById = findViewById(R.id._3v0_res_0x7f0ac1d4);
        C298040BfT c298040BfT = InterfaceC298010BfQ.LIZ;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c298040BfT.getClass();
        C298000BfP c298000BfP = new C298000BfP(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(c298000BfP.LIZIZ, 2.0f));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"));
        viewFindViewById.setBackground(gradientDrawable);
    }

    public final void setController(ViewOnClickListenerC945140aar viewOnClickListenerC945140aar) {
        this.controller = viewOnClickListenerC945140aar;
    }

    public final void setMStartLiveViewModel(StartLiveViewModel startLiveViewModel) {
        this.mStartLiveViewModel = startLiveViewModel;
    }

    public final void updateCoverImage(ImageModel imageModel) {
        this.coverImageModel = imageModel;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_cover_AutoCoverChooserFragment_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_cover_AutoCoverChooserFragment_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcast_cover_AutoCoverChooserFragment_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    public AutoCoverChooserFragment(Context context) {
        super(context, R.style.__res_0x7f120b9f);
        this.isCheck = true;
        supportRequestWindowFeature(1);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_cover_AutoCoverChooserFragment_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_broadcast_cover_AutoCoverChooserFragment_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_cover_AutoCoverChooserFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_broadcast_cover_AutoCoverChooserFragment_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_broadcast_cover_AutoCoverChooserFragment_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    public final void updateCoverSdcardImage(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.localImagePath = path;
        if (isShowing()) {
            ImageLoader.LJIJJLI((HSImageView) findViewById(R.id.fb__res_0x7f0a270e), this.localImagePath);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_cover_AutoCoverChooserFragment_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_broadcast_cover_AutoCoverChooserFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
        if (appCompatDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((appCompatDialog instanceof BottomSheetDialog) || (appCompatDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (appCompatDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(appCompatDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(appCompatDialog);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        super.setContentView(getLayoutId());
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -1);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setGravity(80);
        }
        initView();
        initListener();
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_cover_AutoCoverChooserFragment_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcast_cover_AutoCoverChooserFragment_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(appCompatDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                c2252541CzJ.LJIIIIZZ(appCompatDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(appCompatDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(appCompatDialog));
        }
    }

    @JvmStatic
    public static final AutoCoverChooserFragment newInstance(Context context, StartLiveViewModel startLiveViewModel, ViewOnClickListenerC945140aar viewOnClickListenerC945140aar) {
        Companion.getClass();
        AutoCoverChooserFragment autoCoverChooserFragment = new AutoCoverChooserFragment(context);
        autoCoverChooserFragment.setMStartLiveViewModel(startLiveViewModel);
        autoCoverChooserFragment.setController(viewOnClickListenerC945140aar);
        return autoCoverChooserFragment;
    }
}
