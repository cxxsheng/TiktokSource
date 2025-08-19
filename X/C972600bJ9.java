package X;

import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.0bJ9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972600bJ9 {
    public static <E> String LIZ(Collection<E> collection) {
        if (collection != null && collection.size() != 0) {
            StringBuilder sb = new StringBuilder("[\n");
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                E next = it.next();
                if (it.hasNext()) {
                    sb.append(next.toString());
                    sb.append(", \n");
                } else {
                    sb.append(next.toString());
                    sb.append("\n");
                }
            }
            sb.append("]");
            return sb.toString();
        }
        return "[]";
    }
}
