package com.bytedance.android.livesdk.chatroom.ui;

import X.C1261570ipE;
import X.C1635560sYR;
import X.C818860VxZ;
import Y.AConsumerS119S0100000_32;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.operators.observable.ObservableInterval;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ScreenshotCountDownDialog extends Dialog {
    public static final C1635560sYR Companion = new Object() { // from class: X.0sYR
    };
    public Function0<Unit> countDownListener;
    public int countdown;
    public TextView countdownTextView;
    public Disposable disposable;
    public int remain;

    public void com_bytedance_android_livesdk_chatroom_ui_ScreenshotCountDownDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_chatroom_ui_ScreenshotCountDownDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_ScreenshotCountDownDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_chatroom_ui_ScreenshotCountDownDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_ui_ScreenshotCountDownDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_ui_ScreenshotCountDownDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_ui_ScreenshotCountDownDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private final void startCountdown() throws Resources.NotFoundException {
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
        this.remain = this.countdown;
        TextView textView = this.countdownTextView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countdownTextView");
            textView = null;
        }
        textView.setText(String.valueOf(this.remain));
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.ttlive_count_down);
        ObservableInterval observableInterval = new ObservableInterval(500L, 1000L, TimeUnit.MILLISECONDS, Schedulers.io());
        RxJavaPlugins.onAssembly(observableInterval);
        this.disposable = observableInterval.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, animationLoadAnimation, 52), BuildConfig.VERSION_CODE));
    }

    public final void setCountdown(int i) {
        if (i > 0) {
            this.countdown = i;
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_ScreenshotCountDownDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_ScreenshotCountDownDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ScreenshotCountDownDialog screenshotCountDownDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(screenshotCountDownDialog, false);
        }
        screenshotCountDownDialog.com_bytedance_android_livesdk_chatroom_ui_ScreenshotCountDownDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_ScreenshotCountDownDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ScreenshotCountDownDialog screenshotCountDownDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(screenshotCountDownDialog, true);
        }
        screenshotCountDownDialog.com_bytedance_android_livesdk_chatroom_ui_ScreenshotCountDownDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_ScreenshotCountDownDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ScreenshotCountDownDialog screenshotCountDownDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(screenshotCountDownDialog, false);
        }
        screenshotCountDownDialog.com_bytedance_android_livesdk_chatroom_ui_ScreenshotCountDownDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotCountDownDialog(Context context) {
        super(context, R.style.__res_0x7f120c91);
        Intrinsics.checkNotNullParameter(context, "context");
        this.countDownListener = AFLambdaS330S0000000_32.get$arr$(65);
        this.countdown = 3;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-2, -2);
        }
        setCancelable(false);
        setContentView(R.layout.__res_0x7f0d396e);
        View viewFindViewById = findViewById(R.id.do_);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.countdownTextView = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countdownTextView");
            textView = null;
        }
        textView.setText(String.valueOf(this.countdown));
        startCountdown();
    }
}
