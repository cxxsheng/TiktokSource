package com.bytedance.android.livesdk.chatroom.ui;

import Y.ACListenerS40S0100000_2;
import Y.AConsumerS90S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.common.BaseLiveDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;

/* loaded from: classes23.dex */
public final class StartZoomGuideDialog extends BaseLiveDialog {
    public Disposable disposable;

    public final Disposable getDisposable() {
        return this.disposable;
    }

    @Override // com.bytedance.android.livesdk.common.BaseLiveDialog, android.app.Dialog
    public void onStart() {
        Window window;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_StartZoomGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        if (getWindow() != null && (window = getWindow()) != null) {
            window.setLayout(-1, -1);
        }
    }

    public final void closeDialog() {
        Activity activity;
        Activity activity2;
        if (isShowing()) {
            Context context = getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            if (activity != null && activity.isFinishing()) {
                return;
            }
            Context context2 = getContext();
            if ((context2 instanceof Activity) && (activity2 = (Activity) context2) != null && activity2.isDestroyed()) {
                return;
            }
            dismiss();
        }
    }

    public final void setDisposable(Disposable disposable) {
        this.disposable = disposable;
    }

    public StartZoomGuideDialog(Context context) {
        super(context, true);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_StartZoomGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BaseLiveDialog baseLiveDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(baseLiveDialog);
        }
        super.onStart();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3ec6);
        setCancelable(true);
        this.disposable = Observable.just("").delay(5000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 90), 54));
        View viewFindViewById = findViewById(R.id.yzf);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 614));
        }
    }
}
