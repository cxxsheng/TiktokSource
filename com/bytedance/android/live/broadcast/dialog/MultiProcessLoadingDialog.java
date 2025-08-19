package com.bytedance.android.live.broadcast.dialog;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.Window;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class MultiProcessLoadingDialog extends Dialog {
    public void com_bytedance_android_live_broadcast_dialog_MultiProcessLoadingDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_live_broadcast_dialog_MultiProcessLoadingDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_MultiProcessLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_live_broadcast_dialog_MultiProcessLoadingDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_live_broadcast_dialog_MultiProcessLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_live_broadcast_dialog_MultiProcessLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_live_broadcast_dialog_MultiProcessLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        ((LiveDoubleColorBallAnimationView) findViewById(R.id.pw5)).stopAnimate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiProcessLoadingDialog(Context context) {
        super(context, R.style.__res_0x7f1204be);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcast_dialog_MultiProcessLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_live_broadcast_dialog_MultiProcessLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(MultiProcessLoadingDialog multiProcessLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(multiProcessLoadingDialog, false);
        }
        multiProcessLoadingDialog.com_bytedance_android_live_broadcast_dialog_MultiProcessLoadingDialog__hide$___twin___();
    }

    public static void com_bytedance_android_live_broadcast_dialog_MultiProcessLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(MultiProcessLoadingDialog multiProcessLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(multiProcessLoadingDialog, true);
        }
        multiProcessLoadingDialog.com_bytedance_android_live_broadcast_dialog_MultiProcessLoadingDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_live_broadcast_dialog_MultiProcessLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(MultiProcessLoadingDialog multiProcessLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(multiProcessLoadingDialog, false);
        }
        multiProcessLoadingDialog.com_bytedance_android_live_broadcast_dialog_MultiProcessLoadingDialog__onStop$___twin___();
    }

    public final void setBitmap(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ImageView imageView = (ImageView) findViewById(R.id.ror);
        if (imageView != null) {
            imageView.setVisibility(0);
            imageView.setImageBitmap(bitmap);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
        }
        setContentView(R.layout.__res_0x7f0d3e7d);
        ((LiveDoubleColorBallAnimationView) findViewById(R.id.pw5)).startAnimate();
    }
}
