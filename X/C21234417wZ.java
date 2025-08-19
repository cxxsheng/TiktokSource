package X;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17wZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21234417wZ implements C17W9 {
    public long LIZ = System.nanoTime();
    public final /* synthetic */ C21233717wS LIZIZ;

    public C21234417wZ(C21233717wS c21233717wS) {
        this.LIZIZ = c21233717wS;
    }

    @Override // X.C17W9
    public final <T> T LIZJ(Class<T> objType) {
        Intrinsics.checkNotNullParameter(objType, "objType");
        T t2 = (T) this.LIZIZ.LIZJ(objType);
        this.LIZ = System.nanoTime();
        return t2;
    }

    @Override // X.C17W9
    public final <T> void LIZIZ(Class<T> objType, Collection<? super T> output) {
        Intrinsics.checkNotNullParameter(objType, "objType");
        Intrinsics.checkNotNullParameter(output, "output");
        this.LIZIZ.LIZIZ(objType, output);
        this.LIZ = System.nanoTime();
    }
}
