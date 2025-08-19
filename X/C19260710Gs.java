package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Gs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19260710Gs {
    public static final void LIZ(View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        for (View view : views) {
            if (view != null && view.getVisibility() != 8) {
                view.setVisibility(8);
            }
        }
    }

    public static final void LIZIZ(View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        for (View view : views) {
            if (view != null && view.getVisibility() != 0) {
                view.setVisibility(0);
            }
        }
    }
}
