package com.bytedance.android.gamecp.hybrid_impl.jsb;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TeamPlaySingleTitleDialog extends Dialog {
    public Function0<Unit> mainBtnClick;
    public CharSequence mainBtnText;
    public Function0<Unit> subBtnClick;
    public CharSequence subBtnText;
    public CharSequence title;
    public TextView tvMainBtn;
    public TextView tvSubtBtn;
    public TextView tvTitle;

    public void com_bytedance_android_gamecp_hybrid_impl_jsb_TeamPlaySingleTitleDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_gamecp_hybrid_impl_jsb_TeamPlaySingleTitleDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_gamecp_hybrid_impl_jsb_TeamPlaySingleTitleDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_gamecp_hybrid_impl_jsb_TeamPlaySingleTitleDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_gamecp_hybrid_impl_jsb_TeamPlaySingleTitleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_gamecp_hybrid_impl_jsb_TeamPlaySingleTitleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_gamecp_hybrid_impl_jsb_TeamPlaySingleTitleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private final void initContent() {
        setTitle(this.title);
        setMainBtn(this.mainBtnText, this.mainBtnClick);
        setSubBtn(this.subBtnText, this.subBtnClick);
    }

    private final void initView() {
        this.tvTitle = (TextView) findViewById(R.id.tv_title);
        this.tvSubtBtn = (TextView) findViewById(R.id._2kf_res_0x7f0ab9af);
        this.tvMainBtn = (TextView) findViewById(R.id._261_res_0x7f0abd3e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeamPlaySingleTitleDialog(Context context) {
        super(context, R.style.__res_0x7f12082c);
        Intrinsics.checkNotNullParameter(context, "context");
        this.title = "";
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_hybrid_impl_jsb_TeamPlaySingleTitleDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_gamecp_hybrid_impl_jsb_TeamPlaySingleTitleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(TeamPlaySingleTitleDialog teamPlaySingleTitleDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(teamPlaySingleTitleDialog, false);
        }
        teamPlaySingleTitleDialog.com_bytedance_android_gamecp_hybrid_impl_jsb_TeamPlaySingleTitleDialog__hide$___twin___();
    }

    public static void com_bytedance_android_gamecp_hybrid_impl_jsb_TeamPlaySingleTitleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(TeamPlaySingleTitleDialog teamPlaySingleTitleDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(teamPlaySingleTitleDialog, true);
        }
        teamPlaySingleTitleDialog.com_bytedance_android_gamecp_hybrid_impl_jsb_TeamPlaySingleTitleDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_gamecp_hybrid_impl_jsb_TeamPlaySingleTitleDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(TeamPlaySingleTitleDialog teamPlaySingleTitleDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(teamPlaySingleTitleDialog, false);
        }
        teamPlaySingleTitleDialog.com_bytedance_android_gamecp_hybrid_impl_jsb_TeamPlaySingleTitleDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d145f);
        initView();
        initContent();
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        Intrinsics.checkNotNull(charSequence);
        this.title = charSequence;
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void setMainBtn(CharSequence charSequence, Function0<Unit> function0) {
        this.mainBtnText = charSequence;
        this.mainBtnClick = function0;
        if (charSequence != null && function0 != null) {
            TextView textView = this.tvMainBtn;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.tvMainBtn;
            if (textView2 != null) {
                textView2.setText(charSequence);
            }
            TextView textView3 = this.tvMainBtn;
            if (textView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(function0, 143));
                return;
            }
            return;
        }
        TextView textView4 = this.tvMainBtn;
        if (textView4 == null) {
            return;
        }
        textView4.setVisibility(8);
    }

    public final void setSubBtn(CharSequence charSequence, Function0<Unit> function0) {
        this.subBtnText = charSequence;
        this.subBtnClick = function0;
        if (charSequence != null && function0 != null) {
            TextView textView = this.tvSubtBtn;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.tvSubtBtn;
            if (textView2 != null) {
                textView2.setText(charSequence);
            }
            TextView textView3 = this.tvSubtBtn;
            if (textView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(function0, 144));
                return;
            }
            return;
        }
        TextView textView4 = this.tvSubtBtn;
        if (textView4 == null) {
            return;
        }
        textView4.setVisibility(8);
    }
}
