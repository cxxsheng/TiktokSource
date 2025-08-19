package X;

import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WXY, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WXY extends C1EDE {
    public final AtomicBoolean a = new AtomicBoolean(true);
    public Function3<? super View, ? super Integer, ? super Boolean, Boolean> b;
    public Function1<? super Float, Boolean> c;
    public Function1<? super Float, Boolean> d;
    public Function2<? super View, ? super Float, Unit> e;

    @Override // X.C1EDE
    public final void LIZ(float f) {
        Function1<? super Float, Boolean> function1 = this.c;
        if (function1 != null) {
            function1.invoke(Float.valueOf(f));
        }
    }

    @Override // X.C1EDE
    public final void LIZIZ(float f) {
        Function1<? super Float, Boolean> function1 = this.d;
        if (function1 != null) {
            function1.invoke(Float.valueOf(f));
        }
    }

    @Override // X.C1EDE
    public final void LIZJ(View bottomSheet, float f) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        Function2<? super View, ? super Float, Unit> function2 = this.e;
        if (function2 != null) {
            function2.invoke(bottomSheet, Float.valueOf(f));
        }
    }

    @Override // X.C1EDE
    public final void LIZLLL(View bottomSheet, int i) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        Function3<? super View, ? super Integer, ? super Boolean, Boolean> function3 = this.b;
        if (function3 != null) {
            function3.invoke(bottomSheet, Integer.valueOf(i), Boolean.valueOf(this.a.get()));
        }
    }
}
