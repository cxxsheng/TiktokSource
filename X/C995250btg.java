package X;

import X.C995320btn;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0btg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C995250btg<T extends C995320btn> implements InterfaceC995300btl<T> {
    public final Function1<String, Boolean> LIZ;
    public final InterfaceC995300btl<T> LIZIZ;

    @Override // X.InterfaceC995300btl
    public final void LIZ(T model) {
        InterfaceC995300btl<T> interfaceC995300btl;
        Intrinsics.checkNotNullParameter(model, "model");
        if (C1009520cGh.LIZ(model.LIZ) && this.LIZ.invoke(model.LIZ).booleanValue() && (interfaceC995300btl = this.LIZIZ) != null) {
            interfaceC995300btl.LIZ(model);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C995250btg(Function1<? super String, Boolean> sessionCheck, InterfaceC995300btl<T> interfaceC995300btl) {
        Intrinsics.checkNotNullParameter(sessionCheck, "sessionCheck");
        this.LIZ = sessionCheck;
        this.LIZIZ = interfaceC995300btl;
    }
}
