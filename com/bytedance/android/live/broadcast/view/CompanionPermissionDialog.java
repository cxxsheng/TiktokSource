package com.bytedance.android.live.broadcast.view;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public abstract class CompanionPermissionDialog extends CommonStandardBottomDialog {
    public ImageView closeButton;
    public FrameLayout contentLayout;
    public TextView title;

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d384a;
    }

    /* renamed from: getTitle, reason: collision with other method in class */
    public abstract String mo293getTitle();

    public abstract void loadContentLayout(FrameLayout frameLayout);

    public abstract int paddingTop();

    public final ImageView getCloseButton() {
        return this.closeButton;
    }

    public final FrameLayout getContentLayout() {
        return this.contentLayout;
    }

    public final TextView getTitle() {
        return this.title;
    }

    public final void setCloseButton(ImageView imageView) {
        this.closeButton = imageView;
    }

    public final void setContentLayout(FrameLayout frameLayout) {
        this.contentLayout = frameLayout;
    }

    public final void setTitle(TextView textView) {
        this.title = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompanionPermissionDialog(Context context) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.closeButton = (ImageView) findViewById(R.id.cya);
        this.title = (TextView) findViewById(R.id.title);
        this.contentLayout = (FrameLayout) findViewById(R.id.kok);
        ImageView imageView = this.closeButton;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 242));
        }
        loadContentLayout(this.contentLayout);
        TextView textView = this.title;
        if (textView != null) {
            textView.setText(mo293getTitle());
        }
        FrameLayout frameLayout = this.contentLayout;
        if (frameLayout != null) {
            frameLayout.setPadding(frameLayout.getPaddingLeft(), paddingTop(), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        }
    }
}
