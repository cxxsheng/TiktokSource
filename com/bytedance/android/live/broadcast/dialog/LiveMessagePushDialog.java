package com.bytedance.android.live.broadcast.dialog;

import X.C1449950nj4;
import X.C1452040nmR;
import X.C1621630sBy;
import X.C289910BHu;
import X.InterfaceC1449960nj5;
import Y.ACListenerS554S0100000_30;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ToggleButton;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.floatwindow.PermissionUtil;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes25.dex */
public class LiveMessagePushDialog extends CommonBottomDialog implements CompoundButton.OnCheckedChangeListener {
    public ToggleButton mCommentMessagePush;
    public boolean mCommentPushEnable;
    public ToggleButton mEnterMessagePush;
    public boolean mEnterPushEnable;
    public ToggleButton mGiftMessagePush;
    public boolean mGiftPushEnable;
    public InterfaceC1449960nj5 mOnSettingChangedListener;
    public View mRootView;
    public boolean oldHasPermission;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3a05;
    }

    private void createPermissionDialog() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new C1452040nmR().LIZ(getContext(), new ACListenerS554S0100000_30(this, 13), null));
    }

    public void refreshCheckStatus() {
        boolean z;
        boolean z2;
        boolean zHasOverlayPermission = PermissionUtil.hasOverlayPermission(getContext());
        boolean z3 = true;
        if (!this.oldHasPermission && zHasOverlayPermission) {
            this.oldHasPermission = true;
            this.mCommentPushEnable = true;
            this.mGiftPushEnable = true;
            this.mEnterPushEnable = true;
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GAME_COMMENT_MSG_PUSH;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_GAME_GIFT_MSG_PUSH;
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, bool);
            PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.LIVE_GAME_ENTER_MSG_PUSH;
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, bool);
        }
        ToggleButton toggleButton = this.mCommentMessagePush;
        if (this.mCommentPushEnable && zHasOverlayPermission) {
            z = true;
        } else {
            z = false;
        }
        toggleButton.setChecked(z);
        ToggleButton toggleButton2 = this.mGiftMessagePush;
        if (this.mGiftPushEnable && zHasOverlayPermission) {
            z2 = true;
        } else {
            z2 = false;
        }
        toggleButton2.setChecked(z2);
        ToggleButton toggleButton3 = this.mEnterMessagePush;
        if (!this.mEnterPushEnable || !zHasOverlayPermission) {
            z3 = false;
        }
        toggleButton3.setChecked(z3);
    }

    public void setOnSettingChangedListener(InterfaceC1449960nj5 interfaceC1449960nj5) {
        this.mOnSettingChangedListener = interfaceC1449960nj5;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.oldHasPermission = PermissionUtil.hasOverlayPermission(getContext());
        if (getWindow() != null && !C1621630sBy.LJJIIZI()) {
            getWindow().setLayout(C1621630sBy.LIZJ(376.0f), C1621630sBy.LIZJ(230.0f));
            getWindow().setGravity(8388693);
        }
        this.mCommentMessagePush = (ToggleButton) findViewById(R.id._0s1_res_0x7f0aae74);
        this.mGiftMessagePush = (ToggleButton) findViewById(R.id._0s3_res_0x7f0aae76);
        this.mEnterMessagePush = (ToggleButton) findViewById(R.id._0s2_res_0x7f0aae75);
        refreshCheckStatus();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(this.mCommentMessagePush, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(this.mGiftMessagePush, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(this.mEnterMessagePush, this);
    }

    private /* synthetic */ void lambda$createPermissionDialog$1(DialogInterface dialogInterface, int i) {
        refreshCheckStatus();
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$createPermissionDialog$0(DialogInterface dialogInterface, int i) {
        PermissionUtil.jumpOverlayPermissionPage(getContext());
        InterfaceC1449960nj5 interfaceC1449960nj5 = this.mOnSettingChangedListener;
        if (interfaceC1449960nj5 != null) {
            ((C1449950nj4) interfaceC1449960nj5).LIZ.o = true;
        }
        dialogInterface.dismiss();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int id = compoundButton.getId();
        if (id == R.id._0s1_res_0x7f0aae74) {
            this.mCommentPushEnable = z;
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GAME_COMMENT_MSG_PUSH;
            Boolean boolValueOf = Boolean.valueOf(z);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, boolValueOf);
        } else if (id == R.id._0s3_res_0x7f0aae76) {
            this.mGiftPushEnable = z;
            PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_GAME_GIFT_MSG_PUSH;
            Boolean boolValueOf2 = Boolean.valueOf(z);
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, boolValueOf2);
        } else if (id == R.id._0s2_res_0x7f0aae75) {
            this.mEnterPushEnable = z;
            PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.LIVE_GAME_ENTER_MSG_PUSH;
            Boolean boolValueOf3 = Boolean.valueOf(z);
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, boolValueOf3);
        }
        boolean zHasOverlayPermission = PermissionUtil.hasOverlayPermission(getContext());
        this.oldHasPermission = zHasOverlayPermission;
        if (z && !zHasOverlayPermission) {
            createPermissionDialog();
            return;
        }
        InterfaceC1449960nj5 interfaceC1449960nj5 = this.mOnSettingChangedListener;
        if (interfaceC1449960nj5 == null) {
            return;
        }
        ((C1449950nj4) interfaceC1449960nj5).LIZ.LJIILL();
    }

    public LiveMessagePushDialog(Context context, boolean z, boolean z2, boolean z3) {
        super(context);
        this.mCommentPushEnable = z;
        this.mGiftPushEnable = z2;
        this.mEnterPushEnable = z3;
    }
}
