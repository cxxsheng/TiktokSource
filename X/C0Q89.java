package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q89, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class C0Q89 implements C0Q8Q {
    public InterfaceC666300Py5 a;

    public final InterfaceC666300Py5 LJ() {
        InterfaceC666300Py5 interfaceC666300Py5 = this.a;
        if (interfaceC666300Py5 != null) {
            return interfaceC666300Py5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("proxy");
        return null;
    }

    public void LJFF(InterfaceC666300Py5 proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.a = proxy;
    }

    @Override // X.C0Q8Q
    public C0Q85 LIZ(List<C0CI6> oldMergeDataList) {
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        return new C0Q85(false, oldMergeDataList, null);
    }

    @Override // X.C0Q8Q
    public C0Q85 LIZJ(List<C0CI6> oldMergeDataList) {
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        return new C0Q85(false, oldMergeDataList, null);
    }
}
