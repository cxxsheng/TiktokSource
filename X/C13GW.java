package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.13GW, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13GW<V> {
    public final V LIZ;
    public List<? extends C13GX<V>> LIZIZ;
    public int LIZJ;

    public C13GW() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C13GW(Object obj) {
        this.LIZ = obj;
        this.LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LIZ(C13GY<C13GW<V>> c13gy) {
        this.LIZJ++;
        int size = this.LIZIZ.size();
        int i = this.LIZJ;
        if (size > i) {
            this.LIZIZ.get(i).LIZ(c13gy, this);
        }
    }

    public final void LIZIZ(C13GY<C13GW<V>> c13gy) {
        if (!this.LIZIZ.isEmpty()) {
            this.LIZIZ.get(0).LIZ(c13gy, this);
        }
    }
}
