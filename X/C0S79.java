package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S79, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S79 extends LogicComponent<C0SZ5> implements C0SZ5, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final C0S79 b;
    public final C694510R5y<Boolean> c;

    @Override // X.C0SZ5
    public final C694510R5y Lz0() {
        return this.c;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0SZ5
    public final void hideBubble() {
        this.c.LJI(Boolean.FALSE);
    }

    @Override // X.C0SZ5
    public final void mr() {
        this.c.LJI(Boolean.TRUE);
    }

    public C0S79(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = new C694510R5y<>();
    }
}
