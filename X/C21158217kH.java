package X;

import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17kH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21158217kH implements InterfaceC21159217kR<Boolean> {
    public final C21158117kG LIZ = new C21158117kG(Boolean.FALSE);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC21159217kR, X.InterfaceC21157917kE
    public final Object getValue() {
        return Boolean.valueOf(((Boolean) C1649400sul.LIZJ.getValue(null, C1649400sul.LIZ[1])).booleanValue());
    }

    @Override // X.InterfaceC21157917kE
    public final Disposable LIZ(InterfaceC21158017kF<Boolean> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.LIZ.LIZ(listener);
    }

    @Override // X.InterfaceC21159217kR
    public final void setValue(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        C1649400sul.LIZJ.setValue(null, C1649400sul.LIZ[1], Boolean.valueOf(zBooleanValue));
        this.LIZ.setValue(Boolean.valueOf(zBooleanValue));
    }
}
