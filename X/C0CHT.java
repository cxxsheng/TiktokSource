package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CHT, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0CHT implements C0CHM {
    public C0CHU LIZ;

    @Override // X.C0CHM
    public abstract C315210CHc LIZ(List<C0CI6> list);

    public final void LIZLLL() {
        C0CHU c0chu = this.LIZ;
        C0CHU c0chu2 = null;
        if (c0chu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("proxy");
            c0chu = null;
        }
        C315210CHc c315210CHcLIZ = LIZ(c0chu.LJJLJLI());
        if (c315210CHcLIZ.LIZ) {
            C0CHU c0chu3 = this.LIZ;
            if (c0chu3 != null) {
                c0chu2 = c0chu3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("proxy");
            }
            c0chu2.LJIIZILJ(c315210CHcLIZ);
        }
    }

    public final C0CHT LIZJ(C0CHU proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.LIZ = proxy;
        return this;
    }
}
