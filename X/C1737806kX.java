package X;

import Y.ACListenerS40S0100000_2;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayAdaptiveDialogUIState;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayDialogUIStyle;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.HashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06kX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1737806kX extends LiveRecyclableWidget {
    public final InterfaceC1384605Nh a;
    public final boolean b;
    public final Integer c;
    public float d = C1621630sBy.LIZIZ(500.0f);
    public final float e = C1621630sBy.LIZIZ(500.0f);
    public final C1I3J f;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    public static boolean Ig() {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        return ReplayRoomFragmentScopeUtil.LIZ(C1737606kV.class).LJIIIZ();
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        int i = C1737306kS.LIZ[((C1737206kR) ReplayRoomFragmentScopeUtil.LIZ(C1737606kV.class)).LJIILLIIL().ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            return R.layout.__res_0x7f0d40e3;
        }
        return R.layout.__res_0x7f0d40e4;
    }

    public final void Jg(String str) {
        HashMap map = new HashMap();
        map.put("vs_download_panel_type", str);
        C1758806nv.LIZIZ(this.dataCenter, "download_panel_show", map);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        int iIntValue;
        Drawable drawableLJIIJJI;
        long id;
        Episode episodeLJI;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._43x_res_0x7f0ac95c);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 565));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._434_res_0x7f0ac963), new ACListenerS40S0100000_2(this, 566));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._44e_res_0x7f0ac974), new ACListenerS40S0100000_2(this, 567));
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._43__res_0x7f0ac96c);
        if (liveDoubleColorBallAnimationView != null) {
            liveDoubleColorBallAnimationView.startAnimate();
        }
        Integer num = this.c;
        if (num == null || (iIntValue = num.intValue()) == 0) {
            int iLIZJ = C847640X6x.LIZJ();
            VideoViewParams videoViewParams = (VideoViewParams) this.dataCenter.get("live_render_view_params", (String) null);
            int i = (int) (iLIZJ * 0.7d);
            if (videoViewParams != null) {
                iIntValue = (iLIZJ - videoViewParams.b) - videoViewParams.c;
            } else {
                iIntValue = i;
            }
        }
        if (this.b) {
            this.d = iIntValue;
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.dv3);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 568));
            }
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        ReplayDialogUIStyle replayDialogUIStyleLJIILLIIL = ((C1737206kR) ReplayRoomFragmentScopeUtil.LIZ(C1737606kV.class)).LJIILLIIL();
        int[] iArr = C1737306kS.LIZ;
        int i2 = iArr[replayDialogUIStyleLJIILLIIL.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    drawableLJIIJJI = new ColorDrawable(C1621630sBy.LJ(R.color.__res_0x7f06221e));
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0863a4);
                Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI, "getDrawable(...)");
            }
        } else {
            drawableLJIIJJI = C1621630sBy.LJIIJJI(C1711106gE.LIZLLL);
            Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI, "getDrawable(...)");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._43z_res_0x7f0ac95e).setBackground(drawableLJIIJJI);
        C1737206kR c1737206kR = (C1737206kR) ReplayRoomFragmentScopeUtil.LIZ(C1737606kV.class);
        View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._43z_res_0x7f0ac95e);
        c1737206kR.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        int i3 = iArr[c1737206kR.LJIILLIIL().ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ReplayAdaptiveDialogUIState replayAdaptiveDialogUIState = (ReplayAdaptiveDialogUIState) c1737206kR.LIZ().LJFF(ReplayAdaptiveDialogUIState.class);
                    layoutParams.height = UtilityKotlinExtentionsKt.LIZJ(replayAdaptiveDialogUIState.LJIILLIIL(replayAdaptiveDialogUIState.LIZJ.invoke()));
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                ReplayAdaptiveDialogUIState replayAdaptiveDialogUIState2 = (ReplayAdaptiveDialogUIState) c1737206kR.LIZ().LJFF(ReplayAdaptiveDialogUIState.class);
                layoutParams2.height = UtilityKotlinExtentionsKt.LIZJ(replayAdaptiveDialogUIState2.LJIILLIIL(replayAdaptiveDialogUIState2.LIZJ.invoke()));
            }
        } else {
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            ReplayAdaptiveDialogUIState replayAdaptiveDialogUIState3 = (ReplayAdaptiveDialogUIState) c1737206kR.LIZ().LJFF(ReplayAdaptiveDialogUIState.class);
            layoutParams3.height = Math.min(UtilityKotlinExtentionsKt.LIZJ(replayAdaptiveDialogUIState3.LJIILLIIL(replayAdaptiveDialogUIState3.LIZJ.invoke())), UtilityKotlinExtentionsKt.LIZJ(480));
        }
        ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._44f_res_0x7f0ac975)).setLayoutManager(new LinearLayoutManager(this.context, 1, false));
        C1I3J c1i3j = this.f;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (episodeLJI = DataCenterExtensionsKt.LJI(dataCenter)) != null) {
            id = episodeLJI.getId();
        } else {
            id = 0;
        }
        c1i3j.LJFF = id;
        this.f.LJ = this.context;
        ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._44f_res_0x7f0ac975)).setAdapter(new C1I3K(this.f));
        if (!this.b) {
            int iLIZIZ = (int) C1621630sBy.LIZIZ(50.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._44f_res_0x7f0ac975).setVerticalFadingEdgeEnabled(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._44f_res_0x7f0ac975).setFadingEdgeLength(iLIZIZ);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._43y_res_0x7f0ac95d);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 569));
        }
    }

    public C1737806kX(C1738406kd c1738406kd, boolean z, Integer num) {
        this.a = c1738406kd;
        this.b = z;
        this.c = num;
        C1I3J c1i3j = new C1I3J(false);
        this.f = c1i3j;
        c1i3j.LJIIJJI = this;
        c1i3j.LJIIL = new C1I3U() { // from class: X.06kY
            @Override // X.C1I3U
            public final void onEmpty() {
                C1737806kX c1737806kX = this.LIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1737806kX.contentView, R.id._433_res_0x7f0ac962).setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1737806kX.contentView, R.id._435_res_0x7f0ac964).setVisibility(8);
                LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1737806kX.contentView, R.id._43__res_0x7f0ac96c);
                if (liveDoubleColorBallAnimationView != null) {
                    liveDoubleColorBallAnimationView.stopAnimate();
                }
                LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView2 = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1737806kX.contentView, R.id._43__res_0x7f0ac96c);
                if (liveDoubleColorBallAnimationView2 != null) {
                    liveDoubleColorBallAnimationView2.setVisibility(8);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1737806kX.contentView, R.id._44f_res_0x7f0ac975).setVisibility(8);
                this.LIZ.Jg("no_episodes");
            }

            @Override // X.C1I3U
            public final void onError() {
                C1737806kX c1737806kX = this.LIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1737806kX.contentView, R.id._435_res_0x7f0ac964).setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1737806kX.contentView, R.id._433_res_0x7f0ac962).setVisibility(8);
                LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1737806kX.contentView, R.id._43__res_0x7f0ac96c);
                if (liveDoubleColorBallAnimationView != null) {
                    liveDoubleColorBallAnimationView.stopAnimate();
                }
                LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView2 = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1737806kX.contentView, R.id._43__res_0x7f0ac96c);
                if (liveDoubleColorBallAnimationView2 != null) {
                    liveDoubleColorBallAnimationView2.setVisibility(8);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1737806kX.contentView, R.id._44f_res_0x7f0ac975).setVisibility(8);
                this.LIZ.Jg("network_error");
            }

            @Override // X.C1I3U
            public final void onSuccess() {
                C1737806kX c1737806kX = this.LIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1737806kX.contentView, R.id._435_res_0x7f0ac964).setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1737806kX.contentView, R.id._433_res_0x7f0ac962).setVisibility(8);
                LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1737806kX.contentView, R.id._43__res_0x7f0ac96c);
                if (liveDoubleColorBallAnimationView != null) {
                    liveDoubleColorBallAnimationView.stopAnimate();
                }
                LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView2 = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1737806kX.contentView, R.id._43__res_0x7f0ac96c);
                if (liveDoubleColorBallAnimationView2 != null) {
                    liveDoubleColorBallAnimationView2.setVisibility(8);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1737806kX.contentView, R.id._44f_res_0x7f0ac975).setVisibility(0);
                this.LIZ.Jg(LiveAudienceAvatarConfig.DEFAULT);
            }
        };
    }
}
