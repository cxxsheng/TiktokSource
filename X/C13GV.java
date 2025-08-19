package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13GV, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13GV<V> {
    public final V LIZ;
    public final List<C13GX<V>> LIZIZ = new ArrayList();

    public final C13GW<V> LIZIZ() {
        C13GW<V> c13gw = new C13GW<>(this.LIZ);
        c13gw.LIZIZ = this.LIZIZ;
        return c13gw;
    }

    public C13GV(V v) {
        this.LIZ = v;
    }

    public final void LIZ(List handlerList) {
        Intrinsics.checkNotNullParameter(handlerList, "handlerList");
        ((ArrayList) this.LIZIZ).addAll(handlerList);
    }
}
