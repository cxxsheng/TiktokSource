package X;

import androidx.lifecycle.MutableLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MA0, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MA0 extends C568060M9p<InterfaceC568000M9j> implements C0MAV<InterfaceC568000M9j> {
    public final MutableLiveData<Boolean> LIZIZ = new MutableLiveData<>();

    @Override // X.C0MAV
    public final MutableLiveData h0() {
        return this.LIZIZ;
    }

    public C0MA0() {
        new MutableLiveData();
    }

    @Override // X.C0MAV
    public final void g0(boolean z) {
        if (!Intrinsics.areEqual(this.LIZIZ.getValue(), Boolean.valueOf(z))) {
            this.LIZIZ.setValue(Boolean.valueOf(z));
        }
    }
}
