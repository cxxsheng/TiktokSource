package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MB0, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MB0<DATA> implements C1FU9<DATA> {
    public final LifecycleOwner LIZ;
    public final InterfaceC568420MAz<DATA> LIZIZ;
    public final C0MAV<DATA> LIZJ;
    public final Function2<DATA, DATA, Boolean> LIZLLL;
    public final MutableLiveData<Pair<Integer, Integer>> LJ;
    public final MutableLiveData<Triple<Integer, MaterialSelectedState, DATA>> LJFF;

    @Override // X.C1FU9
    public final MutableLiveData ub() {
        return this.LJ;
    }

    @Override // X.C1FU9
    public final MutableLiveData xb() {
        return this.LJFF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DATA LIZ() {
        Pair pair;
        C0MAV<DATA> c0mav = this.LIZJ;
        if (c0mav != null && (pair = (Pair) c0mav.LIZIZ().getValue()) != null) {
            return (DATA) pair.getFirst();
        }
        return null;
    }

    @Override // X.C1FU9
    public final void wb() {
        InterfaceC568420MAz<DATA> interfaceC568420MAz;
        DATA dataLIZ = LIZ();
        if (dataLIZ != null && (interfaceC568420MAz = this.LIZIZ) != null) {
            interfaceC568420MAz.le1(dataLIZ, interfaceC568420MAz.dV0(dataLIZ));
        }
    }

    @Override // X.C1FU9
    public final MaterialSelectedState vb(DATA data) {
        if (this.LIZLLL.invoke(LIZ(), data).booleanValue()) {
            return MaterialSelectedState.SELECTED;
        }
        return MaterialSelectedState.NON_SELECTED;
    }

    public final void LIZIZ(DATA data) {
        int iMg;
        MaterialSelectedState materialSelectedStateDV0;
        InterfaceC568420MAz<DATA> interfaceC568420MAz = this.LIZIZ;
        int iIntValue = -1;
        if (interfaceC568420MAz != null) {
            iMg = interfaceC568420MAz.mg(data);
        } else {
            iMg = -1;
        }
        Pair<Integer, Integer> value = this.LJ.getValue();
        if (value != null) {
            iIntValue = value.getSecond().intValue();
        }
        this.LJ.setValue(TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iMg)));
        InterfaceC568420MAz<DATA> interfaceC568420MAz2 = this.LIZIZ;
        if (interfaceC568420MAz2 == null || (materialSelectedStateDV0 = interfaceC568420MAz2.dV0(data)) == null) {
            materialSelectedStateDV0 = MaterialSelectedState.NON_SELECTED;
        }
        this.LJFF.setValue(new Triple<>(Integer.valueOf(iMg), materialSelectedStateDV0, data));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0MB0(LifecycleOwner lifecycleOwner, InterfaceC568420MAz<DATA> interfaceC568420MAz, C0MAV<DATA> c0mav, Function2<? super DATA, ? super DATA, Boolean> isCurrentPageSelected) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(isCurrentPageSelected, "isCurrentPageSelected");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = interfaceC568420MAz;
        this.LIZJ = c0mav;
        this.LIZLLL = isCurrentPageSelected;
        this.LJ = new MutableLiveData<>();
        this.LJFF = new MutableLiveData<>();
    }
}
