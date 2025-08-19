package X;

import androidx.core.view.ViewCompat;
import kotlin.jvm.JvmStatic;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.16Rw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20818516Rw {
    @JvmStatic
    public static final int LIZ(float f, int i) {
        return (RangesKt___RangesKt.coerceAtMost(255, RangesKt___RangesKt.coerceAtLeast(0, (int) (f * 255))) << 24) + (i & ViewCompat.MEASURED_SIZE_MASK);
    }
}
