package com.bytedance.android.livesdk.interactivity.api;

import X.C0Q9S;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class DragContainer extends FrameLayout {
    public int a;
    public C0Q9S b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6569m;
    public boolean n;

    public final int getMaxWidth() {
        return this.a;
    }

    public void setDragParentView(C0Q9S c0q9s) {
        this.b = c0q9s;
    }

    public void setEnableDrag(boolean z) {
        this.f6569m = z;
    }

    public final void setMaxWidth(int i) {
        this.a = i;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(this.f6569m);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.api.DragContainer", "com_bytedance_android_livesdk_interactivity_api_DragContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.f6569m) {
            return super.dispatchTouchEvent(event);
        }
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3 && this.n) {
                        requestDisallowInterceptTouchEvent(false);
                        this.n = false;
                        C0Q9S c0q9s = this.b;
                        if (c0q9s != null) {
                            c0q9s.LIZIZ(this);
                        }
                        return true;
                    }
                } else {
                    this.k = Math.abs(event.getRawX() - this.g);
                    float fAbs = Math.abs(event.getRawY() - this.h);
                    float f = this.k;
                    float f2 = this.l;
                    if (f > f2 || fAbs > f2) {
                        requestDisallowInterceptTouchEvent(true);
                        this.n = true;
                        this.i = event.getRawX() - this.e;
                        this.j = event.getRawY() - this.f;
                        C0Q9S c0q9s2 = this.b;
                        if (c0q9s2 != null) {
                            if (c0q9s2.LIZJ(getX() + this.i, getWidth())) {
                                this.e = event.getRawX();
                                setX(getX() + this.i);
                            }
                            if (c0q9s2.LJI(getY() + this.j, getHeight())) {
                                this.f = event.getRawY();
                                setY(getY() + this.j);
                            }
                            c0q9s2.LJIIIIZZ(this);
                        }
                    }
                    if (this.n) {
                        return true;
                    }
                }
            } else if (this.n) {
                requestDisallowInterceptTouchEvent(false);
                this.n = false;
                C0Q9S c0q9s3 = this.b;
                if (c0q9s3 != null) {
                    c0q9s3.LJ(this);
                }
                return true;
            }
        } else {
            this.c = getTranslationX();
            this.d = getTranslationY();
            this.e = event.getRawX();
            float rawY = event.getRawY();
            this.f = rawY;
            this.g = this.e;
            this.h = rawY;
        }
        return super.dispatchTouchEvent(event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f6569m = true;
        this.l = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        if (i3 > 0) {
            size = Math.min(size, i3);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, mode), i2);
    }
}
