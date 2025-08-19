package X;

import android.view.View;
import com.bytedance.android.horizon.view.HorizonViewPager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tNj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1667360tNj {
    public static final View LIZ(HorizonViewPager horizonViewPager) {
        Intrinsics.checkNotNullParameter(horizonViewPager, "<this>");
        int childCount = horizonViewPager.getChildCount();
        int i = 0;
        while (true) {
            Integer numValueOf = null;
            if (i >= childCount) {
                return null;
            }
            View child = horizonViewPager.getChildAt(i);
            Intrinsics.checkNotNullParameter(child, "child");
            C2286841EWh c2286841EWhLJIILL = horizonViewPager.LJIILL(child);
            if (c2286841EWhLJIILL != null) {
                numValueOf = Integer.valueOf(c2286841EWhLJIILL.LIZIZ);
            }
            int currentItem = horizonViewPager.getCurrentItem();
            if (numValueOf != null && numValueOf.intValue() == currentItem) {
                return child;
            }
            i++;
        }
    }
}
