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
import dmt.viewpager.DmtRtlViewPager;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.07K9, reason: invalid class name */
/* loaded from: classes34.dex */
public class C07K9 extends LinearLayout implements ViewPager.OnPageChangeListener, ViewPager.OnAdapterChangeListener, C07KB {
    public C1831506ze[] a;
    public ViewPager b;
    public DmtRtlViewPager c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public C07KA i;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
    }

    public int getCount() {
        PagerAdapter adapter;
        ViewPager viewPager = this.b;
        if (viewPager != null) {
            PagerAdapter adapter2 = viewPager.getAdapter();
            if (adapter2 == null) {
                return 0;
            }
            if (adapter2 instanceof C1ASF) {
                return ((C1ASF) adapter2).a.getCount();
            }
            return adapter2.getCount();
        }
        DmtRtlViewPager dmtRtlViewPager = this.c;
        if (dmtRtlViewPager == null || (adapter = dmtRtlViewPager.getAdapter()) == null) {
            return 0;
        }
        if (adapter instanceof C1ASF) {
            return ((C1ASF) adapter).a.getCount();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.ViewPagerIndicatorLayout", "com_ss_android_ugc_aweme_shortvideo_ui_ViewPagerIndicatorLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
            DataSetObserver dataSetObserver = this.i;
            if (dataSetObserver != null) {
                adapter.unregisterDataSetObserver(dataSetObserver);
            }
            C07KA c07ka = new C07KA(this, this, adapter);
            this.i = c07ka;
            adapter.registerDataSetObserver(c07ka);
            setUpViews(adapter);
            return;
        }
        throw new NullPointerException("viewPager == null.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpViews(PagerAdapter pagerAdapter) {
        int count;
        if (pagerAdapter instanceof C1ASF) {
            count = ((C1ASF) pagerAdapter).a.getCount();
        } else {
            count = pagerAdapter.getCount();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        this.a = new C1831506ze[count];
        int i = this.g / 2;
        for (int i2 = 0; i2 < count; i2++) {
            C1831506ze c1831506ze = new C1831506ze(getContext());
            c1831506ze.setSolidColor(this.e);
            c1831506ze.setStrokeColor(this.f);
            int i3 = this.d;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, i3);
            if (getOrientation() == 1) {
                layoutParams.setMargins(0, i, 0, i);
            } else {
                layoutParams.setMargins(i, 0, i, 0);
            }
            addView(c1831506ze, layoutParams);
            this.a[i2] = c1831506ze;
        }
    }

    public void setUpViewPager(DmtRtlViewPager dmtRtlViewPager) {
        if (dmtRtlViewPager != null) {
            if (this.c != null) {
                dmtRtlViewPager.LJJIJLIJ(this);
                List<C07KB> list = dmtRtlViewPager.x2;
                if (list != null) {
                    ((ArrayList) list).remove(this);
                }
            }
            this.c = dmtRtlViewPager;
            PagerAdapter adapter = dmtRtlViewPager.getAdapter();
            dmtRtlViewPager.LIZJ(this);
            if (dmtRtlViewPager.x2 == null) {
                dmtRtlViewPager.x2 = new ArrayList();
            }
            ((ArrayList) dmtRtlViewPager.x2).add(this);
            if (adapter == null) {
                return;
            }
            DataSetObserver dataSetObserver = this.i;
            if (dataSetObserver != null) {
                adapter.unregisterDataSetObserver(dataSetObserver);
            }
            C07KA c07ka = new C07KA(this, this, adapter);
            this.i = c07ka;
            adapter.registerDataSetObserver(c07ka);
            setUpViews(adapter);
            return;
        }
        throw new NullPointerException("viewPager == null.");
    }

    public C07K9(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // X.C07KB
    public final void LIZ(PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
        C07KA c07ka;
        if (pagerAdapter != null && (c07ka = this.i) != null) {
            pagerAdapter.unregisterDataSetObserver(c07ka);
        }
        if (pagerAdapter2 != null) {
            C07KA c07ka2 = new C07KA(this, this, pagerAdapter2);
            this.i = c07ka2;
            pagerAdapter2.registerDataSetObserver(c07ka2);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnAdapterChangeListener
    public final void onAdapterChanged(ViewPager viewPager, PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
        C07KA c07ka;
        if (pagerAdapter != null && (c07ka = this.i) != null) {
            pagerAdapter.unregisterDataSetObserver(c07ka);
        }
        if (pagerAdapter2 != null) {
            C07KA c07ka2 = new C07KA(this, this, pagerAdapter2);
            this.i = c07ka2;
            pagerAdapter2.registerDataSetObserver(c07ka2);
        }
    }

    public C07K9(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.a = new C1831506ze[0];
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040583, R.attr.__res_0x7f040704, R.attr.__res_0x7f040705, R.attr.__res_0x7f040706, R.attr.__res_0x7f040707, R.attr.__res_0x7f040708}, 0, 0);
        this.e = typedArrayObtainStyledAttributes.getColor(1, -1);
        this.f = typedArrayObtainStyledAttributes.getColor(3, -1);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, (int) UIUtils.dip2Px(context, 4.0f));
        typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        float f = 0.5f;
        float f2 = typedArrayObtainStyledAttributes.getFloat(5, 0.5f);
        if (f2 > 0.0f && f2 <= 1.0f) {
            f = f2;
        }
        this.h = (int) (f * 255.0f);
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, (int) UIUtils.dip2Px(context, 4.0f));
        typedArrayObtainStyledAttributes.recycle();
        if (getOrientation() == 0) {
            setGravity(16);
        } else {
            setGravity(1);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        int count = getCount();
        if (count == 0) {
            return;
        }
        if (count != this.a.length) {
            ViewPager viewPager = this.b;
            if (viewPager != null) {
                setUpViews(viewPager.getAdapter());
            }
            DmtRtlViewPager dmtRtlViewPager = this.c;
            if (dmtRtlViewPager != null) {
                setUpViews(dmtRtlViewPager.getAdapter());
            }
        }
        int i3 = i % count;
        C1831506ze c1831506ze = this.a[i3];
        c1831506ze.setStrokeAlpha(0);
        c1831506ze.setFillAlpha((int) (((Math.sin(((1.0f - f) * 3.141592653589793d) / 2.0d) * 255.0d) / 2.0d) + this.h));
        int i4 = (i3 + 1) % count;
        C1831506ze c1831506ze2 = this.a[i4];
        c1831506ze2.setStrokeAlpha(0);
        c1831506ze2.setFillAlpha((int) (((Math.sin((f * 3.141592653589793d) / 2.0d) * 255.0d) / 2.0d) + this.h));
        for (int i5 = 0; i5 < count; i5++) {
            if (i5 != i3 && i5 != i4) {
                C1831506ze c1831506ze3 = this.a[i5];
                c1831506ze3.setStrokeAlpha(0);
                c1831506ze3.setFillAlpha(this.h);
            }
        }
    }
}
