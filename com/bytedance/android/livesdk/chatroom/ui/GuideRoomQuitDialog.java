package com.bytedance.android.livesdk.chatroom.ui;

import X.C07F3;
import X.C1261570ipE;
import X.C1284604td;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class GuideRoomQuitDialog extends Dialog {
    public TextView actionView;
    public HSImageView background;
    public TextView desc;
    public View rootView;
    public TextView title;

    public void com_bytedance_android_livesdk_chatroom_ui_GuideRoomQuitDialog__hide$___twin___() {
        super.hide();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_ui_GuideRoomQuitDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_ui_GuideRoomQuitDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_ui_GuideRoomQuitDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void com_bytedance_android_livesdk_chatroom_ui_GuideRoomQuitDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_GuideRoomQuitDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        C07F3.LIZLLL().LIZ();
    }

    public void com_bytedance_android_livesdk_chatroom_ui_GuideRoomQuitDialog__onStop$___twin___() {
        super.onStop();
        C07F3.LIZLLL().LJFF();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isLoaded() {
        /*
            r7 = this;
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.util.Map<java.lang.String, java.lang.Boolean>> r6 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.HAS_ACTIVITY_SHOW_GUIDE_EXIT_ROOM
            java.lang.Object r5 = r6.LIZ()
            java.util.Map r5 = (java.util.Map) r5
            X.04td r4 = X.C1284604td.LIZ
            java.lang.Object r0 = r4.getValue()
            X.04tc r0 = (X.C1284504tc) r0
            java.lang.String r3 = r0.LJFF
            r2 = 1
            r1 = 0
            if (r3 == 0) goto L49
            int r0 = r3.length()
            if (r0 == 0) goto L35
            java.lang.Object r0 = r4.getValue()
            X.04tc r0 = (X.C1284504tc) r0
            java.lang.String r0 = r0.LJFF
            java.lang.Object r0 = r5.get(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L33
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L33
            return r2
        L33:
            if (r3 == 0) goto L49
        L35:
            int r0 = r3.length()
            if (r0 == 0) goto L49
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r5.put(r3, r0)
            r6.getClass()
            X.C289910BHu.LJ(r6, r5)
        L49:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.GuideRoomQuitDialog.isLoaded():boolean");
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_GuideRoomQuitDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_GuideRoomQuitDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(GuideRoomQuitDialog guideRoomQuitDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(guideRoomQuitDialog, false);
        }
        guideRoomQuitDialog.com_bytedance_android_livesdk_chatroom_ui_GuideRoomQuitDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_GuideRoomQuitDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(GuideRoomQuitDialog guideRoomQuitDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(guideRoomQuitDialog, true);
        }
        guideRoomQuitDialog.com_bytedance_android_livesdk_chatroom_ui_GuideRoomQuitDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_GuideRoomQuitDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(GuideRoomQuitDialog guideRoomQuitDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(guideRoomQuitDialog, false);
        }
        guideRoomQuitDialog.com_bytedance_android_livesdk_chatroom_ui_GuideRoomQuitDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuideRoomQuitDialog(Context context) {
        super(context, R.style.__res_0x7f120bfa);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3990, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.rootView = viewInflate;
        this.background = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0_x_res_0x7f0ab145);
        this.title = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id._0_z_res_0x7f0ab147);
        this.desc = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id._0_y_res_0x7f0ab146);
        this.actionView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id._0_w_res_0x7f0ab144);
        setContentView(this.rootView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.actionView, new ACListenerS40S0100000_2(this, 597));
        C1284604td c1284604td = C1284604td.LIZ;
        String str = c1284604td.getValue().LIZ;
        if (str != null && str.length() != 0) {
            ImageLoader.LJIIJ(this.background, c1284604td.getValue().LIZ);
        }
        String str2 = c1284604td.getValue().LIZIZ;
        if (str2 != null && str2.length() != 0) {
            this.title.setText(c1284604td.getValue().LIZIZ);
        }
        String str3 = c1284604td.getValue().LIZJ;
        if (str3 != null && str3.length() != 0) {
            this.desc.setText(c1284604td.getValue().LIZJ);
        }
        String str4 = c1284604td.getValue().LIZLLL;
        if (str4 != null && str4.length() != 0) {
            this.actionView.setText(c1284604td.getValue().LIZLLL);
        }
    }
}
