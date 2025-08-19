package X;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.ScrollingView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;

/* renamed from: X.1EYw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class InterpolatorC2287511EYw implements Interpolator {
    public static final float LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
    public static final float LIZJ;
    public static final float LIZLLL;
    public final int LIZ;

    static {
        float fLJI = 1.0f / LJI(1.0f);
        LIZJ = fLJI;
        LIZLLL = 1.0f - (fLJI * LJI(1.0f));
    }

    public InterpolatorC2287511EYw(int i) {
        this.LIZ = i;
    }

    public static int LIZJ(float f) {
        return (int) ((f * LIZIZ) + 0.5f);
    }

    public static boolean LIZLLL(View view) {
        if (!(view instanceof AbsListView) && !(view instanceof ScrollView) && !(view instanceof ScrollingView) && !(view instanceof WebView) && !(view instanceof NestedScrollingChild) && !(view instanceof ViewPager) && !(view instanceof NestedScrollingParent)) {
            return false;
        }
        return true;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (this.LIZ == 1) {
            float f2 = 1.0f - f;
            return 1.0f - (f2 * f2);
        }
        float fLJI = LIZJ * LJI(f);
        if (fLJI > 0.0f) {
            return fLJI + LIZLLL;
        }
        return fLJI;
    }

    public static int LJFF(View view) {
        int iMakeMeasureSpec;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        int i = layoutParams.height;
        if (i > 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        view.measure(childMeasureSpec, iMakeMeasureSpec);
        return view.getMeasuredHeight();
    }

    public static float LJI(float f) {
        float f2 = f * 8.0f;
        if (f2 < 1.0f) {
            return f2 - (1.0f - ((float) Math.exp(-f2)));
        }
        return 0.36787945f + ((1.0f - ((float) Math.exp(1.0f - f2))) * 0.63212055f);
    }

    public static boolean LIZIZ(View view, PointF pointF) {
        if (view.canScrollVertically(-1) && view.getVisibility() == 0) {
            return false;
        }
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            PointF pointF2 = new PointF();
            while (childCount > 0) {
                childCount--;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                if (LJ(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, pointF.x, pointF.y, pointF2)) {
                    if ("fixed".equals(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag()) || "fixed-bottom".equals(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag())) {
                        return false;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    boolean zLIZIZ = LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, pointF);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return zLIZIZ;
                }
            }
            return true;
        }
        return true;
    }

    public static boolean LIZ(View view, PointF pointF, boolean z) {
        if (view.canScrollVertically(1) && view.getVisibility() == 0) {
            return false;
        }
        if ((view instanceof ViewGroup) && pointF != null && !(view instanceof AbsListView) && !(view instanceof ScrollView) && !(view instanceof ScrollingView) && !(view instanceof WebView) && !(view instanceof NestedScrollingChild)) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            PointF pointF2 = new PointF();
            while (childCount > 0) {
                childCount--;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                if (LJ(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, pointF.x, pointF.y, pointF2)) {
                    if ("fixed".equals(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag()) || "fixed-top".equals(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag())) {
                        return false;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    boolean zLIZ = LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, pointF, z);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return zLIZ;
                }
            }
        }
        if (z || view.canScrollVertically(-1)) {
            return true;
        }
        return false;
    }

    public static boolean LJ(View view, View view2, float f, float f2, PointF pointF) {
        if (view2.getVisibility() != 0) {
            return false;
        }
        float[] fArr = {f, f2};
        fArr[0] = (view.getScrollX() - view2.getLeft()) + f;
        float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = fArr[1] + (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view) - view2.getTop());
        fArr[1] = fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        float f3 = fArr[0];
        if (f3 >= 0.0f && fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY >= 0.0f && f3 < view2.getWidth() && fArr[1] < view2.getHeight()) {
            pointF.set(fArr[0] - f, fArr[1] - f2);
            return true;
        }
        return false;
    }
}
