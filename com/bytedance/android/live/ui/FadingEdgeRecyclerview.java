package com.bytedance.android.live.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.overscroll.RecycleVerticalOverScrollBounceEffectDecorator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class FadingEdgeRecyclerview extends RecyclerView {
    public RecycleVerticalOverScrollBounceEffectDecorator a;
    public boolean b;
    public boolean c;

    public final RecycleVerticalOverScrollBounceEffectDecorator getBase() {
        return this.a;
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (this.b) {
            return super.getBottomFadingEdgeStrength();
        }
        return 0.0f;
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (this.c) {
            return super.getTopFadingEdgeStrength();
        }
        return 0.0f;
    }

    public final void setBase(RecycleVerticalOverScrollBounceEffectDecorator recycleVerticalOverScrollBounceEffectDecorator) {
        this.a = recycleVerticalOverScrollBounceEffectDecorator;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        RecycleVerticalOverScrollBounceEffectDecorator recycleVerticalOverScrollBounceEffectDecorator = this.a;
        if (recycleVerticalOverScrollBounceEffectDecorator != null) {
            recycleVerticalOverScrollBounceEffectDecorator.onTouch(this, ev);
        }
        return zDispatchTouchEvent;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ui.FadingEdgeRecyclerview", "com_bytedance_android_live_ui_FadingEdgeRecyclerview_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FadingEdgeRecyclerview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = true;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, null);
    }
}
