package X;

import android.graphics.Rect;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0495, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0495 {
    public static final void LIZ(Rect rect, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(rect, "rect");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(view.getTranslationX());
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(view.getTranslationY());
        rect.set(view.getLeft() + iRoundToInt, view.getTop() + iRoundToInt2, view.getRight() + iRoundToInt, view.getBottom() + iRoundToInt2);
    }
}
