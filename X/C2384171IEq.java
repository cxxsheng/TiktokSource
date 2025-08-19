package X;

import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker;
import com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IEq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384171IEq {
    public static void LIZIZ(InterfaceC2384181IEr interfaceC2384181IEr) {
        Iterator<T> it = interfaceC2384181IEr.LIZ().iterator();
        while (it.hasNext()) {
            ((PadElementPacker) it.next()).clear();
        }
        interfaceC2384181IEr.LJIILL(C2384191IEs.LIZ);
    }

    public static List LJII(List list) {
        String aid;
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C2Model c2Model = (C2Model) obj;
            if (c2Model instanceof InterfaceC942300aWH) {
                Set<String> set = C1B0L.LIZ;
                Aweme aweme = ((InterfaceC942300aWH) c2Model).getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (!CollectionsKt___CollectionsKt.contains(C1B0L.LIZ, aid)) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public static List<Aweme> LJ(InterfaceC2384181IEr interfaceC2384181IEr) {
        int iIndexOf;
        ArrayList<Aweme> arrayList = new ArrayList<>();
        InterfaceC2384161IEp interfaceC2384161IEpLIZLLL = interfaceC2384181IEr.LIZLLL();
        if (interfaceC2384161IEpLIZLLL instanceof C2384191IEs) {
            interfaceC2384181IEr.LJII(arrayList);
            interfaceC2384181IEr.LJIILIIL(arrayList);
        } else {
            if (interfaceC2384161IEpLIZLLL instanceof C2384201IEt) {
                interfaceC2384181IEr.LJIILIIL(arrayList);
                return arrayList;
            }
            if (interfaceC2384161IEpLIZLLL instanceof C1920240zxb) {
                Iterator<T> it = interfaceC2384181IEr.LIZ().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((PadElementPacker) next).getKey(), ((C1920240zxb) interfaceC2384161IEpLIZLLL).LIZ)) {
                        if (next != null && (iIndexOf = interfaceC2384181IEr.LIZ().indexOf(next)) != -1) {
                            interfaceC2384181IEr.LJFF(interfaceC2384181IEr.LIZLLL(), arrayList, interfaceC2384181IEr.LIZ().subList(iIndexOf, interfaceC2384181IEr.LIZ().size()));
                            if (Intrinsics.areEqual(interfaceC2384181IEr.LIZLLL(), C2384201IEt.LIZ)) {
                                interfaceC2384181IEr.LJIILIIL(arrayList);
                                return arrayList;
                            }
                        }
                    }
                }
            } else {
                if (interfaceC2384161IEpLIZLLL instanceof C1920250zxc) {
                    interfaceC2384181IEr.LJIILIIL(arrayList);
                    return arrayList;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return arrayList;
    }

    public static void LIZLLL(InterfaceC2384181IEr interfaceC2384181IEr, ArrayList<Aweme> list) {
        C2384201IEt c2384201IEt;
        Intrinsics.checkNotNullParameter(list, "list");
        do {
            c2384201IEt = C2384201IEt.LIZ;
            interfaceC2384181IEr.LJFF(c2384201IEt, list, interfaceC2384181IEr.LIZ());
        } while (Intrinsics.areEqual(interfaceC2384181IEr.LIZLLL(), c2384201IEt));
    }

    public static void LIZJ(InterfaceC2384181IEr interfaceC2384181IEr, ArrayList<Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator<PadElementPacker> it = interfaceC2384181IEr.LIZ().iterator();
        while (it.hasNext()) {
            C1CY7 c1cy7LJIILJJIL = it.next().LJIILJJIL(C2384191IEs.LIZ, null);
            list.addAll(c1cy7LJIILJJIL.LIZ);
            if (!Intrinsics.areEqual(c1cy7LJIILJJIL.LIZIZ, C2384201IEt.LIZ)) {
                break;
            }
        }
        interfaceC2384181IEr.LJIILL(C2384201IEt.LIZ);
        interfaceC2384181IEr.LJIIL(true);
    }

    public static List<Aweme> LIZ(InterfaceC2384181IEr interfaceC2384181IEr, List<? extends Aweme> awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        for (PadElementPacker padElementPacker : interfaceC2384181IEr.LIZ()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : awemeList) {
                Boolean boolValueOf = Boolean.valueOf(padElementPacker.LIZJ((Aweme) obj));
                Object arrayList = linkedHashMap.get(boolValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(boolValueOf, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            if (padElementPacker.LJII()) {
                ConcurrentLinkedDeque<Aweme> list = padElementPacker.getList();
                List listEmptyList = (List) linkedHashMap.get(Boolean.TRUE);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                list.addAll(listEmptyList);
            } else {
                padElementPacker.LJIIJJI();
            }
            awemeList = (List) linkedHashMap.get(Boolean.FALSE);
            if (awemeList == null) {
                awemeList = CollectionsKt__CollectionsKt.emptyList();
            }
        }
        return interfaceC2384181IEr.LJIIJ();
    }

    public static List<C2Model> LJI(InterfaceC2384181IEr interfaceC2384181IEr, List<? extends Aweme> awemeList) {
        Object next;
        C2Model c2ModelLIZIZ;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        ArrayList arrayList = new ArrayList();
        for (Aweme aweme : awemeList) {
            Iterator<T> it = interfaceC2384181IEr.LIZJ().iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
            } while (!((ICardTransformer) next).isMeetCondition(aweme));
            ICardTransformer iCardTransformer = (ICardTransformer) next;
            if (iCardTransformer != null && (c2ModelLIZIZ = iCardTransformer.LIZIZ(aweme)) != null) {
                arrayList.add(c2ModelLIZIZ);
            }
        }
        return arrayList;
    }

    public static void LJFF(InterfaceC2384181IEr interfaceC2384181IEr, InterfaceC2384161IEp initState, ArrayList<Aweme> list, List<? extends PadElementPacker> packers) {
        Intrinsics.checkNotNullParameter(initState, "initState");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(packers, "packers");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends PadElementPacker> it = packers.iterator();
        while (true) {
            if (it.hasNext()) {
                C1CY7 c1cy7LJIILJJIL = it.next().LJIILJJIL(initState, null);
                arrayList.addAll(c1cy7LJIILJJIL.LIZ);
                initState = c1cy7LJIILJJIL.LIZIZ;
                if ((initState instanceof C1920250zxc) && ((C1920250zxc) initState).LIZ) {
                    Iterator<? extends PadElementPacker> it2 = packers.iterator();
                    while (it2.hasNext()) {
                        it2.next().LJIIJ();
                    }
                }
            } else {
                C2384211IEu c2384211IEu = C2384211IEu.LIZIZ;
                DuxWindowAdaptManager.INSTANCE.getClass();
                c2384211IEu.LJIILIIL(DuxWindowAdaptManager.LJI(null).getWidth(), arrayList, interfaceC2384181IEr.LJIILJJIL(), interfaceC2384181IEr.getType().getValue());
                interfaceC2384181IEr.LJIIL(false);
                list.addAll(arrayList);
                Iterator<? extends PadElementPacker> it3 = packers.iterator();
                while (it3.hasNext()) {
                    it3.next().LJIILIIL();
                }
            }
        }
        interfaceC2384181IEr.LJIILL(initState);
    }
}
