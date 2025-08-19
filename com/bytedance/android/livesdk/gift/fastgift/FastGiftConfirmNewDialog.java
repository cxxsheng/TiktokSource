package com.bytedance.android.livesdk.gift.fastgift;

import X.C1261570ipE;
import X.C818860VxZ;
import X.InterfaceC1148840ftP;
import Y.ACListenerS62S0100000_25;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FastGiftConfirmNewDialog extends Dialog {
    public final String mBgUrl;
    public final InterfaceC1148840ftP mDialogOnClickListener;
    public final IImageModel mIconModel;
    public final String mSendPrice;
    public View vCloseView;
    public HSImageView vGiftIcon;
    public HSImageView vImageBg;
    public View vSendGiftTv;
    public TextView vSendPrice;

    public void com_bytedance_android_livesdk_gift_fastgift_FastGiftConfirmNewDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_gift_fastgift_FastGiftConfirmNewDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_fastgift_FastGiftConfirmNewDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_gift_fastgift_FastGiftConfirmNewDialog__onStop$___twin___() {
        super.onStop();
    }

    public final InterfaceC1148840ftP getMDialogOnClickListener() {
        return null;
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_gift_fastgift_FastGiftConfirmNewDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_gift_fastgift_FastGiftConfirmNewDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_gift_fastgift_FastGiftConfirmNewDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final String getMBgUrl() {
        return this.mBgUrl;
    }

    public final IImageModel getMIconModel() {
        return this.mIconModel;
    }

    public final String getMSendPrice() {
        return this.mSendPrice;
    }

    public final View getVCloseView() {
        View view = this.vCloseView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vCloseView");
        return null;
    }

    public final HSImageView getVGiftIcon() {
        HSImageView hSImageView = this.vGiftIcon;
        if (hSImageView != null) {
            return hSImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vGiftIcon");
        return null;
    }

    public final HSImageView getVImageBg() {
        HSImageView hSImageView = this.vImageBg;
        if (hSImageView != null) {
            return hSImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vImageBg");
        return null;
    }

    public final View getVSendGiftTv() {
        View view = this.vSendGiftTv;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vSendGiftTv");
        return null;
    }

    public final TextView getVSendPrice() {
        TextView textView = this.vSendPrice;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vSendPrice");
        return null;
    }

    public final void initView() {
        setVImageBg((HSImageView) findViewById(R.id.iaz));
        setVSendGiftTv(findViewById(R.id.ia2));
        setVCloseView(findViewById(R.id.ia0));
        setVSendPrice((TextView) findViewById(R.id.ia3));
        setVGiftIcon((HSImageView) findViewById(R.id.ia1));
        ImageLoader.LJIIJ(getVImageBg(), this.mBgUrl);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getVCloseView(), new ACListenerS62S0100000_25(this, 4));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getVSendGiftTv(), new ACListenerS62S0100000_25(this, 5));
        getVSendPrice().setText(this.mSendPrice);
        ImageUtil.LJ(getVGiftIcon(), this.mIconModel, 0);
    }

    public final void setVCloseView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.vCloseView = view;
    }

    public final void setVGiftIcon(HSImageView hSImageView) {
        Intrinsics.checkNotNullParameter(hSImageView, "<set-?>");
        this.vGiftIcon = hSImageView;
    }

    public final void setVImageBg(HSImageView hSImageView) {
        Intrinsics.checkNotNullParameter(hSImageView, "<set-?>");
        this.vImageBg = hSImageView;
    }

    public final void setVSendGiftTv(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.vSendGiftTv = view;
    }

    public final void setVSendPrice(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.vSendPrice = textView;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_fastgift_FastGiftConfirmNewDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_gift_fastgift_FastGiftConfirmNewDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(FastGiftConfirmNewDialog fastGiftConfirmNewDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(fastGiftConfirmNewDialog, false);
        }
        fastGiftConfirmNewDialog.com_bytedance_android_livesdk_gift_fastgift_FastGiftConfirmNewDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_gift_fastgift_FastGiftConfirmNewDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(FastGiftConfirmNewDialog fastGiftConfirmNewDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(fastGiftConfirmNewDialog, true);
        }
        fastGiftConfirmNewDialog.com_bytedance_android_livesdk_gift_fastgift_FastGiftConfirmNewDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_gift_fastgift_FastGiftConfirmNewDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(FastGiftConfirmNewDialog fastGiftConfirmNewDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(fastGiftConfirmNewDialog, false);
        }
        fastGiftConfirmNewDialog.com_bytedance_android_livesdk_gift_fastgift_FastGiftConfirmNewDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3975);
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastGiftConfirmNewDialog(Context context, String bgUrl, String sendPrice, InterfaceC1148840ftP callback, IImageModel iconModel) {
        super(context, R.style.__res_0x7f120bfa);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bgUrl, "bgUrl");
        Intrinsics.checkNotNullParameter(sendPrice, "sendPrice");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        this.mBgUrl = bgUrl;
        this.mSendPrice = sendPrice;
        this.mIconModel = iconModel;
    }
}
