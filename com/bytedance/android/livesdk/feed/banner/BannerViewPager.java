package com.bytedance.android.livesdk.feed.banner;

import X.C0XNL;
import X.InterfaceC281890AuW;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.live.uikit.rtl.RtlViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes52.dex */
public class BannerViewPager extends RtlViewPager {
    public static final /* synthetic */ int f = 0;
    public boolean c;
    public Boolean d;
    public MotionEvent e;

    private InterfaceC281890AuW getParentViewPager() {
        ViewParent parent = this;
        while (parent != null && !(parent instanceof InterfaceC281890AuW)) {
            parent = parent.getParent();
        }
        return (InterfaceC281890AuW) parent;
    }

    public final void LJIIJ() {
        Boolean bool;
        if (this.c) {
            return;
        }
        this.c = true;
        InterfaceC281890AuW parentViewPager = getParentViewPager();
        if (parentViewPager != null && (bool = this.d) != null) {
            bool.booleanValue();
            parentViewPager.LIZ();
            this.d = null;
        }
    }

    public final void LJIIIZ() {
        if (getChildCount() <= 1 || !this.c) {
            return;
        }
        this.c = false;
        InterfaceC281890AuW parentViewPager = getParentViewPager();
        if (parentViewPager != null) {
            if (this.d == null) {
                this.d = Boolean.valueOf(parentViewPager.LIZIZ());
            }
            parentViewPager.LIZ();
        }
    }

    @Override // com.bytedance.android.live.uikit.rtl.RtlViewPager, androidx.viewpager.widget.ViewPager
    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        super.setOnPageChangeListener(onPageChangeListener);
    }

    @Override // com.bytedance.android.live.uikit.rtl.RtlViewPager, androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.f.ban.BannerViewPager", "com_bytedance_android_livesdk_feed_banner_BannerViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (motionEvent.getAction() == 0) {
            LJIIIZ();
        } else if (motionEvent.getAction() == 2) {
            if (zOnInterceptTouchEvent) {
                LJIIIZ();
            }
        } else {
            LJIIJ();
        }
        this.e = motionEvent;
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.f.ban.BannerViewPager", "com_bytedance_android_livesdk_feed_banner_BannerViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public BannerViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
