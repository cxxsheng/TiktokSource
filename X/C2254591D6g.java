package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2254591D6g {
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Function1<Integer, Unit> LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C2254591D6g(Integer num, String bizId, String componentId, String source, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = num;
        this.LIZIZ = bizId;
        this.LIZJ = componentId;
        this.LIZLLL = source;
        this.LJ = function1;
    }
}
