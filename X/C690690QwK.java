package X;

import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QwK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C690690QwK implements InterfaceC690670QwI, InterfaceC680210QfQ {
    public final ObjectContainer a;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC690670QwI
    public final void j8() {
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC690700QwL interfaceC690700QwL = (InterfaceC690700QwL) ((InterfaceC419010GOi) objLJII).B41(InterfaceC690700QwL.class);
        if (interfaceC690700QwL != null) {
            interfaceC690700QwL.j8();
        }
    }

    public C690690QwK(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
    }
}
