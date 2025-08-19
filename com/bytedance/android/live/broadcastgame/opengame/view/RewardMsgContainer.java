package com.bytedance.android.live.broadcastgame.opengame.view;

import X.C03ZW;
import X.C0XNL;
import X.C1389805Ph;
import X.C1389905Pi;
import X.C1464590o6g;
import X.C2359291HGy;
import X.InterfaceC1458490nwq;
import X.InterfaceC1476260oPV;
import X.InterfaceC1476330oPc;
import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class RewardMsgContainer extends FrameLayout {
    public InterfaceC1458490nwq a;
    public C1464590o6g b;
    public InterfaceC1476330oPc c;
    public View d;
    public View e;
    public final View f;
    public RewardMsgContainer$startHideCountdown$2 g;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        RewardMsgContainer$startHideCountdown$2 rewardMsgContainer$startHideCountdown$2 = this.g;
        if (rewardMsgContainer$startHideCountdown$2 != null) {
            TimonTransmit.android_view_View_removeCallbacks(this, rewardMsgContainer$startHideCountdown$2);
        }
    }

    public final void LIZ() {
        C1389905Pi c1389905PiPoll;
        boolean z;
        InterfaceC1458490nwq interfaceC1458490nwq = this.a;
        if (interfaceC1458490nwq != null && (c1389905PiPoll = interfaceC1458490nwq.poll()) != null) {
            if (this.d.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                KeyEvent.Callback callback = this.d;
                Intrinsics.checkNotNull(callback, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.opengame.view.IRewardItemView");
                ((InterfaceC1476260oPV) callback).LJJJJZI(new ALambdaS861S0100000_30(this, 422));
                KeyEvent.Callback callback2 = this.e;
                Intrinsics.checkNotNull(callback2, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.opengame.view.IRewardItemView");
                ((InterfaceC1476260oPV) callback2).setReward(c1389905PiPoll);
                KeyEvent.Callback callback3 = this.e;
                Intrinsics.checkNotNull(callback3, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.opengame.view.IRewardItemView");
                ((InterfaceC1476260oPV) callback3).LJJIJIIJIL(new ALambdaS555S0200000_30(this, c1389905PiPoll, 49));
                View view = this.d;
                this.d = this.e;
                this.e = view;
                return;
            }
            InterfaceC1476330oPc interfaceC1476330oPc = this.c;
            if (interfaceC1476330oPc != null) {
                interfaceC1476330oPc.setTopMessageViewVisibility(0);
            }
            C03ZW.LIZ(this.f, 250L, 0.0f, AFLambdaS328S0000000_30.get$arr$(234));
            KeyEvent.Callback callback4 = this.d;
            Intrinsics.checkNotNull(callback4, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.opengame.view.IRewardItemView");
            ((InterfaceC1476260oPV) callback4).setReward(c1389905PiPoll);
            KeyEvent.Callback callback5 = this.d;
            Intrinsics.checkNotNull(callback5, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.opengame.view.IRewardItemView");
            ((InterfaceC1476260oPV) callback5).LJIIZILJ(new ALambdaS555S0200000_30(this, c1389905PiPoll, 50));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.v.RewardMsgContainer", "com_bytedance_android_live_broadcastgame_opengame_view_RewardMsgContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(int i) {
        String programName;
        String string;
        C1464590o6g c1464590o6g = this.b;
        String str = "";
        if (c1464590o6g == null) {
            programName = "";
        } else {
            programName = c1464590o6g.LIZIZ(false);
        }
        C1464590o6g c1464590o6g2 = this.b;
        if (c1464590o6g2 != null && (string = Long.valueOf(c1464590o6g2.LIZ).toString()) != null) {
            str = string;
        }
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        String amount = String.valueOf(i);
        Intrinsics.checkNotNullParameter(programName, "programName");
        Intrinsics.checkNotNullParameter(amount, "amount");
        C2359291HGy.LIZLLL().sendLog("livesdk_live_program_prop_message_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("program_id", str), TuplesKt.to("program_name", programName), TuplesKt.to("user_id", currentUserIdStr), TuplesKt.to("prop_amount", amount)), Room.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardMsgContainer(PluginContext pluginContext) {
        super(pluginContext.getContext());
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.d = new C1389805Ph(context, new ALambdaS861S0100000_30(pluginContext, 421));
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.e = new C1389805Ph(context2, new ALambdaS861S0100000_30(pluginContext, 420));
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d3ff3, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.f = viewInflate;
        setBackground(getResources().getDrawable(R.drawable.__res_0x7f08640f));
        ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qs0);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(constraintLayout);
        View view = this.d;
        view.setId(View.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.live.broadcastgame.opengame.view.RewardMsgContainer.<init>()");
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qs0)).addView(this.d);
        constraintSet.connect(this.d.getId(), 6, constraintLayout.getId(), 6);
        constraintSet.connect(this.d.getId(), 3, constraintLayout.getId(), 3);
        constraintSet.connect(this.d.getId(), 4, constraintLayout.getId(), 4);
        constraintSet.connect(this.d.getId(), 7, constraintLayout.getId(), 7);
        constraintSet.applyTo(constraintLayout);
        View view2 = this.e;
        view2.setId(View.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(view2, "com.bytedance.android.live.broadcastgame.opengame.view.RewardMsgContainer.<init>()");
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qs0)).addView(this.e);
        constraintSet.connect(this.e.getId(), 6, constraintLayout.getId(), 6);
        constraintSet.connect(this.e.getId(), 3, constraintLayout.getId(), 3);
        constraintSet.connect(this.e.getId(), 4, constraintLayout.getId(), 4);
        constraintSet.connect(this.e.getId(), 7, constraintLayout.getId(), 7);
        constraintSet.applyTo(constraintLayout);
        viewInflate.setVisibility(4);
        this.d.setVisibility(4);
        this.e.setVisibility(4);
    }
}
