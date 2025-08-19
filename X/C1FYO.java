package X;

import android.content.Context;
import android.graphics.PointF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FYO, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FYO {
    public static final C1FYP LIZIZ(C1FYP c1fyp, Context context) {
        Intrinsics.checkNotNullParameter(c1fyp, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        float f = c1fyp.LJIILJJIL;
        float f2 = c1fyp.LJIILL;
        C1FYP c1fyp2 = new C1FYP(context, new C1FYS());
        c1fyp2.LJIILJJIL = f;
        c1fyp2.LJIILL = f2;
        return c1fyp2;
    }

    public static final C1FYK LIZ(C1FYK c1fyk, Context context) {
        Intrinsics.checkNotNullParameter(c1fyk, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        PointF pointF = c1fyk.LJIIJ;
        float f = pointF.x;
        float f2 = pointF.y;
        C1FYK c1fyk2 = new C1FYK(context, new C1FYM() { // from class: X.1FYJ
            @Override // X.C1FYM
            public final boolean onMove(C1FYK detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                return false;
            }

            @Override // X.C1FYM
            public final void onMoveBegin(C1FYK detector, float f3, float f4) {
                Intrinsics.checkNotNullParameter(detector, "detector");
            }

            @Override // X.C1FYM
            public final void onMoveEnd(C1FYK detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
            }
        });
        PointF pointF2 = c1fyk2.LJIIJ;
        pointF2.x = f;
        pointF2.y = f2;
        return c1fyk2;
    }
}
