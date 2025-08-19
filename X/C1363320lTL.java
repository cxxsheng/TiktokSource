package X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import com.ss.android.ugc.aweme.xsearch.searchlist.HorizontalSlideCardInterceptOptimize;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lTL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1363320lTL {
    public float LIZ;
    public float LIZIZ;

    public final void onTouchEvent(View view, MotionEvent e) {
        int i;
        ViewParent parent;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(e, "e");
        float x = e.getX();
        float y = e.getY();
        int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int action = e.getAction();
        if (action != 0) {
            if (action == 2) {
                float f = x - this.LIZ;
                float f2 = y - this.LIZIZ;
                float f3 = scaledTouchSlop;
                if (Math.abs(f2) > f3 && Math.abs(f2) > Math.abs(f) && (parent = view.getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
                Lazy lazy = HorizontalSlideCardInterceptOptimize.LIZ;
                if (((Boolean) HorizontalSlideCardInterceptOptimize.LIZ.getValue()).booleanValue() && Math.abs(f) > f3 && Math.abs(f) > Math.abs(f2)) {
                    if (f > 0.0f) {
                        i = -1;
                    } else {
                        i = 1;
                    }
                    if (view.canScrollHorizontally(i)) {
                        ViewParent parent2 = view.getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                            return;
                        }
                        return;
                    }
                    ViewParent parent3 = view.getParent();
                    if (parent3 != null) {
                        parent3.requestDisallowInterceptTouchEvent(false);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        this.LIZ = x;
        this.LIZIZ = y;
        ViewParent parent4 = view.getParent();
        if (parent4 != null) {
            parent4.requestDisallowInterceptTouchEvent(true);
        }
    }
}
