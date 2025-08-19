package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sp6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C737170Sp6 extends LogicComponent<InterfaceC727360SYh> implements InterfaceC727360SYh, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final MutableLiveData b;

    @Override // X.InterfaceC727360SYh
    public final void Hv(InterfaceC738050SqW interfaceC738050SqW) {
    }

    @Override // X.InterfaceC727360SYh
    public final void P91(C737920SqJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC727360SYh
    public final boolean Uc() {
        return false;
    }

    @Override // X.InterfaceC727360SYh
    public final void Vz0(AbstractC740640Suh from) {
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // X.InterfaceC727360SYh
    public final void cw0(InterfaceC738050SqW interfaceC738050SqW, C737920SqJ params, String str) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC727360SYh
    public final void e11(boolean z) {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC727360SYh
    public final int kz0() {
        return 0;
    }

    @Override // X.InterfaceC727360SYh
    public final void lK(boolean z) {
    }

    @Override // X.InterfaceC727360SYh
    public final void o51() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC727360SYh
    public final MutableLiveData zv() {
        return this.b;
    }

    @Override // X.InterfaceC727360SYh
    public final C694510R5y Ic0() {
        return new C694510R5y();
    }

    @Override // X.InterfaceC727360SYh
    public final C692300Qyv df1() {
        return new C692300Qyv(Boolean.FALSE);
    }

    public C737170Sp6(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        new MutableLiveData();
        new C694510R5y();
        new C694510R5y();
        this.b = new MutableLiveData();
    }
}
