package X;

import com.bytedance.android.scope.DependencyResolutionError;
import com.bytedance.android.scope.LifecycleObserver;
import com.bytedance.android.scope.MetaService;
import com.bytedance.android.scope.PerformanceEvent;
import com.bytedance.android.scope.ServiceContainer;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17wS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21233717wS implements InterfaceC21121417eL, C17W9 {
    public final C17W9 LIZ;
    public final C17W9 LIZIZ;
    public final /* synthetic */ ServiceContainer LIZJ;

    @Override // X.C17W9
    public final <T> T LIZJ(Class<T> objType) {
        Intrinsics.checkNotNullParameter(objType, "objType");
        T t2 = (T) this.LIZ.LIZJ(objType);
        if (t2 == null) {
            return (T) this.LIZIZ.LIZJ(objType);
        }
        return t2;
    }

    @Override // X.InterfaceC21121417eL
    public final C07VH LIZLLL(ServiceDescriptor serviceDesc) {
        C17W9 c21234417wZ;
        C07VH c07vhInvoke;
        Intrinsics.checkNotNullParameter(serviceDesc, "serviceDesc");
        try {
            if (this.LIZJ.LJFF.LJ()) {
                ServiceContainer serviceContainer = this.LIZJ;
                long jNanoTime = System.nanoTime();
                if (serviceContainer.LJFF.LJ()) {
                    C21234517wa c21234517wa = new C21234517wa("service_deps_begin", jNanoTime);
                    serviceContainer.LIZ(c21234517wa);
                    c21234517wa.LIZ(PerformanceEvent.Companion.getSERVICE_DESC(), serviceDesc);
                    serviceContainer.LJFF.LIZIZ(c21234517wa);
                }
                c21234417wZ = new C21234417wZ(this);
            } else {
                c21234417wZ = this;
            }
            ServiceFactory serviceFactory = serviceDesc.LIZLLL;
            if (serviceFactory != null) {
                c07vhInvoke = serviceFactory.instantiateService(serviceDesc, c21234417wZ);
            } else {
                C21233817wT c21233817wT = this.LIZJ.LJFF;
                Function2<C17W9, Class<?>, C07VH> function2 = serviceDesc.LIZJ;
                Intrinsics.checkNotNull(function2);
                c07vhInvoke = c21233817wT.LIZJ(function2, serviceDesc, c21234417wZ).invoke(c21234417wZ, serviceDesc.getServiceCls());
            }
            if (this.LIZJ.LJFF.LJ()) {
                Intrinsics.checkNotNull(c21234417wZ, "null cannot be cast to non-null type com.bytedance.android.scope.ServiceContainer.ServiceInstantiator.TimeTracingContext");
                long j = ((C21234417wZ) c21234417wZ).LIZ;
                long jNanoTime2 = System.nanoTime();
                ServiceContainer serviceContainer2 = this.LIZJ;
                if (serviceContainer2.LJFF.LJ()) {
                    C21234517wa c21234517wa2 = new C21234517wa("service_deps_end", j);
                    serviceContainer2.LIZ(c21234517wa2);
                    c21234517wa2.LIZ(PerformanceEvent.Companion.getSERVICE_DESC(), serviceDesc);
                    serviceContainer2.LJFF.LIZIZ(c21234517wa2);
                }
                ServiceContainer serviceContainer3 = this.LIZJ;
                if (serviceContainer3.LJFF.LJ()) {
                    C21234517wa c21234517wa3 = new C21234517wa("service_init_begin", j);
                    serviceContainer3.LIZ(c21234517wa3);
                    c21234517wa3.LIZ(PerformanceEvent.Companion.getSERVICE_DESC(), serviceDesc);
                    serviceContainer3.LJFF.LIZIZ(c21234517wa3);
                }
                ServiceContainer serviceContainer4 = this.LIZJ;
                if (serviceContainer4.LJFF.LJ()) {
                    C21234517wa c21234517wa4 = new C21234517wa("service_init_end", jNanoTime2);
                    serviceContainer4.LIZ(c21234517wa4);
                    c21234517wa4.LIZ(PerformanceEvent.Companion.getSERVICE_DESC(), serviceDesc);
                    serviceContainer4.LJFF.LIZIZ(c21234517wa4);
                }
            }
            this.LIZJ.LJFF.LIZLLL(c07vhInvoke, serviceDesc);
            return c07vhInvoke;
        } catch (DependencyResolutionError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sco.ServiceContainer$ServiceInstantiator", "instantiateService", "com/bytedance/android/scope/DependencyResolutionError", ProfileManager.VERSION);
            e.getDependencyTrace$runtime().add(serviceDesc);
            throw e;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sco.ServiceContainer$ServiceInstantiator", "instantiateService", "java/lang/Throwable", ProfileManager.VERSION);
            C21121217eJ c21121217eJ = DependencyResolutionError.Companion;
            Class<? extends C07VH> serviceCls = serviceDesc.getServiceCls();
            c21121217eJ.getClass();
            DependencyResolutionError dependencyResolutionErrorLIZ = C21121217eJ.LIZ(serviceCls, th);
            dependencyResolutionErrorLIZ.getDependencyTrace$runtime().add(serviceDesc);
            throw dependencyResolutionErrorLIZ;
        }
    }

    @Override // X.C17W9
    public final <T> void LIZIZ(Class<T> objType, Collection<? super T> output) {
        Intrinsics.checkNotNullParameter(objType, "objType");
        Intrinsics.checkNotNullParameter(output, "output");
        this.LIZ.LIZIZ(objType, output);
        this.LIZIZ.LIZIZ(objType, output);
    }

    @Override // X.InterfaceC21121417eL
    public final void LIZ(C07VH serviceInst, ServiceDescriptor serviceDesc) {
        Intrinsics.checkNotNullParameter(serviceDesc, "serviceDesc");
        Intrinsics.checkNotNullParameter(serviceInst, "serviceInst");
        try {
            ServiceContainer.ServiceState serviceState = (ServiceContainer.ServiceState) MapsKt__MapsKt.getValue(this.LIZJ.LIZLLL, serviceDesc);
            serviceState.LIZ(serviceInst);
            ((ArrayList) this.LIZJ.LJ).add(serviceState);
            ServiceContainer serviceContainer = this.LIZJ;
            long jNanoTime = System.nanoTime();
            if (serviceContainer.LJFF.LJ()) {
                C21234517wa c21234517wa = new C21234517wa("service_start_begin", jNanoTime);
                serviceContainer.LIZ(c21234517wa);
                c21234517wa.LIZ(PerformanceEvent.Companion.getSERVICE_DESC(), serviceDesc);
                serviceContainer.LJFF.LIZIZ(c21234517wa);
            }
            serviceState.LIZIZ();
            ServiceContainer serviceContainer2 = this.LIZJ;
            long jNanoTime2 = System.nanoTime();
            if (serviceContainer2.LJFF.LJ()) {
                C21234517wa c21234517wa2 = new C21234517wa("service_start_end", jNanoTime2);
                serviceContainer2.LIZ(c21234517wa2);
                c21234517wa2.LIZ(PerformanceEvent.Companion.getSERVICE_DESC(), serviceDesc);
                serviceContainer2.LJFF.LIZIZ(c21234517wa2);
            }
            if (serviceInst instanceof MetaService) {
                this.LIZJ.LJFF.LIZ((MetaService) serviceInst);
            }
            ServiceContainer serviceContainer3 = this.LIZJ;
            Iterator it = ((ArrayList) serviceContainer3.LJFF.LJ).iterator();
            while (it.hasNext()) {
                ((LifecycleObserver) it.next()).onServiceStarted(serviceContainer3.LIZIZ, serviceInst, serviceDesc);
            }
        } catch (DependencyResolutionError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sco.ServiceContainer$ServiceInstantiator", "stser", "com/bytedance/android/scope/DependencyResolutionError", ProfileManager.VERSION);
            e.getDependencyTrace$runtime().add(serviceDesc);
            throw e;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sco.ServiceContainer$ServiceInstantiator", "stser", "java/lang/Throwable", ProfileManager.VERSION);
            C21121217eJ c21121217eJ = DependencyResolutionError.Companion;
            Class<? extends C07VH> serviceCls = serviceDesc.getServiceCls();
            c21121217eJ.getClass();
            DependencyResolutionError dependencyResolutionErrorLIZ = C21121217eJ.LIZ(serviceCls, th);
            dependencyResolutionErrorLIZ.getDependencyTrace$runtime().add(serviceDesc);
            throw dependencyResolutionErrorLIZ;
        }
    }

    public C21233717wS(ServiceContainer serviceContainer, C21121317eK primaryDependencyResolver, C21234317wY secondaryDependencyResolver) {
        Intrinsics.checkNotNullParameter(primaryDependencyResolver, "primaryDependencyResolver");
        Intrinsics.checkNotNullParameter(secondaryDependencyResolver, "secondaryDependencyResolver");
        this.LIZJ = serviceContainer;
        this.LIZ = primaryDependencyResolver;
        this.LIZIZ = secondaryDependencyResolver;
    }
}
