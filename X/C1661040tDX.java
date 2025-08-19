package X;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.horizon.ui.ScrollInterceptor;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tDX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1661040tDX extends HandyViewPager {
    public int C2;
    public int G2;
    public boolean H2;
    public boolean P2;
    public InterfaceC1660680tCx T1;
    public ScrollInterceptor T2;
    public InterfaceC1661070tDa V1;
    public float b2;
    public float g2;
    public boolean p2;
    public boolean u2;
    public float v2;
    public float x2;
    public int y2;

    public final int getActivePointerId() {
        return this.G2;
    }

    public final int getHorizonScrollState() {
        return this.y2;
    }

    public final boolean getInterceptSlideLeft() {
        return this.P2;
    }

    public final boolean getInterceptSlideRight() {
        return this.H2;
    }

    public final ScrollInterceptor getScrollInterceptor() {
        return this.T2;
    }

    public final InterfaceC1661070tDa getScrollListener() {
        return this.V1;
    }

    public final float getStartDragX() {
        return this.v2;
    }

    public final float getStartDragY() {
        return this.x2;
    }

    public final InterfaceC1660680tCx getSwipeOutListener() {
        return this.T1;
    }

    public final int getTouchSlop() {
        return this.C2;
    }

    public final void setActivePointerId(int i) {
        this.G2 = i;
    }

    public final void setDisableOutScroll(boolean z) {
        this.p2 = z;
    }

    public final void setDisableScroll(boolean z) {
        this.u2 = z;
    }

    public final void setHorizonScrollState(int i) {
        this.y2 = i;
    }

    public final void setInterceptSlideLeft(boolean z) {
        this.P2 = z;
    }

    public final void setInterceptSlideRight(boolean z) {
        this.H2 = z;
    }

    public final void setScrollInterceptor(ScrollInterceptor scrollInterceptor) {
        this.T2 = scrollInterceptor;
    }

    public final void setScrollListener(InterfaceC1661070tDa interfaceC1661070tDa) {
        this.V1 = interfaceC1661070tDa;
    }

    public final void setStartDragX(float f) {
        this.v2 = f;
    }

    public final void setStartDragY(float f) {
        this.x2 = f;
    }

    public final void setSwipeOutListener(InterfaceC1660680tCx interfaceC1660680tCx) {
        this.T1 = interfaceC1660680tCx;
    }

    public final void setTouchSlop(int i) {
        this.C2 = i;
    }

    @Override // com.bytedance.android.horizon.view.HandyViewPager
    public void setOffscreenPageLimit(int i) throws Resources.NotFoundException {
        if (i != getOffscreenPageLimit() && i == 0) {
            setOffscreenPageLimitNoPopulate(i);
        } else {
            super.setOffscreenPageLimit(i);
        }
    }

    @Override // com.bytedance.android.horizon.view.HandyViewPager, android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.u2) {
            return false;
        }
        if (this.p2) {
            return true;
        }
        return super.canScrollHorizontally(i);
    }

    public final boolean LJJIJIIJIL(MotionEvent motionEvent) {
        int count;
        ScrollInterceptor scrollInterceptor;
        ScrollInterceptor scrollInterceptor2;
        if (motionEvent == null) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (getCurrentItem() == 0 && x - this.v2 > 20.0f && Math.abs(x - this.b2) >= Math.abs(y - this.g2) && x >= this.b2 && (scrollInterceptor2 = this.T2) != null && scrollInterceptor2.interceptSlideRight()) {
            this.H2 = true;
            this.P2 = false;
            return true;
        }
        int currentItem = getCurrentItem();
        PagerAdapter adapter = getAdapter();
        if (adapter != null) {
            count = adapter.getCount();
        } else {
            count = 0;
        }
        if (currentItem == count - 1 && this.v2 - x > 20.0f && Math.abs(x - this.b2) >= Math.abs(y - this.g2) && x <= this.b2 && (scrollInterceptor = this.T2) != null && scrollInterceptor.interceptSlideLeft()) {
            this.P2 = true;
            this.H2 = false;
            return true;
        }
        this.P2 = false;
        this.H2 = false;
        return false;
    }

    @Override // com.bytedance.android.horizon.view.HandyViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        Integer numValueOf;
        Integer numValueOf2 = null;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null && numValueOf.intValue() == 2) {
            LJJIJIIJIL(motionEvent);
            this.b2 = motionEvent.getX();
            this.g2 = motionEvent.getY();
        }
        if (this.H2 && motionEvent != null && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            ScrollInterceptor scrollInterceptor = this.T2;
            if (scrollInterceptor != null) {
                scrollInterceptor.onInterceptSlideRight();
            }
            this.H2 = false;
        }
        if (this.P2 && motionEvent != null) {
            if (motionEvent.getAction() == 1) {
                ScrollInterceptor scrollInterceptor2 = this.T2;
                if (scrollInterceptor2 != null) {
                    scrollInterceptor2.onInterceptSlideLeft();
                }
                this.P2 = false;
            } else if (motionEvent.getAction() == 3) {
                this.P2 = false;
            }
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseHorizonViewPager onTouchEvent ");
        if (motionEvent != null) {
            numValueOf2 = Integer.valueOf(motionEvent.getAction());
        }
        sb.append(numValueOf2);
        sb.append(", result: ");
        sb.append(zOnTouchEvent);
        StringBuilderCache.release(sb);
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.hor.v.BaseHorizonViewPager", "com_bytedance_android_horizon_view_BaseHorizonViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fc  */
    @Override // com.bytedance.android.horizon.view.HandyViewPager, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1661040tDX.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1661040tDX(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.C2 = -1;
        this.G2 = -1;
        LJII(new ViewPager.OnPageChangeListener() { // from class: X.0tDY
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                this.a.setHorizonScrollState(i);
            }
        });
    }
}
