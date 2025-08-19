package X;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1AJ8, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1AJ8<Key, Value> {
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final CopyOnWriteArrayList<InterfaceC2180871AGs> LIZIZ = new CopyOnWriteArrayList<>();

    public abstract boolean LJI();

    public boolean LJII() {
        return this.LIZ.get();
    }

    public void LJFF() {
        if (this.LIZ.compareAndSet(false, true)) {
            Iterator<InterfaceC2180871AGs> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().z2();
            }
        }
    }

    public void LJ(InterfaceC2180871AGs interfaceC2180871AGs) {
        this.LIZIZ.add(interfaceC2180871AGs);
    }

    public void LJIIIIZZ(InterfaceC2180871AGs interfaceC2180871AGs) {
        this.LIZIZ.remove(interfaceC2180871AGs);
    }
}
