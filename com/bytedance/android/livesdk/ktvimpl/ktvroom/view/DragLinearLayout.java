package com.bytedance.android.livesdk.ktvimpl.ktvroom.view;

import X.C04E4;
import X.C0XNL;
import Y.ATListenerS622S0100000_15;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class DragLinearLayout extends LinearLayout {
    public float a;
    public float b;
    public Function1<? super Float, Unit> c;
    public int d;
    public boolean e;

    public final int getBottomEdget() {
        return this.d;
    }

    public final float getDifferenceY() {
        return this.b;
    }

    public final Function1<Float, Unit> getRegionConfirmListener() {
        return this.c;
    }

    public final void LIZ() {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, true, new ALambdaS846S0100000_15(this, 439));
    }

    public final int getTransLationSpace() {
        Integer numValueOf = Integer.valueOf((this.d - getTop()) - getHeight());
        if (numValueOf.intValue() > 0) {
            return numValueOf.intValue();
        }
        return UserPublishActiveness.INVALID_VALUE;
    }

    public final void setBottomEdget(int i) {
        this.d = i;
    }

    public final void setDifferenceY(float f) {
        this.b = f;
    }

    public final void setDraggable(boolean z) {
        this.e = z;
    }

    public final void setRegionConfirmListener(Function1<? super Float, Unit> function1) {
        this.c = function1;
    }

    public final void setPosPercent(float f) {
        double d = f;
        if (0.0d <= d && d <= 1.0d) {
            setTranslationY(getTransLationSpace() * f);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.DragLinearLayout", "com_bytedance_android_livesdk_ktvimpl_ktvroom_view_DragLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public DragLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ATListenerS622S0100000_15(this, 7));
    }

    public final void LIZIZ(MotionEvent motionEvent, View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (motionEvent == null) {
            return;
        }
        super.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return;
                    }
                } else {
                    if (!this.e) {
                        return;
                    }
                    this.b = motionEvent.getRawY() - this.a;
                    this.a = motionEvent.getRawY();
                    float y = getY() + getHeight() + this.b;
                    int i = this.d;
                    if (y > i && i > 0) {
                        setY(i - getHeight());
                        return;
                    } else if (getTranslationY() <= 0.0f && this.b < 0.0f) {
                        setTranslationY(0.0f);
                        return;
                    } else {
                        setTranslationY(getTranslationY() + this.b);
                        return;
                    }
                }
            }
            Function1<? super Float, Unit> function1 = this.c;
            if (function1 == null) {
                return;
            }
            function1.invoke(Float.valueOf(getTranslationY() / getTransLationSpace()));
            return;
        }
        getY();
        v.getParent().requestDisallowInterceptTouchEvent(true);
        ViewParent parent = v.getParent();
        while (true) {
            if (!(parent instanceof C04E4)) {
                if (parent == null || parent.getParent() == null) {
                    break;
                } else {
                    parent = parent.getParent();
                }
            } else {
                ((C04E4) parent).setDisallowInterceptOnce(true);
                break;
            }
        }
        this.a = motionEvent.getRawY();
    }
}
