package com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.banner;

import X.C0XNL;
import X.C1AQC;
import Y.ACListenerS3S0201000_4;
import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.banner.SimpleCarouselIndicator;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.banner.SimpleCarouselViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class SimpleCarouselIndicator extends LinearLayout {
    public final ArrayList<View> a;
    public float b;
    public float c;
    public int d;
    public int e;
    public float f;
    public boolean g;
    public int h;
    public float i;
    public C1AQC j;

    public final boolean getDotsClickable() {
        return this.g;
    }

    public final int getDotsColor() {
        return this.d;
    }

    public final float getDotsCornerRadius() {
        return this.f;
    }

    public final float getDotsSize() {
        return this.b;
    }

    public final float getDotsSpacing() {
        return this.c;
    }

    public final int getDotsStrokeColor() {
        return this.h;
    }

    public final float getDotsStrokeWidth() {
        return this.i;
    }

    public final int getSelectedDotColor() {
        return this.e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LIZIZ();
    }

    public final void LIZIZ() {
        if (this.j == null) {
            return;
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1AQD
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v2, types: [X.1AQF, java.lang.Object] */
            @Override // java.lang.Runnable
            public final void run() {
                C1AQC c1aqc = this.a.j;
                if (c1aqc != null && c1aqc.getCount() == 1) {
                    return;
                }
                SimpleCarouselIndicator simpleCarouselIndicator = this.a;
                C1AQC c1aqc2 = simpleCarouselIndicator.j;
                if (c1aqc2 != null) {
                    if (simpleCarouselIndicator.a.size() < c1aqc2.getCount()) {
                        simpleCarouselIndicator.LIZ(c1aqc2.getCount() - simpleCarouselIndicator.a.size());
                    } else if (simpleCarouselIndicator.a.size() > c1aqc2.getCount()) {
                        int size = simpleCarouselIndicator.a.size() - c1aqc2.getCount();
                        for (int i = 0; i < size; i++) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(simpleCarouselIndicator, simpleCarouselIndicator.getChildCount() - 1);
                            simpleCarouselIndicator.a.remove(r1.size() - 1);
                        }
                    }
                }
                this.a.LIZJ();
                this.a.LIZLLL();
                C1AQC c1aqc3 = this.a.j;
                if (c1aqc3 != null && c1aqc3.getCount() > 0) {
                    C1AQF c1aqf = c1aqc3.LIZ;
                    if (c1aqf != null) {
                        SimpleCarouselViewPager simpleCarouselViewPager = c1aqc3.LIZIZ;
                        simpleCarouselViewPager.getClass();
                        C2183281APz c2183281APz = (C2183281APz) ((LinkedHashMap) simpleCarouselViewPager.f).get(c1aqf);
                        if (c2183281APz != null) {
                            simpleCarouselViewPager.e.removeOnPageChangeListener(c2183281APz);
                            simpleCarouselViewPager.f.remove(c1aqf);
                        }
                    }
                    final SimpleCarouselIndicator simpleCarouselIndicator2 = c1aqc3.LIZJ;
                    ?? r3 = new ViewPager.OnPageChangeListener() { // from class: X.1AQF
                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageScrollStateChanged(int i2) {
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageScrolled(int i2, float f, int i3) {
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageSelected(int i2) {
                            simpleCarouselIndicator2.LIZJ();
                        }
                    };
                    c1aqc3.LIZ = r3;
                    SimpleCarouselViewPager simpleCarouselViewPager2 = c1aqc3.LIZIZ;
                    simpleCarouselViewPager2.getClass();
                    ViewPager.OnPageChangeListener onPageChangeListener = new ViewPager.OnPageChangeListener(simpleCarouselViewPager2, r3) { // from class: X.1APz
                        public final ViewPager.OnPageChangeListener a;
                        public final /* synthetic */ SimpleCarouselViewPager b;

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageSelected(int i2) {
                            this.a.onPageSelected(i2 % this.b.getCount());
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageScrollStateChanged(int i2) {
                            if (i2 != 0) {
                                if (i2 == 1) {
                                    SimpleCarouselViewPager simpleCarouselViewPager3 = this.b;
                                    TimonTransmit.android_view_View_removeCallbacks(simpleCarouselViewPager3, simpleCarouselViewPager3.c);
                                }
                            } else {
                                this.b.LIZ();
                            }
                            this.a.onPageScrollStateChanged(i2);
                        }

                        {
                            Intrinsics.checkNotNullParameter(r3, "realListener");
                            this.a = r3;
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageScrolled(int i2, float f, int i3) {
                            this.a.onPageScrolled(i2 % this.b.getCount(), f, i3);
                        }
                    };
                    simpleCarouselViewPager2.e.addOnPageChangeListener(onPageChangeListener);
                    simpleCarouselViewPager2.f.put(r3, onPageChangeListener);
                }
            }
        });
    }

    public final void LIZLLL() {
        C1AQC c1aqc = this.j;
        if (c1aqc == null) {
            return;
        }
        int currentItem = c1aqc.LIZIZ.getCurrentItem();
        for (int i = 0; i < currentItem; i++) {
            View view = this.a.get(i);
            Intrinsics.checkNotNullExpressionValue(view, "get(...)");
            View view2 = view;
            int i2 = (int) this.b;
            Intrinsics.checkNotNullParameter(view2, "<this>");
            view2.getLayoutParams().width = i2;
            view2.requestLayout();
        }
    }

    public final void LIZJ() {
        GradientDrawable gradientDrawable;
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            View view = this.a.get(i);
            Intrinsics.checkNotNullExpressionValue(view, "get(...)");
            View view2 = view;
            Drawable background = view2.getBackground();
            if (background instanceof GradientDrawable) {
                gradientDrawable = (GradientDrawable) background;
                if (gradientDrawable != null) {
                    C1AQC c1aqc = this.j;
                    if (c1aqc != null && i == c1aqc.LIZIZ.getCurrentItem()) {
                        gradientDrawable.setColor(this.e);
                    } else {
                        gradientDrawable.setColor(this.d);
                    }
                    gradientDrawable.setCornerRadius(this.f);
                }
            } else {
                gradientDrawable = null;
            }
            float f = this.i;
            if (f > 0.0f && gradientDrawable != null) {
                gradientDrawable.setStroke((int) f, this.h);
            }
            view2.setBackground(gradientDrawable);
            view2.invalidate();
        }
    }

    public final void setDotsClickable(boolean z) {
        this.g = z;
    }

    public final void setDotsColor(int i) {
        if (this.d != i) {
            this.d = i;
            LIZJ();
        }
    }

    public final void setDotsCornerRadius(float f) {
        if (this.f != f) {
            this.f = f;
            LIZJ();
        }
    }

    public final void setDotsSize(float f) {
        if (this.b != f) {
            this.b = f;
            LIZLLL();
        }
    }

    public final void setDotsStrokeColor(int i) {
        if (this.h != i) {
            this.h = i;
            LIZJ();
        }
    }

    public final void setDotsStrokeWidth(float f) {
        if (this.i != f) {
            this.i = f;
            LIZJ();
        }
    }

    public final void setSelectedDotColor(int i) {
        if (this.e != i) {
            this.e = i;
            LIZJ();
        }
    }

    public final void setViewPager(SimpleCarouselViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        PagerAdapter adapter = viewPager.getAdapter();
        if (adapter == null) {
            return;
        }
        adapter.registerDataSetObserver(new DataSetObserver() { // from class: X.1AQE
            @Override // android.database.DataSetObserver
            public final void onChanged() {
                this.LIZ.LIZIZ();
            }
        });
        this.j = new C1AQC(viewPager, this);
        LIZIZ();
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.cho1.pag.lis.ban.SimpleCarouselIndicator", "com_bytedance_android_live_openplatform_impl_miniappanchor_choose_page_list_banner_SimpleCarouselIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(int i) {
        int i2;
        int i3;
        for (int i4 = 0; i4 < i; i4++) {
            C1AQC c1aqc = this.j;
            if (c1aqc != null) {
                View imageView = new ImageView(getContext());
                int i5 = (int) this.b;
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i5, i5);
                int i6 = (int) this.c;
                layoutParams.setMargins(i6, 0, i6, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(this.f);
                if (isInEditMode()) {
                    if (i4 == 0) {
                        i3 = this.e;
                    } else {
                        i3 = this.d;
                    }
                    gradientDrawable.setColor(i3);
                } else {
                    if (i4 == c1aqc.LIZIZ.getCurrentItem()) {
                        i2 = this.e;
                    } else {
                        i2 = this.d;
                    }
                    gradientDrawable.setColor(i2);
                }
                float f = this.i;
                if (f > 0.0f) {
                    gradientDrawable.setStroke((int) f, this.h);
                }
                imageView.setBackground(gradientDrawable);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS3S0201000_4(i4, this, c1aqc, 4));
                this.a.add(imageView);
                addView(imageView);
            }
        }
    }

    public final void setDotsSpacing(float f) {
        FrameLayout.LayoutParams layoutParams;
        if (this.c != f) {
            this.c = f;
            C1AQC c1aqc = this.j;
            if (c1aqc != null) {
                int currentItem = c1aqc.LIZIZ.getCurrentItem();
                for (int i = 0; i < currentItem; i++) {
                    View view = this.a.get(i);
                    Intrinsics.checkNotNullExpressionValue(view, "get(...)");
                    View view2 = view;
                    int i2 = (int) this.c;
                    Intrinsics.checkNotNullParameter(view2, "<this>");
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.leftMargin = i2;
                        layoutParams.rightMargin = i2;
                        view2.requestLayout();
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleCarouselIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
        this.b = UtilityKotlinExtentionsKt.LJIIIZ(6);
        this.c = UtilityKotlinExtentionsKt.LJIIIZ(3);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#56FFFFFF");
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BFFFFFFF");
        this.f = this.b / 2;
        this.g = true;
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0F161823");
        this.i = UtilityKotlinExtentionsKt.LJIIIZ(0.5f);
        setOrientation(0);
        if (isInEditMode()) {
            LIZ(5);
            LIZIZ();
        }
    }
}
