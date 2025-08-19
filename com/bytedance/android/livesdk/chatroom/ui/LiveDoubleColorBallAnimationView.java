package com.bytedance.android.livesdk.chatroom.ui;

import X.C0XNL;
import X.C918060ZtB;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationViewNewV2;
import com.bytedance.dux.drawable.DoubleColorBallAnimationViewOld;
import com.bytedance.dux.drawable.IDoubleColorBall;
import com.bytedance.dux.tool.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes43.dex */
public class LiveDoubleColorBallAnimationView extends FrameLayout {
    public IDoubleColorBall a;
    public boolean b;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopAnimate();
    }

    public void startAnimate() {
        IDoubleColorBall iDoubleColorBall = this.a;
        if (iDoubleColorBall != null) {
            iDoubleColorBall.startAnimate();
        }
    }

    public void stopAnimate() {
        this.a.stopAnimate();
    }

    public boolean isAnimating() {
        IDoubleColorBall iDoubleColorBall = this.a;
        if (iDoubleColorBall != null && iDoubleColorBall.isAnimating()) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a instanceof DoubleColorBallAnimationViewNewV2) {
            if (getParent() != null && (getParent() instanceof ViewGroup)) {
                ((ViewGroup) getParent()).setClipChildren(false);
            }
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = DuxUnitExtensionKt.dp2px(32);
                layoutParams.height = DuxUnitExtensionKt.dp2px(32);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
            }
        }
        if (this.b && isShown()) {
            startAnimate();
        }
    }

    public void setStartAnimationAfterAttach(boolean z) {
        this.b = z;
    }

    public LiveDoubleColorBallAnimationView(Context context) {
        this(context, null);
    }

    public void setProgress(float f) {
        this.a.setProgress(f);
    }

    public void setProgressBarInfo(int i) {
        IDoubleColorBall iDoubleColorBall = this.a;
        if (iDoubleColorBall != null) {
            iDoubleColorBall.setProgressBarInfo(i);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            startAnimate();
        } else {
            stopAnimate();
        }
    }

    public void setCycleBias(int i) {
        if (!C918060ZtB.LIZ.getValue().booleanValue()) {
            IDoubleColorBall iDoubleColorBall = this.a;
            if (iDoubleColorBall instanceof DoubleColorBallAnimationViewOld) {
                ((DoubleColorBallAnimationViewOld) iDoubleColorBall).setCycleBias(i);
            }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.LiveDoubleColorBallAnimationView", "com_bytedance_android_livesdk_chatroom_ui_LiveDoubleColorBallAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LiveDoubleColorBallAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        C918060ZtB c918060ZtB = C918060ZtB.LIZ;
        this.b = !c918060ZtB.getValue().booleanValue();
        if (c918060ZtB.getValue().booleanValue()) {
            this.a = new DoubleColorBallAnimationViewNewV2(context, "LiveSdk");
        } else {
            this.a = new DoubleColorBallAnimationViewOld(context);
        }
        addView((View) this.a);
    }
}
