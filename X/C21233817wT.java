package X;

import com.bytedance.android.scope.LifecycleObserver;
import com.bytedance.android.scope.MetaService;
import com.bytedance.android.scope.PerformanceEvent;
import com.bytedance.android.scope.PerformanceMonitor;
import com.bytedance.android.scope.ServiceTransformer;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17wT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21233817wT {
    public final InterfaceC1530005s7 LIZ;
    public final List<MetaService> LIZIZ;
    public final List<InterfaceC21235317wi> LIZJ;
    public final List<ServiceTransformer> LIZLLL;
    public final List<LifecycleObserver> LJ;
    public final List<PerformanceMonitor> LJFF;
    public final List<PerformanceEvent> LJI;
    public boolean LJII;

    public final boolean LJ() {
        if (this.LJII || (!this.LJFF.isEmpty())) {
            return true;
        }
        return false;
    }

    public C21233817wT(InterfaceC1530005s7 thisScope) {
        Intrinsics.checkNotNullParameter(thisScope, "thisScope");
        this.LIZ = thisScope;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
        this.LIZLLL = new ArrayList();
        this.LJ = new ArrayList();
        this.LJFF = new ArrayList();
        this.LJI = new ArrayList();
    }

    public final void LIZIZ(C21234517wa event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.LJII) {
            ((ArrayList) this.LJI).add(event);
        }
        if (((ArrayList) this.LJFF).isEmpty()) {
            return;
        }
        Iterator it = ((ArrayList) this.LJFF).iterator();
        while (it.hasNext()) {
            ((PerformanceMonitor) it.next()).onEvent(this.LIZ, event);
        }
    }

    public final void LIZ(MetaService inst) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.LIZIZ.add(inst);
        if (inst instanceof InterfaceC21235317wi) {
            this.LIZJ.add(inst);
        }
        if (inst instanceof ServiceTransformer) {
            this.LIZLLL.add(inst);
        }
        if (inst instanceof LifecycleObserver) {
            this.LJ.add(inst);
        }
        if (inst instanceof PerformanceMonitor) {
            this.LJFF.add(inst);
            if (this.LJII) {
                Iterator<PerformanceEvent> it = this.LJI.iterator();
                while (it.hasNext()) {
                    ((PerformanceMonitor) inst).onEvent(this.LIZ, it.next());
                }
            }
        }
    }

    public final C07VH LIZLLL(C07VH initialInstance, ServiceDescriptor serviceDesc) {
        Intrinsics.checkNotNullParameter(initialInstance, "initialInstance");
        Intrinsics.checkNotNullParameter(serviceDesc, "serviceDesc");
        if (((ArrayList) this.LIZLLL).isEmpty()) {
            return initialInstance;
        }
        Iterator<ServiceTransformer> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(initialInstance, serviceDesc.getServiceCls());
        }
        return initialInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Function2<C17W9, Class<?>, C07VH> LIZJ(Function2<? super C17W9, ? super Class<?>, ? extends C07VH> initialServiceCreator, ServiceDescriptor serviceDesc, C17W9 context) {
        Intrinsics.checkNotNullParameter(initialServiceCreator, "initialServiceCreator");
        Intrinsics.checkNotNullParameter(serviceDesc, "serviceDesc");
        Intrinsics.checkNotNullParameter(context, "context");
        if (((ArrayList) this.LIZJ).isEmpty()) {
            return initialServiceCreator;
        }
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        Function2 function2LIZIZ = initialServiceCreator;
        while (it.hasNext()) {
            function2LIZIZ = ((InterfaceC21235317wi) it.next()).LIZIZ();
        }
        return function2LIZIZ;
    }
}
