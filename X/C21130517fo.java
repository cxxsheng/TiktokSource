package X;

import com.bytedance.android.scope.LifecycleObserver;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17fo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21130517fo implements LifecycleObserver, C07VH {
    public final InterfaceC21130717fq a;
    public final InterfaceC1530005s7 b;

    @Override // com.bytedance.android.scope.MetaService
    public final boolean isInheritable(InterfaceC1530005s7 parentScope, InterfaceC1530005s7 childScope) {
        Intrinsics.checkNotNullParameter(parentScope, "parentScope");
        Intrinsics.checkNotNullParameter(childScope, "childScope");
        return true;
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.a.LIZLLL(this.b);
    }

    @Override // com.bytedance.android.scope.LifecycleObserver
    public final void onScopeEntered(InterfaceC1530005s7 interfaceC1530005s7, InterfaceC1530005s7 interfaceC1530005s72) {
        LifecycleObserver.DefaultImpls.onScopeEntered(this, interfaceC1530005s7, interfaceC1530005s72);
    }

    @Override // com.bytedance.android.scope.LifecycleObserver
    public final void onScopeLeft(InterfaceC1530005s7 parentScope, InterfaceC1530005s7 childScope) {
        Intrinsics.checkNotNullParameter(parentScope, "parentScope");
        Intrinsics.checkNotNullParameter(childScope, "childScope");
        this.a.LIZLLL(childScope);
    }

    public C21130517fo(InterfaceC21130717fq nativeDriver, InterfaceC1530005s7 scope) {
        Intrinsics.checkNotNullParameter(nativeDriver, "nativeDriver");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = nativeDriver;
        this.b = scope;
    }

    @Override // com.bytedance.android.scope.LifecycleObserver
    public final void onServiceStopped(InterfaceC1530005s7 interfaceC1530005s7, C07VH c07vh, ServiceDescriptor serviceDescriptor) {
        LifecycleObserver.DefaultImpls.onServiceStopped(this, interfaceC1530005s7, c07vh, serviceDescriptor);
    }

    @Override // com.bytedance.android.scope.LifecycleObserver
    public final void onServiceStarted(InterfaceC1530005s7 scope, C07VH service, ServiceDescriptor serviceDesc) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(serviceDesc, "serviceDesc");
        if (service instanceof AioContainerService) {
            this.a.LJIIIIZZ(new C21130217fl(serviceDesc), scope);
            this.a.LJFF(service, serviceDesc.getServiceCls(), scope);
        }
    }
}
