package X;

import java.util.HashSet;
import java.util.Iterator;
import kotlin.Pair;

/* renamed from: X.0Thy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758230Thy<T> {
    public T LIZ;
    public final HashSet<InterfaceC758290Ti4<T>> LIZIZ = new HashSet<>();

    public final synchronized T LIZ() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void LIZIZ(Pair pair) {
        this.LIZ = pair;
        Iterator<InterfaceC758290Ti4<T>> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(pair);
        }
        this.LIZIZ.clear();
    }
}
