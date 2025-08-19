package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.experencepanel;

import X.C059I;
import X.C1618960s7f;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.room.api.playopt.topspeed.TopSpeedModeUtils;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TopSpeedGuideDialog extends CommonStandardBottomDialog {
    public static final C059I Companion = new C059I();

    @JvmStatic
    public static final void showDialog(Context context) {
        Companion.getClass();
        C059I.LIZ(context);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3abd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopSpeedGuideDialog(Context context) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        String strValueOf;
        super.onCreate(bundle);
        View viewFindViewById = findViewById(R.id.k13);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 643));
        }
        TextView textView = (TextView) findViewById(R.id.fw5);
        if (textView != null) {
            String strLIZJ = TopSpeedModeUtils.LIZLLL().LIZJ();
            if (strLIZJ != null && strLIZJ.length() != 0) {
                strValueOf = String.valueOf(TopSpeedModeUtils.LIZLLL().LIZJ());
            } else {
                strValueOf = "开启后，系统将自动关闭部分直播间动效、消息、功能和后台任务，改善卡顿、发热、耗电问题";
            }
            textView.setText(strValueOf);
        }
        View viewFindViewById2 = findViewById(R.id.slc);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 644));
        }
        C1618960s7f.LIZ("show");
    }
}
