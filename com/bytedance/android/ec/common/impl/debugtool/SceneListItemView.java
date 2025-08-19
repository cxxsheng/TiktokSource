package com.bytedance.android.ec.common.impl.debugtool;

import X.C0XNL;
import X.C286510B4s;
import Y.ACListenerS19S0200000_6;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.RoundedFrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SceneListItemView extends RoundedFrameLayout {
    public final Lazy a;

    private final TextView getTheView() {
        return (TextView) this.a.getValue();
    }

    public final void LIZ(C286510B4s jsonDisplayVO) {
        Intrinsics.checkNotNullParameter(jsonDisplayVO, "jsonDisplayVO");
        getTheView().setText(jsonDisplayVO.LIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS19S0200000_6(this, jsonDisplayVO, 2));
    }

    @Override // com.bytedance.android.ec.core.widget.RoundedFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.deb1.SceneListItemView", "com_bytedance_android_ec_common_impl_debugtool_SceneListItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SceneListItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(context, 0));
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#cc999999"));
        setRadius(DimensUtilKt.getDp(8));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(DimensUtilKt.getDp(8), DimensUtilKt.getDp(8), DimensUtilKt.getDp(8), DimensUtilKt.getDp(8));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        TextView theView = getTheView();
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        addView(theView, layoutParams2);
    }
}
