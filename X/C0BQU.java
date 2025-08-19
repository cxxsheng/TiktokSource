package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BQU, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BQU extends C1318760kJT implements InterfaceC1683750toA {
    public static final /* synthetic */ int k = 0;
    public final LifecycleOwner i;
    public final MutableLiveData<Boolean> j;

    @Override // X.InterfaceC1683750toA
    public final void q50() {
        this.j.setValue(Boolean.TRUE);
    }

    @Override // X.InterfaceC1683750toA
    public final boolean jl() {
        return Intrinsics.areEqual(this.j.getValue(), Boolean.TRUE);
    }

    public C0BQU(LifecycleOwner lifecycleOwner, String enterFrom) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.i = lifecycleOwner;
        this.j = new MutableLiveData<>();
    }
}
