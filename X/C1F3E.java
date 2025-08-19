package X;

import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1F3E, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F3E {
    public C717380RyH LIZ;
    public C431240Gop LIZIZ;
    public final CopyOnWriteArraySet<InterfaceC2301511Ew6> LIZJ = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<InterfaceC2301531Ew8> LIZLLL = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<InterfaceC2301491Ew4> LJ = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<InterfaceC2301501Ew5> LJFF = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<C1F3F> LJI = new CopyOnWriteArraySet<>();
    public final AtomicBoolean LJII = new AtomicBoolean(false);

    public final void LIZ() {
        C717380RyH c717380RyH = this.LIZ;
        if (c717380RyH != null && this.LJII.compareAndSet(false, true)) {
            c717380RyH.LJJ().destroy();
            this.LIZ = null;
        }
    }
}
