package X;

import com.bytedance.android.shopping.anchorv4.voavhs.head.SlidesAndIndicatorV4Component$tabLogicInterceptor$2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CaL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320340CaL {
    public final C320360CaN LIZ;
    public final Function0<C0CUM> LIZIZ;
    public final Function0<InterfaceC320350CaM> LIZJ;
    public final Function0<InterfaceC321870Cco> LIZLLL;
    public Integer LJ;

    public C320340CaL() {
        this(null, null, null, 15);
    }

    public final int LIZLLL() {
        Iterator<T> it = this.LIZ.LIZ.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((C321160Cbf) it.next()).LIZJ.size();
        }
        return size;
    }

    public final void LIZJ(int i) {
        C0CUM c0cumInvoke;
        Function0<C0CUM> function0 = this.LIZIZ;
        if (function0 != null && (c0cumInvoke = function0.invoke()) != null) {
            Iterator<T> it = this.LIZ.LIZ.subList(0, i).iterator();
            int size = 0;
            while (it.hasNext()) {
                size += ((C321160Cbf) it.next()).LIZJ.size();
            }
            c0cumInvoke.LIZ(size);
        }
    }

    public final void LIZ(List<C321160Cbf> incomingList) {
        InterfaceC320350CaM interfaceC320350CaMInvoke;
        Intrinsics.checkNotNullParameter(incomingList, "incomingList");
        C320360CaN c320360CaN = this.LIZ;
        c320360CaN.getClass();
        c320360CaN.LIZ = incomingList;
        Function0<InterfaceC320350CaM> function0 = this.LIZJ;
        if (function0 != null && (interfaceC320350CaMInvoke = function0.invoke()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(incomingList, 10));
            Iterator<T> it = incomingList.iterator();
            while (it.hasNext()) {
                arrayList.add(((C321160Cbf) it.next()).LIZ);
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(incomingList, 10));
            Iterator<T> it2 = incomingList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((C321160Cbf) it2.next()).LIZIZ);
            }
            interfaceC320350CaMInvoke.LIZJ(arrayList, incomingList, arrayList2);
        }
        LIZIZ(0, true);
    }

    public final void LJ(Integer num) {
        InterfaceC320350CaM interfaceC320350CaMInvoke;
        InterfaceC320350CaM interfaceC320350CaMInvoke2;
        if (num != null) {
            this.LJ = Integer.valueOf(num.intValue());
        }
        if (this.LIZ.LIZIZ) {
            if (num == null) {
                num = this.LJ;
            }
            int iLIZLLL = LIZLLL() - 1;
            if (num != null && num.intValue() == iLIZLLL) {
                Function0<InterfaceC320350CaM> function0 = this.LIZJ;
                if (function0 != null && (interfaceC320350CaMInvoke2 = function0.invoke()) != null) {
                    interfaceC320350CaMInvoke2.LIZ(true);
                    return;
                }
                return;
            }
        }
        Function0<InterfaceC320350CaM> function02 = this.LIZJ;
        if (function02 == null || (interfaceC320350CaMInvoke = function02.invoke()) == null) {
            return;
        }
        interfaceC320350CaMInvoke.LIZ(false);
    }

    public final void LIZIZ(int i, boolean z) {
        InterfaceC320350CaM interfaceC320350CaMInvoke;
        Iterator<T> it = this.LIZ.LIZ.iterator();
        int i2 = 0;
        int size = i;
        while (true) {
            String str = null;
            if (it.hasNext()) {
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C321160Cbf c321160Cbf = (C321160Cbf) next;
                if (size < c321160Cbf.LIZJ.size()) {
                    Integer numValueOf = Integer.valueOf(i2);
                    if (numValueOf != null) {
                        int iIntValue = numValueOf.intValue();
                        Function0<InterfaceC320350CaM> function0 = this.LIZJ;
                        if (function0 != null && (interfaceC320350CaMInvoke = function0.invoke()) != null) {
                            Integer numValueOf2 = Integer.valueOf(iIntValue);
                            C321160Cbf c321160Cbf2 = (C321160Cbf) CollectionsKt___CollectionsKt.getOrNull(this.LIZ.LIZ, iIntValue);
                            if (c321160Cbf2 != null) {
                                str = c321160Cbf2.LIZIZ;
                            }
                            interfaceC320350CaMInvoke.LIZIZ(i, numValueOf2, str, z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                size -= c321160Cbf.LIZJ.size();
                i2 = i3;
            } else {
                return;
            }
        }
    }

    public C320340CaL(SlidesAndIndicatorV4Component$tabLogicInterceptor$2.AnonymousClass1 anonymousClass1, SlidesAndIndicatorV4Component$tabLogicInterceptor$2.AnonymousClass2 anonymousClass2, SlidesAndIndicatorV4Component$tabLogicInterceptor$2.AnonymousClass3 anonymousClass3, int i) {
        C320360CaN indicatorState;
        if ((i & 1) != 0) {
            indicatorState = new C320360CaN(null);
        } else {
            indicatorState = null;
        }
        anonymousClass1 = (i & 2) != 0 ? null : anonymousClass1;
        anonymousClass2 = (i & 4) != 0 ? null : anonymousClass2;
        anonymousClass3 = (i & 8) != 0 ? null : anonymousClass3;
        Intrinsics.checkNotNullParameter(indicatorState, "indicatorState");
        this.LIZ = indicatorState;
        this.LIZIZ = anonymousClass1;
        this.LIZJ = anonymousClass2;
        this.LIZLLL = anonymousClass3;
        this.LJ = -1;
    }
}
