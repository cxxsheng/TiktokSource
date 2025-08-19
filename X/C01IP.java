package X;

import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.01IP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01IP {
    public static final String LIZ(String str, List list, boolean z) {
        Object next;
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (StringsKt__StringsJVMKt.equals((String) ((Pair) next).getFirst(), str, z)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Pair pair = (Pair) next;
        if (pair == null) {
            return null;
        }
        return (String) pair.getSecond();
    }
}
