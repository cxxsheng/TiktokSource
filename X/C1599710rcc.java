package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rcc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1599710rcc {
    public final int LIZ;
    public final Function0<Unit> LIZIZ;
    public int LIZJ;

    public C1599710rcc(int i, Function0<Unit> onAllLoadEndCallback) {
        Intrinsics.checkNotNullParameter(onAllLoadEndCallback, "onAllLoadEndCallback");
        this.LIZ = i;
        this.LIZIZ = onAllLoadEndCallback;
    }
}
