package com.bytedance.android.livesdk.chatroom.viewmodule.record;

import X.C0Q9S;
import X.C0XNL;
import X.C1610470rty;
import X.C1963307fo;
import X.InterfaceC672060QHp;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS9S0200001_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class RecordDragContainer extends FrameLayout {
    public InterfaceC672060QHp a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public final int i;
    public boolean j;
    public boolean k;
    public Function1<? super Integer, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public ManyAnimator.Controller f6379m;
    public final Interpolator n;

    public final Function1<Integer, Unit> getOnMoveToSideListener() {
        return this.l;
    }

    public void setEnableDrag(boolean z) {
        this.j = z;
    }

    public final void setOnMoveToSideListener(Function1<? super Integer, Unit> function1) {
        this.l = function1;
    }

    public void setDragParentView(C0Q9S c0q9s) {
        InterfaceC672060QHp interfaceC672060QHp;
        if (c0q9s instanceof InterfaceC672060QHp) {
            interfaceC672060QHp = (InterfaceC672060QHp) c0q9s;
        } else {
            interfaceC672060QHp = null;
        }
        this.a = interfaceC672060QHp;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ManyAnimator.Controller controller;
        boolean z = false;
        if (this.j && (controller = this.f6379m) != null && !controller.LIZIZ()) {
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.rec.RecordDragContainer", "com_bytedance_android_livesdk_chatroom_viewmodule_record_RecordDragContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.j) {
            return super.dispatchTouchEvent(event);
        }
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3 && this.k) {
                        this.k = false;
                        InterfaceC672060QHp interfaceC672060QHp = this.a;
                        if (interfaceC672060QHp != null) {
                            interfaceC672060QHp.LIZIZ(this);
                        }
                        return true;
                    }
                } else {
                    this.h = Math.abs(event.getRawX() - this.d);
                    float fAbs = Math.abs(event.getRawY() - this.e);
                    float f = this.h;
                    float f2 = this.i;
                    if (f > f2 || fAbs > f2) {
                        this.k = true;
                        this.f = event.getRawX() - this.b;
                        this.g = event.getRawY() - this.c;
                        InterfaceC672060QHp interfaceC672060QHp2 = this.a;
                        if (interfaceC672060QHp2 != null) {
                            if (interfaceC672060QHp2.LIZJ(getX() + this.f, getWidth())) {
                                this.b = event.getRawX();
                                setX(getX() + this.f);
                            }
                            if (interfaceC672060QHp2.LJI(getY() + this.g, getHeight())) {
                                this.c = event.getRawY();
                                setY(getY() + this.g);
                            }
                            interfaceC672060QHp2.LJIIIIZZ(this);
                        }
                    }
                    if (this.k) {
                        return true;
                    }
                }
            } else if (this.k) {
                this.k = false;
                InterfaceC672060QHp interfaceC672060QHp3 = this.a;
                if (interfaceC672060QHp3 != null) {
                    if (getX() + (getWidth() / 2) <= interfaceC672060QHp3.getAreaWidth() / 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    float x = getX();
                    if (z) {
                        Function1<? super Integer, Unit> function1 = this.l;
                        if (function1 != null) {
                            function1.invoke(0);
                        }
                        ALambdaS9S0200001_32 aLambdaS9S0200001_32 = new ALambdaS9S0200001_32(this, x, interfaceC672060QHp3, 1);
                        ManyAnimator.Companion.getClass();
                        this.f6379m = C1963307fo.LIZIZ(aLambdaS9S0200001_32, C1610470rty.LIZ());
                    } else {
                        Function1<? super Integer, Unit> function12 = this.l;
                        if (function12 != null) {
                            function12.invoke(1);
                        }
                        ALambdaS9S0200001_32 aLambdaS9S0200001_322 = new ALambdaS9S0200001_32(this, x, interfaceC672060QHp3, 3);
                        ManyAnimator.Companion.getClass();
                        this.f6379m = C1963307fo.LIZIZ(aLambdaS9S0200001_322, C1610470rty.LIZ());
                    }
                    ManyAnimator.Controller controller = this.f6379m;
                    if (controller != null) {
                        controller.LIZJ();
                    }
                }
                InterfaceC672060QHp interfaceC672060QHp4 = this.a;
                if (interfaceC672060QHp4 != null) {
                    interfaceC672060QHp4.LJ(this);
                }
                return true;
            }
        } else {
            getTranslationX();
            getTranslationY();
            this.b = event.getRawX();
            float rawY = event.getRawY();
            this.c = rawY;
            this.d = this.b;
            this.e = rawY;
        }
        return super.dispatchTouchEvent(event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordDragContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = true;
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.32f, 0.94f, 0.6f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        this.n = interpolatorCreate;
        this.i = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }
}
