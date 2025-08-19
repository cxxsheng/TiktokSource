package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ASZ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ASZ extends C1ASX {
    public boolean i;
    public InterfaceC2183821ASb j;
    public boolean k;

    public final boolean getMForceCanScroll() {
        return this.k;
    }

    public final boolean getMPagerChangeAnimation() {
        return this.i;
    }

    public final InterfaceC2183821ASb getMTouchHandler() {
        return this.j;
    }

    @Override // android.view.View
    public final boolean performClick() {
        return super.performClick();
    }

    public final void setMForceCanScroll(boolean z) {
        this.k = z;
    }

    public final void setMPagerChangeAnimation(boolean z) {
        this.i = z;
    }

    public final void setMTouchHandler(InterfaceC2183821ASb interfaceC2183821ASb) {
        this.j = interfaceC2183821ASb;
    }

    @Override // X.C1ASX, androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.k) {
            return true;
        }
        return super.canScrollHorizontally(i);
    }

    public C1ASZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        this.i = true;
        setOverScrollMode(2);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (getMAllowHorizontalGesture()) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } else {
            zOnInterceptTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.vie4.CustomViewPagerNG", "com_bytedance_ies_xelement_viewpager_viewpager_CustomViewPagerNG_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i) throws Resources.NotFoundException {
        PagerAdapter adapter = super.getAdapter();
        if (adapter != null && this.g) {
            i = (adapter.getCount() - i) - 1;
        }
        super.setCurrentItem(i, this.i);
    }

    @Override // X.C1ASX, androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        Integer numValueOf;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getActionMasked())) != null && numValueOf.intValue() == 1) {
            super.performClick();
        }
        if (getMAllowHorizontalGesture()) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
            InterfaceC2183821ASb interfaceC2183821ASb = this.j;
            if (interfaceC2183821ASb != null) {
                interfaceC2183821ASb.onTouch(motionEvent);
            }
        } else {
            InterfaceC2183831ASc mInterceptTouchEventListener = getMInterceptTouchEventListener();
            if (mInterceptTouchEventListener != null) {
                mInterceptTouchEventListener.LIZ(false);
            }
            zOnTouchEvent = false;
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
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.vie4.vie4.CustomViewPagerNG", "com_bytedance_ies_xelement_viewpager_viewpager_CustomViewPagerNG_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void setCurrentItem(int i, boolean z) throws Resources.NotFoundException {
        PagerAdapter adapter = super.getAdapter();
        if (adapter != null && this.g) {
            i = (adapter.getCount() - i) - 1;
        }
        super.setCurrentItem(i, z);
    }
}
