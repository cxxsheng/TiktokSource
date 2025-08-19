package com.bytedance.android.horizon.view;

import X.C0XNL;
import X.C1661040tDX;
import X.C1664120tIV;
import X.InterfaceC1660710tD0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.horizon.ui.IHorizonPagerInterceptor;
import com.bytedance.android.horizon.ui.ScrollInterceptor;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonViewPager extends C1661040tDX {
    public IHorizonPagerInterceptor C3;
    public boolean G3;
    public boolean H3;
    public InterfaceC1660710tD0 P3;
    public boolean V2;
    public boolean o3;

    public final void setDisableScrollOfKotlin(boolean z) {
        setDisableScroll(z);
    }

    public final void setDisableTouch(boolean z) {
        this.H3 = z;
    }

    public final void setHorizonPagerInterceptor(IHorizonPagerInterceptor iHorizonPagerInterceptor) {
        this.C3 = iHorizonPagerInterceptor;
    }

    public final void setScrollInterceptorOfKotlin(ScrollInterceptor scrollInterceptor) {
        setScrollInterceptor(scrollInterceptor);
    }

    @Override // X.C1661040tDX, com.bytedance.android.horizon.view.HandyViewPager, android.view.View
    public final boolean canScrollHorizontally(int i) {
        IHorizonPagerInterceptor iHorizonPagerInterceptor;
        if (this.u2) {
            return false;
        }
        ScrollInterceptor scrollInterceptor = getScrollInterceptor();
        if (scrollInterceptor != null && scrollInterceptor.forbidScrollHorizontally()) {
            return false;
        }
        if (i > 0) {
            IHorizonPagerInterceptor iHorizonPagerInterceptor2 = this.C3;
            if (iHorizonPagerInterceptor2 != null && iHorizonPagerInterceptor2.interceptInLastPage()) {
                return false;
            }
        } else if (i < 0 && (iHorizonPagerInterceptor = this.C3) != null && iHorizonPagerInterceptor.interceptInFirstPage()) {
            return false;
        }
        return super.canScrollHorizontally(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        if (this.H3) {
            return false;
        }
        InterfaceC1660710tD0 interfaceC1660710tD0 = this.P3;
        if (interfaceC1660710tD0 != null && interfaceC1660710tD0.onTouchEvent(motionEvent)) {
            return true;
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HorizonViewPager dispatchTouchEvent() ");
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" result:");
        sb.append(zDispatchTouchEvent);
        StringBuilderCache.release(sb);
        return zDispatchTouchEvent;
    }

    @Override // X.C1661040tDX, com.bytedance.android.horizon.view.HandyViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ScrollInterceptor scrollInterceptor;
        if (motionEvent != null) {
            motionEvent.getAction();
        }
        boolean zOnTouchEvent = false;
        if (this.G3 && motionEvent != null && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            ScrollInterceptor scrollInterceptor2 = getScrollInterceptor();
            if (scrollInterceptor2 != null) {
                scrollInterceptor2.onInterceptLastSlideLeft();
            }
            this.G3 = false;
        }
        if (getInterceptSlideRight() && motionEvent != null && ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (scrollInterceptor = getScrollInterceptor()) != null)) {
            scrollInterceptor.onInterceptSlideRight();
        }
        if (getInterceptSlideLeft() && motionEvent != null) {
            if (motionEvent.getAction() == 1) {
                ScrollInterceptor scrollInterceptor3 = getScrollInterceptor();
                if (scrollInterceptor3 != null) {
                    scrollInterceptor3.onInterceptSlideLeft();
                }
            } else {
                motionEvent.getAction();
            }
        }
        if (!getInterceptSlideLeft() && !getInterceptSlideRight()) {
            try {
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.hor.v.HorizonViewPager", "com_bytedance_android_horizon_view_HorizonViewPager__onTouchEvent$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                C1664120tIV.LIZIZ.LIZIZ("HorizonViewPager", th.getMessage());
            }
        } else {
            if (motionEvent != null) {
                motionEvent.getAction();
            }
            zOnTouchEvent = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.hor.v.HorizonViewPager", "com_bytedance_android_horizon_view_HorizonViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ff  */
    @Override // X.C1661040tDX, com.bytedance.android.horizon.view.HandyViewPager, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 603
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.horizon.view.HorizonViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizonViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
