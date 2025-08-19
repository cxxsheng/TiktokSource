package X;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ll8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374350ll8 {
    public final Function2<Integer, Integer, Unit> LIZ;
    public final Function1<View, Unit> LIZIZ;
    public final Function1<InterfaceC1374360ll9, Unit> LIZJ;

    public C1374350ll8(Function1 onInflateView, Function1 initAction, Function2 onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onInflateView, "onInflateView");
        Intrinsics.checkNotNullParameter(initAction, "initAction");
        this.LIZ = onClick;
        this.LIZIZ = onInflateView;
        this.LIZJ = initAction;
    }
}
