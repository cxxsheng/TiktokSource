package X;

import com.bytedance.als.LogicComponent;

/* renamed from: X.0U00, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U00 extends LogicComponent<InterfaceC769370Tzw> implements InterfaceC769370Tzw {
    public final C692300Qyv<InterfaceC769390Tzy> a = new C692300Qyv<>(null);
    public final C692300Qyv<InterfaceC769380Tzx> b = new C692300Qyv<>(null);

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC769370Tzw
    public final C692300Qyv To() {
        return this.a;
    }

    @Override // X.InterfaceC769370Tzw
    public final C692300Qyv pH() {
        return this.b;
    }

    @Override // X.InterfaceC769370Tzw
    public final void Ja0(InterfaceC769380Tzx interfaceC769380Tzx) {
        this.b.LJFF(interfaceC769380Tzx);
    }

    @Override // X.InterfaceC769370Tzw
    public final void aY0(InterfaceC769390Tzy interfaceC769390Tzy) {
        this.a.LJFF(interfaceC769390Tzy);
    }
}
