package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YFy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875470YFy {
    public static boolean LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return Intrinsics.areEqual("need_decoration", view.getTag());
    }

    public static void LIZIZ(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (z) {
            view.setTag("need_decoration");
        } else {
            view.setTag(null);
        }
    }
}
