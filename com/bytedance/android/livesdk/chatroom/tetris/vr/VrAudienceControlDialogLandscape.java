package com.bytedance.android.livesdk.chatroom.tetris.vr;

import X.C04YG;
import X.C059G;
import X.C059H;
import X.C06VI;
import X.C07FE;
import X.C1621630sBy;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS6S0110000_2;
import Y.AConsumerS90S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.platformplayer.subcamera.SubStreamState;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.button.utils.MorePanelButtonAnimUtils;
import com.bytedance.android.livesdk.widget.roundcorner.RoundCornerImageView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class VrAudienceControlDialogLandscape extends LiveDialogFragment implements C07FE {
    public static final C059G Companion = new Object() { // from class: X.059G
    };
    public View changeOrientationContainer;
    public View containerView;
    public final Context ctx;
    public DataCenter dataCenter;
    public boolean dismissForOrientationChange;
    public ImageView imgVrSensor;
    public TextView textVrSensor;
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

    @Override // X.C07FE
    public int getActualContentWidth() {
        return UtilityKotlinExtentionsKt.LJIIJ(375);
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        syncVrSenrsorState();
    }

    public final void tryShowSensorCloseToast() {
        ToastUtil.centerToast("视角已固定");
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

    private final void syncVrSenrsorState() {
        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtAw0;
        C06VI c06vi = this.vrContext;
        boolean z = false;
        if (c06vi != null && (interfaceC1162204ZtAw0 = c06vi.aw0()) != null && interfaceC1162204ZtAw0.getValue().booleanValue()) {
            z = true;
        }
        setVrSensorImage(z);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        MatchRoomLandScapeAnimUtil.LIZ.dismissDialog("VrAudienceControlDialogLandscape", true, new ALambdaS833S0100000_2(this, 95));
        super.dismiss();
    }

    private final void ensureSurfaceRenderViewPosition() {
        long id;
        IRenderView renderView;
        SurfaceRenderView surfaceRenderView;
        View view;
        InterfaceC1162204Zt<Room> room;
        Room value;
        LivePlayerView livePlayerView;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (room2 = roomContextLIZLLL.getRoom()) != null && (value2 = room2.getValue()) != null) {
            id = value2.getId();
        } else {
            id = 0;
        }
        ILivePlatformPlayer iLivePlatformPlayerFindRoomPlayer = LivePlatformPlayerManager.findRoomPlayer(id, false);
        if (iLivePlatformPlayerFindRoomPlayer != null && (livePlayerView = iLivePlatformPlayerFindRoomPlayer.getLivePlayerView()) != null) {
            renderView = livePlayerView.getRenderView();
        } else {
            renderView = null;
        }
        if (renderView instanceof SurfaceRenderView) {
            surfaceRenderView = (SurfaceRenderView) renderView;
        } else {
            surfaceRenderView = null;
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if ((roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null && value.isMediaRoom()) || surfaceRenderView == null) {
            return;
        }
        Object parent = surfaceRenderView.getParent();
        if (!(parent instanceof FrameLayout) || (view = (View) parent) == null) {
            return;
        }
        float width = view.getWidth();
        float height = view.getHeight();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ensureSurfaceRenderViewPosition(), parentWidth is ");
        sb.append(width);
        sb.append(", parentHeight is ");
        sb.append(height);
        ALogger.i("VrAudienceControlDialogLandscape", StringBuilderCache.release(sb));
        float f = 2;
        float f2 = width / f;
        if (Math.abs(surfaceRenderView.getPivotX() - f2) > 1.0f || Math.abs(surfaceRenderView.getPivotY() - (height / f)) > 1.0f) {
            ALogger.i("VrAudienceControlDialogLandscape", "ensureSurfaceRenderViewPosition(), pivotX and pivotY are set to half of parent size.");
            surfaceRenderView.setPivotX(f2);
            surfaceRenderView.setPivotY(height / f);
        }
        float f3 = 0;
        if (Math.abs(surfaceRenderView.getTranslationX() - f3) > 1.0f) {
            ALogger.i("VrAudienceControlDialogLandscape", "ensureSurfaceRenderViewPosition(), translationX is set to 0.");
            surfaceRenderView.setTranslationX(0.0f);
        }
        if (Math.abs(surfaceRenderView.getTranslationY() - f3) <= 1.0f) {
            return;
        }
        ALogger.i("VrAudienceControlDialogLandscape", "ensureSurfaceRenderViewPosition(), translationY is set to 0.");
        surfaceRenderView.setTranslationY(0.0f);
    }

    public final void initView() {
        Object obj;
        SubStreamState subStreamState;
        boolean zIsSubStream;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        RoundCornerImageView roundCornerImageView;
        ImageView imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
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
        View view = this.containerView;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._42v_res_0x7f0ac932);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.vrSensorContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS6S0110000_2(this, zIsSubStream, 6));
        }
        View view2 = this.containerView;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.dkl)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS40S0100000_2(this, 593));
        }
        View view3 = this.containerView;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._42f_res_0x7f0ac922);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.vrClearContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS6S0110000_2(this, zIsSubStream, 7));
        }
        View view4 = this.containerView;
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._42u_res_0x7f0ac931);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.vrModeContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS6S0110000_2(this, zIsSubStream, 8));
        }
        View view5 = this.containerView;
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._42e_res_0x7f0ac921);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        this.changeOrientationContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS6S0110000_2(this, zIsSubStream, 9));
        }
        View view6 = this.containerView;
        if (view6 != null) {
            roundCornerImageView = (RoundCornerImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._42g_res_0x7f0ac923);
        } else {
            roundCornerImageView = null;
        }
        this.vrClearContainerBg = roundCornerImageView;
        View view7 = this.containerView;
        if (view7 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.lnk);
        } else {
            imageView = null;
        }
        this.imgVrSensor = imageView;
        View view8 = this.containerView;
        if (view8 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._0e3_res_0x7f0aac2f);
        }
        this.textVrSensor = textView;
        C06VI c06vi = this.vrContext;
        if (c06vi != null) {
            c06vi.aw0().onValueChanged().subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 83), 52));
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

    public VrAudienceControlDialogLandscape(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.ctx = ctx;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c85);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        ensureSurfaceRenderViewPosition();
    }

    public final void setVrSensorImage(boolean z) {
        if (z) {
            ImageView imageView = this.imgVrSensor;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f0872bb);
            }
            TextView textView = this.textVrSensor;
            if (textView != null) {
                textView.setText("固定视角");
                return;
            }
            return;
        }
        ImageView imageView2 = this.imgVrSensor;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.__res_0x7f0872bf);
        }
        TextView textView2 = this.textVrSensor;
        if (textView2 == null) {
            return;
        }
        textView2.setText("旋转视角");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        ViewGroup.LayoutParams layoutParams;
        Window window2;
        try {
            Dialog dialog = getDialog();
            if (dialog != null && (window2 = dialog.getWindow()) != null) {
                window2.setDimAmount(0.0f);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tet.vr.vra", "oaccr", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            ALogger.e("VrAudienceControlDialogLandscape", message);
        }
        super.onActivityCreated(bundle);
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setLayout(-1, -1);
            View view = getView();
            ViewGroup.LayoutParams layoutParams2 = null;
            if (view != null) {
                layoutParams = view.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                View view2 = getView();
                if (view2 != null && (layoutParams2 = view2.getLayoutParams()) != null) {
                    layoutParams2.height = C1621630sBy.LJIIZILJ(getActivity());
                }
                View view3 = getView();
                if (view3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams2);
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ensureSurfaceRenderViewPosition();
        MatchRoomLandScapeAnimUtil.LIZ.getClass();
        MatchRoomLandScapeAnimUtil.LJIJJ("VrAudienceControlDialogLandscape", this, -1);
        syncVrSenrsorState();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3acd, viewGroup, false);
        this.containerView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        initView();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void logDialogClick(String str, boolean z, Map<String, String> map) {
        String str2;
        String str3;
        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtAw0;
        HashMap map2 = new HashMap();
        C059H.LIZ(this.dataCenter, map2, true);
        map2.put("vr_icon_type", str);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map2.put("is_original_vr", str2);
        C06VI c06vi = this.vrContext;
        if (c06vi != null && (interfaceC1162204ZtAw0 = c06vi.aw0()) != null && interfaceC1162204ZtAw0.getValue().booleanValue()) {
            str3 = "on";
        } else {
            str3 = "off";
        }
        map2.put("gyroscope_state", str3);
        map2.putAll(map);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_vrmodel_toolbar_click", map2, new Object[0]);
    }
}
