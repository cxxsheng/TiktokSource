package com.bytedance.android.gamecp.business.gamedetail.component.officialaccount;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class OfficialItemIntroDialog extends Dialog {
    public TextView mConfirmButton;
    public TextView mTvContent;

    public void com_bytedance_android_gamecp_business_gamedetail_component_officialaccount_OfficialItemIntroDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_gamecp_business_gamedetail_component_officialaccount_OfficialItemIntroDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_component_officialaccount_OfficialItemIntroDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_gamecp_business_gamedetail_component_officialaccount_OfficialItemIntroDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_gamecp_business_gamedetail_component_officialaccount_OfficialItemIntroDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_gamecp_business_gamedetail_component_officialaccount_OfficialItemIntroDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_gamecp_business_gamedetail_component_officialaccount_OfficialItemIntroDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private final void initView() {
        TextView textView;
        TextView textView2 = (TextView) findViewById(R.id._2jb_res_0x7f0ab983);
        this.mConfirmButton = textView2;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 96));
        }
        this.mTvContent = (TextView) findViewById(R.id.tv_content);
        String value = new SettingKey<String>() { // from class: X.04tA
        }.getValue();
        if (value != null && value.length() > 0 && (textView = this.mTvContent) != null) {
            textView.setText(value);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfficialItemIntroDialog(Context context) {
        super(context, R.style.__res_0x7f12081d);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_component_officialaccount_OfficialItemIntroDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_gamecp_business_gamedetail_component_officialaccount_OfficialItemIntroDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(OfficialItemIntroDialog officialItemIntroDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(officialItemIntroDialog, false);
        }
        officialItemIntroDialog.com_bytedance_android_gamecp_business_gamedetail_component_officialaccount_OfficialItemIntroDialog__hide$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_gamedetail_component_officialaccount_OfficialItemIntroDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(OfficialItemIntroDialog officialItemIntroDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(officialItemIntroDialog, true);
        }
        officialItemIntroDialog.com_bytedance_android_gamecp_business_gamedetail_component_officialaccount_OfficialItemIntroDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_gamedetail_component_officialaccount_OfficialItemIntroDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(OfficialItemIntroDialog officialItemIntroDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(officialItemIntroDialog, false);
        }
        officialItemIntroDialog.com_bytedance_android_gamecp_business_gamedetail_component_officialaccount_OfficialItemIntroDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1456);
        initView();
    }
}
