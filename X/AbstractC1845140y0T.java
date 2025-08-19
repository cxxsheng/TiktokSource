package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y0T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1845140y0T<R> {
    public InterfaceC1845330y0m<R> LIZ;

    public abstract boolean LIZ();

    public final void LIZIZ(List<R> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        InterfaceC1845330y0m<R> interfaceC1845330y0m = null;
        if (z) {
            InterfaceC1845330y0m<R> interfaceC1845330y0m2 = this.LIZ;
            if (interfaceC1845330y0m2 != null) {
                interfaceC1845330y0m = interfaceC1845330y0m2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("loadSubscriber");
            }
            interfaceC1845330y0m.Dh(list, LIZ());
            return;
        }
        InterfaceC1845330y0m<R> interfaceC1845330y0m3 = this.LIZ;
        if (interfaceC1845330y0m3 != null) {
            interfaceC1845330y0m = interfaceC1845330y0m3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("loadSubscriber");
        }
        interfaceC1845330y0m.CO(list, LIZ());
    }

    public final void LIZJ(Throwable t2, boolean z) {
        Intrinsics.checkNotNullParameter(t2, "t");
        InterfaceC1845330y0m<R> interfaceC1845330y0m = null;
        if (z) {
            InterfaceC1845330y0m<R> interfaceC1845330y0m2 = this.LIZ;
            if (interfaceC1845330y0m2 != null) {
                interfaceC1845330y0m = interfaceC1845330y0m2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("loadSubscriber");
            }
            interfaceC1845330y0m.d6(t2);
            return;
        }
        InterfaceC1845330y0m<R> interfaceC1845330y0m3 = this.LIZ;
        if (interfaceC1845330y0m3 != null) {
            interfaceC1845330y0m = interfaceC1845330y0m3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("loadSubscriber");
        }
        interfaceC1845330y0m.onLoadError(t2);
    }
}
