package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.07K7, reason: invalid class name */
/* loaded from: classes34.dex */
public class C07K7 extends LinearLayout implements ViewPager.OnPageChangeListener, ViewPager.OnAdapterChangeListener {
    public C1831406zd[] a;
    public ViewPager b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public C07K8 h;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
    }

    public int getCount() {
        PagerAdapter adapter;
        ViewPager viewPager = this.b;
        if (viewPager == null || (adapter = viewPager.getAdapter()) == null) {
            return 0;
        }
        if (adapter instanceof C1ASG) {
            return ((C1ASG) adapter).a.getCount();
        }
        return adapter.getCount();
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        super.setOrientation(i);
        if (i == 0) {
            setGravity(16);
        } else {
            setGravity(1);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.v.MusicUIPackViewPagerIndicatorLayout", "com_ss_android_ugc_aweme_music_uipack_view_MusicUIPackViewPagerIndicatorLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setUpViewPager(ViewPager viewPager) {
        if (viewPager != null) {
            if (this.b != null) {
                viewPager.removeOnPageChangeListener(this);
                viewPager.removeOnAdapterChangeListener(this);
            }
            this.b = viewPager;
            PagerAdapter adapter = viewPager.getAdapter();
            viewPager.addOnPageChangeListener(this);
            viewPager.addOnAdapterChangeListener(this);
            if (adapter == null) {
                return;
            }
            DataSetObserver dataSetObserver = this.h;
            if (dataSetObserver != null) {
                adapter.unregisterDataSetObserver(dataSetObserver);
            }
            C07K8 c07k8 = new C07K8(this, this, adapter);
            this.h = c07k8;
            adapter.registerDataSetObserver(c07k8);
            setUpViews(adapter);
            return;
        }
        throw new NullPointerException("viewPager == null.");
    }

    public void setUpViews(PagerAdapter pagerAdapter) {
        int count;
        if (pagerAdapter instanceof C1ASG) {
            count = ((C1ASG) pagerAdapter).a.getCount();
        } else {
            count = pagerAdapter.getCount();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        this.a = new C1831406zd[count];
        int i = this.f / 2;
        for (int i2 = 0; i2 < count; i2++) {
            C1831406zd c1831406zd = new C1831406zd(getContext());
            c1831406zd.setSolidColor(this.d);
            c1831406zd.setStrokeColor(this.e);
            int i3 = this.c;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, i3);
            if (getOrientation() == 1) {
                layoutParams.setMargins(0, i, 0, i);
            } else {
                layoutParams.setMargins(i, 0, i, 0);
            }
            addView(c1831406zd, layoutParams);
            this.a[i2] = c1831406zd;
        }
    }

    public C07K7(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnAdapterChangeListener
    public final void onAdapterChanged(ViewPager viewPager, PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
        C07K8 c07k8;
        if (pagerAdapter != null && (c07k8 = this.h) != null) {
            pagerAdapter.unregisterDataSetObserver(c07k8);
        }
        if (pagerAdapter2 != null) {
            C07K8 c07k82 = new C07K8(this, this, pagerAdapter2);
            this.h = c07k82;
            pagerAdapter2.registerDataSetObserver(c07k82);
        }
    }

    public C07K7(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.a = new C1831406zd[0];
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040583, R.attr.__res_0x7f040704, R.attr.__res_0x7f040705, R.attr.__res_0x7f040706, R.attr.__res_0x7f040707, R.attr.__res_0x7f040708}, 0, 0);
        this.d = typedArrayObtainStyledAttributes.getColor(1, -1);
        this.e = typedArrayObtainStyledAttributes.getColor(3, -1);
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, (int) UIUtils.dip2Px(context, 4.0f));
        typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        float f = 0.5f;
        float f2 = typedArrayObtainStyledAttributes.getFloat(5, 0.5f);
        if (f2 > 0.0f && f2 <= 1.0f) {
            f = f2;
        }
        this.g = (int) (f * 255.0f);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, (int) UIUtils.dip2Px(context, 4.0f));
        typedArrayObtainStyledAttributes.recycle();
        if (getOrientation() == 0) {
            setGravity(16);
        } else {
            setGravity(1);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        ViewPager viewPager;
        int count = getCount();
        if (count == 0) {
            return;
        }
        if (count != this.a.length && (viewPager = this.b) != null) {
            setUpViews(viewPager.getAdapter());
        }
        int i3 = i % count;
        C1831406zd c1831406zd = this.a[i3];
        c1831406zd.setStrokeAlpha(0);
        c1831406zd.setFillAlpha((int) (((Math.sin(((1.0f - f) * 3.141592653589793d) / 2.0d) * 255.0d) / 2.0d) + this.g));
        int i4 = (i3 + 1) % count;
        C1831406zd c1831406zd2 = this.a[i4];
        c1831406zd2.setStrokeAlpha(0);
        c1831406zd2.setFillAlpha((int) (((Math.sin((f * 3.141592653589793d) / 2.0d) * 255.0d) / 2.0d) + this.g));
        for (int i5 = 0; i5 < count; i5++) {
            if (i5 != i3 && i5 != i4) {
                C1831406zd c1831406zd3 = this.a[i5];
                c1831406zd3.setStrokeAlpha(0);
                c1831406zd3.setFillAlpha(this.g);
            }
        }
    }
}
