package X;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j7g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273010j7g implements InterfaceC1273030j7i {
    public static final C1273010j7g LIZ = new C1273010j7g();
    public static final CopyOnWriteArrayList<InterfaceC1273030j7i> LIZIZ = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC1273030j7i
    public final void LIZ() {
        Iterator<InterfaceC1273030j7i> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.InterfaceC1273030j7i
    public final void LIZIZ() {
        Iterator<InterfaceC1273030j7i> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    @Override // X.InterfaceC1273030j7i
    public final void LIZLLL() {
        Iterator<InterfaceC1273030j7i> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
    }

    @Override // X.InterfaceC1273030j7i
    public final void LJFF() {
        Iterator<InterfaceC1273030j7i> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJFF();
        }
    }

    @Override // X.InterfaceC1273030j7i
    public final void LIZJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Iterator<InterfaceC1273030j7i> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(name);
        }
    }

    @Override // X.InterfaceC1273030j7i
    public final void LJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Iterator<InterfaceC1273030j7i> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJ(name);
        }
    }
}
