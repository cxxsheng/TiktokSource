package X;

import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WyU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844910WyU {
    public static MotionEvent LIZ(float f, float f2, int i) {
        MotionEvent motionEventObtain = MotionEvent.obtain(System.currentTimeMillis(), System.currentTimeMillis(), i, f, f2, 0);
        Intrinsics.checkNotNullExpressionValue(motionEventObtain, "obtain(...)");
        return motionEventObtain;
    }
}
