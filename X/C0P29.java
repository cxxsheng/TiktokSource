package X;

import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P29, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P29 implements C0P3H {
    public final AtomicLong LIZ = new AtomicLong(0);
    public final Set<C0P4S> LIZIZ = new LinkedHashSet();

    @Override // X.C0P3H
    public final long LIZJ() {
        return this.LIZ.incrementAndGet();
    }

    public final void LJ() {
        this.LIZIZ.clear();
    }

    @Override // X.C0P3H
    public final void LIZIZ(C642610P2i reporter) {
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        this.LIZIZ.add(reporter);
    }

    @Override // X.C0P3H
    public final void LIZLLL(C642610P2i reporter) {
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        this.LIZIZ.remove(reporter);
    }

    @Override // X.C0P3H
    public final void LIZ(JsonObject log) {
        Intrinsics.checkNotNullParameter(log, "log");
        Iterator<C0P4S> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(log);
        }
    }
}
