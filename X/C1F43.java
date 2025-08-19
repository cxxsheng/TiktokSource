package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F43, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F43<Output> {
    public final Output LIZ;
    public final C1F42<Output> LIZIZ;
    public final int LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1F43(Output output, C1F42<? super Output> parserStructure, int i) {
        Intrinsics.checkNotNullParameter(parserStructure, "parserStructure");
        this.LIZ = output;
        this.LIZIZ = parserStructure;
        this.LIZJ = i;
    }
}
