package X;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16n2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20920516n2<T> {
    public final T LIZ;
    public final T LIZIZ;
    public final T LIZJ;

    public final Map<String, T> LIZ(List<? extends InterfaceC20899116ja> scoreList) {
        Intrinsics.checkNotNullParameter(scoreList, "scoreList");
        HashMap map = new HashMap();
        String strLIZ = null;
        for (InterfaceC20899116ja interfaceC20899116ja : scoreList) {
            if (((int) interfaceC20899116ja.getBattleRank()) == 1) {
                strLIZ = C20884216hB.LIZ(interfaceC20899116ja);
            }
        }
        for (InterfaceC20899116ja interfaceC20899116ja2 : scoreList) {
            String strLIZ2 = C20884216hB.LIZ(interfaceC20899116ja2);
            if (strLIZ2 != null) {
                if (strLIZ == null) {
                    map.put(strLIZ2, this.LIZJ);
                } else if (Intrinsics.areEqual(strLIZ, C20884216hB.LIZ(interfaceC20899116ja2))) {
                    map.put(strLIZ2, this.LIZ);
                } else {
                    map.put(strLIZ2, this.LIZIZ);
                }
            }
        }
        return map;
    }

    public final Map<String, T> LIZIZ(List<? extends InterfaceC20899116ja> scoreList) {
        T t2;
        Intrinsics.checkNotNullParameter(scoreList, "scoreList");
        HashMap map = new HashMap();
        if (!(scoreList instanceof Collection) || !scoreList.isEmpty()) {
            Iterator<T> it = scoreList.iterator();
            while (it.hasNext()) {
                if (((InterfaceC20899116ja) it.next()).getMultiPkTeamRank() == 1) {
                    for (InterfaceC20899116ja interfaceC20899116ja : scoreList) {
                        String strLIZ = C20884216hB.LIZ(interfaceC20899116ja);
                        if (strLIZ != null) {
                            if (interfaceC20899116ja.getMultiPkTeamRank() == 1) {
                                t2 = this.LIZ;
                            } else {
                                t2 = this.LIZIZ;
                            }
                            map.put(strLIZ, t2);
                        }
                    }
                    return map;
                }
            }
        }
        Iterator<? extends InterfaceC20899116ja> it2 = scoreList.iterator();
        while (it2.hasNext()) {
            String strLIZ2 = C20884216hB.LIZ(it2.next());
            if (strLIZ2 != null) {
                map.put(strLIZ2, this.LIZJ);
            }
        }
        return map;
    }

    public C20920516n2(T t2, T t3, T t4) {
        this.LIZ = t2;
        this.LIZIZ = t3;
        this.LIZJ = t4;
    }
}
