package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0hZC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213190hZC<V> {
    public final V LIZ;
    public List<? extends AbstractC1213220hZF<V>> LIZIZ;
    public int LIZJ;

    public C1213190hZC() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1213190hZC(Object obj) {
        this.LIZ = obj;
        this.LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LIZ(InterfaceC1213230hZG<C1213190hZC<V>> interfaceC1213230hZG) {
        this.LIZJ++;
        int size = this.LIZIZ.size();
        int i = this.LIZJ;
        if (size > i) {
            this.LIZIZ.get(i).LIZ(this, interfaceC1213230hZG);
        }
    }
}
