package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xgk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832910xgk {
    public static final C397450FbQ LIZ(C1832960xgp c1832960xgp) {
        String strLIZJ;
        Object obj = null;
        if (c1832960xgp == null) {
            return null;
        }
        String strLIZ = c1832960xgp.LIZ();
        if (strLIZ == null && (strLIZ = c1832960xgp.LIZIZ()) == null) {
            strLIZ = "0";
        }
        List<C397450FbQ> listLJIIIIZZ = c1832960xgp.LJIIIIZZ();
        if (listLJIIIIZZ == null) {
            return null;
        }
        Iterator<T> it = listLJIIIIZZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C397450FbQ c397450FbQ = (C397450FbQ) next;
            if (c397450FbQ != null) {
                strLIZJ = c397450FbQ.LIZJ();
            } else {
                strLIZJ = null;
            }
            if (Intrinsics.areEqual(strLIZJ, strLIZ)) {
                obj = next;
                break;
            }
        }
        return (C397450FbQ) obj;
    }

    public static final List<Pair<C1832960xgp, C397450FbQ>> LIZIZ(C1832960xgp c1832960xgp) {
        List<C1832960xgp> listLJ;
        if (c1832960xgp == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        C1833040xgx c1833040xgxLJIIIZ = c1832960xgp.LJIIIZ();
        if (c1833040xgxLJIIIZ != null && (listLJ = c1833040xgxLJIIIZ.LJ()) != null) {
            for (C1832960xgp c1832960xgp2 : listLJ) {
                arrayList.add(new Pair(c1832960xgp2, LIZ(c1832960xgp2)));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final int LIZJ(C1832960xgp c1832960xgp) {
        String strLJII;
        if (c1832960xgp != null && (strLJII = c1832960xgp.LJII()) != null) {
            switch (strLJII.hashCode()) {
                case -1745765694:
                    if (strLJII.equals("multi_select")) {
                        return 3;
                    }
                    break;
                case -1332085432:
                    if (strLJII.equals("dialog")) {
                        return 1;
                    }
                    break;
                case -889473228:
                    if (strLJII.equals("switch")) {
                        return 2;
                    }
                    break;
                case 3322014:
                    if (strLJII.equals("list")) {
                        return 0;
                    }
                    break;
            }
        }
        return -1;
    }
}
