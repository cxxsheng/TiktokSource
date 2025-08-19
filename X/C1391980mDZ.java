package X;

import com.ss.android.ugc.aweme.CKBeautyContextImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mDZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391980mDZ {
    public final CKBeautyContextImpl LIZ;
    public final InterfaceC1392000mDb LIZIZ;
    public final InterfaceC1392020mDd LIZJ;

    public final void LIZJ(C1391640mD1 beauty) {
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        if (!beauty.LJIIJJI() && this.LIZIZ.LJIIJ(beauty)) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.LIZIZ.LJIJJLI(beauty));
            this.LIZJ.LJI(arrayList);
        }
    }

    public final void LIZLLL(C698360RKt c698360RKt) {
        InterfaceC1392000mDb interfaceC1392000mDb = this.LIZIZ;
        if (c698360RKt == null) {
            c698360RKt = this.LIZ.LIZ();
        }
        List<C700880RUl> listLIZLLL = interfaceC1392000mDb.LIZLLL(c698360RKt);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZLLL) {
            if (!Intrinsics.areEqual(((C700880RUl) obj).LJFF, 0.0f)) {
                arrayList.add(obj);
            }
        }
        this.LIZJ.LJFF(arrayList);
    }

    public final void LJFF(List<C1391640mD1> beautyList) {
        Intrinsics.checkNotNullParameter(beautyList, "beautyList");
        ArrayList arrayList = new ArrayList();
        Iterator<C1391640mD1> it = beautyList.iterator();
        while (it.hasNext()) {
            arrayList.addAll(this.LIZIZ.LJIJJLI(it.next()));
        }
        this.LIZJ.LIZJ(arrayList);
    }

    public final void LJ(List<C1391640mD1> beautyList) {
        Intrinsics.checkNotNullParameter(beautyList, "beautyList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = beautyList.iterator();
        while (it.hasNext()) {
            List<C700880RUl> listLJIJJ = this.LIZIZ.LJIJJ((C1391640mD1) it.next());
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listLJIJJ) {
                if (!Intrinsics.areEqual(((C700880RUl) obj).LJFF, 0.0f)) {
                    arrayList3.add(obj);
                }
            }
            arrayList.addAll(arrayList3);
        }
        C1391680mD5 c1391680mD5LJJIFFI = this.LIZIZ.LJJIFFI();
        if (c1391680mD5LJJIFFI != null) {
            arrayList2.addAll(this.LIZIZ.LJIIL(c1391680mD5LJJIFFI));
        }
        this.LIZJ.LJIIIZ(arrayList2, arrayList);
    }

    public final void LIZ(C1391640mD1 beauty) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        if (!beauty.LJIIJJI() && this.LIZIZ.LJIIJ(beauty)) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.LIZIZ.LJIJJLI(beauty));
            if (beauty.LJIIIZ()) {
                if (beauty.LJIIIZ()) {
                    ArrayList arrayList2 = new ArrayList();
                    listEmptyList = arrayList2;
                    if (beauty.LJIIIZ()) {
                        C1391640mD1 c1391640mD1LJ = beauty.LJ(this.LIZ.LIZ());
                        listEmptyList = arrayList2;
                        if (c1391640mD1LJ != null) {
                            List<C1391640mD1> list = c1391640mD1LJ.LIZJ;
                            listEmptyList = arrayList2;
                            if (list != null) {
                                arrayList2.addAll(list);
                                listEmptyList = arrayList2;
                            }
                        }
                    }
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Object obj = null;
                if (!listEmptyList.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = listEmptyList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        C1391640mD1 c1391640mD1 = (C1391640mD1) next;
                        if (c1391640mD1.LJ.LIZ && !Intrinsics.areEqual(c1391640mD1.LJI(), beauty.LJI())) {
                            obj = next;
                            break;
                        }
                    }
                    C1391640mD1 c1391640mD12 = (C1391640mD1) obj;
                    if (c1391640mD12 != null) {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.addAll(this.LIZIZ.LJIJJLI(c1391640mD12));
                        arrayList3.addAll(arrayList4);
                        this.LIZJ.LJIIIZ(arrayList3, arrayList);
                        return;
                    }
                }
            }
            this.LIZJ.LIZ(arrayList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    public final void LIZIZ(C1391680mD5 beautyMode, boolean z) {
        ?? EmptyList;
        Object next;
        Intrinsics.checkNotNullParameter(beautyMode, "beautyMode");
        List<C700880RUl> listLJJI = this.LIZIZ.LJJI(beautyMode);
        C1391680mD5 c1391680mD5 = null;
        if (beautyMode.LJ()) {
            EmptyList = new ArrayList();
            for (C1391680mD5 c1391680mD52 : this.LIZ.LIZ().LIZ) {
                Iterator it = c1391680mD52.LIZLLL.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next2 = it.next();
                        if (Intrinsics.areEqual(next2, beautyMode)) {
                            if (next2 != null) {
                                EmptyList.addAll(c1391680mD52.LIZLLL);
                            }
                        }
                    }
                }
            }
        } else if (beautyMode.LIZIZ.LIZIZ()) {
            EmptyList = new ArrayList();
            if (beautyMode.LIZIZ.LIZIZ()) {
                Iterator it2 = this.LIZ.LIZ().LIZ.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(((C1391680mD5) next).LIZ.LIZIZ, beautyMode.LIZ.LIZIZ)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1391680mD5 c1391680mD53 = (C1391680mD5) next;
                if (c1391680mD53 != null) {
                    EmptyList.addAll(c1391680mD53.LIZLLL);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (!EmptyList.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            if (z) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : EmptyList) {
                    if (!Intrinsics.areEqual(obj, beautyMode)) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    arrayList.addAll(this.LIZIZ.LJJI((C1391680mD5) it3.next()));
                }
            } else {
                Iterator it4 = EmptyList.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    ?? next3 = it4.next();
                    C1391680mD5 c1391680mD54 = (C1391680mD5) next3;
                    if (c1391680mD54.LJ.LIZ && !Intrinsics.areEqual(c1391680mD54, beautyMode)) {
                        c1391680mD5 = next3;
                        break;
                    }
                }
                C1391680mD5 c1391680mD55 = c1391680mD5;
                if (c1391680mD55 != null) {
                    arrayList.addAll(this.LIZIZ.LJJI(c1391680mD55));
                }
            }
            this.LIZJ.LJIIIZ(arrayList, listLJJI);
            return;
        }
        this.LIZJ.LIZ(listLJJI);
    }

    public C1391980mDZ(CKBeautyContextImpl beautyContext, InterfaceC1392020mDd effectApi, InterfaceC1392000mDb beautySource, C0RSN beautyConfig) {
        Intrinsics.checkNotNullParameter(beautyContext, "beautyContext");
        Intrinsics.checkNotNullParameter(beautySource, "beautySource");
        Intrinsics.checkNotNullParameter(effectApi, "effectApi");
        Intrinsics.checkNotNullParameter(beautyConfig, "beautyConfig");
        this.LIZ = beautyContext;
        this.LIZIZ = beautySource;
        this.LIZJ = effectApi;
    }
}
