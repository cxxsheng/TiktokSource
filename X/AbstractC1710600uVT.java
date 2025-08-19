package X;

import X.InterfaceC1710680uVb;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uVT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1710600uVT<H extends InterfaceC1710680uVb> implements InterfaceC1710610uVU<H> {
    public Class<?> LIZ;

    @Override // X.InterfaceC1710610uVU
    public final Class<?> getHolderProvider() {
        Class<?> cls = this.LIZ;
        if (cls == null) {
            Intrinsics.throwUninitializedPropertyAccessException("holderClass");
            return null;
        }
        return cls;
    }

    @Override // X.InterfaceC1710610uVU
    public final void LIZ(Class<?> holderClass) {
        Intrinsics.checkNotNullParameter(holderClass, "holderClass");
        this.LIZ = holderClass;
    }
}
