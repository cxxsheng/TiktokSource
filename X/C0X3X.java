package X;

import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X3X, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X3X extends C1EDE {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final AtomicBoolean b = new AtomicBoolean(false);
    public Function4<? super View, ? super Integer, ? super Boolean, ? super Boolean, Boolean> c;
    public Function2<? super View, ? super Float, Unit> d;

    @Override // X.C1EDE
    public final void LIZJ(View bottomSheet, float f) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        Function2<? super View, ? super Float, Unit> function2 = this.d;
        if (function2 != null) {
            function2.invoke(bottomSheet, Float.valueOf(f));
        }
    }

    @Override // X.C1EDE
    public final void LIZLLL(View bottomSheet, int i) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        Function4<? super View, ? super Integer, ? super Boolean, ? super Boolean, Boolean> function4 = this.c;
        if (function4 != null) {
            function4.invoke(bottomSheet, Integer.valueOf(i), Boolean.valueOf(this.a.get()), Boolean.valueOf(this.b.get()));
        }
    }
}
