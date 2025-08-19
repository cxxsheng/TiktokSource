package X;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;

/* renamed from: X.08M3, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08M3 {
    public static View LIZ(MotionEvent motionEvent, View view) {
        if (view != null && motionEvent != null) {
            if (!(view instanceof ViewGroup)) {
                if (view.getVisibility() == 0) {
                    float rawX = motionEvent.getRawX();
                    float rawY = motionEvent.getRawY();
                    RectF rectF = new RectF();
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                    float f = iArr[0];
                    float f2 = iArr[1];
                    rectF.left = f;
                    rectF.right = f + view.getWidth();
                    rectF.top = f2;
                    rectF.bottom = f2 + view.getHeight();
                    if (rectF.contains(rawX, rawY)) {
                        return view;
                    }
                }
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewLIZ = LIZ(motionEvent, viewGroup.getChildAt(i));
                if (viewLIZ != null) {
                    return viewLIZ;
                }
            }
        }
        return null;
    }
}
