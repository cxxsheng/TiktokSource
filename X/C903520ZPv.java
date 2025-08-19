package X;

import android.graphics.Point;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZPv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903520ZPv {
    public static final Point LIZ(View view) {
        int left;
        int height;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getWidth() == 0) {
            left = view.getLeft();
        } else {
            left = view.getLeft() + (view.getWidth() / 2);
        }
        if (view.getHeight() == 0) {
            height = view.getTop();
        } else {
            height = (view.getHeight() / 2) + view.getTop();
        }
        return new Point(left, height);
    }
}
