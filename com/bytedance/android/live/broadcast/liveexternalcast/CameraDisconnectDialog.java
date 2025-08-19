package com.bytedance.android.live.broadcast.liveexternalcast;

import X.C2359291HGy;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CameraDisconnectDialog extends CommonBottomDialog {
    public final String leftButton;
    public final Function0<Unit> leftButtonOnClick;
    public final String rightButton;
    public final Function0<Unit> rightButtonOnClick;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3851;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }

    public final String getLeftButton() {
        return this.leftButton;
    }

    public final Function0<Unit> getLeftButtonOnClick() {
        return this.leftButtonOnClick;
    }

    public final String getRightButton() {
        return this.rightButton;
    }

    public final Function0<Unit> getRightButtonOnClick() {
        return this.rightButtonOnClick;
    }

    private final void mobDialogPageShow() {
        C2359291HGy.LIZLLL().sendLog("livesdk_camera_live_take_device_disconnect_page_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("live_status", "before_live")), Room.class);
    }

    public final void initView() {
        TextView textView = (TextView) findViewById(R.id.cancel_btn);
        if (textView != null) {
            textView.setText(this.leftButton);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 220));
        }
        TextView textView2 = (TextView) findViewById(R.id.vnk);
        if (textView2 != null) {
            textView2.setText(this.rightButton);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 221));
        }
        View viewFindViewById = findViewById(R.id.cy4);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 222));
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(true);
        initView();
        mobDialogPageShow();
    }

    public final void eventTrack(String str, String str2, String str3) {
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("live_status", str2));
        if (str3 != null) {
            mapMutableMapOf.put("btn_type", str3);
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livesdk_camera_live_take_device_disconnect_page_");
        sb.append(str);
        iLiveLoggerLIZLLL.sendLog(StringBuilderCache.release(sb), mapMutableMapOf, Room.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraDisconnectDialog(Context context, String leftButton, String rightButton, Function0<Unit> leftButtonOnClick, Function0<Unit> rightButtonOnClick) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(leftButton, "leftButton");
        Intrinsics.checkNotNullParameter(rightButton, "rightButton");
        Intrinsics.checkNotNullParameter(leftButtonOnClick, "leftButtonOnClick");
        Intrinsics.checkNotNullParameter(rightButtonOnClick, "rightButtonOnClick");
        this.leftButton = leftButton;
        this.rightButton = rightButton;
        this.leftButtonOnClick = leftButtonOnClick;
        this.rightButtonOnClick = rightButtonOnClick;
    }
}
