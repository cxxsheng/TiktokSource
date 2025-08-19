package X;

import X.InterfaceC2282881EHb;
import androidx.lifecycle.MutableLiveData;
import com.im.infra.utils.IMExtKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EHa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2282871EHa<STATE extends InterfaceC2282881EHb> {
    public final MutableLiveData<STATE> LIZ;

    public C2282871EHa(C2282891EHc initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.LIZ = new MutableLiveData<>(initialState);
    }

    public final void LIZ(Function1<? super STATE, ? extends STATE> reducer) {
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        STATE value = this.LIZ.getValue();
        Intrinsics.checkNotNull(value);
        IMExtKt.setValueSafely(this.LIZ, reducer.invoke(value));
    }
}
