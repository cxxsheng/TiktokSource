package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zO5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898220zO5 {
    public final Function0<Unit> LIZ;
    public final Function3<Long, Integer, Long, Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1898220zO5(Function0<Unit> onFirstFrame, Function3<? super Long, ? super Integer, ? super Long, Unit> onPlayTimeLine) {
        Intrinsics.checkNotNullParameter(onFirstFrame, "onFirstFrame");
        Intrinsics.checkNotNullParameter(onPlayTimeLine, "onPlayTimeLine");
        this.LIZ = onFirstFrame;
        this.LIZIZ = onPlayTimeLine;
    }
}
