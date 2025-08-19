package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker;
import com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy;
import com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B79, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B79 {
    public static void LIZ(PageLayoutStrategy pageLayoutStrategy) {
        Iterator<T> it = pageLayoutStrategy.LIZ().iterator();
        while (it.hasNext()) {
            ((ElementPacker) it.next()).clear();
        }
        pageLayoutStrategy.LJIIZILJ(C19910412oV.LIZ);
    }

    public static List LJI(List list) {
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

    public static List LIZIZ(List cards) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        ArrayList arrayList = new ArrayList();
        for (Object obj : cards) {
            if (obj instanceof InterfaceC942300aWH) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (CardUIUtilsKt.LIZLLL(((InterfaceC942300aWH) next).getAweme())) {
                arrayList2.add(next);
            }
        }
        List listTake = CollectionsKt___CollectionsKt.take(arrayList2, PageLayoutSetting.LJ());
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = listTake.iterator();
        while (it2.hasNext()) {
            Aweme aweme = ((InterfaceC942300aWH) it2.next()).getAweme();
            if (aweme != null) {
                arrayList3.add(aweme);
            }
        }
        return arrayList3;
    }

    public static List LIZJ(List cards) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        ArrayList arrayList = new ArrayList();
        for (Object obj : cards) {
            if (obj instanceof InterfaceC942300aWH) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (CardUIUtilsKt.LIZLLL(((InterfaceC942300aWH) next).getAweme())) {
                arrayList2.add(next);
            }
        }
        return CollectionsKt___CollectionsKt.take(arrayList2, PageLayoutSetting.LJ());
    }

    public static List<Aweme> LIZLLL(PageLayoutStrategy pageLayoutStrategy) {
        C19910412oV c19910412oV;
        int iIndexOf;
        C19910412oV c19910412oV2;
        ArrayList arrayList = new ArrayList();
        InterfaceC19910312oU interfaceC19910312oULIZLLL = pageLayoutStrategy.LIZLLL();
        if (!(interfaceC19910312oULIZLLL instanceof C19910412oV)) {
            if (interfaceC19910312oULIZLLL instanceof C19910212oT) {
                Iterator<T> it = pageLayoutStrategy.LIZ().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((ElementPacker) next).getKey(), ((C19910212oT) interfaceC19910312oULIZLLL).LIZ)) {
                        if (next != null && (iIndexOf = pageLayoutStrategy.LIZ().indexOf(next)) != -1) {
                            LJ(pageLayoutStrategy, pageLayoutStrategy.LIZLLL(), arrayList, pageLayoutStrategy.LIZ().subList(iIndexOf, pageLayoutStrategy.LIZ().size()));
                            if (Intrinsics.areEqual(pageLayoutStrategy.LIZLLL(), C19910412oV.LIZ)) {
                                do {
                                    c19910412oV2 = C19910412oV.LIZ;
                                    LJ(pageLayoutStrategy, c19910412oV2, arrayList, pageLayoutStrategy.LIZ());
                                } while (Intrinsics.areEqual(pageLayoutStrategy.LIZLLL(), c19910412oV2));
                            }
                        }
                    }
                }
                return arrayList;
            }
            throw new NoWhenBranchMatchedException();
        }
        do {
            c19910412oV = C19910412oV.LIZ;
            LJ(pageLayoutStrategy, c19910412oV, arrayList, pageLayoutStrategy.LIZ());
        } while (Intrinsics.areEqual(pageLayoutStrategy.LIZLLL(), c19910412oV));
        return arrayList;
    }

    public static List<C2Model> LJFF(PageLayoutStrategy pageLayoutStrategy, List<? extends Aweme> awemeList) {
        Object next;
        C2Model c2ModelLIZIZ;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        ArrayList arrayList = new ArrayList();
        for (Aweme aweme : awemeList) {
            Iterator<T> it = pageLayoutStrategy.LIZJ().iterator();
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

    public static void LJ(PageLayoutStrategy pageLayoutStrategy, InterfaceC19910312oU interfaceC19910312oU, ArrayList<Aweme> arrayList, List<? extends ElementPacker> list) {
        Iterator<? extends ElementPacker> it = list.iterator();
        while (it.hasNext()) {
            C1B7A c1b7aLJII = it.next().LJII(interfaceC19910312oU, false, AFLambdaS353S0000000_1.get$arr$(346));
            arrayList.addAll(c1b7aLJII.LIZ);
            interfaceC19910312oU = c1b7aLJII.LIZIZ;
            if (!Intrinsics.areEqual(interfaceC19910312oU, C19910412oV.LIZ)) {
                break;
            }
        }
        pageLayoutStrategy.LJIIZILJ(interfaceC19910312oU);
    }
}
