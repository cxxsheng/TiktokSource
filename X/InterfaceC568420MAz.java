package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* renamed from: X.0MAz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public interface InterfaceC568420MAz<DATA> {
    boolean HY0(DATA data);

    MediatorLiveData JO(InterfaceC546960LQl interfaceC546960LQl);

    boolean My(DATA data);

    void Ng(DATA data);

    MutableLiveData Q71();

    int SO0();

    void Tu(InterfaceC546940LQj<DATA> interfaceC546940LQj);

    Flow<Integer> Uf1(List<? extends DATA> list);

    Observable<List<DATA>> Y31();

    void Z20();

    Flow<Integer> aw(List<? extends DATA> list);

    MaterialSelectedState dV0(DATA data);

    void gY0(int i, int i2, boolean z, boolean z2);

    void gs0(Object obj, Function1 function1);

    boolean k31(DATA data);

    MutableLiveData kK0();

    void kl(InterfaceC546900LQf<DATA> interfaceC546900LQf);

    void le1(DATA data, MaterialSelectedState materialSelectedState);

    int mg(DATA data);

    MutableLiveData o50();

    LiveData<List<DATA>> ps0(InterfaceC546960LQl interfaceC546960LQl);

    MutableLiveData ub();

    void wV(C546910LQg c546910LQg);

    void wY(DATA data);
}
