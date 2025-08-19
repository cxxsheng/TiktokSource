package X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17si, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21210517si {
    public static final C19898712mc LIZIZ(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "<this>");
        return new C19898712mc(rect.left, rect.top);
    }

    public static final C1478970oTs LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return new C1478970oTs(view.getX(), view.getY());
    }

    public static final C1478970oTs LIZJ(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "<this>");
        return new C1478970oTs(motionEvent.getRawX(), motionEvent.getRawY());
    }

    public static final void LIZLLL(Rect rect, C19898712mc value) {
        Intrinsics.checkNotNullParameter(rect, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        rect.offsetTo(value.LIZIZ().intValue(), value.LIZJ().intValue());
    }

    public static final void LJ(View view, C1478970oTs value) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        view.setX(value.LIZIZ().floatValue());
        view.setY(value.LIZJ().floatValue());
    }
}
