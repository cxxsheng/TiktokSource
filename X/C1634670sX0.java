package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sX0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634670sX0 implements InterfaceC1936207bR {
    public final Map<C1936407bT<?>, C1634680sX1<?>> LIZ = new LinkedHashMap();

    @Override // X.InterfaceC1936207bR
    public final <T> T LIZJ(C1936407bT<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZLLL(key).LIZ;
    }

    public final <T> C1634680sX1<T> LIZLLL(C1936407bT<T> c1936407bT) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZ;
        Object c1634680sX1 = linkedHashMap.get(c1936407bT);
        if (c1634680sX1 == null) {
            c1634680sX1 = new C1634680sX1();
            linkedHashMap.put(c1936407bT, c1634680sX1);
        }
        return (C1634680sX1) c1634680sX1;
    }

    @Override // X.InterfaceC1936207bR
    public final Object LIZ(C1936407bT c1936407bT, ContinuationImpl continuationImpl) {
        C1634680sX1 c1634680sX1LIZLLL = LIZLLL(c1936407bT);
        T t2 = c1634680sX1LIZLLL.LIZ;
        if (t2 != 0) {
            return t2;
        }
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
        ((ArrayList) c1634680sX1LIZLLL.LIZIZ).add(safeContinuation);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return orThrow;
    }

    @Override // X.InterfaceC1936207bR
    public final <T> void LIZIZ(C1936407bT<T> key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C1634680sX1<T> c1634680sX1LIZLLL = LIZLLL(key);
        c1634680sX1LIZLLL.LIZ = value;
        if (!((ArrayList) c1634680sX1LIZLLL.LIZIZ).isEmpty()) {
            Iterator it = ((ArrayList) c1634680sX1LIZLLL.LIZIZ).iterator();
            while (it.hasNext()) {
                C1635580sYT.LIZ(value, (Continuation) it.next());
            }
            ((ArrayList) c1634680sX1LIZLLL.LIZIZ).clear();
        }
    }
}
