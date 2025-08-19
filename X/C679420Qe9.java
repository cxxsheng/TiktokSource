package X;

import com.ss.ugc.aweme.DislikeEntityStructOpt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.0Qe9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679420Qe9 {
    public static final List<DislikeEntityStructOpt> LIZ = new ArrayList();
    public static final Set<Integer> LIZIZ = new LinkedHashSet();
    public static String LIZJ;
    public static InterfaceC679410Qe8 LIZLLL;
    public static int LJ;

    public static void LIZ() {
        LIZJ = null;
        ((ArrayList) LIZ).clear();
        LIZIZ.clear();
        LJ = 0;
    }

    public static List LIZIZ() {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = LIZIZ.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            int i = LJ;
            if (iIntValue > i && i != 0) {
                arrayList.add(Integer.valueOf(iIntValue - 2));
            } else {
                arrayList.add(Integer.valueOf(iIntValue - 1));
            }
        }
        return arrayList;
    }
}
