package com.bytedance.android.live.broadcast.dialog;

import X.AnonymousClass0671;
import X.C07E6;
import X.C07EA;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C15812060x;
import X.C1596210rWy;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.InterfaceC1596470rXO;
import Y.ACListenerS0S1200000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.message.Text;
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
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PreviewCommonBlockDialog extends Dialog {
    public static final C07EA Companion = new Object() { // from class: X.07EA
    };
    public CompositeDisposable disposable;
    public final C07E6 mParameter;

    public void com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog__onStop$___twin___() {
        super.onStop();
        this.disposable.dispose();
    }

    @Override // android.app.Dialog
    public void show() {
        WindowManager.LayoutParams attributes;
        INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (getWindow() != null) {
            Window window = getWindow();
            if (window != null) {
                attributes = window.getAttributes();
                if (attributes != null) {
                    attributes.width = (int) UIUtils.dip2Px(getContext(), 280.0f);
                    attributes.height = -2;
                    attributes.gravity = 17;
                }
            } else {
                attributes = null;
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setAttributes(attributes);
            }
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PreviewCommonBlockDialog previewCommonBlockDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(previewCommonBlockDialog, false);
        }
        previewCommonBlockDialog.com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog__hide$___twin___();
    }

    public static void com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PreviewCommonBlockDialog previewCommonBlockDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(previewCommonBlockDialog, true);
        }
        previewCommonBlockDialog.com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PreviewCommonBlockDialog previewCommonBlockDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(previewCommonBlockDialog, false);
        }
        previewCommonBlockDialog.com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_PreviewCommonBlockDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        int i;
        super.onCreate(bundle);
        int i2 = this.mParameter.LIZ;
        if (i2 != 1) {
            if (i2 != 2) {
                i = 0;
            } else {
                i = R.layout.__res_0x7f0d389d;
            }
        } else {
            i = R.layout.__res_0x7f0d3877;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(i, (ViewGroup) null);
        setContentView(viewInflate);
        setCancelable(this.mParameter.LJIIJJI);
        setCanceledOnTouchOutside(this.mParameter.LJIIL);
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, this.mParameter.LJIILL);
        setOnShowListener(this.mParameter.LJIILLIIL);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, this.mParameter.LJIIZILJ);
        int i3 = this.mParameter.LIZ;
        if (i3 != 1) {
            if (i3 == 2) {
                initNormalWarningDialog(viewInflate);
                return;
            }
            return;
        }
        initStrongWarningDialog(viewInflate);
    }

    private final void initNormalWarningDialog(final View view) {
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Text text = this.mParameter.LIZJ;
        TextView textView2 = null;
        if (text != null) {
            AnonymousClass0671.LIZ.getClass();
            C1596210rWy.LIZIZ.LJ(text, null, new C15812060x(0.0f), new InterfaceC1596470rXO() { // from class: X.0686
                @Override // X.InterfaceC1596470rXO
                public final void LIZ(IImageModel model) {
                    Intrinsics.checkNotNullParameter(model, "model");
                }

                @Override // X.InterfaceC1596470rXO
                public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                    TextView textView3;
                    Intrinsics.checkNotNullParameter(spannable, "spannable");
                    Intrinsics.checkNotNullParameter(info, "info");
                    View view2 = view;
                    if (view2 != null && (textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.title)) != null) {
                        textView3.setText(spannable);
                    }
                }
            });
        }
        Text text2 = this.mParameter.LIZLLL;
        if (text2 != null) {
            AnonymousClass0671.LIZ.getClass();
            C1596210rWy.LIZIZ.LJ(text2, null, new C15812060x(0.0f), new InterfaceC1596470rXO() { // from class: X.0687
                @Override // X.InterfaceC1596470rXO
                public final void LIZ(IImageModel model) {
                    Intrinsics.checkNotNullParameter(model, "model");
                }

                @Override // X.InterfaceC1596470rXO
                public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                    TextView textView3;
                    Intrinsics.checkNotNullParameter(spannable, "spannable");
                    Intrinsics.checkNotNullParameter(info, "info");
                    View view2 = view;
                    if (view2 != null && (textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.uvg)) != null) {
                        textView3.setText(spannable);
                    }
                }
            });
        }
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cu3);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cub);
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cuw);
        } else {
            textView = null;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        C07E6 c07e6 = this.mParameter;
        String str = c07e6.LJIJ;
        if (str != null) {
            if (c07e6.LJIJJ != null) {
                initButton(textView, str, c07e6.LJIJI, new ALambdaS833S0100000_2(this, 38));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
                C07E6 c07e62 = this.mParameter;
                initButton(textView2, c07e62.LJIJJ, c07e62.LJIJJLI, new ALambdaS834S0100000_3(this, 7));
                return;
            }
            initButton(textView2, str, c07e6.LJIJI, new ALambdaS833S0100000_2(this, 39));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initStrongWarningDialog(final android.view.View r7) {
        /*
            r6 = this;
            r4 = 0
            if (r7 == 0) goto L16
            r0 = 2131366365(0x7f0a11dd, float:1.8352621E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            if (r2 == 0) goto L16
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 207(0xcf, float:2.9E-43)
            r1.<init>(r6, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L16:
            X.07E6 r0 = r6.mParameter
            com.bytedance.android.live.base.model.ImageModel r2 = r0.LIZIZ
            if (r2 == 0) goto L36
            r1 = 2131377090(0x7f0a3bc2, float:1.8374374E38)
            if (r7 == 0) goto La4
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r1)
            if (r0 == 0) goto L2a
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r0)
        L2a:
            if (r7 == 0) goto La4
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r1)
        L30:
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            r0 = 0
            com.bytedance.android.live.core.utils.ImageUtil.LJ(r1, r2, r0)
        L36:
            X.07E6 r0 = r6.mParameter
            com.bytedance.android.livesdkapi.message.Text r3 = r0.LIZJ
            r5 = 0
            if (r3 == 0) goto L51
            X.0672 r0 = X.AnonymousClass0671.LIZ
            r0.getClass()
            X.0rWy r2 = X.C1596210rWy.LIZIZ
            X.060x r1 = new X.060x
            r1.<init>(r5)
            X.0688 r0 = new X.0688
            r0.<init>()
            r2.LJ(r3, r4, r1, r0)
        L51:
            X.07E6 r0 = r6.mParameter
            com.bytedance.android.livesdkapi.message.Text r3 = r0.LIZLLL
            if (r3 == 0) goto L6b
            X.0672 r0 = X.AnonymousClass0671.LIZ
            r0.getClass()
            X.0rWy r2 = X.C1596210rWy.LIZIZ
            X.060x r1 = new X.060x
            r1.<init>(r5)
            X.0689 r0 = new X.0689
            r0.<init>()
            r2.LJ(r3, r4, r1, r0)
        L6b:
            X.07E6 r0 = r6.mParameter
            com.bytedance.android.livesdkapi.message.Text r3 = r0.LJIIJ
            if (r3 == 0) goto L85
            X.0672 r0 = X.AnonymousClass0671.LIZ
            r0.getClass()
            X.0rWy r2 = X.C1596210rWy.LIZIZ
            X.060x r1 = new X.060x
            r1.<init>(r5)
            X.07EC r0 = new X.07EC
            r0.<init>()
            r2.LJ(r3, r4, r1, r0)
        L85:
            if (r7 == 0) goto L8e
            r0 = 2131377215(0x7f0a3c3f, float:1.8374628E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
        L8e:
            android.widget.TextView r4 = (android.widget.TextView) r4
            if (r4 == 0) goto La3
            X.07E6 r0 = r6.mParameter
            java.lang.String r0 = r0.LJ
            r4.setText(r0)
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 208(0xd0, float:2.91E-43)
            r1.<init>(r6, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r4, r1)
        La3:
            return
        La4:
            r1 = r4
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.dialog.PreviewCommonBlockDialog.initStrongWarningDialog(android.view.View):void");
    }

    public PreviewCommonBlockDialog(Context context, C07E6 c07e6) {
        super(context, R.style.__res_0x7f120bfa);
        this.mParameter = c07e6;
        this.disposable = new CompositeDisposable();
    }

    private final void initButton(TextView textView, String str, String str2, Function0<Unit> function0) {
        if (textView != null) {
            textView.setVisibility(0);
            textView.setText(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS0S1200000_2(this, function0, str2, 1));
        }
    }
}
