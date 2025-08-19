package com.bytedance.android.livesdk.commerce.coupon;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LiveCouponDialog extends Dialog {
    public final View view;

    public void com_bytedance_android_livesdk_commerce_coupon_LiveCouponDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_commerce_coupon_LiveCouponDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_commerce_coupon_LiveCouponDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_commerce_coupon_LiveCouponDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_commerce_coupon_LiveCouponDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_commerce_coupon_LiveCouponDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_commerce_coupon_LiveCouponDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_commerce_coupon_LiveCouponDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_commerce_coupon_LiveCouponDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LiveCouponDialog liveCouponDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveCouponDialog, false);
        }
        liveCouponDialog.com_bytedance_android_livesdk_commerce_coupon_LiveCouponDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_commerce_coupon_LiveCouponDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LiveCouponDialog liveCouponDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveCouponDialog, true);
        }
        liveCouponDialog.com_bytedance_android_livesdk_commerce_coupon_LiveCouponDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_commerce_coupon_LiveCouponDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LiveCouponDialog liveCouponDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveCouponDialog, false);
        }
        liveCouponDialog.com_bytedance_android_livesdk_commerce_coupon_LiveCouponDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        if (getWindow() == null) {
            dismiss();
            return;
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setGravity(17);
        }
        View view = this.view;
        if (view != null) {
            setContentView(view);
            Window window3 = getWindow();
            if (window3 != null) {
                window3.setLayout(-1, -1);
            }
            Window window4 = getWindow();
            if (window4 != null) {
                window4.setBackgroundDrawableResource(R.color.__res_0x7f061d65);
            }
            Window window5 = getWindow();
            if (window5 != null) {
                window5.setDimAmount(0.0f);
            }
            if (!DigHoleScreenUtil.LIZ(getContext()) && (window = getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
                return;
            }
            return;
        }
        dismiss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveCouponDialog(Context context, View view) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.view = view;
    }
}
