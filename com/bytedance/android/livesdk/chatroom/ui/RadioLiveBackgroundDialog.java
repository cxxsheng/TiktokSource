package com.bytedance.android.livesdk.chatroom.ui;

import X.C0XNL;
import X.InterfaceC1231904l8;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes23.dex */
public class RadioLiveBackgroundDialog extends CommonBottomDialog implements View.OnClickListener {
    public InterfaceC1231904l8 mCallback;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3a0e;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_chatroom_ui_RadioLiveBackgroundDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public void setCallback(InterfaceC1231904l8 interfaceC1231904l8) {
    }

    public RadioLiveBackgroundDialog(Context context) {
        super(context);
    }

    public void com_bytedance_android_livesdk_chatroom_ui_RadioLiveBackgroundDialog__onClick$___twin___(View view) {
        int id = view.getId();
        if (id != R.id.vb7 && id != R.id.vb8) {
            dismiss();
            return;
        }
        throw null;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.vb7), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.vb8), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.vb6), this);
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_RadioLiveBackgroundDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(RadioLiveBackgroundDialog radioLiveBackgroundDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_chatroom_ui_RadioLiveBackgroundDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(radioLiveBackgroundDialog, view);
        } else {
            OperateMonitor.onClick(view, radioLiveBackgroundDialog.getClass().getName());
            com_bytedance_android_livesdk_chatroom_ui_RadioLiveBackgroundDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(radioLiveBackgroundDialog, view);
        }
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_RadioLiveBackgroundDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(RadioLiveBackgroundDialog radioLiveBackgroundDialog, View view) {
        String simpleName;
        radioLiveBackgroundDialog.com_bytedance_android_livesdk_chatroom_ui_RadioLiveBackgroundDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(radioLiveBackgroundDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.RadioLiveBackgroundDialog", "com_bytedance_android_livesdk_chatroom_ui_RadioLiveBackgroundDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
