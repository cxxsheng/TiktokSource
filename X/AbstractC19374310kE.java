package X;

import X.InterfaceC1406270mac;
import X.InterfaceC19346010ff;
import X.InterfaceC19374810kJ;
import androidx.lifecycle.MutableLiveData;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10kE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19374310kE<STATE extends InterfaceC19374810kJ<DATA>, DATA extends InterfaceC1406270mac, CONFIG extends InterfaceC19346010ff> implements InterfaceC19374610kH<STATE, DATA, CONFIG> {
    public final C19368510jI LIZ;
    public final STATE LIZIZ;
    public final CONFIG LIZJ;
    public final MutableLiveData<STATE> LIZLLL;
    public final MutableLiveData<CONFIG> LJ;

    @Override // X.InterfaceC19374610kH
    public void onDestroy() {
    }

    @Override // X.InterfaceC19374610kH
    public final void onPause() {
    }

    @Override // X.InterfaceC19374610kH
    public final void onResume() {
    }

    @Override // X.InterfaceC19374610kH
    public final MutableLiveData LJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC19374610kH
    public final MutableLiveData LJFF() {
        return this.LJ;
    }

    @Override // X.InterfaceC19374610kH
    public final CONFIG getConfig() {
        CONFIG value = this.LJ.getValue();
        if (value == null) {
            return this.LIZJ;
        }
        return value;
    }

    @Override // X.InterfaceC19374610kH
    public final STATE getState() {
        STATE value = this.LIZLLL.getValue();
        if (value == null) {
            return this.LIZIZ;
        }
        return value;
    }

    public final DATA LJII() {
        STATE value = this.LIZLLL.getValue();
        if (value != null) {
            return (DATA) value.getData();
        }
        return null;
    }

    @Override // X.InterfaceC19374610kH
    public final void LIZJ(Function1<? super CONFIG, ? extends CONFIG> reducer) {
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        MutableLiveData<CONFIG> mutableLiveData = this.LJ;
        CONFIG value = mutableLiveData.getValue();
        if (value == null) {
            value = this.LIZJ;
        }
        mutableLiveData.setValue(reducer.invoke(value));
    }

    public final void LJIIIIZZ(Function1<? super STATE, ? extends STATE> reducer) {
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        MutableLiveData<STATE> mutableLiveData = this.LIZLLL;
        STATE value = mutableLiveData.getValue();
        if (value == null) {
            value = this.LIZIZ;
        }
        mutableLiveData.setValue(reducer.invoke(value));
    }

    public AbstractC19374310kE(C19368510jI context, STATE initState, CONFIG initConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initState, "initState");
        Intrinsics.checkNotNullParameter(initConfig, "initConfig");
        this.LIZ = context;
        this.LIZIZ = initState;
        this.LIZJ = initConfig;
        this.LIZLLL = new MutableLiveData<>(initState);
        this.LJ = new MutableLiveData<>(initConfig);
    }
}
