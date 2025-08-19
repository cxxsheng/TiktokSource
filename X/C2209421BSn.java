package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BSn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209421BSn {
    public C2209401BSl LIZ;

    public final C2209401BSl LIZIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C2209401BSl c2209401BSl = this.LIZ;
        if (c2209401BSl == null) {
            return null;
        }
        return LIZJ(name, c2209401BSl);
    }

    public static C2209401BSl LIZJ(String name, C2209401BSl node) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(node, "node");
        if (Intrinsics.areEqual(node.LIZ, name)) {
            return node;
        }
        Iterator it = ((ArrayList) node.LJ).iterator();
        while (it.hasNext()) {
            C2209401BSl c2209401BSlLIZJ = LIZJ(name, (C2209401BSl) it.next());
            if (c2209401BSlLIZJ != null) {
                return c2209401BSlLIZJ;
            }
        }
        return null;
    }

    public final C2209401BSl LIZ(int i, String parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C2209401BSl c2209401BSlLIZIZ = LIZIZ(parent);
        if (c2209401BSlLIZIZ == null || ((ArrayList) c2209401BSlLIZIZ.LJ).isEmpty()) {
            return null;
        }
        Iterator it = ((ArrayList) c2209401BSlLIZIZ.LJ).iterator();
        while (it.hasNext()) {
            C2209401BSl c2209401BSl = (C2209401BSl) it.next();
            if (c2209401BSl.LIZIZ == i && c2209401BSl.LIZJ) {
                return c2209401BSl;
            }
        }
        return null;
    }
}
