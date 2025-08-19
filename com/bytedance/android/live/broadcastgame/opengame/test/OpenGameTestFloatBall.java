package com.bytedance.android.live.broadcastgame.opengame.test;

import X.C0XNL;
import X.C1283004tN;
import X.C1859907Ac;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class OpenGameTestFloatBall extends FrameLayout {
    public static final C1283004tN Companion = new Object() { // from class: X.04tN
    };

    public boolean com_bytedance_android_live_broadcastgame_opengame_test_OpenGameTestFloatBall__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_live_broadcastgame_opengame_test_OpenGameTestFloatBall_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final void release() {
        setGone();
    }

    public final void setGone() {
        UtilityKotlinExtentionsKt.LJIJI(this);
    }

    public final void setVisible() {
        UtilityKotlinExtentionsKt.LJIL(this);
    }

    public final void onFloatBallClick() {
        RxBus.LIZJ().LIZ(new C1859907Ac(0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenGameTestFloatBall(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        UtilityKotlinExtentionsKt.LJIJI(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 279));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenGameTestFloatBall(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        UtilityKotlinExtentionsKt.LJIJI(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 279));
    }

    private final int dp2px(Context context, int i) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static boolean com_bytedance_android_live_broadcastgame_opengame_test_OpenGameTestFloatBall_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(OpenGameTestFloatBall openGameTestFloatBall, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(openGameTestFloatBall.com_bytedance_android_live_broadcastgame_opengame_test_OpenGameTestFloatBall__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, openGameTestFloatBall);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.tes.OpenGameTestFloatBall", "com_bytedance_android_live_broadcastgame_opengame_test_OpenGameTestFloatBall_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenGameTestFloatBall(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UtilityKotlinExtentionsKt.LJIJI(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 279));
    }
}
