package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Ho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2134108Ho {
    public static void LIZ(View view, float f, float f2, float f3, Integer num) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setTranslationX(f);
        view.setTranslationY(f2);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setRotation(0.0f);
        view.setRotationX(0.0f);
        view.setRotationY(0.0f);
        view.setAlpha(f3);
        if (num != null) {
            view.setBackgroundColor(num.intValue());
        }
    }
}
