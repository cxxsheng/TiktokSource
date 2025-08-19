package X;

import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.063V, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C063V {
    public static final HashSet<C063W> LIZ = new HashSet<>();

    public static void LIZ(boolean z) {
        Iterator<C063W> it = LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJJ(z);
        }
    }
}
