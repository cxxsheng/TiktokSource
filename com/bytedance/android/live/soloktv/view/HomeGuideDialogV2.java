package com.bytedance.android.live.soloktv.view;

import X.C1261570ipE;
import X.C1927107Zy;
import X.C668970Q5s;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class HomeGuideDialogV2 extends Dialog {
    public final Function0<Unit> comfirmFunc;
    public final String titleImageUrl;

    public void com_bytedance_android_live_soloktv_view_HomeGuideDialogV2__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_live_soloktv_view_HomeGuideDialogV2__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_live_soloktv_view_HomeGuideDialogV2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_live_soloktv_view_HomeGuideDialogV2__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_live_soloktv_view_HomeGuideDialogV2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_live_soloktv_view_HomeGuideDialogV2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_live_soloktv_view_HomeGuideDialogV2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Function0<Unit> getComfirmFunc() {
        return this.comfirmFunc;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_soloktv_view_HomeGuideDialogV2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_live_soloktv_view_HomeGuideDialogV2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(HomeGuideDialogV2 homeGuideDialogV2) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(homeGuideDialogV2, false);
        }
        homeGuideDialogV2.com_bytedance_android_live_soloktv_view_HomeGuideDialogV2__hide$___twin___();
    }

    public static void com_bytedance_android_live_soloktv_view_HomeGuideDialogV2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(HomeGuideDialogV2 homeGuideDialogV2) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(homeGuideDialogV2, true);
        }
        homeGuideDialogV2.com_bytedance_android_live_soloktv_view_HomeGuideDialogV2__onStart$___twin___();
    }

    public static void com_bytedance_android_live_soloktv_view_HomeGuideDialogV2_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(HomeGuideDialogV2 homeGuideDialogV2) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(homeGuideDialogV2, false);
        }
        homeGuideDialogV2.com_bytedance_android_live_soloktv_view_HomeGuideDialogV2__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0b87);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        setCancelable(false);
        ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(this, 145);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.d9v), new ACListenerS40S0100000_2(aLambdaS887S0100000_3, (Function1<? super View, Unit>) 516));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.iv_close), new ACListenerS40S0100000_2(aLambdaS887S0100000_3, (Function1<? super View, Unit>) 516));
        ImageUtil.LJ((ImageView) findViewById(R.id.muz), ImageModel.genBy(this.titleImageUrl), R.color.__res_0x7f062295);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeGuideDialogV2(Context context, Function0<Unit> comfirmFunc) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(comfirmFunc, "comfirmFunc");
        this.comfirmFunc = comfirmFunc;
        this.titleImageUrl = C1927107Zy.LIZ((String) C668970Q5s.LJIL.getValue(null, C668970Q5s.LIZ[21]));
    }
}
