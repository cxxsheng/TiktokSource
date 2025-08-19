package X;

import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.discover.commodity.view.NestedCoordinatorLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hfQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1217050hfQ {
    public NestedCoordinatorLayout LIZ;

    public abstract boolean LIZ(MotionEvent motionEvent);

    public abstract void LIZJ();

    public abstract boolean LIZLLL(View view, float f, float f2, boolean z);

    public abstract boolean LJ(View view, float f, float f2);

    public abstract void LJFF(View view, int i, int i2, int[] iArr, int i3);

    public abstract void LJI(View view, int i, int i2, int i3, int i4, int i5);

    public abstract boolean LJII(View view, View view2, int i, int i2);

    public abstract void LJIIIIZZ(View view, int i);

    public final NestedCoordinatorLayout LIZIZ() {
        NestedCoordinatorLayout nestedCoordinatorLayout = this.LIZ;
        if (nestedCoordinatorLayout != null) {
            return nestedCoordinatorLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("nestedCoordinatorLayout");
        return null;
    }
}
