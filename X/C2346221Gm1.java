package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gm1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2346221Gm1 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(View view) {
        if (view != null && view.getLayerType() != 2) {
            view.setLayerType(2, null);
        }
    }

    public static void LIZ(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        C0D23.LIZ.getClass();
        if (C0D23.LIZ().LJI()) {
            if (z) {
                LIZIZ(view);
            } else {
                if (view.getLayerType() == 0) {
                    return;
                }
                view.setLayerType(0, null);
            }
        }
    }

    public static void LIZJ(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        C0D23.LIZ.getClass();
        if (C0D23.LIZ().LJIIIIZZ()) {
            if (z) {
                LIZIZ(view);
            } else {
                if (view.getLayerType() == 0) {
                    return;
                }
                view.setLayerType(0, null);
            }
        }
    }
}
