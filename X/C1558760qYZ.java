package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qYZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1558760qYZ {
    public final int LIZ;
    public final long[] LIZIZ;
    public final Function2<Integer, Long, Unit> LIZJ;
    public long LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1558760qYZ(int i, long[] times, Function2<? super Integer, ? super Long, Unit> callBack) {
        Intrinsics.checkNotNullParameter(times, "times");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.LIZ = i;
        this.LIZIZ = times;
        this.LIZJ = callBack;
    }
}
