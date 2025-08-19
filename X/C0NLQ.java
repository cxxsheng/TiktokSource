package X;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NLQ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NLQ<T extends View> {
    public final Function0<T> LIZ;
    public final Function1<T, Unit> LIZIZ;
    public final Function1<T, Unit> LIZJ;

    public C0NLQ() {
        throw null;
    }

    public C0NLQ(int i, Function0 creator, Function1 function1) {
        function1 = (i & 2) != 0 ? null : function1;
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.LIZ = creator;
        this.LIZIZ = function1;
        this.LIZJ = null;
    }
}
