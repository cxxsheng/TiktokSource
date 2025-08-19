package X;

import X.C0V3H;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.im.infra.utils.IMExtKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;

/* renamed from: X.1EHZ, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EHZ<STATE extends C0V3H> {
    public final MutableLiveData<STATE> LIZ;

    public final STATE LIZ() {
        return this.LIZ.getValue();
    }

    public C1EHZ(STATE initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.LIZ = new MutableLiveData<>(initialState);
    }

    public final LiveData LIZIZ(PropertyReference1Impl property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return Transformations.distinctUntilChanged(Transformations.map(this.LIZ, new ALambdaS933S0100000_49(property, (KProperty1<C0V3H, Object>) 138)));
    }

    public final LiveData LIZJ(PropertyReference1Impl property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return Transformations.map(this.LIZ, new ALambdaS933S0100000_49(property, (KProperty1<C0V3H, Object>) 139));
    }

    public final void LIZLLL(Function1<? super STATE, ? extends STATE> reducer) {
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        STATE value = this.LIZ.getValue();
        Intrinsics.checkNotNull(value);
        IMExtKt.setValueSafely(this.LIZ, reducer.invoke(value));
    }
}
