package com.bytedance.android.livesdk.common;

import X.C1232104lA;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class BottomConfirmAlertDialog extends CommonBottomDialog {
    public static final C1232104lA Companion = new Object() { // from class: X.04lA
    };
    public View.OnClickListener clickCancelListener;
    public View.OnClickListener clickConfirmListener;
    public final String negativeText;
    public final String positiveText;
    public final String titleText;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d393f;
    }

    public final View.OnClickListener getClickCancelListener() {
        return this.clickCancelListener;
    }

    public final View.OnClickListener getClickConfirmListener() {
        return this.clickConfirmListener;
    }

    public final void setClickCancelListener(View.OnClickListener onClickListener) {
        this.clickCancelListener = onClickListener;
    }

    public final void setClickConfirmListener(View.OnClickListener onClickListener) {
        this.clickConfirmListener = onClickListener;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TextView textView = (TextView) findViewById(R.id.v0__res_0x7f0a901a);
        if (textView != null) {
            textView.setText(this.titleText);
        }
        TextView textView2 = (TextView) findViewById(R.id.ogl);
        if (textView2 != null) {
            textView2.setText(this.negativeText);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 665));
        }
        TextView textView3 = (TextView) findViewById(R.id.qhs);
        if (textView3 != null) {
            textView3.setText(this.positiveText);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 666));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomConfirmAlertDialog(Context context, String titleText, String positiveText, String negativeText) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(positiveText, "positiveText");
        Intrinsics.checkNotNullParameter(negativeText, "negativeText");
        this.titleText = titleText;
        this.positiveText = positiveText;
        this.negativeText = negativeText;
    }
}
