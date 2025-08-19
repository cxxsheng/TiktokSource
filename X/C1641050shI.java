package X;

import android.util.DisplayMetrics;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0shI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641050shI {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(int i) {
        return (int) LIZ(i);
    }

    public static float LIZ(float f) {
        DisplayMetrics displayMetrics = C1606010rmm.LIZ.getApplicationContext().getResources().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
        return (f * displayMetrics.density) + 0.5f;
    }
}
