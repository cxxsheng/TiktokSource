package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BGd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2206201BGd {
    public static final int LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            return ((ViewPager.LayoutParams) layoutParams).position;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.viewpager.widget.ViewPager.LayoutParams");
    }
}
