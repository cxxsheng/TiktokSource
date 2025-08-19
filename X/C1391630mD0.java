package X;

import com.ss.android.ugc.aweme.data.ItemBeautyDownloadState;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mD0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391630mD0 {
    public static final List<C1391640mD1> LIZJ(C698360RKt c698360RKt) {
        Intrinsics.checkNotNullParameter(c698360RKt, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = c698360RKt.LIZ.iterator();
        while (it.hasNext()) {
            for (C1391640mD1 c1391640mD1 : ((C1391680mD5) it.next()).LIZJ) {
                arrayList.add(c1391640mD1);
                if (c1391640mD1.LJIIJJI()) {
                    Iterator<T> it2 = c1391640mD1.LIZJ.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(it2.next());
                    }
                }
            }
        }
        return arrayList;
    }

    public static final C1391640mD1 LJ(C698360RKt c698360RKt) {
        List<C1391640mD1> list;
        Object next;
        Intrinsics.checkNotNullParameter(c698360RKt, "<this>");
        C1391680mD5 c1391680mD5 = (C1391680mD5) CollectionsKt___CollectionsKt.firstOrNull((List) c698360RKt.LIZ);
        if (c1391680mD5 != null && (list = c1391680mD5.LIZJ) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C1391640mD1) next).LJIILIIL()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1391640mD1 c1391640mD1 = (C1391640mD1) next;
            if (c1391640mD1 != null) {
                List<C1391640mD1> list2 = c1391640mD1.LIZJ;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    if (!((C1391640mD1) obj).LJIILLIIL()) {
                        arrayList.add(obj);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C1391640mD1 c1391640mD12 = (C1391640mD1) it2.next();
                    if (c1391640mD12.LJ.LIZ) {
                        return c1391640mD12;
                    }
                }
            }
        }
        return null;
    }

    public static final C1391640mD1 LJFF(C1391680mD5 c1391680mD5) {
        Object next;
        Intrinsics.checkNotNullParameter(c1391680mD5, "<this>");
        Iterator<T> it = c1391680mD5.LIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1391640mD1) next).LJIILIIL()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1391640mD1 c1391640mD1 = (C1391640mD1) next;
        if (c1391640mD1 != null) {
            List<C1391640mD1> list = c1391640mD1.LIZJ;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((C1391640mD1) obj).LJIILLIIL()) {
                    arrayList.add(obj);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C1391640mD1 c1391640mD12 = (C1391640mD1) it2.next();
                if (c1391640mD12.LJ.LIZ) {
                    return c1391640mD12;
                }
            }
        }
        return null;
    }

    public static final boolean LJI(C698360RKt c698360RKt) {
        List<C1391640mD1> list;
        Intrinsics.checkNotNullParameter(c698360RKt, "<this>");
        C1391680mD5 c1391680mD5 = (C1391680mD5) CollectionsKt___CollectionsKt.firstOrNull((List) c698360RKt.LIZ);
        if (c1391680mD5 != null && (list = c1391680mD5.LIZJ) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (true ^ ((C1391640mD1) obj).LJIIZILJ()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1391640mD1 c1391640mD1 = (C1391640mD1) it.next();
                if (c1391640mD1.LJIIJJI()) {
                    Iterator<T> it2 = c1391640mD1.LIZJ.iterator();
                    while (it2.hasNext()) {
                        C1391540mCr c1391540mCr = ((C1391640mD1) it2.next()).LJ;
                        if (c1391540mCr.LIZ && c1391540mCr.LJII.LIZIZ != 0) {
                            return true;
                        }
                    }
                } else if (c1391640mD1.LJ.LJII.LIZIZ != 0) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static final List<C1391640mD1> LIZLLL(C698360RKt c698360RKt) {
        List<C1391640mD1> list;
        Intrinsics.checkNotNullParameter(c698360RKt, "<this>");
        ArrayList arrayList = new ArrayList();
        C1391680mD5 c1391680mD5 = (C1391680mD5) CollectionsKt___CollectionsKt.firstOrNull((List) c698360RKt.LIZ);
        if (c1391680mD5 != null && (list = c1391680mD5.LIZJ) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (true ^ ((C1391640mD1) obj).LJIIZILJ()) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C1391640mD1 c1391640mD1 = (C1391640mD1) it.next();
                if (c1391640mD1.LJIIJJI()) {
                    Iterator<T> it2 = c1391640mD1.LIZJ.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Object next = it2.next();
                            C1391540mCr c1391540mCr = ((C1391640mD1) next).LJ;
                            if (c1391540mCr.LIZ && c1391540mCr.LJII.LIZIZ != 0) {
                                if (next != null) {
                                    arrayList.add(next);
                                }
                            }
                        }
                    }
                } else if (c1391640mD1.LJ.LJII.LIZIZ != 0) {
                    arrayList.add(c1391640mD1);
                }
            }
        }
        return arrayList;
    }

    public static final boolean LJII(C1391680mD5 c1391680mD5) {
        Object next;
        Intrinsics.checkNotNullParameter(c1391680mD5, "<this>");
        C1391640mD1 c1391640mD1LJFF = LJFF(c1391680mD5);
        if (c1391640mD1LJFF == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        List<C1391640mD1> list = c1391680mD5.LIZJ;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (true ^ ((C1391640mD1) obj).LJIIZILJ()) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C1391640mD1 c1391640mD1 = (C1391640mD1) it.next();
            if (c1391640mD1.LJIIJJI()) {
                Iterator<T> it2 = c1391640mD1.LIZJ.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object next2 = it2.next();
                        C1391540mCr c1391540mCr = ((C1391640mD1) next2).LJ;
                        if (c1391540mCr.LIZ && c1391540mCr.LJII.LIZIZ != 0) {
                            if (next2 != null) {
                                arrayList.add(next2);
                            }
                        }
                    }
                }
            } else if (c1391640mD1.LJ.LJII.LIZIZ != 0) {
                arrayList.add(c1391640mD1);
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            C1391640mD1 c1391640mD12 = (C1391640mD1) it3.next();
            List<C1392110mDm> listLIZ = c1391640mD1LJFF.LIZLLL.LIZ();
            if (listLIZ != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : listLIZ) {
                    if (((C1392110mDm) obj2).LJI() != 0) {
                        arrayList3.add(obj2);
                    }
                }
                Iterator it4 = arrayList3.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next = it4.next();
                        if (Intrinsics.areEqual(((C1392110mDm) next).LIZLLL(), c1391640mD12.LJIIIIZZ())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1392110mDm c1392110mDm = (C1392110mDm) next;
                if (c1392110mDm == null || c1391640mD12.LJ.LJII.LIZIZ != ((int) ((C1392210mDw.LIZ(c1392110mDm, c1392110mDm.LJI()) * c1391640mD1LJFF.LJ.LJII.LIZIZ) / 100.0f))) {
                }
            }
            return true;
        }
        return false;
    }

    public static final void LJIIIIZZ(C698360RKt c698360RKt) {
        List<C1391640mD1> list;
        int i;
        Object obj;
        C1392110mDm c1392110mDm;
        int iIntValue;
        List<C1392110mDm> listLIZ;
        List<C1392110mDm> listLIZ2;
        Intrinsics.checkNotNullParameter(c698360RKt, "<this>");
        C1391680mD5 c1391680mD5 = (C1391680mD5) CollectionsKt___CollectionsKt.firstOrNull((List) c698360RKt.LIZ);
        if (c1391680mD5 != null && (list = c1391680mD5.LIZJ) != null) {
            for (C1391640mD1 c1391640mD1 : list) {
                C698400RKx c698400RKx = c1391640mD1.LJ.LJII;
                if (c1391640mD1.LJIIZILJ() && (listLIZ2 = c1391640mD1.LIZLLL.LIZ()) != null && !listLIZ2.isEmpty()) {
                    i = 100;
                } else {
                    i = 0;
                }
                c698400RKx.LIZIZ = i;
                C1391540mCr c1391540mCr = c1391640mD1.LJ;
                c1391540mCr.LJ = false;
                c1391540mCr.LIZ = false;
                if (c1391640mD1.LJIIJJI()) {
                    Iterator<T> it = c1391640mD1.LIZJ.iterator();
                    while (true) {
                        obj = null;
                        numValueOf = null;
                        Integer numValueOf = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        C1391640mD1 c1391640mD12 = (C1391640mD1) it.next();
                        if (c1391640mD12.LJIIZILJ() && (listLIZ = c1391640mD12.LIZLLL.LIZ()) != null && !listLIZ.isEmpty()) {
                            numValueOf = 100;
                        } else {
                            List<C1392110mDm> listLIZ3 = c1391640mD12.LIZLLL.LIZ();
                            if (listLIZ3 != null && (c1392110mDm = (C1392110mDm) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ3)) != null) {
                                numValueOf = Integer.valueOf((int) C1392210mDw.LIZ(c1392110mDm, c1392110mDm.LJI()));
                            }
                        }
                        C698400RKx c698400RKx2 = c1391640mD12.LJ.LJII;
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        c698400RKx2.LIZIZ = iIntValue;
                        C1391540mCr c1391540mCr2 = c1391640mD12.LJ;
                        c1391540mCr2.LJ = false;
                        c1391540mCr2.LIZ = false;
                    }
                    Iterator<T> it2 = c1391640mD1.LIZJ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (((C1391640mD1) next).LIZIZ.LIZIZ()) {
                            obj = next;
                            break;
                        }
                    }
                    C1391640mD1 c1391640mD13 = (C1391640mD1) obj;
                    if (c1391640mD13 == null) {
                        c1391640mD13 = (C1391640mD1) CollectionsKt___CollectionsKt.first((List) c1391640mD1.LIZJ);
                    }
                    c1391640mD13.LJ.LIZ = true;
                }
            }
        }
    }

    public static final void LJIIIZ(C1391680mD5 c1391680mD5) {
        Object next;
        ArrayList arrayList;
        int i;
        int iIndexOf;
        Object next2;
        boolean z;
        Object next3;
        boolean z2;
        C1391540mCr c1391540mCr;
        C1391540mCr c1391540mCr2;
        List<C1391640mD1> list;
        Intrinsics.checkNotNullParameter(c1391680mD5, "<this>");
        Iterator<T> it = c1391680mD5.LIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1391640mD1) next).LJIILIIL()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1391640mD1 c1391640mD1 = (C1391640mD1) next;
        if (c1391640mD1 != null && (list = c1391640mD1.LIZJ) != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((C1391640mD1) obj).LJIILLIIL()) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        C1391640mD1 c1391640mD1LJFF = LJFF(c1391680mD5);
        if (c1391640mD1LJFF != null && arrayList != null && !arrayList.isEmpty() && arrayList.size() >= 2) {
            iIndexOf = arrayList.indexOf(c1391640mD1LJFF);
            if (iIndexOf == arrayList.size() - 1) {
                i = iIndexOf;
                iIndexOf--;
            } else {
                i = iIndexOf + 1;
            }
        } else {
            i = 1;
            iIndexOf = 0;
        }
        if (arrayList != null && !arrayList.isEmpty() && arrayList.size() >= 2) {
            List<C1391640mD1> list2 = c1391680mD5.LIZJ;
            Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
            effect.setEffectId("external_style_id_v1");
            effect.setResourceId(((C1391640mD1) arrayList.get(iIndexOf)).LIZ.getResourceId());
            effect.setName(((C1391640mD1) arrayList.get(iIndexOf)).LIZ.getName());
            effect.setIconUrl(((C1391640mD1) arrayList.get(iIndexOf)).LIZ.getIconUrl());
            effect.setUnzipPath(((C1391640mD1) arrayList.get(iIndexOf)).LIZ.getUnzipPath());
            effect.setExtra(((C1391640mD1) arrayList.get(iIndexOf)).LIZ.getExtra());
            C1391650mD2 c1391650mD2 = ((C1391640mD1) arrayList.get(iIndexOf)).LIZIZ;
            C1391670mD4 c1391670mD4 = ((C1391640mD1) arrayList.get(iIndexOf)).LIZLLL;
            C698400RKx c698400RKx = ((C1391640mD1) arrayList.get(iIndexOf)).LJ.LJII;
            ItemBeautyDownloadState itemBeautyDownloadState = ((C1391640mD1) arrayList.get(iIndexOf)).LJ.LJIIIIZZ;
            boolean z3 = ((C1391640mD1) arrayList.get(iIndexOf)).LJ.LIZ;
            boolean z4 = ((C1391640mD1) arrayList.get(iIndexOf)).LJ.LJI;
            Iterator<T> it2 = c1391680mD5.LIZJ.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (Intrinsics.areEqual(((C1391640mD1) next2).LIZ.getEffectId(), "external_style_id_v1")) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            C1391640mD1 c1391640mD12 = (C1391640mD1) next2;
            if (c1391640mD12 != null && (c1391540mCr2 = c1391640mD12.LJ) != null) {
                z = c1391540mCr2.LIZIZ;
            } else {
                z = true;
            }
            list2.set(1, new C1391640mD1(effect, c1391650mD2, null, c1391670mD4, new C1391540mCr(z, z3, ((C1391640mD1) arrayList.get(iIndexOf)).LJ.LJFF, z4, c698400RKx, itemBeautyDownloadState, 13), 4));
            List<C1391640mD1> list3 = c1391680mD5.LIZJ;
            Effect effect2 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
            effect2.setEffectId("external_style_id_v2");
            effect2.setResourceId(((C1391640mD1) arrayList.get(i)).LIZ.getResourceId());
            effect2.setName(((C1391640mD1) arrayList.get(i)).LIZ.getName());
            effect2.setIconUrl(((C1391640mD1) arrayList.get(i)).LIZ.getIconUrl());
            effect2.setUnzipPath(((C1391640mD1) arrayList.get(i)).LIZ.getUnzipPath());
            effect2.setExtra(((C1391640mD1) arrayList.get(i)).LIZ.getExtra());
            C1391650mD2 c1391650mD22 = ((C1391640mD1) arrayList.get(i)).LIZIZ;
            C1391670mD4 c1391670mD42 = ((C1391640mD1) arrayList.get(i)).LIZLLL;
            C698400RKx c698400RKx2 = ((C1391640mD1) arrayList.get(i)).LJ.LJII;
            ItemBeautyDownloadState itemBeautyDownloadState2 = ((C1391640mD1) arrayList.get(i)).LJ.LJIIIIZZ;
            boolean z5 = ((C1391640mD1) arrayList.get(i)).LJ.LIZ;
            boolean z6 = ((C1391640mD1) arrayList.get(i)).LJ.LJI;
            Iterator<T> it3 = c1391680mD5.LIZJ.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next3 = it3.next();
                    if (Intrinsics.areEqual(((C1391640mD1) next3).LIZ.getEffectId(), "external_style_id_v2")) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            C1391640mD1 c1391640mD13 = (C1391640mD1) next3;
            if (c1391640mD13 != null && (c1391540mCr = c1391640mD13.LJ) != null) {
                z2 = c1391540mCr.LIZIZ;
            } else {
                z2 = true;
            }
            list3.set(2, new C1391640mD1(effect2, c1391650mD22, null, c1391670mD42, new C1391540mCr(z2, z5, ((C1391640mD1) arrayList.get(iIndexOf)).LJ.LJFF, z6, c698400RKx2, itemBeautyDownloadState2, 13), 4));
        }
    }

    public static final C1391640mD1 LIZIZ(C1391680mD5 c1391680mD5, String resourceId) {
        Intrinsics.checkNotNullParameter(c1391680mD5, "<this>");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Iterator<T> it = c1391680mD5.LIZJ.iterator();
        while (true) {
            Object obj = null;
            if (it.hasNext()) {
                C1391640mD1 c1391640mD1 = (C1391640mD1) it.next();
                if (Intrinsics.areEqual(c1391640mD1.LJIIIIZZ(), resourceId)) {
                    return c1391640mD1;
                }
                if (c1391640mD1.LJIIJJI()) {
                    Iterator<T> it2 = c1391640mD1.LIZJ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (Intrinsics.areEqual(((C1391640mD1) next).LJIIIIZZ(), resourceId)) {
                            obj = next;
                            break;
                        }
                    }
                    C1391640mD1 c1391640mD12 = (C1391640mD1) obj;
                    if (c1391640mD12 != null) {
                        return c1391640mD12;
                    }
                }
            } else {
                Iterator<T> it3 = c1391680mD5.LIZLLL.iterator();
                while (it3.hasNext()) {
                    C1391640mD1 c1391640mD1LIZIZ = ((C1391680mD5) it3.next()).LIZIZ(resourceId);
                    if (c1391640mD1LIZIZ != null) {
                        return c1391640mD1LIZIZ;
                    }
                }
                return null;
            }
        }
    }

    public static C1391640mD1 LIZ(int i, String effectId, String name, String str, String str2, List list) {
        String resourceId = str2;
        List itemChildren = list;
        String str3 = str;
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            itemChildren = CollectionsKt__CollectionsKt.emptyList();
        }
        if ((i & 16) != 0) {
            resourceId = "";
        }
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(itemChildren, "itemChildren");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        effect.setEffect_id(effectId);
        effect.setResource_id(resourceId);
        effect.setName(name);
        effect.setParentId(str3);
        return new C1391640mD1(effect, new C1391650mD2(false, null, false, true), itemChildren, null, null, 24);
    }
}
