package com.bytedance.android.livesdk.chatroom.roommanage.admin;

import X.C1300304wA;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RoomIntroMediaHelpDialog extends CommonBottomDialog {
    public static final C1300304wA Companion = new Object() { // from class: X.04wA
    };
    public HSImageView example;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3a25;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        View viewFindViewById = findViewById(R.id.anp);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 588));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomIntroMediaHelpDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        HSImageView hSImageView = (HSImageView) findViewById(R.id._1ae_res_0x7f0ab1d2);
        this.example = hSImageView;
        if (hSImageView != null) {
            if (hSImageView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).height = (int) (((ScreenUtils.getScreenWidth() - r2.leftMargin) - r2.rightMargin) * 0.46355686f);
            }
            ImageLoader.LJIIJ(hSImageView, new SSettingKey<String>() { // from class: X.04w9
            }.getValue());
        }
    }
}
