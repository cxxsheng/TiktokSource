package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.helpers.MatteMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0EUK, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0EUK extends C0EUN {
    public final C369590EUg LJIJI = new C369590EUg();
    public final C369590EUg LJIJJ = new C369590EUg();
    public final C0FJN LJIJJLI;
    public List<? extends C0EUN> LJIL;

    public abstract List<C0EUM> LJJIJ(C0EV2 c0ev2);

    public abstract float LJJIJIIJI();

    public abstract AnimatedNumber LJJIJIL();

    public abstract float LJJIJL();

    public C0EUK() {
        C0FJN c0fjnLIZ = C0FEF.LIZ();
        c0fjnLIZ.LJIIJ();
        this.LJIJJLI = c0fjnLIZ;
    }

    public final List<C0EUM> LJJIJIIJIL(C0EV2 c0ev2) {
        C0EUN c0eun;
        String strRelease;
        String name;
        List list = this.LJIL;
        if (list != null) {
            return list;
        }
        List<C0EUM> listLJJIJ = LJJIJ(c0ev2);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIJ) {
            if (obj instanceof C0EUN) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C0EUN c0eun2 = (C0EUN) arrayList.get(i);
            String strLJJIIJ = LJJIIJ();
            if (strLJJIIJ != null && (name = c0eun2.getName()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLJJIIJ);
                sb.append('/');
                sb.append(name);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = null;
            }
            c0eun2.LJJIIZI(strRelease);
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            C0EUN c0eun3 = (C0EUN) arrayList.get(i2);
            c0eun3.setEffects(CollectionsKt___CollectionsKt.plus((Collection) c0eun3.getEffects(), (Iterable) getEffects()));
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size3 = arrayList.size();
        for (int i3 = 0; i3 < size3; i3++) {
            Object obj2 = arrayList.get(i3);
            if (((C0EUN) obj2).getIndex() != null) {
                arrayList2.add(obj2);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10)), 16));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            linkedHashMap.put(((C0EUN) next).getIndex(), next);
        }
        Iterator it2 = arrayList.iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            Object next2 = it2.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0EUN c0eun4 = (C0EUN) next2;
            Integer parent = c0eun4.getParent();
            if (parent != null && (c0eun = (C0EUN) linkedHashMap.get(Integer.valueOf(parent.intValue()))) != null) {
                c0eun4.LJIILJJIL = c0eun;
            }
            MatteMode matteModeLJIIIZ = c0eun4.LJIIIZ();
            if (matteModeLJIIIZ != null) {
                byte b = matteModeLJIIIZ.LIZ;
                MatteMode.Companion.getClass();
                if (b == MatteMode.LIZIZ || b == MatteMode.LIZJ) {
                    if (c0eun4.LJIIJ() != null) {
                        C0EUN c0eun5 = (C0EUN) linkedHashMap.get(c0eun4.LJIIJ());
                        if (c0eun5 != null) {
                            c0eun4.LJIILL = c0eun5;
                            linkedHashSet.add(c0eun5);
                        }
                    } else if (i4 > 0) {
                        int i6 = i4 - 1;
                        C0EUN layer = (C0EUN) arrayList.get(i6);
                        Intrinsics.checkNotNullParameter(layer, "layer");
                        c0eun4.LJIILL = layer;
                        linkedHashSet.add(arrayList.get(i6));
                    }
                }
            }
            i4 = i5;
        }
        List listMinus = CollectionsKt___CollectionsKt.minus((Iterable) arrayList, (Iterable) linkedHashSet);
        ArrayList arrayList3 = new ArrayList(listMinus.size());
        int size4 = listMinus.size();
        for (int i7 = 0; i7 < size4; i7++) {
            Object obj3 = listMinus.get(i7);
            if (!Intrinsics.areEqual(((C0EUN) obj3).LJIILIIL(), Boolean.TRUE)) {
                arrayList3.add(obj3);
            }
        }
        this.LJIL = arrayList3;
        Intrinsics.checkNotNull(arrayList3);
        return arrayList3;
    }

    @Override // X.C0EUN, X.C0EUM
    public final C0EU1 LJII(C0EUW c0euw, C0EV2 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        C0EU1 c0eu1LJII = super.LJII(c0euw, state);
        ArrayList arrayList = (ArrayList) LJJIJIIJIL(state);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((C0EUM) arrayList.get(i)).LJII(c0euw, state);
        }
        return c0eu1LJII;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c1  */
    @Override // X.C0EUN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJIFFI(X.InterfaceC388360F4l r19, float[] r20, float r21, X.C0EV2 r22) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0EUK.LJJIFFI(X.0F4l, float[], float, X.0EV2):void");
    }

    @Override // X.C0EUN, X.C0EUF
    public final void LJIILLIIL(InterfaceC388360F4l drawScope, float[] parentMatrix, boolean z, C0EV2 state, C369590EUg outBounds) {
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Intrinsics.checkNotNullParameter(parentMatrix, "parentMatrix");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(outBounds, "outBounds");
        super.LJIILLIIL(drawScope, parentMatrix, z, state, outBounds);
        ArrayList arrayList = (ArrayList) LJJIJIIJIL(state);
        int size = arrayList.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            C0EUF c0euf = (C0EUF) arrayList.get(size);
            this.LJIJI.LIZJ(0.0f, 0.0f, 0.0f, 0.0f);
            c0euf.LJIILLIIL(drawScope, this.LIZIZ, true, state, this.LJIJI);
            C0EUR.LIZLLL(outBounds, this.LJIJI);
            if (i >= 0) {
                size = i;
            } else {
                return;
            }
        }
    }
}
