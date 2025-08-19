package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0udX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715600udX {
    public final String LIZ;
    public final ConcurrentHashMap<String, C1715670ude> LIZIZ;

    public final void LIZIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZIZ.put(name, new C1715670ude(name));
    }

    public C1715600udX(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        this.LIZ = cid;
        this.LIZIZ = new ConcurrentHashMap<>();
    }

    public final void LIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C1715670ude c1715670ude = this.LIZIZ.get(name);
        if (c1715670ude != null && c1715670ude.LIZJ == 0) {
            c1715670ude.LIZJ = System.currentTimeMillis();
        }
    }

    public final void LIZJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C1715670ude c1715670ude = this.LIZIZ.get(name);
        if (c1715670ude != null && c1715670ude.LIZLLL == 0) {
            c1715670ude.LIZLLL = System.currentTimeMillis();
        }
    }

    public final void LIZLLL(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C1715670ude c1715670ude = this.LIZIZ.get(name);
        if (c1715670ude == null) {
            return;
        }
        c1715670ude.LJ = System.currentTimeMillis();
    }
}
