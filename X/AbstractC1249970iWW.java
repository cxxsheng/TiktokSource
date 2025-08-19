package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0iWW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1249970iWW<ModifyRequest, ModifyResponse> implements InterfaceC1242790iKw<ModifyRequest, ModifyResponse> {
    public AbstractC1249960iWV<?> LIZ;
    public final C1249980iWX LIZIZ = new C1249980iWX(null);
    public boolean LIZJ;

    @Override // X.InterfaceC1242800iKx
    public final void LIZ() {
        this.LIZIZ.LIZ = Boolean.TRUE;
        this.LIZJ = true;
    }

    @Override // X.InterfaceC1242800iKx
    public final void LIZLLL() {
        this.LIZIZ.LJIIJ = Boolean.TRUE;
        this.LIZJ = true;
    }

    @Override // X.InterfaceC1242800iKx
    public final void LIZIZ(String str) {
        AbstractC1249960iWV<?> abstractC1249960iWV = this.LIZ;
        if (abstractC1249960iWV != null) {
            abstractC1249960iWV.LJIIJ(str);
        }
        this.LIZIZ.LJIIJJI = Boolean.TRUE;
        this.LIZJ = true;
    }

    @Override // X.InterfaceC1242800iKx
    public final void replaceResponseBody(String str) {
        AbstractC1249960iWV<?> abstractC1249960iWV = this.LIZ;
        if (abstractC1249960iWV != null) {
            abstractC1249960iWV.LJIIJJI(str);
        }
        this.LIZIZ.LJIIL = Boolean.TRUE;
        this.LIZJ = true;
    }

    @Override // X.InterfaceC1242800iKx
    public final void LJFF(String str) {
        Map<String, List<String>> mapLJII;
        AbstractC1249960iWV<?> abstractC1249960iWV = this.LIZ;
        if (abstractC1249960iWV != null && (mapLJII = abstractC1249960iWV.LJII()) != null) {
            mapLJII.remove(str);
        }
        C1249980iWX c1249980iWX = this.LIZIZ;
        if (c1249980iWX.LIZLLL == null) {
            c1249980iWX.LIZLLL = new LinkedHashSet();
        }
        Set<String> set = this.LIZIZ.LIZLLL;
        if (set != null) {
            set.add(str);
        }
        this.LIZJ = true;
    }

    @Override // X.InterfaceC1242800iKx
    public final void LIZJ(String str, String str2) {
        Map<String, List<String>> mapLJIIIZ;
        AbstractC1249960iWV<?> abstractC1249960iWV = this.LIZ;
        if (abstractC1249960iWV != null && (mapLJIIIZ = abstractC1249960iWV.LJIIIZ()) != null) {
            List<String> arrayList = mapLJIIIZ.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                mapLJIIIZ.put(str, arrayList);
            }
            arrayList.add(str2);
        }
        C1249980iWX c1249980iWX = this.LIZIZ;
        if (c1249980iWX.LJII == null) {
            c1249980iWX.LJII = new LinkedHashSet();
        }
        Set<String> set = this.LIZIZ.LJII;
        if (set != null) {
            set.add(str);
        }
        this.LIZJ = true;
    }

    @Override // X.InterfaceC1242800iKx
    public final void LJ(String str, String str2) {
        Map<String, List<String>> mapLJII;
        List<String> list;
        List<String> mutableList;
        AbstractC1249960iWV<?> abstractC1249960iWV = this.LIZ;
        if (abstractC1249960iWV != null && (mapLJII = abstractC1249960iWV.LJII()) != null) {
            List<String> list2 = mapLJII.get(str);
            if (list2 != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2)) != null) {
                mutableList.add(str2);
                list = mutableList;
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str2);
                list = arrayList;
            }
            mapLJII.put(str, list);
        }
        C1249980iWX c1249980iWX = this.LIZIZ;
        if (c1249980iWX.LIZIZ == null) {
            c1249980iWX.LIZIZ = new LinkedHashSet();
        }
        Set<String> set = this.LIZIZ.LIZIZ;
        if (set != null) {
            set.add(str);
        }
        this.LIZJ = true;
    }

    @Override // X.InterfaceC1242800iKx
    public final void LJI(String str, String str2) {
        Map<String, List<String>> mapLJIIIIZZ;
        List<String> list;
        List<String> mutableList;
        AbstractC1249960iWV<?> abstractC1249960iWV = this.LIZ;
        if (abstractC1249960iWV != null && (mapLJIIIIZZ = abstractC1249960iWV.LJIIIIZZ()) != null) {
            List<String> list2 = mapLJIIIIZZ.get(str);
            if (list2 != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2)) != null) {
                mutableList.add(str2);
                list = mutableList;
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str2);
                list = arrayList;
            }
            mapLJIIIIZZ.put(str, list);
        }
        C1249980iWX c1249980iWX = this.LIZIZ;
        if (c1249980iWX.LJ == null) {
            c1249980iWX.LJ = new LinkedHashSet();
        }
        Set<String> set = this.LIZIZ.LJ;
        if (set != null) {
            set.add(str);
        }
        this.LIZJ = true;
    }
}
