package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q1I, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q1I {
    public final boolean LIZ;
    public final Map<String, C0Q1G> LIZIZ;

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Q1N] */
    public final C0Q1G LIZ(String panelId) {
        Intrinsics.checkNotNullParameter(panelId, "panelId");
        Object obj = ((LinkedHashMap) this.LIZIZ).get(panelId);
        if (obj == null) {
            C0Q1G c0q1g = new C0Q1G(this.LIZ, new C0Q1M() { // from class: X.0Q1N
                @Override // X.C0Q1M
                public final boolean LIZ() {
                    return true;
                }
            }, panelId);
            c0q1g.LIZJ();
            return c0q1g;
        }
        return (C0Q1G) obj;
    }

    public C0Q1I(boolean z, C0Q1M bizShowCallback) {
        Intrinsics.checkNotNullParameter(bizShowCallback, "bizShowCallback");
        this.LIZ = z;
        this.LIZIZ = new LinkedHashMap();
    }
}
