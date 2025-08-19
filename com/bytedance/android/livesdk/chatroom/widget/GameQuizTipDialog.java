package com.bytedance.android.livesdk.chatroom.widget;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS41S0100000_3;
import Y.ARunnableS342S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Spannable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class GameQuizTipDialog extends Dialog implements WeakHandler.IHandler {
    public View arrowView;
    public Handler handler;
    public boolean isAnchor;
    public boolean isViewValid;
    public int[] location;
    public Spannable tipContent;
    public TextView tipView;

    public void com_bytedance_android_livesdk_chatroom_widget_GameQuizTipDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_chatroom_widget_GameQuizTipDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_widget_GameQuizTipDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_chatroom_widget_GameQuizTipDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_widget_GameQuizTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_widget_GameQuizTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_widget_GameQuizTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.isViewValid = false;
        QmiHandler.removeCallbacksAndMessages2(this.handler, null);
        super.onDetachedFromWindow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1() {
        if (this.isViewValid) {
            calculatePosition();
            this.tipView.setVisibility(0);
            this.arrowView.setVisibility(0);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isViewValid = true;
        if (!this.isAnchor) {
            this.handler.sendEmptyMessageDelayed(0, PageSessionHandleDelay.DEFAULT);
        }
    }

    public void refreshCountDown() {
        if (!this.isAnchor) {
            QmiHandler.removeMessages2(this.handler, 0);
            this.handler.sendEmptyMessageDelayed(0, PageSessionHandleDelay.DEFAULT);
        }
    }

    private void calculatePosition() {
        int iDip2Px;
        int iDip2Px2 = 0;
        if (this.location[0] <= 0) {
            iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 62.0f);
            iDip2Px = (int) UIUtils.dip2Px(getContext(), 108.0f);
        } else {
            int screenWidth = UIUtils.getScreenWidth(getContext());
            int width = this.tipView.getWidth();
            int width2 = this.arrowView.getWidth();
            int iDip2Px3 = screenWidth - (this.location[0] + (((int) UIUtils.dip2Px(getContext(), 36.0f)) / 2));
            int i = iDip2Px3 - (width / 2);
            if (i >= 0) {
                iDip2Px2 = i;
            }
            iDip2Px = iDip2Px3 - (width2 / 2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.tipView.getLayoutParams();
        marginLayoutParams.rightMargin = iDip2Px2;
        marginLayoutParams.setMarginEnd(iDip2Px2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.tipView, marginLayoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.arrowView.getLayoutParams();
        marginLayoutParams2.rightMargin = iDip2Px;
        marginLayoutParams2.setMarginEnd(iDip2Px);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.arrowView, marginLayoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        dismiss();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_widget_GameQuizTipDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_widget_GameQuizTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(GameQuizTipDialog gameQuizTipDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(gameQuizTipDialog, false);
        }
        gameQuizTipDialog.com_bytedance_android_livesdk_chatroom_widget_GameQuizTipDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_widget_GameQuizTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(GameQuizTipDialog gameQuizTipDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(gameQuizTipDialog, true);
        }
        gameQuizTipDialog.com_bytedance_android_livesdk_chatroom_widget_GameQuizTipDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_widget_GameQuizTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(GameQuizTipDialog gameQuizTipDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(gameQuizTipDialog, false);
        }
        gameQuizTipDialog.com_bytedance_android_livesdk_chatroom_widget_GameQuizTipDialog__onStop$___twin___();
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public void handleMsg(Message message) {
        if (message.what == 0 && this.isViewValid) {
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d397f);
        if (getWindow() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(getWindow(), 1024, 1024);
            getWindow().setLayout(-1, -1);
            getWindow().setGravity(80);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.container), new ACListenerS41S0100000_3(this, 167));
        this.arrowView = findViewById(R.id.arrow);
        TextView textView = (TextView) findViewById(R.id.vuq);
        this.tipView = textView;
        textView.setText(this.tipContent);
        TimonTransmit.android_view_View_post(this.tipView, new ARunnableS342S0100000_3(this, 41));
    }

    public GameQuizTipDialog(Context context, boolean z, Spannable spannable, int[] iArr) {
        super(context, R.style.__res_0x7f120bbc);
        this.isAnchor = z;
        this.tipContent = spannable;
        this.location = iArr;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "GameQuizTipDialog_<init>_handler");
        this.handler = weakHandler;
    }
}
