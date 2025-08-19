package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.071N, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C071N implements C071X {
    public final Map<Class<? extends C071P>, C071P> LIZ = new LinkedHashMap();
    public boolean LIZIZ;

    @Override // X.C071X
    public final boolean isDestroyed() {
        return this.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(C071P... task) {
        Intrinsics.checkNotNullParameter(task, "task");
        for (C071P c071p : task) {
            this.LIZ.put(c071p.getClass(), c071p);
            c071p.LIZ = this;
        }
    }

    @Override // X.C071X
    public final void LIZ(Class<? extends C071P> task, Map<String, ? extends Object> extra) {
        C071P c071p;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (this.LIZ.containsKey(task) && (c071p = (C071P) ((LinkedHashMap) this.LIZ).get(task)) != null) {
            c071p.LIZIZ(extra);
        }
    }
}
