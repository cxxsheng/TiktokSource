package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rVn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1595480rVn implements InterfaceC1595520rVr {
    public final String a;
    public final int b;
    public InterfaceC1595470rVm c;

    @Override // X.InterfaceC1595520rVr
    public String getId() {
        return this.a;
    }

    @Override // X.InterfaceC1595520rVr
    public final int getPriority() {
        return this.b;
    }

    public final InterfaceC1595470rVm LJIILL() {
        InterfaceC1595470rVm interfaceC1595470rVm = this.c;
        if (interfaceC1595470rVm != null) {
            return interfaceC1595470rVm;
        }
        Intrinsics.throwUninitializedPropertyAccessException("highlightContainer");
        return null;
    }

    public AbstractC1595480rVn(String id, int i) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.a = id;
        this.b = i;
    }
}
