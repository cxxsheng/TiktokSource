package X;

import com.bytedance.squirtle.security.dep.SecRulerAdapter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0i8p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235280i8p {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(C1235290i8q c1235290i8q, Map map) {
        if (!SecRulerAdapter.LIZJ.LIZ(c1235290i8q.LIZ(), map)) {
            return false;
        }
        List<C1235290i8q> listLIZJ = c1235290i8q.LIZJ();
        if (listLIZJ == null || listLIZJ.isEmpty()) {
            return true;
        }
        Iterator<T> it = c1235290i8q.LIZJ().iterator();
        while (it.hasNext()) {
            if (LIZ((C1235290i8q) it.next(), map)) {
                return true;
            }
        }
        return false;
    }
}
