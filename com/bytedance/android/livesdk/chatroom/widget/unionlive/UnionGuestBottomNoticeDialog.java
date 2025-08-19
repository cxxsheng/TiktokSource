package com.bytedance.android.livesdk.chatroom.widget.unionlive;

import X.C08V8;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C1870407Ed;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS91S0100000_3;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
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
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class UnionGuestBottomNoticeDialog extends Dialog {
    public ImageView close;
    public final C1870407Ed data;
    public final Activity mContext;
    public Disposable mDisposable;
    public View rootView;
    public TextView tvDesc;

    public void com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final C1870407Ed getData() {
        return this.data;
    }

    public final Activity getMContext() {
        return this.mContext;
    }

    @Override // android.app.Dialog
    public void show() {
        updatePos();
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        Disposable disposable = this.mDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private final void scheduleDismiss() {
        long j;
        Disposable disposable = this.mDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        int i = this.data.c;
        if (i > 0) {
            j = i;
        } else {
            j = 5;
        }
        this.mDisposable = Observable.timer(j, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 734), 491));
    }

    private final void updatePos() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.y = UtilityKotlinExtentionsKt.LJIIJ(50);
            }
            window.setAttributes(window.getAttributes());
            window.setType(1000);
        }
    }

    private final void initView() {
        Map.Entry entryLIZIZ;
        int measuredHeight;
        this.tvDesc = (TextView) findViewById(R.id.tv_desc);
        ImageView imageView = (ImageView) findViewById(R.id.close);
        this.close = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 663));
        }
        C1870407Ed c1870407Ed = this.data;
        String str = c1870407Ed.a;
        Map<String, String> map = c1870407Ed.b;
        if (map != null) {
            entryLIZIZ = KotlinUtilsKt.LIZIZ(map);
        } else {
            entryLIZIZ = null;
        }
        if (entryLIZIZ != null && entryLIZIZ.getKey() != null && entryLIZIZ.getValue() != null) {
            String str2 = (String) entryLIZIZ.getKey();
            SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder(str).append((CharSequence) str2);
            spannableStringBuilderAppend.setSpan(new C08V8(-65536, new ALambdaS528S0200000_3(this, (UnionGuestBottomNoticeDialog) entryLIZIZ, (Map.Entry<String, String>) 27)), spannableStringBuilderAppend.length() - str2.length(), spannableStringBuilderAppend.length(), 33);
            TextView textView = this.tvDesc;
            if (textView != null) {
                textView.setHighlightColor(0);
            }
            TextView textView2 = this.tvDesc;
            if (textView2 != null) {
                textView2.setMovementMethod(LinkMovementMethod.getInstance());
            }
            TextView textView3 = this.tvDesc;
            if (textView3 != null) {
                textView3.setText(spannableStringBuilderAppend);
            }
        } else {
            TextView textView4 = this.tvDesc;
            if (textView4 != null) {
                textView4.setText(str);
            }
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ScreenUtils.getScreenWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        View view = this.rootView;
        if (view != null) {
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        }
        View view2 = this.rootView;
        if (view2 != null) {
            measuredHeight = view2.getMeasuredHeight();
        } else {
            measuredHeight = -2;
        }
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, measuredHeight);
        }
        scheduleDismiss();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(UnionGuestBottomNoticeDialog unionGuestBottomNoticeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(unionGuestBottomNoticeDialog, false);
        }
        unionGuestBottomNoticeDialog.com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(UnionGuestBottomNoticeDialog unionGuestBottomNoticeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(unionGuestBottomNoticeDialog, true);
        }
        unionGuestBottomNoticeDialog.com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(UnionGuestBottomNoticeDialog unionGuestBottomNoticeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(unionGuestBottomNoticeDialog, false);
        }
        unionGuestBottomNoticeDialog.com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return this.mContext.dispatchKeyEvent(event);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_widget_unionlive_UnionGuestBottomNoticeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        this.rootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.mContext), R.layout.__res_0x7f0d41c7, null, false);
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
            updatePos();
            window.setDimAmount(0.0f);
            window.setGravity(80);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 32, 32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 262144, 262144);
        }
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        View view = this.rootView;
        if (view != null) {
            setContentView(view);
            initView();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnionGuestBottomNoticeDialog(Activity mContext, C1870407Ed data) {
        super(mContext, R.style.__res_0x7f120c60);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(data, "data");
        this.mContext = mContext;
        this.data = data;
    }
}
