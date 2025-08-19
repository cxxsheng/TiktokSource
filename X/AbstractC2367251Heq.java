package X;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1Heq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2367251Heq<V, O> implements InterfaceC2367221Hen<V, O> {
    public final List<C2367121Hed<V>> LIZ;

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.LIZ.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.LIZ.toArray()));
        }
        return sb.toString();
    }

    public AbstractC2367251Heq(List<C2367121Hed<V>> list) {
        this.LIZ = list;
    }

    public AbstractC2367251Heq(V v) {
        this(Collections.singletonList(new C2367121Hed(v)));
    }
}
