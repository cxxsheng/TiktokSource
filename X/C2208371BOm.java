package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BOm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208371BOm implements InterfaceC2208441BOt {
    public final C781740Uen LIZ;
    public List<C2208401BOp> LIZIZ;
    public List<C2208401BOp> LIZJ;

    public final List LIZJ() {
        C2208401BOp next;
        List<C2208391BOo> arrayList;
        Iterator<C2208401BOp> it = this.LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZ, "homepage_home")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2208401BOp c2208401BOp = next;
        if (c2208401BOp == null || (arrayList = c2208401BOp.LIZLLL) == null) {
            arrayList = new ArrayList();
        }
        if (Intrinsics.areEqual("homepage_home", "homepage_home")) {
            return arrayList;
        }
        for (C2208391BOo c2208391BOo : arrayList) {
            if (Intrinsics.areEqual(c2208391BOo.LIZ, "homepage_home")) {
                List<C2208391BOo> list = c2208391BOo.LJFF;
                if (list == null) {
                    return new ArrayList();
                }
                return list;
            }
        }
        return new ArrayList();
    }

    public final boolean LJ() {
        List listLIZJ = LIZJ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZJ) {
            if (((C2208391BOo) obj).LIZLLL) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((C2208391BOo) next).LIZJ.enableDrag()) {
                arrayList2.add(next);
            }
        }
        if (arrayList2.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2208441BOt
    public final void LIZ(List data) {
        Iterable<C2208391BOo> arrayList;
        Intrinsics.checkNotNullParameter(data, "data");
        C2208401BOp c2208401BOp = null;
        if (Intrinsics.areEqual("homepage_home", "homepage_home")) {
            Iterator<C2208401BOp> it = this.LIZIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C2208401BOp next = it.next();
                if (Intrinsics.areEqual(next.LIZ, "homepage_home")) {
                    c2208401BOp = next;
                    break;
                }
            }
            C2208401BOp c2208401BOp2 = c2208401BOp;
            if (c2208401BOp2 != null) {
                c2208401BOp2.LIZLLL = data;
                return;
            }
            return;
        }
        Iterator<C2208401BOp> it2 = this.LIZIZ.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            C2208401BOp next2 = it2.next();
            if (Intrinsics.areEqual(next2.LIZ, "homepage_home")) {
                c2208401BOp = next2;
                break;
            }
        }
        C2208401BOp c2208401BOp3 = c2208401BOp;
        if (c2208401BOp3 == null || (arrayList = c2208401BOp3.LIZLLL) == null) {
            arrayList = new ArrayList();
        }
        for (C2208391BOo c2208391BOo : arrayList) {
            if (Intrinsics.areEqual(c2208391BOo.LIZ, "homepage_home")) {
                c2208391BOo.LJFF = data;
            }
        }
    }

    public C2208371BOm(C781740Uen defaultParams) {
        Intrinsics.checkNotNullParameter(defaultParams, "defaultParams");
        this.LIZ = defaultParams;
        List<C2208401BOp> listLIZ = C2208281BOd.LIZ();
        this.LIZIZ = listLIZ;
        ArrayList arrayList = new ArrayList();
        for (C2208401BOp c2208401BOp : listLIZ) {
            C2208401BOp c2208401BOp2 = new C2208401BOp(c2208401BOp.LIZ, c2208401BOp.LIZIZ);
            arrayList.add(c2208401BOp2);
            ArrayList arrayList2 = new ArrayList();
            List<C2208391BOo> list = c2208401BOp.LIZLLL;
            if (list != null) {
                for (C2208391BOo c2208391BOo : list) {
                    C2208391BOo c2208391BOo2 = new C2208391BOo(c2208391BOo.LIZ, c2208391BOo.LIZIZ, c2208391BOo.LIZJ, c2208391BOo.LIZLLL, false, 48);
                    arrayList2.add(c2208391BOo2);
                    ArrayList arrayList3 = new ArrayList();
                    List<C2208391BOo> list2 = c2208391BOo.LJFF;
                    if (list2 != null) {
                        for (C2208391BOo c2208391BOo3 : list2) {
                            arrayList3.add(new C2208391BOo(c2208391BOo3.LIZ, c2208391BOo3.LIZIZ, c2208391BOo3.LIZJ, c2208391BOo3.LIZLLL, false, 48));
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        c2208391BOo2.LJFF = arrayList3;
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                c2208401BOp2.LIZLLL = arrayList2;
            }
        }
        this.LIZJ = arrayList;
    }

    public final String LIZLLL(String tabId) {
        Object next;
        Object next2;
        List<C2208391BOo> list;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Iterator<T> it = this.LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C2208401BOp) next).LIZ, tabId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2208401BOp c2208401BOp = (C2208401BOp) next;
        if (c2208401BOp != null) {
            return c2208401BOp.LIZIZ;
        }
        Iterator<T> it2 = this.LIZIZ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (Intrinsics.areEqual(((C2208401BOp) next2).LIZ, "homepage_home")) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        C2208401BOp c2208401BOp2 = (C2208401BOp) next2;
        if (c2208401BOp2 != null && (list = c2208401BOp2.LIZLLL) != null) {
            for (C2208391BOo c2208391BOo : list) {
                if (Intrinsics.areEqual(c2208391BOo.LIZ, tabId)) {
                    return c2208391BOo.LIZIZ;
                }
                List<C2208391BOo> list2 = c2208391BOo.LJFF;
                if (list2 != null) {
                    for (C2208391BOo c2208391BOo2 : list2) {
                        if (Intrinsics.areEqual(c2208391BOo2.LIZ, tabId)) {
                            return c2208391BOo2.LIZIZ;
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // X.InterfaceC2208441BOt
    public final Pair<Boolean, Integer> LIZIZ(MultiTabChangeEvent.Reason reason, C781740Uen c781740Uen) {
        C781740Uen c781740Uen2 = c781740Uen;
        Intrinsics.checkNotNullParameter(reason, "reason");
        List<C2208401BOp> list = this.LIZIZ;
        List<C2208401BOp> list2 = this.LIZJ;
        if (C2208381BOn.LIZIZ(list, list2) == 0) {
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append("HomeTabEditManager");
            sb.append("]commit, data not changed");
            c1btg.LIZLLL("TabEdit", StringBuilderCache.release(sb));
            C2208381BOn.LIZ(0, 5);
            return new Pair<>(Boolean.TRUE, 5);
        }
        List listLIZ = C2208281BOd.LIZ();
        int iLIZIZ = C2208381BOn.LIZIZ(listLIZ, list2);
        if (iLIZIZ != 0) {
            C2208381BOn.LIZ(1, iLIZIZ);
            C1BTG c1btg2 = C1BTG.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('[');
            sb2.append("HomeTabEditManager");
            sb2.append("]commit, checkData failed");
            c1btg2.LIZLLL("TabEdit", StringBuilderCache.release(sb2));
            return new Pair<>(Boolean.FALSE, Integer.valueOf(iLIZIZ));
        }
        C2208381BOn.LIZ(0, 0);
        List<MultiTabChangeEvent> list3 = C2208361BOl.LIZ;
        if (c781740Uen2 == null) {
            c781740Uen2 = this.LIZ;
        }
        C2208361BOl.LJFF(list, reason, c781740Uen2, null, listLIZ, 8);
        return new Pair<>(Boolean.TRUE, 0);
    }
}
