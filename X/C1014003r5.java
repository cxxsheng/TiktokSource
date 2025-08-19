package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03r5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1014003r5 {
    public static final void LIZ(View layout, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        layout.setPivotX(0.0f);
        layout.setPivotY(0.0f);
        if (!Float.isNaN(f)) {
            layout.setScaleX(f);
            layout.setScaleY(f);
        }
        layout.setTranslationX(f2);
        layout.setTranslationY(f3);
    }
}
