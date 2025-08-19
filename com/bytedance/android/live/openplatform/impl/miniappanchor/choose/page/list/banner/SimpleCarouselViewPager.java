package com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.banner;

import X.C0XNL;
import X.C1AQ1;
import X.C2183281APz;
import X.RunnableC2183271APy;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.banner.SimpleCarouselViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class SimpleCarouselViewPager extends FrameLayout {
    public boolean a;
    public int b;
    public final RunnableC2183271APy c;
    public boolean d;
    public final ViewPager e;
    public final Map<ViewPager.OnPageChangeListener, C2183281APz> f;
    public C1AQ1 g;

    public final PagerAdapter getAdapter() {
        return this.g;
    }

    public final int getAutoCarouselInterval() {
        return this.b;
    }

    public final boolean getEnableAutoCarousel() {
        return this.a;
    }

    public final boolean getEnableInfiniteCarousel() {
        return this.d;
    }

    public final int getCount() {
        C1AQ1 c1aq1 = this.g;
        if (c1aq1 != null) {
            return c1aq1.a.getCount();
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        TimonTransmit.android_view_View_removeCallbacks(this, this.c);
    }

    public final void LIZ() {
        if (this.a && this.b > 0) {
            TimonTransmit.android_view_View_removeCallbacks(this, this.c);
            TimonTransmit.android_view_View_postDelayed(this, this.c, this.b);
        }
    }

    public final int getCurrentItem() {
        if (getCount() == 0) {
            return 0;
        }
        return this.e.getCurrentItem() % getCount();
    }

    public final void setAutoCarouselInterval(int i) {
        this.b = i;
    }

    public final void setEnableAutoCarousel(boolean z) {
        this.a = z;
    }

    public final void setEnableInfiniteCarousel(boolean z) {
        this.d = z;
    }

    public final void setCurrentItem(int i) throws Resources.NotFoundException {
        if (i >= 0 && i < getCount()) {
            this.e.setCurrentItem(this.e.getCurrentItem() + (i - getCurrentItem()));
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.cho1.pag.lis.ban.SimpleCarouselViewPager", "com_bytedance_android_live_openplatform_impl_miniappanchor_choose_page_list_banner_SimpleCarouselViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAdapter(PagerAdapter pagerAdapter) throws Resources.NotFoundException {
        C1AQ1 c1aq1;
        if (pagerAdapter != null) {
            c1aq1 = new C1AQ1(this, pagerAdapter);
        } else {
            c1aq1 = null;
        }
        this.g = c1aq1;
        this.e.setAdapter(c1aq1);
        if (this.d && getCount() > 0) {
            this.e.setCurrentItem(1073741823 - (1073741823 % getCount()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1APy] */
    public SimpleCarouselViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 3000;
        this.c = new Runnable() { // from class: X.1APy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                if (this.a.getCount() <= 0) {
                    return;
                }
                if (this.a.getEnableInfiniteCarousel()) {
                    this.a.e.setCurrentItem(this.a.e.getCurrentItem() + 1, true);
                } else {
                    int currentItem = this.a.getCurrentItem() + 1;
                    if (currentItem == this.a.getCount()) {
                        return;
                    }
                    SimpleCarouselViewPager simpleCarouselViewPager = this.a;
                    if (currentItem >= 0 && currentItem < simpleCarouselViewPager.getCount()) {
                        simpleCarouselViewPager.e.setCurrentItem(simpleCarouselViewPager.e.getCurrentItem() + (currentItem - simpleCarouselViewPager.getCurrentItem()), true);
                    } else {
                        simpleCarouselViewPager.getClass();
                    }
                }
                this.a.LIZ();
            }
        };
        this.f = new LinkedHashMap();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04014c, R.attr.__res_0x7f040584, R.attr.__res_0x7f040586});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                this.a = typedArrayObtainStyledAttributes.getBoolean(1, false);
                this.b = typedArrayObtainStyledAttributes.getInt(0, 3000);
                this.d = typedArrayObtainStyledAttributes.getBoolean(2, false);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        ViewPager viewPager = new ViewPager(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewPager, new FrameLayout.LayoutParams(-1, -1));
        this.e = viewPager;
        addView(viewPager);
    }
}
