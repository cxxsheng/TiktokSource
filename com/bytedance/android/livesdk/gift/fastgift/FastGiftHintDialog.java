package com.bytedance.android.livesdk.gift.fastgift;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.gift.fastgift.FastGiftHintDialog;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class FastGiftHintDialog extends Dialog {
    public int[] mIconLocation;
    public int mIconWidth;
    public boolean mIsViewValid;

    public void com_bytedance_android_livesdk_gift_fastgift_FastGiftHintDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_gift_fastgift_FastGiftHintDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_fastgift_FastGiftHintDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_gift_fastgift_FastGiftHintDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_gift_fastgift_FastGiftHintDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_gift_fastgift_FastGiftHintDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_gift_fastgift_FastGiftHintDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mIsViewValid = true;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.mIsViewValid = false;
        super.onDetachedFromWindow();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_fastgift_FastGiftHintDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_gift_fastgift_FastGiftHintDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(FastGiftHintDialog fastGiftHintDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(fastGiftHintDialog, false);
        }
        fastGiftHintDialog.com_bytedance_android_livesdk_gift_fastgift_FastGiftHintDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_gift_fastgift_FastGiftHintDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(FastGiftHintDialog fastGiftHintDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(fastGiftHintDialog, true);
        }
        fastGiftHintDialog.com_bytedance_android_livesdk_gift_fastgift_FastGiftHintDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_gift_fastgift_FastGiftHintDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(FastGiftHintDialog fastGiftHintDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(fastGiftHintDialog, false);
        }
        fastGiftHintDialog.com_bytedance_android_livesdk_gift_fastgift_FastGiftHintDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getWindow() != null) {
            getWindow().setLayout(-1, -1);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.container), new ACListenerS40S0100000_2(this, 697));
        final View viewFindViewById = findViewById(R.id.hint);
        TimonTransmit.android_view_View_post(viewFindViewById, new Runnable() { // from class: X.04tG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.b.mIsViewValid) {
                    return;
                }
                int[] iArr = {C1621630sBy.LJJI(), C1621630sBy.LJIL()};
                int iDip2Px = (int) UIUtils.dip2Px(this.b.getContext(), 58.0f);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewFindViewById.getLayoutParams();
                int i = iArr[0];
                FastGiftHintDialog fastGiftHintDialog = this.b;
                layoutParams.rightMargin = ((i - fastGiftHintDialog.mIconLocation[0]) - (fastGiftHintDialog.mIconWidth / 2)) - (viewFindViewById.getWidth() / 2);
                layoutParams.bottomMargin = iDip2Px;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
                viewFindViewById.setVisibility(0);
            }
        });
    }

    public FastGiftHintDialog(Context context, int[] iArr, int i) {
        super(context, R.style.__res_0x7f120b7f);
        setContentView(LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3976, (ViewGroup) null), new ViewGroup.LayoutParams(-1, -1));
        this.mIconLocation = iArr;
        this.mIconWidth = i;
    }
}
