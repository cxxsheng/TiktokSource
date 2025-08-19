package com.bytedance.android.live.effect.beauty;

import X.C1261570ipE;
import X.C1621630sBy;
import X.C818860VxZ;
import X.InterfaceC1432320nGd;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LiveBeautyStayDialog extends Dialog {
    public View.OnClickListener continueClickListener;
    public boolean isNoticeShown;
    public View stayBeautyCancel;
    public View stayBeautyContinue;
    public ImageView stayBeautyNoNotice;
    public final LiveEffectContextFactoryDelegate$Type type;

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d3b06;
    }

    public void com_bytedance_android_live_effect_beauty_LiveBeautyStayDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_live_effect_beauty_LiveBeautyStayDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_live_effect_beauty_LiveBeautyStayDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_live_effect_beauty_LiveBeautyStayDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_live_effect_beauty_LiveBeautyStayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_live_effect_beauty_LiveBeautyStayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_live_effect_beauty_LiveBeautyStayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveBeautyStayDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        this.isNoticeShown = true;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_effect_beauty_LiveBeautyStayDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_live_effect_beauty_LiveBeautyStayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LiveBeautyStayDialog liveBeautyStayDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveBeautyStayDialog, false);
        }
        liveBeautyStayDialog.com_bytedance_android_live_effect_beauty_LiveBeautyStayDialog__hide$___twin___();
    }

    public static void com_bytedance_android_live_effect_beauty_LiveBeautyStayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LiveBeautyStayDialog liveBeautyStayDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveBeautyStayDialog, true);
        }
        liveBeautyStayDialog.com_bytedance_android_live_effect_beauty_LiveBeautyStayDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_live_effect_beauty_LiveBeautyStayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LiveBeautyStayDialog liveBeautyStayDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveBeautyStayDialog, false);
        }
        liveBeautyStayDialog.com_bytedance_android_live_effect_beauty_LiveBeautyStayDialog__onStop$___twin___();
    }

    public final void setCallback(Function0<Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.continueClickListener = new ACListenerS16S0200000_2(cb, this, 75);
    }

    private final void setStayBeautyNoNoticeBG(boolean z) {
        Drawable drawableLJIIJJI;
        ImageView imageView = this.stayBeautyNoNotice;
        if (imageView != null) {
            if (!z) {
                drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0863f8);
            } else {
                drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0863f9);
            }
            imageView.setBackground(drawableLJIIJJI);
        }
    }

    public final void setNoticeShown(boolean z) {
        this.isNoticeShown = z;
        setStayBeautyNoNoticeBG(z);
        InterfaceC1432320nGd.LJJJJIZL.LIZJ(this.type, Boolean.valueOf(this.isNoticeShown));
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getLayoutId());
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
            window.setLayout(-2, -2);
            window.setGravity(17);
            setCanceledOnTouchOutside(false);
        }
        this.stayBeautyCancel = findViewById(R.id.y1x);
        this.stayBeautyContinue = findViewById(R.id.y1y);
        this.stayBeautyNoNotice = (ImageView) findViewById(R.id.y1z);
        Boolean boolLIZ = InterfaceC1432320nGd.LJJJJIZL.LIZ(this.type);
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        setNoticeShown(boolLIZ.booleanValue());
        setStayBeautyNoNoticeBG(this.isNoticeShown);
        View view = this.stayBeautyCancel;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 318));
        }
        View view2 = this.stayBeautyContinue;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, this.continueClickListener);
        }
        ImageView imageView = this.stayBeautyNoNotice;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 319));
        }
    }
}
