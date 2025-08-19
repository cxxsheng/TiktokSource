package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682400Qix extends LogicComponent<InterfaceC419010GOi> implements InterfaceC680210QfQ, InterfaceC681150Qgw, InterfaceC419010GOi {
    public final ObjectContainer a;
    public final C682400Qix b;
    public final String c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // com.bytedance.als.LogicComponent
    public final String getComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC419010GOi
    public final <T extends InterfaceC383470Ety> T B41(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.bytedance.objectcontainer.InjectAware");
        return findReadyComponent(this, clazz);
    }

    public C682400Qix(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = "ALSInternalLazyHelperComponent";
    }

    @Override // X.InterfaceC419010GOi
    public final <T extends InterfaceC383470Ety> void IE0(Class<T> clazz, Function1<? super T, Unit> callback) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.bytedance.objectcontainer.InjectAware");
        whenReady(this, clazz, callback);
    }
}
