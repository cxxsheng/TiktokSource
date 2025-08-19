package com.bytedance.android.live.broadcastgame.opengame.view;

import X.C1505605oB;
import X.C1621630sBy;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CollectSuccessDialog extends CommonBottomDialog {
    public final boolean isLandscape;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3a4c;
    }

    private final void configView() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._33b_res_0x7f0ac2fc), new ACListenerS40S0100000_2(this, 281));
        OfflineImageUtils.INSTANCE.loadImage((HSImageView) findViewById(R.id.v74), "/broadcastgame/ttlive_open_game_tip_visit_collect_path.png");
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (this.isLandscape && z) {
            C1505605oB.LIZJ(getWindow());
        }
        super.onWindowFocusChanged(z);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        GradientDrawable gradientDrawable;
        WindowManager.LayoutParams attributes;
        super.onCreate(bundle);
        if (this.isLandscape) {
            Window window = getWindow();
            if (window != null && (attributes = window.getAttributes()) != null) {
                attributes.width = C1621630sBy.LIZJ(390.0f);
            }
            View viewFindViewById = findViewById(R.id.root_layout);
            if (viewFindViewById != null) {
                LayoutParamExtensionsKt.LJIIJ(viewFindViewById, C1621630sBy.LJIILL(getContext()).heightPixels);
                Drawable background = viewFindViewById.getBackground();
                if (background instanceof GradientDrawable) {
                    gradientDrawable = (GradientDrawable) background;
                } else {
                    gradientDrawable = null;
                }
                float fLIZIZ = C1621630sBy.LIZIZ(12.0f);
                if (gradientDrawable != null) {
                    gradientDrawable.setCornerRadii(new float[]{fLIZIZ, fLIZIZ, 0.0f, 0.0f, 0.0f, 0.0f, fLIZIZ, fLIZIZ});
                }
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setGravity(5);
            }
            C1505605oB.LIZJ(getWindow());
        }
        configView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectSuccessDialog(Context context, boolean z) {
        super(context, z, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isLandscape = z;
    }
}
