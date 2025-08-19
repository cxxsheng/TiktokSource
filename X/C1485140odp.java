package X;

import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0odp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485140odp {
    public AbstractC1485020odd LIZ;

    public final void LIZ(KProperty property, AbstractC1485020odd abstractC1485020odd) {
        Intrinsics.checkNotNullParameter(property, "property");
        if (abstractC1485020odd == null) {
            AbstractC1485020odd abstractC1485020odd2 = this.LIZ;
            if (abstractC1485020odd2 != null) {
                abstractC1485020odd2.LIZ = null;
            }
            this.LIZ = null;
            return;
        }
        abstractC1485020odd.LIZIZ = new ALambdaS861S0100000_30(this, 650);
        this.LIZ = abstractC1485020odd;
    }
}
