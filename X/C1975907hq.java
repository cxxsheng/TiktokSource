package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07hq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1975907hq {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z, View... views) {
        int i;
        Intrinsics.checkNotNullParameter(views, "views");
        for (View view : views) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            if (view != null && view.getVisibility() != i) {
                if (i == 0 && view.getAlpha() < Float.MIN_VALUE) {
                    view.setAlpha(1.0f);
                }
                view.setVisibility(i);
            }
        }
    }
}
