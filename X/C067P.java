package X;

import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.067P, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C067P {
    public Set<? extends C067Q<?>> LIZ = null;

    public final <T extends C067Q<?>> T LIZ(Class<T> classChain) {
        Intrinsics.checkNotNullParameter(classChain, "classChain");
        Set<? extends C067Q<?>> set = this.LIZ;
        Object obj = null;
        if (set == null) {
            return null;
        }
        Iterator<T> it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(next.getClass(), classChain)) {
                obj = next;
                break;
            }
        }
        return (T) obj;
    }
}
