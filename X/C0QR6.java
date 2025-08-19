package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QR6, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QR6 extends LogicComponent<C0SCT> implements C0SCT, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final C694510R5y<Unit> b;
    public final C694510R5y<Unit> c;
    public final C0QR6 d;
    public final C694510R5y e;

    @Override // X.C0SCT
    public final C694510R5y Q01() {
        return this.e;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0SCT
    public final void LJIJ() {
        this.b.LJI(Unit.INSTANCE);
    }

    @Override // X.C0SCT
    public final void LJJJLZIJ() {
        this.c.LJI(Unit.INSTANCE);
    }

    public C0QR6(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new C694510R5y<>();
        C694510R5y<Unit> c694510R5y = new C694510R5y<>();
        this.c = c694510R5y;
        this.d = this;
        this.e = c694510R5y;
    }
}
