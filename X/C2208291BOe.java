package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BOe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208291BOe extends AbstractC2208321BOh {
    public volatile List<C2208231BNy> LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2208291BOe(String uid) {
        super(uid);
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    public static List LIZ(List list) {
        Object next;
        ArrayList arrayList;
        List<C2208391BOo> list2;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C2208401BOp) next).LIZ, "homepage_home")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2208401BOp c2208401BOp = (C2208401BOp) next;
        if (c2208401BOp != null && (list2 = c2208401BOp.LIZLLL) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : list2) {
                if (true ^ Intrinsics.areEqual(((C2208391BOo) obj).LIZ, "homepage_more")) {
                    arrayList3.add(obj);
                }
            }
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                C2208391BOo c2208391BOo = (C2208391BOo) it2.next();
                String str = c2208391BOo.LIZ;
                if (str == null) {
                    str = "";
                }
                C1BOZ c1boz = new C1BOZ(str, Boolean.valueOf(c2208391BOo.LIZLLL), null);
                List<C2208391BOo> list3 = c2208391BOo.LJFF;
                if (list3 != null && !list3.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    List<C2208391BOo> list4 = c2208391BOo.LJFF;
                    if (list4 != null) {
                        for (C2208391BOo c2208391BOo2 : list4) {
                            String str2 = c2208391BOo2.LIZ;
                            if (str2 == null) {
                                str2 = "";
                            }
                            arrayList4.add(new C2208251BOa(str2, Boolean.valueOf(c2208391BOo2.LIZLLL)));
                        }
                    }
                    c1boz.LIZJ(arrayList4);
                }
                arrayList.add(c1boz);
            }
        } else {
            arrayList = new ArrayList();
        }
        arrayList2.addAll(arrayList);
        ArrayList arrayList5 = new ArrayList();
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            C2208401BOp c2208401BOp2 = (C2208401BOp) it3.next();
            C1BOY c1boy = new C1BOY(c2208401BOp2.LIZ, Boolean.TRUE, null);
            if (Intrinsics.areEqual(c2208401BOp2.LIZ, "homepage_home")) {
                c1boy.LIZLLL(arrayList2);
            }
            arrayList5.add(c1boy);
        }
        return arrayList5;
    }
}
