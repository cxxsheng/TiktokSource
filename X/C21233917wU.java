package X;

import com.bytedance.android.scope.LifecycleObserver;
import com.bytedance.android.scope.MetaService;
import com.bytedance.android.scope.PerformanceMonitor;
import com.bytedance.android.scope.ServiceContainer;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17wU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21233917wU extends AbstractC21234117wW implements C17W9 {
    public final InterfaceC1530005s7 LIZLLL;
    public final C21233917wU LJ;
    public final Function0<Unit> LJFF;
    public final LinkedHashSet<AbstractC21234117wW> LJI;
    public final ServiceContainer LJII;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScopeNode(");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Finally extract failed */
    @Override // X.AbstractC21234117wW
    public final void LIZLLL() {
        int readHoldCount;
        LinkedHashSet<AbstractC21234117wW> linkedHashSet = this.LJI;
        Intrinsics.checkNotNullParameter(linkedHashSet, "<this>");
        LinkedList linkedList = new LinkedList();
        Iterator<AbstractC21234117wW> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            linkedList.addFirst(it.next());
        }
        Iterator it2 = linkedList.iterator();
        while (it2.hasNext()) {
            ((AbstractC21234117wW) it2.next()).LIZ();
        }
        if (!(!this.LJI.isEmpty())) {
            this.LJI.clear();
            ServiceContainer serviceContainer = this.LJII;
            ReentrantReadWriteLock reentrantReadWriteLock = serviceContainer.LIZ;
            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
            int i = 0;
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                for (int i2 = 0; i2 < readHoldCount; i2++) {
                    lock.unlock();
                }
            } else {
                readHoldCount = 0;
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                for (ServiceContainer.ServiceState serviceState : CollectionsKt__ReversedViewsKt.asReversedMutable(serviceContainer.LJ)) {
                    C07VH c07vh = serviceState.LIZJ;
                    if (serviceState.LIZIZ == ServiceContainer.ServiceState.State.STARTED) {
                        Intrinsics.checkNotNull(c07vh);
                        c07vh.onStop();
                    }
                    serviceState.LIZIZ = ServiceContainer.ServiceState.State.STOPPED;
                    serviceState.LIZJ = null;
                    serviceState.LIZLLL = null;
                    if (c07vh != null) {
                        Iterator it3 = ((ArrayList) serviceContainer.LJFF.LJ).iterator();
                        while (it3.hasNext()) {
                            ((LifecycleObserver) it3.next()).onServiceStopped(serviceContainer.LIZIZ, c07vh, serviceState.LIZ);
                        }
                    }
                }
                ((ArrayList) serviceContainer.LJ).clear();
                C21233817wT c21233817wT = serviceContainer.LJFF;
                ((ArrayList) c21233817wT.LIZJ).clear();
                ((ArrayList) c21233817wT.LIZLLL).clear();
                ((ArrayList) c21233817wT.LJ).clear();
                ((HashMap) serviceContainer.LIZLLL).clear();
                serviceContainer.LIZJ.LIZ.clear();
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
                this.LJFF.invoke();
                return;
            } catch (Throwable th) {
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
                throw th;
            }
        }
        throw new IllegalStateException("Children is not empty");
    }

    public final Collection<MetaService> LJI(InterfaceC1530005s7 childScope) {
        Intrinsics.checkNotNullParameter(childScope, "childScope");
        ServiceContainer serviceContainer = this.LJII;
        InterfaceC1530005s7 parentScope = this.LIZLLL;
        serviceContainer.getClass();
        Intrinsics.checkNotNullParameter(parentScope, "parentScope");
        C21233817wT c21233817wT = serviceContainer.LJFF;
        c21233817wT.getClass();
        List<MetaService> list = c21233817wT.LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((MetaService) next).isInheritable(parentScope, childScope)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public final void LJ(C21233917wU child) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(this, "receiver");
        if (!child.LIZ) {
            if (!this.LIZ) {
                if (child != this) {
                    if (!((ArrayList) child.LIZJ).contains(this)) {
                        ((ArrayList) child.LIZJ).add(this);
                        this.LJI.add(child);
                        this.LJII.LIZIZ(child.LIZLLL, true);
                        return;
                    }
                    throw new IllegalArgumentException("Listener already exists");
                }
                throw new IllegalArgumentException("Adding this as listener");
            }
            throw new IllegalStateException("Node is destroyed");
        }
        throw new IllegalStateException("Node is destroyed");
    }

    @Override // X.AbstractC21234117wW
    public void onEvent(AbstractC21235117wg event) {
        int readHoldCount;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C21235017wf) {
            ReentrantReadWriteLock reentrantReadWriteLock = this.LIZIZ;
            ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
            int i = 0;
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                for (int i2 = 0; i2 < readHoldCount; i2++) {
                    lock.unlock();
                }
            } else {
                readHoldCount = 0;
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                this.LJI.remove(((C21235017wf) event).LIZ);
                if (((C21235017wf) event).LIZ instanceof C21233917wU) {
                    this.LJII.LIZIZ(((C21233917wU) ((C21235017wf) event).LIZ).LIZLLL, false);
                }
                return;
            } finally {
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00e0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e1  */
    @Override // X.C17W9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> T LIZJ(java.lang.Class<T> r15) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21233917wU.LIZJ(java.lang.Class):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.17wY] */
    public final void LJFF(Map<Class<? extends C07VH>, ServiceDescriptor> serviceDescriptors) {
        Intrinsics.checkNotNullParameter(serviceDescriptors, "serviceDescriptors");
        if (!this.LIZ) {
            ServiceContainer serviceContainer = this.LJII;
            Collection<ServiceDescriptor> serviceDescriptors2 = ((LinkedHashMap) serviceDescriptors).values();
            ?? r5 = new C17W9() { // from class: X.17wY
                @Override // X.C17W9
                public final <T> T LIZJ(Class<T> objType) {
                    T t2;
                    Intrinsics.checkNotNullParameter(objType, "objType");
                    if (objType.isInstance(this.LIZ.LIZLLL)) {
                        return (T) this.LIZ.LIZLLL;
                    }
                    C21233917wU c21233917wU = this.LIZ.LJ;
                    if (c21233917wU != null && (t2 = (T) c21233917wU.LIZJ(objType)) != null) {
                        return t2;
                    }
                    return null;
                }

                @Override // X.C17W9
                public final <T> void LIZIZ(Class<T> objType, Collection<? super T> output) {
                    Intrinsics.checkNotNullParameter(objType, "objType");
                    Intrinsics.checkNotNullParameter(output, "output");
                    C21233917wU c21233917wU = this.LIZ.LJ;
                    if (c21233917wU != null) {
                        c21233917wU.LIZIZ(objType, output);
                    }
                }
            };
            serviceContainer.getClass();
            Intrinsics.checkNotNullParameter(serviceDescriptors2, "serviceDescriptors");
            if (!serviceDescriptors2.isEmpty()) {
                Iterator it = serviceDescriptors2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (PerformanceMonitor.class.isAssignableFrom(((ServiceDescriptor) it.next()).getServiceCls())) {
                            serviceContainer.LJFF.LJII = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            long jNanoTime = System.nanoTime();
            if (serviceContainer.LJFF.LJ()) {
                C21234517wa c21234517wa = new C21234517wa("launch_services_begin", jNanoTime);
                serviceContainer.LIZ(c21234517wa);
                serviceContainer.LJFF.LIZIZ(c21234517wa);
            }
            for (ServiceDescriptor serviceDescriptor : serviceDescriptors2) {
                Iterator<T> it2 = serviceDescriptor.getServiceTypes().iterator();
                while (it2.hasNext()) {
                    serviceContainer.LIZJ.LIZIZ(it2.next(), serviceDescriptor);
                }
                serviceContainer.LIZJ.LIZIZ(serviceDescriptor.getServiceCls(), serviceDescriptor);
                ((HashMap) serviceContainer.LIZLLL).put(serviceDescriptor, new ServiceContainer.ServiceState(serviceDescriptor));
            }
            C21121317eK c21121317eK = new C21121317eK(serviceContainer.LIZJ);
            c21121317eK.LIZJ = new C21233717wS(serviceContainer, c21121317eK, r5);
            for (ServiceContainer.ServiceState serviceState : ((HashMap) serviceContainer.LIZLLL).values()) {
                serviceState.getClass();
                ServiceContainer.ServiceState.State state = ServiceContainer.ServiceState.State.UNINITIALIZED;
                if (serviceState.LIZIZ == state) {
                    serviceState.LIZLLL = c21121317eK;
                    serviceState.LIZIZ = ServiceContainer.ServiceState.State.CONFIGURED;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Required state is ");
                    sb.append(state);
                    sb.append(" but got ");
                    sb.append(serviceState.LIZIZ);
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (ServiceDescriptor serviceDescriptor2 : serviceDescriptors2) {
                if (MetaService.class.isAssignableFrom(serviceDescriptor2.getServiceCls())) {
                    arrayList.add(serviceDescriptor2);
                } else if ((serviceDescriptor2.LJFF & 1) == 0) {
                    arrayList2.add(serviceDescriptor2);
                }
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                c21121317eK.LIZJ(((ServiceDescriptor) it3.next()).getServiceCls());
            }
            C21233817wT c21233817wT = serviceContainer.LJFF;
            c21233817wT.LJII = false;
            ((ArrayList) c21233817wT.LJI).clear();
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                c21121317eK.LIZJ(((ServiceDescriptor) it4.next()).getServiceCls());
            }
            serviceContainer.LJI = true;
            long jNanoTime2 = System.nanoTime();
            if (serviceContainer.LJFF.LJ()) {
                C21234517wa c21234517wa2 = new C21234517wa("launch_services_end", jNanoTime2);
                serviceContainer.LIZ(c21234517wa2);
                serviceContainer.LJFF.LIZIZ(c21234517wa2);
                return;
            }
            return;
        }
        throw new IllegalStateException("Node is destroyed");
    }

    @Override // X.C17W9
    public final <T> void LIZIZ(Class<T> objType, Collection<? super T> output) {
        int readHoldCount;
        boolean z;
        C07VH c07vh;
        Intrinsics.checkNotNullParameter(objType, "objType");
        Intrinsics.checkNotNullParameter(output, "output");
        ServiceContainer serviceContainer = this.LJII;
        serviceContainer.getClass();
        ReentrantReadWriteLock reentrantReadWriteLock = serviceContainer.LIZ;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            Collection collectionLIZ = serviceContainer.LIZJ.LIZ(objType);
            if (!collectionLIZ.isEmpty()) {
                if (serviceContainer.LJI && serviceContainer.LJFF.LJ()) {
                    z = true;
                    long jNanoTime = System.nanoTime();
                    if (serviceContainer.LJFF.LJ()) {
                        C21234517wa c21234517wa = new C21234517wa("launch_postponed_services_begin", jNanoTime);
                        serviceContainer.LIZ(c21234517wa);
                        serviceContainer.LJFF.LIZIZ(c21234517wa);
                    }
                } else {
                    z = false;
                }
                Iterator<T> it = collectionLIZ.iterator();
                while (it.hasNext()) {
                    ServiceContainer.ServiceState serviceState = (ServiceContainer.ServiceState) ((HashMap) serviceContainer.LIZLLL).get((ServiceDescriptor) it.next());
                    if (serviceState != null) {
                        if (serviceState.LIZIZ == ServiceContainer.ServiceState.State.CONFIGURED) {
                            C17W9 c17w9 = serviceState.LIZLLL;
                            Intrinsics.checkNotNull(c17w9);
                            c07vh = (C07VH) c17w9.LIZJ(serviceState.LIZ.getServiceCls());
                        } else {
                            c07vh = serviceState.LIZJ;
                        }
                        if (c07vh != null) {
                            ((ArrayList) output).add(c07vh);
                        }
                    }
                }
                if (z) {
                    long jNanoTime2 = System.nanoTime();
                    if (serviceContainer.LJFF.LJ()) {
                        C21234517wa c21234517wa2 = new C21234517wa("launch_postponed_services_end", jNanoTime2);
                        serviceContainer.LIZ(c21234517wa2);
                        serviceContainer.LJFF.LIZIZ(c21234517wa2);
                    }
                }
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
            }
            C21233917wU c21233917wU = this.LJ;
            if (c21233917wU != null) {
                c21233917wU.LIZIZ(objType, output);
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public C21233917wU(InterfaceC1530005s7 scope, C21233917wU c21233917wU, Function0<Unit> doAfterDestroy) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(doAfterDestroy, "doAfterDestroy");
        this.LIZLLL = scope;
        this.LJ = c21233917wU;
        this.LJFF = doAfterDestroy;
        this.LJI = new LinkedHashSet<>();
        this.LJII = new ServiceContainer(this.LIZIZ, scope);
    }
}
