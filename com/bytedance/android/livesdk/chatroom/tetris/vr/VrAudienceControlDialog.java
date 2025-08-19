package com.bytedance.android.livesdk.chatroom.tetris.vr;

import X.C059H;
import X.C06VI;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import Y.ACListenerS6S0110000_2;
import Y.AConsumerS90S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.platformplayer.subcamera.SubStreamState;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.button.utils.MorePanelButtonAnimUtils;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.livesdk.widget.roundcorner.RoundCornerImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class VrAudienceControlDialog extends CommonStandardBottomDialog {
    public View changeOrientationContainer;
    public View containerView;
    public final Context ctx;
    public DataCenter dataCenter;
    public ImageView imgVrSensor;
    public TextView textVrSensor;
    public View vrCameraBackContainer;
    public View vrClearContainer;
    public RoundCornerImageView vrClearContainerBg;
    public C06VI vrContext;
    public View vrModeContainer;
    public View vrSensorContainer;

    public final Context getCtx() {
        return this.ctx;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final C06VI getVrContext() {
        return this.vrContext;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        syncVrSenrsorState();
    }

    @Override // com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_tetris_vr_VrAudienceControlDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        syncVrSenrsorState();
    }

    public final void tryShowSensorOpenToast() {
        ToastUtil.centerToast("可通过转动手机切换视角");
    }

    public final void showRecenterGuideAnim() {
        RoundCornerImageView roundCornerImageView = this.vrClearContainerBg;
        if (roundCornerImageView != null) {
            MorePanelButtonAnimUtils.LIZ(roundCornerImageView, 0.917f, 1.0f, false);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        if (SettingKeyUtils.LJI() && SettingKeyUtils.LJII()) {
            return R.layout.__res_0x7f0d3ace;
        }
        return R.layout.__res_0x7f0d3acc;
    }

    public final void syncVrSenrsorState() {
        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtAw0;
        C06VI c06vi = this.vrContext;
        boolean z = false;
        if (c06vi != null && (interfaceC1162204ZtAw0 = c06vi.aw0()) != null && interfaceC1162204ZtAw0.getValue().booleanValue()) {
            z = true;
        }
        setVrSensorImage(z);
    }

    public final void tryShowSensorCloseToast() {
        String str;
        if (SettingKeyUtils.LJI() && SettingKeyUtils.LJII()) {
            str = "视角已固定";
        } else {
            str = "视角已固定，拖动屏幕切换视角";
        }
        ToastUtil.centerToast(str);
    }

    public final void logVrModeExit() {
        Long l;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (l = (Long) dataCenter.get("cmd_enter_sub_camera_time", (String) 0L)) != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 0) {
                String strValueOf = String.valueOf(VrUtils.LJIIIZ(this.dataCenter));
                long jCurrentTimeMillis = System.currentTimeMillis();
                HashMap map = new HashMap();
                C059H.LIZ(this.dataCenter, map, true);
                map.put("duration", String.valueOf(jCurrentTimeMillis - jLongValue));
                map.put("leave_type", ProfileManager.VERSION);
                map.put("screen_direction", strValueOf);
                C2359291HGy.LIZLLL().sendLog("livesdk_live_vr_paly_duration", map, new Object[0]);
            }
        }
    }

    public final void initView() {
        Object obj;
        SubStreamState subStreamState;
        boolean zIsSubStream;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        RoundCornerImageView roundCornerImageView;
        ImageView imageView;
        View view;
        View view2;
        syncVrSenrsorState();
        DataCenter dataCenter = this.dataCenter;
        TextView textView = null;
        if (dataCenter != null) {
            obj = dataCenter.get("cmd_current_sub_camera_state");
        } else {
            obj = null;
        }
        if (obj instanceof SubStreamState) {
            subStreamState = (SubStreamState) obj;
        } else {
            subStreamState = null;
        }
        boolean z = false;
        if (subStreamState != null) {
            zIsSubStream = subStreamState.isSubStream();
        } else {
            zIsSubStream = false;
        }
        View view3 = this.containerView;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._42v_res_0x7f0ac932);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.vrSensorContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS6S0110000_2(this, zIsSubStream, 1));
        }
        View view4 = this.containerView;
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._42f_res_0x7f0ac922);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.vrClearContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS6S0110000_2(this, zIsSubStream, 2));
        }
        View view5 = this.containerView;
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._42u_res_0x7f0ac931);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.vrModeContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS6S0110000_2(this, zIsSubStream, 3));
        }
        View view6 = this.containerView;
        if (view6 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._42e_res_0x7f0ac921);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        this.changeOrientationContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS6S0110000_2(this, zIsSubStream, 4));
        }
        View view7 = this.containerView;
        if (view7 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._42d_res_0x7f0ac920);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
        }
        this.vrCameraBackContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS6S0110000_2(this, zIsSubStream, 5));
        }
        if (!VrUtils.LJJI()) {
            View view8 = this.changeOrientationContainer;
            if (view8 != null) {
                view8.setVisibility(8);
            }
            if (SettingKeyUtils.LJI() && SettingKeyUtils.LJII() && (view2 = this.vrSensorContainer) != null) {
                UIUtils.updateLayoutMargin(view2, (int) UIUtils.dip2Px(getContext(), 50.0f), -3, -3, -3);
            }
        }
        if (!zIsSubStream && (view = this.vrCameraBackContainer) != null) {
            view.setVisibility(8);
        }
        View view9 = this.containerView;
        if (view9 != null) {
            roundCornerImageView = (RoundCornerImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id._42g_res_0x7f0ac923);
        } else {
            roundCornerImageView = null;
        }
        this.vrClearContainerBg = roundCornerImageView;
        View view10 = this.containerView;
        if (view10 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.lnk);
        } else {
            imageView = null;
        }
        this.imgVrSensor = imageView;
        View view11 = this.containerView;
        if (view11 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id._0e3_res_0x7f0aac2f);
        }
        this.textVrSensor = textView;
        C06VI c06vi = this.vrContext;
        if (c06vi != null) {
            c06vi.aw0().onValueChanged().subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 82), 51));
        }
        VrUtils.LIZ.getClass();
        if (VrUtils.LJ == 0) {
            z = true;
        }
        setVrSensorImage(z);
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    public final void setVrContext(C06VI c06vi) {
        this.vrContext = c06vi;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog
    public void onViewCreated(View view) {
        super.onViewCreated(view);
        this.containerView = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VrAudienceControlDialog(Context ctx) {
        super(ctx, false);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.ctx = ctx;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_tetris_vr_VrAudienceControlDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(CommonStandardBottomDialog commonStandardBottomDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(commonStandardBottomDialog);
        }
        super.onStart();
    }

    public final void setVrSensorImage(boolean z) {
        int i;
        String str;
        int i2;
        String str2;
        if (z) {
            if (SettingKeyUtils.LJI() && SettingKeyUtils.LJII()) {
                i2 = R.drawable.__res_0x7f0872bc;
            } else {
                i2 = R.drawable.__res_0x7f086c1e;
            }
            if (SettingKeyUtils.LJI() && SettingKeyUtils.LJII()) {
                str2 = "固定视角";
            } else {
                str2 = "陀螺仪开启";
            }
            ImageView imageView = this.imgVrSensor;
            if (imageView != null) {
                imageView.setImageResource(i2);
            }
            TextView textView = this.textVrSensor;
            if (textView != null) {
                textView.setText(str2);
                return;
            }
            return;
        }
        if (SettingKeyUtils.LJI() && SettingKeyUtils.LJII()) {
            i = R.drawable.__res_0x7f0872c0;
        } else {
            i = R.drawable.__res_0x7f086c1c;
        }
        if (SettingKeyUtils.LJI() && SettingKeyUtils.LJII()) {
            str = "旋转视角";
        } else {
            str = "陀螺仪关闭";
        }
        ImageView imageView2 = this.imgVrSensor;
        if (imageView2 != null) {
            imageView2.setImageResource(i);
        }
        TextView textView2 = this.textVrSensor;
        if (textView2 == null) {
            return;
        }
        textView2.setText(str);
    }

    public final void logDialogClick(String iconType, boolean z, Map<String, String> customParam) {
        String str;
        String str2;
        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtAw0;
        Intrinsics.checkNotNullParameter(iconType, "iconType");
        Intrinsics.checkNotNullParameter(customParam, "customParam");
        HashMap map = new HashMap();
        C059H.LIZ(this.dataCenter, map, true);
        map.put("vr_icon_type", iconType);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_original_vr", str);
        C06VI c06vi = this.vrContext;
        if (c06vi != null && (interfaceC1162204ZtAw0 = c06vi.aw0()) != null && interfaceC1162204ZtAw0.getValue().booleanValue()) {
            str2 = "on";
        } else {
            str2 = "off";
        }
        map.put("gyroscope_state", str2);
        map.putAll(customParam);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_vrmodel_toolbar_click", map, new Object[0]);
    }
}
