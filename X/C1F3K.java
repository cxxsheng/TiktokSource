package X;

import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1F3K, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F3K {
    public C717330RyC LIZ;
    public C706610Rgu LIZIZ;
    public final CopyOnWriteArraySet<C1F3P> LIZJ = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<InterfaceC2301451Ew0> LIZLLL = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<InterfaceC2301461Ew1> LJ = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<InterfaceC2301481Ew3> LJFF = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<C1F3O> LJI = new CopyOnWriteArraySet<>();
    public final AtomicBoolean LJII = new AtomicBoolean(false);

    public final void LIZ() {
        C717330RyC c717330RyC = this.LIZ;
        if (c717330RyC != null && this.LJII.compareAndSet(false, true)) {
            c717330RyC.LJJ().destroy();
            this.LIZ = null;
        }
    }
}
