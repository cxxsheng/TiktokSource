package X;

import com.ss.android.ugc.aweme.property.EditPageAddBeauty;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mCz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391620mCz {
    public static final boolean LIZ(C698360RKt c698360RKt) {
        Intrinsics.checkNotNullParameter(c698360RKt, "<this>");
        C1391640mD1 c1391640mD1LJ = C1391630mD0.LJ(c698360RKt);
        if (c1391640mD1LJ == null) {
            return false;
        }
        Iterator it = ((ArrayList) C1391630mD0.LIZLLL(c698360RKt)).iterator();
        while (it.hasNext()) {
            C1391640mD1 c1391640mD1 = (C1391640mD1) it.next();
            List<C1392110mDm> listLIZ = c1391640mD1LJ.LIZLLL.LIZ();
            Object obj = null;
            if (listLIZ != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listLIZ) {
                    if (((C1392110mDm) obj2).LJI() != 0) {
                        arrayList.add(obj2);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (Intrinsics.areEqual(((C1392110mDm) next).LIZLLL(), c1391640mD1.LJIIIIZZ())) {
                        obj = next;
                        break;
                    }
                }
                C1392110mDm c1392110mDm = (C1392110mDm) obj;
                if (c1392110mDm == null || c1391640mD1.LJ.LJII.LIZIZ != ((int) ((C1392210mDw.LIZ(c1392110mDm, c1392110mDm.LJI()) * c1391640mD1LJ.LJ.LJII.LIZIZ) / 100.0f))) {
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(C698360RKt c698360RKt) {
        List<C1392110mDm> listLIZ;
        C1391640mD1 c1391640mD1LIZIZ;
        Intrinsics.checkNotNullParameter(c698360RKt, "<this>");
        C1391640mD1 c1391640mD1LJ = C1391630mD0.LJ(c698360RKt);
        if (c1391640mD1LJ != null && (listLIZ = c1391640mD1LJ.LIZLLL.LIZ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZ) {
                if (((C1392110mDm) obj).LJI() != 0) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1392110mDm c1392110mDm = (C1392110mDm) it.next();
                C1391680mD5 c1391680mD5 = (C1391680mD5) CollectionsKt___CollectionsKt.firstOrNull((List) c698360RKt.LIZ);
                if (c1391680mD5 != null && (c1391640mD1LIZIZ = C1391630mD0.LIZIZ(c1391680mD5, c1392110mDm.LIZLLL())) != null) {
                    if (c1391640mD1LIZIZ.LJIIIZ()) {
                        C1391540mCr c1391540mCr = c1391640mD1LIZIZ.LJ;
                        if (!c1391540mCr.LIZ || c1391540mCr.LJII.LIZIZ != ((int) ((C1392210mDw.LIZ(c1392110mDm, c1392110mDm.LJI()) * c1391640mD1LJ.LJ.LJII.LIZIZ) / 100.0f))) {
                            return true;
                        }
                    } else if (c1391640mD1LIZIZ.LJ.LJII.LIZIZ != ((int) ((C1392210mDw.LIZ(c1392110mDm, c1392110mDm.LJI()) * c1391640mD1LJ.LJ.LJII.LIZIZ) / 100.0f))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final void LIZJ(C698360RKt c698360RKt) {
        C1391640mD1 c1391640mD1LJ;
        C1391640mD1 c1391640mD1LJ2;
        List<C1391640mD1> list;
        int i;
        List<C1391640mD1> list2;
        List<C1391640mD1> list3;
        Intrinsics.checkNotNullParameter(c698360RKt, "<this>");
        if (EditPageAddBeauty.LIZJ() && (c1391640mD1LJ = C1391630mD0.LJ(c698360RKt)) != null && (c1391640mD1LJ2 = c1391640mD1LJ.LJ(c698360RKt)) != null && (list = c1391640mD1LJ2.LIZJ) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((C1391640mD1) obj).LJIILLIIL()) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty() && arrayList.size() >= 2) {
                int iIndexOf = arrayList.indexOf(c1391640mD1LJ);
                if (iIndexOf == arrayList.size() - 1) {
                    i = iIndexOf;
                    iIndexOf--;
                } else {
                    i = iIndexOf + 1;
                }
                C1391680mD5 c1391680mD5 = (C1391680mD5) CollectionsKt___CollectionsKt.firstOrNull((List) c698360RKt.LIZ);
                if (c1391680mD5 != null && (list3 = c1391680mD5.LIZJ) != null) {
                    Effect effect = (Effect) C2325508x8.LIZ(C2325508x8.LIZJ(((C1391640mD1) arrayList.get(iIndexOf)).LIZ), Effect.class);
                    effect.setEffectId("external_style_id_v1");
                    effect.setParentId(null);
                    list3.set(1, new C1391640mD1(effect, ((C1391640mD1) arrayList.get(iIndexOf)).LIZIZ, null, ((C1391640mD1) arrayList.get(iIndexOf)).LIZLLL, new C1391540mCr(false, ((C1391640mD1) arrayList.get(iIndexOf)).LJ.LIZ, ((C1391640mD1) arrayList.get(iIndexOf)).LJ.LJFF, true, ((C1391640mD1) arrayList.get(iIndexOf)).LJ.LJII, ((C1391640mD1) arrayList.get(iIndexOf)).LJ.LJIIIIZZ, 15), 4));
                }
                C1391680mD5 c1391680mD52 = (C1391680mD5) CollectionsKt___CollectionsKt.firstOrNull((List) c698360RKt.LIZ);
                if (c1391680mD52 != null && (list2 = c1391680mD52.LIZJ) != null) {
                    Effect effect2 = (Effect) C2325508x8.LIZ(C2325508x8.LIZJ(((C1391640mD1) arrayList.get(i)).LIZ), Effect.class);
                    effect2.setEffectId("external_style_id_v2");
                    effect2.setParentId(null);
                    list2.set(2, new C1391640mD1(effect2, ((C1391640mD1) arrayList.get(i)).LIZIZ, null, ((C1391640mD1) arrayList.get(i)).LIZLLL, new C1391540mCr(false, ((C1391640mD1) arrayList.get(i)).LJ.LIZ, ((C1391640mD1) arrayList.get(i)).LJ.LJFF, true, ((C1391640mD1) arrayList.get(i)).LJ.LJII, ((C1391640mD1) arrayList.get(i)).LJ.LJIIIIZZ, 15), 4));
                }
            }
        }
    }
}
