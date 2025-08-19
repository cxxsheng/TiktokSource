package com.bytedance.android.livesdk.feed;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.live.uikit.refresh.I18nSwipeRefreshLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class BannerSwipeRefreshLayout extends I18nSwipeRefreshLayout {
    public ViewPager E;
    public View F;
    public RecyclerView G;
    public int H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public float f6431J;
    public float K;
    public float L;
    public int M;

    @Override // com.bytedance.android.live.uikit.refresh.I18nSwipeRefreshLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.f.ban2", "com_bytedance_android_livesdk_feed_BannerSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.live.uikit.refresh.I18nSwipeRefreshLayout, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f;
        float f2;
        boolean zOnInterceptTouchEvent = false;
        try {
            if ((this.E != null && this.F != null) || this.G != null) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 2) {
                        if (!this.I) {
                            int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.M);
                            float x = MotionEventCompat.getX(motionEvent, iFindPointerIndex);
                            float fAbs = Math.abs(x - this.K);
                            float y = MotionEventCompat.getY(motionEvent, iFindPointerIndex);
                            float fAbs2 = Math.abs(y - this.L);
                            ViewPager viewPager = this.E;
                            if (viewPager != null && this.F != null) {
                                if ((x - this.K > 0.0f && viewPager.getCurrentItem() == 0) || fAbs <= this.H || fAbs * 0.5f <= fAbs2 || this.F.getBottom() <= y) {
                                    int i = this.H;
                                    if (fAbs2 >= i + 100) {
                                        float f3 = this.f6431J;
                                        if (x - f3 > 0.0f) {
                                            f2 = f3 + i;
                                        } else {
                                            f2 = f3 - i;
                                        }
                                        this.K = f2;
                                        this.L = y;
                                    }
                                } else {
                                    this.I = true;
                                }
                            } else {
                                RecyclerView recyclerView = this.G;
                                if (recyclerView != null) {
                                    if ((x - this.K > 0.0f && recyclerView.getScrollX() == 0) || fAbs <= this.H || fAbs * 0.5f <= fAbs2 || this.G.getBottom() <= y) {
                                        int i2 = this.H;
                                        if (fAbs2 >= i2 + 100) {
                                            float f4 = this.f6431J;
                                            if (x - f4 > 0.0f) {
                                                f = f4 + i2;
                                            } else {
                                                f = f4 - i2;
                                            }
                                            this.K = f;
                                            this.L = y;
                                        }
                                    } else {
                                        this.I = true;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    float x2 = motionEvent.getX();
                    this.f6431J = x2;
                    this.K = x2;
                    this.L = motionEvent.getY();
                    this.I = false;
                    this.M = MotionEventCompat.getPointerId(motionEvent, 0);
                }
                zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            } else {
                zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.f.ban2", "com_bytedance_android_livesdk_feed_BannerSwipeRefreshLayout__onInterceptTouchEvent$___twin___", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.f.ban2", "com_bytedance_android_livesdk_feed_BannerSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public BannerSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new ArrayList();
        this.H = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(context));
        this.I = false;
    }
}
