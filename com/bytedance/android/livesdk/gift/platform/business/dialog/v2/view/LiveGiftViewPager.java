package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import X.C0XNL;
import X.C1646450sq0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LiveGiftViewPager extends ViewPager {
    public float a;
    public float b;
    public float c;
    public float d;
    public final int e;
    public int f;
    public final ViewConfiguration g;
    public int h;
    public double i;

    public final ViewConfiguration getConfiguration() {
        return this.g;
    }

    public final double getScrollAngle() {
        return this.i;
    }

    public final int getTouchSlop() {
        return this.h;
    }

    public final void setScrollAngle(double d) {
        this.i = d;
    }

    public final void setTouchSlop(int i) {
        this.h = i;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        float f;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction() & 255;
        boolean zOnInterceptTouchEvent = false;
        if (action != 1 && action != 3) {
            if (action != 0) {
                if (action != 2) {
                    zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
                } else {
                    int i = this.f;
                    if (i != this.e) {
                        int iFindPointerIndex = ev.findPointerIndex(i);
                        float x = ev.getX(iFindPointerIndex) - this.a;
                        float fAbs = Math.abs(x);
                        float y = ev.getY(iFindPointerIndex);
                        float fAbs2 = Math.abs(y - this.d);
                        if (fAbs > this.h && fAbs * Math.tan(Math.toRadians(this.i)) > fAbs2) {
                            if (x > 0.0f) {
                                f = this.b + this.h;
                            } else {
                                f = this.b - this.h;
                            }
                            this.a = f;
                            this.c = y;
                            zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
                        }
                    }
                }
            } else {
                this.a = ev.getX();
                this.b = ev.getX();
                this.c = ev.getY();
                this.d = ev.getY();
                this.f = ev.getPointerId(0);
                zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v2.v.LiveGiftViewPager", "com_bytedance_android_livesdk_gift_platform_business_dialog_v2_view_LiveGiftViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        float f;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction() & 255;
        boolean zOnTouchEvent = false;
        if (action != 0) {
            if (action != 2) {
                zOnTouchEvent = super.onTouchEvent(ev);
            } else {
                int iFindPointerIndex = ev.findPointerIndex(this.f);
                if (iFindPointerIndex != -1) {
                    float x = ev.getX(iFindPointerIndex);
                    float fAbs = Math.abs(x - this.a);
                    float y = ev.getY(iFindPointerIndex);
                    float fAbs2 = Math.abs(y - this.c);
                    if (fAbs > this.h && fAbs * Math.tan(Math.toRadians(this.i)) > fAbs2) {
                        float f2 = this.b;
                        if (x - f2 > 0.0f) {
                            f = f2 + this.h;
                        } else {
                            f = f2 - this.h;
                        }
                        this.a = f;
                        this.c = y;
                        zOnTouchEvent = super.onTouchEvent(ev);
                    } else {
                        zOnTouchEvent = super.onTouchEvent(ev);
                    }
                }
            }
        } else {
            this.a = ev.getX();
            this.b = ev.getX();
            this.c = ev.getY();
            this.d = ev.getY();
            this.f = ev.getPointerId(0);
            zOnTouchEvent = super.onTouchEvent(ev);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v2.v.LiveGiftViewPager", "com_bytedance_android_livesdk_gift_platform_business_dialog_v2_view_LiveGiftViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveGiftViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = -1;
        this.f = -1;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.g = viewConfiguration;
        this.h = viewConfiguration.getScaledPagingTouchSlop();
        this.i = -1.0d;
        this.i = ((Number) C1646450sq0.LJJJLIIL.getValue(null, C1646450sq0.LIZ[52])).doubleValue();
    }
}
