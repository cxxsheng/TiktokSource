package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SUM, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SUM {
    public static final boolean LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public static final void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }
}
