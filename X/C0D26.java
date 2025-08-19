package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D26, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D26 {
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
