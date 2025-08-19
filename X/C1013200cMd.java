package X;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearSmoothScroller;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cMd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013200cMd extends LinearSmoothScroller {
    public int LIZ;
    public final float LIZIZ;

    public C1013200cMd(Context context) {
        super(context);
        this.LIZIZ = 100.0f;
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
        return this.LIZIZ / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final int calculateDtToFit(int i, int i2, int i3, int i4, int i5) {
        return ((i3 - i) + C983060ba1.LIZIZ(8)) - this.LIZ;
    }
}
