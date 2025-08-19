package X;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Njp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606500Njp<T extends View> {
    public final Function0<T> LIZ;
    public final Function1<T, Unit> LIZIZ;
    public final Function1<T, Unit> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C606500Njp(Function0<? extends T> creator, Function1<? super T, Unit> function1, Function1<? super T, Unit> function12) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.LIZ = creator;
        this.LIZIZ = function1;
        this.LIZJ = function12;
    }
}
