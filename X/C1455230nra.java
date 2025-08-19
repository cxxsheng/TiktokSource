package X;

import dagger.internal.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.0nra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1455230nra<T> {
    public final List<T> LIZ;

    public final Set<T> LIZIZ() {
        if (((ArrayList) this.LIZ).isEmpty()) {
            return Collections.emptySet();
        }
        if (((ArrayList) this.LIZ).size() == 1) {
            return Collections.singleton(((ArrayList) this.LIZ).get(0));
        }
        return Collections.unmodifiableSet(new HashSet(this.LIZ));
    }

    public C1455230nra(int i) {
        this.LIZ = new ArrayList(i);
    }

    public final void LIZ(Object obj) {
        List<T> list = this.LIZ;
        Preconditions.LIZIZ(obj, "Set contributions cannot be null");
        ((ArrayList) list).add(obj);
    }
}
