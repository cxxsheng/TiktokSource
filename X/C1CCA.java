package X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.1CCA, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CCA extends ViewGroup {
    public int getWebScrollX() {
        return 0;
    }

    public int getWebScrollY() {
        return 0;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1CB3(-2, -2, 0, 0);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1CB3;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        throw null;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C1CB3(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        view.getId();
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        AppBrandLogger.d("tmg_AbsoluteLayout", "dispatchTouchEvent: consumed = ", Boolean.valueOf(zDispatchTouchEvent), "isUpLayer", Boolean.TRUE, " event action = ", Integer.valueOf(motionEvent.getAction()));
        return zDispatchTouchEvent;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        throw null;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        measureChildren(i, i2);
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        AppBrandLogger.i("tmg_AbsoluteLayout", "onScrollChanged : ");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        AppBrandLogger.d("tmg_AbsoluteLayout", "onLayout");
        if (getChildCount() < 1) {
            int childCount = getChildCount();
            if (childCount < 1) {
                return;
            }
            int i5 = 0;
            do {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i5);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                    C1CB3 c1cb3 = (C1CB3) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                    int i6 = c1cb3.LIZ;
                    int i7 = c1cb3.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLayout: viewId=");
                    sb.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getId());
                    sb.append(", top=");
                    sb.append(i7);
                    AppBrandLogger.i("tmg_AbsoluteLayout", StringBuilderCache.release(sb));
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(i6, i7, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + i6, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight() + i7);
                }
                i5++;
            } while (i5 < childCount);
            return;
        }
        throw null;
    }
}
