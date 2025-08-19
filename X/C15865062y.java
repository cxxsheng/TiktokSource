package X;

import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.062y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15865062y {
    public float LIZ = Float.MIN_VALUE;
    public float LIZIZ = Float.MIN_VALUE;

    public final void LIZ(MotionEvent event, AnonymousClass0630 panel) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(panel, "panel");
        int action = event.getAction();
        if (action != 0) {
            boolean z2 = true;
            if (action == 1 && this.LIZ != Float.MIN_VALUE && this.LIZIZ != Float.MIN_VALUE) {
                if (event.getX() < this.LIZ) {
                    z = true;
                } else {
                    z = false;
                }
                if (event.getX() <= this.LIZ) {
                    z2 = false;
                }
                float fAbs = Math.abs(event.getX() - this.LIZ);
                Integer value = C15866062z.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                int iIntValue = value.intValue();
                if (z && fAbs > iIntValue) {
                    panel.LJIILJJIL("slide", null);
                    this.LIZ = Float.MIN_VALUE;
                    this.LIZIZ = Float.MIN_VALUE;
                    return;
                } else {
                    if (!z2 || fAbs <= iIntValue) {
                        return;
                    }
                    panel.closePanel();
                    this.LIZ = Float.MIN_VALUE;
                    this.LIZIZ = Float.MIN_VALUE;
                    return;
                }
            }
            return;
        }
        this.LIZ = event.getX();
        this.LIZIZ = event.getY();
    }
}
