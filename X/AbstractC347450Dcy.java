package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dcy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC347450Dcy implements InterfaceC347460Dcz {
    public final InterfaceC347460Dcz LIZ;

    @Override // X.InterfaceC347460Dcz
    public AbstractC347450Dcy LIZ() {
        return this;
    }

    @Override // X.InterfaceC347460Dcz
    public final InterfaceC347460Dcz parent() {
        return this.LIZ;
    }

    public AbstractC347450Dcy(InterfaceC347460Dcz parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZ = parent;
    }
}
