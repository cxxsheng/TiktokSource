package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.base.LLog;
import defpackage.v2;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ASX, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1ASX extends ViewPager {
    public boolean a;
    public InterfaceC2183831ASc b;
    public float c;
    public float d;
    public int e;
    public final Class<?> f;
    public boolean g;
    public final HashMap<ViewPager.OnPageChangeListener, C2183811ASa> h;

    public final int getMActivePointerId() {
        return this.e;
    }

    public final boolean getMAllowHorizontalGesture() {
        return this.a;
    }

    public final InterfaceC2183831ASc getMInterceptTouchEventListener() {
        return this.b;
    }

    public final float getMLastMotionX() {
        return this.c;
    }

    public final float getMLastMotionY() {
        return this.d;
    }

    public final Class<?> getSuperclass() {
        return this.f;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public PagerAdapter getAdapter() {
        C1ASH c1ash = (C1ASH) super.getAdapter();
        if (c1ash != null) {
            return c1ash.a;
        }
        return null;
    }

    public final C1ASH getReversingAdapter() {
        PagerAdapter adapter = super.getAdapter();
        if (adapter instanceof C1ASH) {
            return (C1ASH) adapter;
        }
        return null;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public int getCurrentItem() {
        int currentItem = super.getCurrentItem();
        if (super.getAdapter() != null && this.g) {
            return (r1.getCount() - currentItem) - 1;
        }
        return currentItem;
    }

    public final Field getIsUnableToDrag() throws NoSuchFieldException {
        Field declaredField = null;
        try {
            Class<?> cls = this.f;
            if (cls != null) {
                declaredField = cls.getDeclaredField("mIsUnableToDrag");
                return declaredField;
            }
        } catch (NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.vie4.BaseCustomViewPager", "getIsUnableToDrag", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            LLog.e("Foldview#BaseViewPagerImpl", "no such field mIsUnableToDrag");
        }
        return declaredField;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws SecurityException {
        Method declaredMethod;
        super.onAttachedToWindow();
        try {
            Class<?> cls = this.f;
            if (cls != null && (declaredMethod = cls.getDeclaredMethod("populate", new Class[0])) != null) {
                declaredMethod.setAccessible(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, this, new Object[0]);
            }
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.vie4.BaseCustomViewPager", "oatt1twi", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            LLog.e("Foldview#BaseViewPagerImpl", "populate failed");
        }
    }

    public final void setMActivePointerId(int i) {
        this.e = i;
    }

    public final void setMAllowHorizontalGesture(boolean z) {
        this.a = z;
    }

    public final void setMInterceptTouchEventListener(InterfaceC2183831ASc interfaceC2183831ASc) {
        this.b = interfaceC2183831ASc;
    }

    public final void setMLastMotionX(float f) {
        this.c = f;
    }

    public final void setMLastMotionY(float f) {
        this.d = f;
    }

    public final void setRTL(boolean z) {
        this.g = z;
    }

    public final void setRTLMode(boolean z) {
        this.g = z;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean canScrollHorizontally(int i) {
        if (!this.a) {
            return false;
        }
        return super.canScrollHorizontally(i);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setAdapter(PagerAdapter pagerAdapter) throws Resources.NotFoundException {
        if (pagerAdapter != null) {
            pagerAdapter = new C1ASH(pagerAdapter);
        }
        super.setAdapter(pagerAdapter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.ViewPager
    public final void addOnPageChangeListener(final ViewPager.OnPageChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        final PagerAdapter adapter = super.getAdapter();
        ViewPager.OnPageChangeListener onPageChangeListener = new ViewPager.OnPageChangeListener(listener, this, adapter) { // from class: X.1ASa
            public final ViewPager.OnPageChangeListener a;
            public final C1ASX b;
            public final PagerAdapter c;

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                this.a.onPageScrollStateChanged(i);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                PagerAdapter pagerAdapter = this.c;
                if (this.b.g && pagerAdapter != null) {
                    i = (pagerAdapter.getCount() - i) - 1;
                }
                this.a.onPageSelected(i);
            }

            {
                Intrinsics.checkNotNullParameter(listener, "mListener");
                Intrinsics.checkNotNullParameter(this, "mViewPager");
                this.a = listener;
                this.b = this;
                this.c = adapter;
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                int width = this.b.getWidth();
                PagerAdapter pagerAdapter = this.c;
                if (this.b.g && pagerAdapter != null) {
                    int count = pagerAdapter.getCount();
                    float f2 = width;
                    int pageWidth = ((int) ((1 - pagerAdapter.getPageWidth(i)) * f2)) + i2;
                    while (i < count && pageWidth > 0) {
                        i++;
                        pageWidth -= (int) (pagerAdapter.getPageWidth(i) * f2);
                    }
                    i = (count - i) - 1;
                    i2 = -pageWidth;
                    f = i2 / (f2 * pagerAdapter.getPageWidth(i));
                }
                try {
                    this.a.onPageScrolled(i, f, i2);
                } catch (NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.vie4.ReversingOnPageChangeListener", "opagscr3", "java/lang/NullPointerException", ProfileManager.VERSION);
                    LLog.e("ReversingOnPageChangeListener", e.toString());
                }
            }
        };
        this.h.put(listener, onPageChangeListener);
        super.addOnPageChangeListener(onPageChangeListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.vie4.BaseCustomViewPager", "dis2toe", "java/lang/Exception", ProfileManager.VERSION);
            LLog.e("Foldview#BaseViewPagerImpl", e.toString());
            return false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void removeOnPageChangeListener(ViewPager.OnPageChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C2183811ASa c2183811ASaRemove = this.h.remove(listener);
        if (c2183811ASaRemove != null) {
            super.removeOnPageChangeListener(c2183811ASaRemove);
        }
    }

    public C1ASX(Context context) {
        Class<? super Object> superclass;
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        this.a = true;
        this.e = -1;
        Class<? super Object> superclass2 = getClass().getSuperclass();
        if (superclass2 != null) {
            superclass = superclass2.getSuperclass();
        } else {
            superclass = null;
        }
        this.f = superclass;
        this.h = new HashMap<>();
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.vie4.BaseCustomViewPager", "com_bytedance_ies_xelement_viewpager_viewpager_BaseCustomViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final boolean canScroll(View childView, boolean z, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(childView, "childView");
        if (childView instanceof C1ASX) {
            if (super.canScroll(childView, z, i, i2, i3) && ((C1ASX) childView).a) {
                return true;
            }
            return false;
        }
        return super.canScroll(childView, z, i, i2, i3);
    }
}
