package X;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.lazy.LazyListState;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0EzM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386810EzM implements InterfaceC386780EzJ {
    public final LazyListState LIZ;

    @Override // X.InterfaceC386780EzJ
    public final int LIZJ() {
        return this.LIZ.LJI();
    }

    @Override // X.InterfaceC386780EzJ
    public final int LJ() {
        return this.LIZ.LJII();
    }

    @Override // X.InterfaceC386780EzJ
    public final int getItemCount() {
        return this.LIZ.LJIIIIZZ().LIZIZ();
    }

    @Override // X.InterfaceC386780EzJ
    public final int LIZLLL() {
        InterfaceC384620Evp interfaceC384620Evp = (InterfaceC384620Evp) CollectionsKt___CollectionsKt.lastOrNull((List) this.LIZ.LJIIIIZZ().LIZ());
        if (interfaceC384620Evp != null) {
            return interfaceC384620Evp.getIndex();
        }
        return 0;
    }

    public C386810EzM(LazyListState lazyListState) {
        this.LIZ = lazyListState;
    }

    @Override // X.InterfaceC386780EzJ
    public final int LIZ(int i) {
        InterfaceC384620Evp interfaceC384620Evp;
        List<InterfaceC384620Evp> listLIZ = this.LIZ.LJIIIIZZ().LIZ();
        int size = listLIZ.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                interfaceC384620Evp = listLIZ.get(i2);
                if (interfaceC384620Evp.getIndex() == i) {
                    break;
                }
                i2++;
            } else {
                interfaceC384620Evp = null;
                break;
            }
        }
        InterfaceC384620Evp interfaceC384620Evp2 = interfaceC384620Evp;
        if (interfaceC384620Evp2 == null) {
            return 0;
        }
        return interfaceC384620Evp2.getOffset();
    }

    public final Object LJI(Function2<? super InterfaceC371550Eak, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objLJ = this.LIZ.LJ(MutatePriority.Default, function2, continuation);
        if (objLJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLJ;
        }
        return Unit.INSTANCE;
    }

    @Override // X.InterfaceC386780EzJ
    public final float LIZIZ(int i, int i2) {
        InterfaceC384660Evt interfaceC384660EvtLJIIIIZZ = this.LIZ.LJIIIIZZ();
        List<InterfaceC384620Evp> listLIZ = interfaceC384660EvtLJIIIIZZ.LIZ();
        int size = listLIZ.size();
        int size2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            size2 += listLIZ.get(i3).getSize();
        }
        int size3 = (size2 / listLIZ.size()) + interfaceC384660EvtLJIIIIZZ.LJ();
        int iLIZJ = i - LIZJ();
        int iMin = Math.min(Math.abs(i2), size3);
        if (i2 < 0) {
            iMin = -iMin;
        }
        return ((size3 * iLIZJ) + iMin) - LJ();
    }

    @Override // X.InterfaceC386780EzJ
    public final void LJFF(InterfaceC371550Eak interfaceC371550Eak, int i, int i2) {
        LazyListState lazyListState = this.LIZ;
        C0F0P c0f0p = lazyListState.LIZJ;
        c0f0p.LIZ(i, i2);
        c0f0p.LIZLLL = null;
        C387350F0o c387350F0o = lazyListState.LJIILLIIL;
        ((LinkedHashMap) c387350F0o.LIZ).clear();
        c387350F0o.LIZIZ = C0F2N.LIZ;
        c387350F0o.LIZJ = -1;
        InterfaceC385850Exo interfaceC385850Exo = lazyListState.LJIILIIL;
        if (interfaceC385850Exo != null) {
            interfaceC385850Exo.LJFF();
        }
    }
}
