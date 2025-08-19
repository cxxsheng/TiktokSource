package com.bytedance.android.live.broadcast.preview.ui.common;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LimitListLoadingView extends FrameLayout {
    public final LiveDoubleColorBallAnimationView a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LimitListLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.ui.com.lim3", "com_bytedance_android_live_broadcast_preview_ui_common_LimitListLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        try {
            super.onVisibilityChanged(changedView, i);
            if (i == 0) {
                this.a.startAnimate();
            } else {
                this.a.stopAnimate();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.ui.com.lim3", "ovis1cha1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LimitListLoadingView", e.toString());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LimitListLoadingView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = new LiveDoubleColorBallAnimationView(context);
        this.a = liveDoubleColorBallAnimationView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(36), UtilityKotlinExtentionsKt.LJIIJ(36));
        layoutParams.gravity = 17;
        addView(liveDoubleColorBallAnimationView, layoutParams);
    }
}
