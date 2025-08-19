package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$ViewBinderType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rK7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1588240rK7 {
    public InterfaceC1588250rK8 a;

    public abstract void LJIILL(InterfaceC1585630rFu interfaceC1585630rFu);

    public abstract void LJIILLIIL();

    public final InterfaceC1585630rFu LJIILJJIL() {
        InterfaceC1588250rK8 interfaceC1588250rK8 = this.a;
        if (interfaceC1588250rK8 != null) {
            return interfaceC1588250rK8.Qf();
        }
        return null;
    }

    public final void LJIILIIL(PublicScreenConfig$ViewBinderType type, InterfaceC1588820rL3<? extends AbstractC1588420rKP, ? extends AbstractC1589150rLa> viewBinder) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(viewBinder, "viewBinder");
        InterfaceC1588250rK8 interfaceC1588250rK8 = this.a;
        if (interfaceC1588250rK8 != null) {
            interfaceC1588250rK8.ob1(type, viewBinder);
        }
    }
}
