package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dtg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072130dtg<T> extends AbstractC1074670dxm<T> {
    public C1072130dtg() {
    }

    public C1072130dtg(T t2) {
        super(t2);
    }

    @Override // X.AbstractC1074670dxm, androidx.lifecycle.LiveData
    public final void postValue(T t2) {
        super.postValue(t2);
    }

    @Override // X.AbstractC1074670dxm, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        super.setValue(t2);
    }

    public final void LJII(T t2) {
        if (!Intrinsics.areEqual(t2, getValue())) {
            super.postValue(t2);
        }
    }

    public final void LJIIIIZZ(T t2) {
        if (!Intrinsics.areEqual(t2, getValue())) {
            super.setValue(t2);
        }
    }
}
