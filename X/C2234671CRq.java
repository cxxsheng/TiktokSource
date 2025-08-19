package X;

import android.view.View;
import android.view.ViewParent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CRq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2234671CRq {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public static final void LIZ(View anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        while (true) {
            if (anchor instanceof View) {
                View view = (View) anchor;
                view.forceLayout();
                anchor = view.getParent();
                if (anchor == 0) {
                    return;
                }
            } else if (anchor instanceof ViewParent) {
                ((ViewParent) anchor).requestLayout();
                return;
            }
        }
    }
}
