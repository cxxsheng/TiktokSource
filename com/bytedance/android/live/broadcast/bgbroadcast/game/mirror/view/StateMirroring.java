package com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view;

import X.C0BIL;
import X.C2359291HGy;
import X.InterfaceC301470Bl0;
import Y.ACListenerS43S0100000_6;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class StateMirroring implements IMirrorState {
    public final InterfaceC301470Bl0 LIZ;
    public final View LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final void LIZ() {
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final int getType() {
        return 2;
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final void hide() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ImageView) value).setVisibility(8);
        Object value2 = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((View) value2).setVisibility(8);
        Object value3 = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        ((View) value3).setVisibility(8);
        Object value4 = this.LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        ((View) value4).setVisibility(8);
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final void show() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ImageView) value).setVisibility(0);
        Object value2 = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((View) value2).setVisibility(0);
        Object value3 = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        ((View) value3).setVisibility(0);
        Object value4 = this.LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        ((View) value4).setVisibility(0);
        Object value5 = this.LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
        ((TextView) value5).setGravity(17);
        ImageModel imageModelGenBy = ImageModel.genBy(C0BIL.LIZ.getValue().LIZIZ);
        Object value6 = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
        ImageUtil.LJ((ImageView) value6, imageModelGenBy, 0);
        Object value7 = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
        ((TextView) value7).setText(R.string.__res_0x7f11b39d);
        C2359291HGy.LIZLLL().sendLog("livesdk_wireless_cast_screen_result", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("back_result", "success")), new Object[0]);
    }

    public StateMirroring(InterfaceC301470Bl0 mirrorHost, View containerView) {
        Intrinsics.checkNotNullParameter(mirrorHost, "mirrorHost");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LIZ = mirrorHost;
        this.LIZIZ = containerView;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 41));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 42));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 44));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 43));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.rcu), new View.OnClickListener() { // from class: X.05Ng
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1384505Ng.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1384505Ng viewOnClickListenerC1384505Ng, View view) {
                String simpleName;
                viewOnClickListenerC1384505Ng.getClass();
                Bundle bundle = new Bundle();
                bundle.putBoolean("by_user", true);
                RxBus.LIZJ().LIZ(new C301380Bkr(5, bundle));
                C2359291HGy.LIZLLL().sendLog("livesdk_wireless_cast_screen_end_click");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1384505Ng.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.mir6.v.StateMirroring$1", "com_bytedance_android_live_broadcast_bgbroadcast_game_mirror_view_StateMirroring$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.rc0), new ACListenerS43S0100000_6(this, 37));
    }
}
