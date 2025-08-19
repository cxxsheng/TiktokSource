package com.bytedance.android.livesdk.gift.fastgift.task;

import X.C05BK;
import X.C05BL;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class FastTaskGiftConfirmDialog extends AppCompatDialog {
    public final C05BK callback;
    public TextView cancel;
    public TextView message;
    public final C05BL preSendConfirm;
    public Button sendGift;
    public TextView tittle;

    public final C05BK getCallback() {
        return this.callback;
    }

    private final void initView() {
        this.tittle = (TextView) findViewById(R.id.ibf);
        this.message = (TextView) findViewById(R.id.ibi);
        this.sendGift = (Button) findViewById(R.id.ibh);
        this.cancel = (TextView) findViewById(R.id.ibe);
        C05BL c05bl = this.preSendConfirm;
        if (c05bl != null) {
            TextView textView = this.tittle;
            if (textView != null) {
                textView.setText(c05bl.LIZ);
            }
            TextView textView2 = this.message;
            if (textView2 != null) {
                textView2.setText(c05bl.LIZIZ);
            }
        }
        Button button = this.sendGift;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(this, 701));
        }
        TextView textView3 = this.cancel;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 702));
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3977);
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastTaskGiftConfirmDialog(Context context, C05BL c05bl, C05BK callback) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.preSendConfirm = c05bl;
        this.callback = callback;
    }
}
