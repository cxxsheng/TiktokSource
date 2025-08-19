package X;

import X.C1531320pqJ;
import com.bytedance.forest.model.HttpResponseCache;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0pqE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531270pqE<E extends C1531320pqJ> {
    public final C1531320pqJ LIZ = new C1531320pqJ();

    public final void LIZ(HttpResponseCache httpResponseCache) {
        httpResponseCache.LIZ.set(null);
        while (true) {
            C1531320pqJ c1531320pqJ = this.LIZ.LIZ.get();
            httpResponseCache.LIZ.set(c1531320pqJ);
            AtomicReference<C1531320pqJ> atomicReference = this.LIZ.LIZ;
            while (!atomicReference.compareAndSet(c1531320pqJ, httpResponseCache)) {
                if (atomicReference.get() != c1531320pqJ) {
                    break;
                }
            }
            return;
        }
    }
}
