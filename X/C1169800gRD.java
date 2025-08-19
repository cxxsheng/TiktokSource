package X;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchStartupPerfOptExperiment;
import com.ss.android.ugc.aweme.search.tasks.TaskRegistry;
import com.ss.android.ugc.aweme.search.tasks.ThreadType;
import com.ss.android.ugc.aweme.search.tasks.When;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gRD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1169800gRD implements InterfaceC1168880gPj {
    public final Handler LIZ;
    public final C1169810gRE LIZIZ;
    public final C1169860gRJ LIZJ;
    public final Set<C0ZC8> LIZLLL;
    public Activity LJ;
    public int LJFF;
    public final C1169790gRC LJI;

    @Override // X.InterfaceC1168880gPj
    public final Activity getActivity() {
        return this.LJ;
    }

    @Override // X.InterfaceC1168880gPj
    public final C1169890gRM LIZ() {
        return this.LIZJ.LIZLLL;
    }

    public final <T extends InterfaceCallableC1169830gRG<?>> T LIZLLL(Class<T> modelClass) {
        T t2;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        C1169810gRE c1169810gRE = this.LIZIZ;
        synchronized (c1169810gRE) {
            String canonicalName = modelClass.getCanonicalName();
            if (canonicalName != null) {
                HashMap<String, InterfaceCallableC1169830gRG<?>> map = c1169810gRE.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TaskStore.DefaultKey:");
                sb.append(canonicalName);
                t2 = (T) map.get(StringBuilderCache.release(sb));
            } else {
                throw new IllegalArgumentException("Local and anonymous classes can not be Tasks.");
            }
        }
        return t2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0gRC] */
    public C1169800gRD(TransmitHandler operationThread) {
        Intrinsics.checkNotNullParameter(operationThread, "operationThread");
        this.LIZ = operationThread;
        this.LIZIZ = new C1169810gRE();
        this.LIZJ = new C1169860gRJ(this, operationThread);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.LIZLLL = linkedHashSet;
        this.LJI = new MessageQueue.IdleHandler() { // from class: X.0gRC
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                int i = this.LIZ.LJFF;
                SearchStartupPerfOptExperiment.LIZ.getClass();
                if (i < SearchStartupPerfOptExperiment.LIZIZ.LIZJ()) {
                    this.LIZ.LJFF++;
                    return true;
                }
                if (C210200kj.LIZ) {
                    C1169800gRD c1169800gRD = this.LIZ;
                    When when = When.IDLE;
                    Iterator<C0ZC8> it = c1169800gRD.LIZLLL.iterator();
                    while (it.hasNext()) {
                        Iterator<C1168870gPi> it2 = c1169800gRD.LIZIZ.LIZ(it.next()).iterator();
                        while (it2.hasNext()) {
                            for (InterfaceCallableC1169830gRG<?> interfaceCallableC1169830gRG : it2.next().LIZ) {
                                if (interfaceCallableC1169830gRG.LIZIZ() != when || interfaceCallableC1169830gRG.isDone()) {
                                }
                            }
                        }
                    }
                    return false;
                }
                this.LIZ.LIZJ(When.IDLE, null);
                return true;
            }
        };
        linkedHashSet.add(C1169960gRT.LIZ);
        C1169910gRO.LIZ.post(new Runnable() { // from class: X.0gRR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Looper.myQueue().addIdleHandler(this.a.LJI);
            }
        });
        Set services = ServiceManager.get().getServices(TaskRegistry.class);
        Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
        Iterator it = services.iterator();
        while (it.hasNext()) {
            ((TaskRegistry) it.next()).LIZ(this);
        }
    }

    @Override // X.InterfaceC1168880gPj
    public final void LIZIZ(C1169930gRQ scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1169810gRE c1169810gRE = this.LIZIZ;
        synchronized (c1169810gRE) {
            C1169930gRQ c1169930gRQ = c1169810gRE.LIZJ.get(scene.LIZ);
            if (c1169930gRQ != null) {
                HashMap<C0ZC8, C1169930gRQ> map = c1169810gRE.LIZJ;
                C0ZC8 c0zc8 = scene.LIZ;
                map.put(c0zc8, new C1169930gRQ(c0zc8, CollectionsKt___CollectionsKt.plus((Collection) c1169930gRQ.LIZIZ, (Iterable) scene.LIZIZ)));
            } else {
                c1169810gRE.LIZJ.put(scene.LIZ, scene);
            }
            Iterator<C1168870gPi> it = scene.LIZIZ.iterator();
            while (it.hasNext()) {
                for (InterfaceCallableC1169830gRG<?> interfaceCallableC1169830gRG : it.next().LIZ) {
                    String strId = interfaceCallableC1169830gRG.id();
                    if (!c1169810gRE.LIZ.containsKey(strId)) {
                        c1169810gRE.LIZ.put(strId, interfaceCallableC1169830gRG);
                        c1169810gRE.LIZIZ.put(C1169820gRF.LIZ(interfaceCallableC1169830gRG), interfaceCallableC1169830gRG);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Task id = ");
                        sb.append(strId);
                        sb.append(" must be unique.");
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                }
            }
        }
    }

    public final void LIZJ(final When point, final C0ZC8 c0zc8) {
        Intrinsics.checkNotNullParameter(point, "point");
        Runnable runnable = new Runnable() { // from class: X.0gRB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<C1168870gPi> listEmptyList;
                When when = point;
                if (when == When.SEARCH_RESULT_PAGE_SHOW) {
                    Set<C0ZC8> set = this.LIZLLL;
                    C0ZC8 c0zc82 = c0zc8;
                    if (c0zc82 != null) {
                        set.add(c0zc82);
                    } else {
                        throw new IllegalArgumentException("Miss scene when search result page shown.");
                    }
                } else if (when == When.SEARCH_PAGE_LAUNCH_BUTTON_CLICK || when == When.SEARCH_PAGE_BOOT_START) {
                    this.LIZLLL.add(C1169960gRT.LIZIZ);
                }
                Iterator<C0ZC8> it = this.LIZLLL.iterator();
                while (it.hasNext()) {
                    for (C1168870gPi c1168870gPi : this.LIZIZ.LIZ(it.next())) {
                        ArrayList arrayList = new ArrayList();
                        When when2 = point;
                        for (InterfaceCallableC1169830gRG<?> interfaceCallableC1169830gRG : c1168870gPi.LIZ) {
                            if (interfaceCallableC1169830gRG.LIZIZ() == when2) {
                                arrayList.add(interfaceCallableC1169830gRG);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            final C1169860gRJ c1169860gRJ = this.LIZJ;
                            C1168870gPi c1168870gPi2 = new C1168870gPi(arrayList, c1168870gPi.LIZIZ);
                            c1169860gRJ.getClass();
                            int i = C0ULT.LIZ[c1168870gPi2.LIZIZ.ordinal()];
                            if (i != 1) {
                                if (i != 2) {
                                    final List<InterfaceCallableC1169830gRG<?>> list = c1168870gPi2.LIZ;
                                    c1169860gRJ.LIZ.post(new Runnable() { // from class: X.0gRH
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            for (InterfaceCallableC1169830gRG<?> interfaceCallableC1169830gRG2 : list) {
                                                if (interfaceCallableC1169830gRG2.isDone()) {
                                                    interfaceCallableC1169830gRG2.LJ();
                                                } else if (!c1169860gRJ.LIZ(interfaceCallableC1169830gRG2)) {
                                                    if (interfaceCallableC1169830gRG2.thread() == ThreadType.UI_THREAD) {
                                                        c1169860gRJ.LIZIZ.submit(interfaceCallableC1169830gRG2);
                                                    } else if (interfaceCallableC1169830gRG2.thread() == ThreadType.BACKGROUND) {
                                                        c1169860gRJ.LIZLLL.submit(interfaceCallableC1169830gRG2);
                                                    }
                                                }
                                            }
                                        }
                                    });
                                } else {
                                    final List<InterfaceCallableC1169830gRG<?>> list2 = c1168870gPi2.LIZ;
                                    c1169860gRJ.LIZ.post(new Runnable() { // from class: X.0gRI
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            for (InterfaceCallableC1169830gRG<?> interfaceCallableC1169830gRG2 : list2) {
                                                if (interfaceCallableC1169830gRG2.isDone()) {
                                                    interfaceCallableC1169830gRG2.LJ();
                                                } else if (!c1169860gRJ.LIZ(interfaceCallableC1169830gRG2)) {
                                                    if (interfaceCallableC1169830gRG2.thread() == ThreadType.UI_THREAD) {
                                                        c1169860gRJ.LIZIZ.submit(interfaceCallableC1169830gRG2);
                                                    } else if (interfaceCallableC1169830gRG2.thread() == ThreadType.BACKGROUND) {
                                                        c1169860gRJ.LIZJ.submit(interfaceCallableC1169830gRG2);
                                                    }
                                                }
                                            }
                                        }
                                    });
                                }
                            } else {
                                final List<InterfaceCallableC1169830gRG<?>> list3 = c1168870gPi2.LIZ;
                                c1169860gRJ.LIZ.post(new Runnable() { // from class: X.0gRH
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        for (InterfaceCallableC1169830gRG<?> interfaceCallableC1169830gRG2 : list3) {
                                            if (interfaceCallableC1169830gRG2.isDone()) {
                                                interfaceCallableC1169830gRG2.LJ();
                                            } else if (!c1169860gRJ.LIZ(interfaceCallableC1169830gRG2)) {
                                                if (interfaceCallableC1169830gRG2.thread() == ThreadType.UI_THREAD) {
                                                    c1169860gRJ.LIZIZ.submit(interfaceCallableC1169830gRG2);
                                                } else if (interfaceCallableC1169830gRG2.thread() == ThreadType.BACKGROUND) {
                                                    c1169860gRJ.LIZLLL.submit(interfaceCallableC1169830gRG2);
                                                }
                                            }
                                        }
                                    }
                                });
                            }
                        }
                    }
                }
                When when3 = point;
                if (when3 == When.SEARCH_RESULT_PAGE_HIDE) {
                    Set<C0ZC8> set2 = this.LIZLLL;
                    C0ZC8 c0zc83 = c0zc8;
                    if (c0zc83 != null) {
                        set2.remove(c0zc83);
                        for (C1168870gPi c1168870gPi3 : this.LIZIZ.LIZ(c0zc8)) {
                            C1169860gRJ c1169860gRJ2 = this.LIZJ;
                            final List<InterfaceCallableC1169830gRG<?>> list4 = c1168870gPi3.LIZ;
                            c1169860gRJ2.getClass();
                            Intrinsics.checkNotNullParameter(list4, "list");
                            c1169860gRJ2.LIZ.post(new Runnable() { // from class: X.0gRA
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    for (InterfaceCallableC1169830gRG<?> interfaceCallableC1169830gRG2 : list4) {
                                        if (interfaceCallableC1169830gRG2 instanceof InterfaceC1169760gR9) {
                                            ((InterfaceC1169760gR9) interfaceCallableC1169830gRG2).cancel();
                                        }
                                    }
                                }
                            });
                        }
                        return;
                    }
                    throw new IllegalArgumentException("Miss scene when search result page hide.");
                }
                if (when3 == When.SEARCH_PAGE_BOOT_FINISH) {
                    Set<C0ZC8> set3 = this.LIZLLL;
                    C0ZC8 c0zc84 = C1169960gRT.LIZIZ;
                    set3.remove(c0zc84);
                    for (C1168870gPi c1168870gPi4 : this.LIZIZ.LIZ(c0zc84)) {
                        C1169860gRJ c1169860gRJ3 = this.LIZJ;
                        final List<InterfaceCallableC1169830gRG<?>> list5 = c1168870gPi4.LIZ;
                        c1169860gRJ3.getClass();
                        Intrinsics.checkNotNullParameter(list5, "list");
                        c1169860gRJ3.LIZ.post(new Runnable() { // from class: X.0gRA
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                for (InterfaceCallableC1169830gRG<?> interfaceCallableC1169830gRG2 : list5) {
                                    if (interfaceCallableC1169830gRG2 instanceof InterfaceC1169760gR9) {
                                        ((InterfaceC1169760gR9) interfaceCallableC1169830gRG2).cancel();
                                    }
                                }
                            }
                        });
                    }
                    C1169810gRE c1169810gRE = this.LIZIZ;
                    C0ZC8 scene = C1169960gRT.LIZIZ;
                    synchronized (c1169810gRE) {
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        C1169930gRQ c1169930gRQ = c1169810gRE.LIZJ.get(scene);
                        if (c1169930gRQ == null || (listEmptyList = c1169930gRQ.LIZIZ) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        Iterator<C1168870gPi> it2 = listEmptyList.iterator();
                        while (it2.hasNext()) {
                            for (InterfaceCallableC1169830gRG<?> interfaceCallableC1169830gRG2 : it2.next().LIZ) {
                                c1169810gRE.LIZ.remove(interfaceCallableC1169830gRG2.id());
                                c1169810gRE.LIZIZ.remove(C1169820gRF.LIZ(interfaceCallableC1169830gRG2));
                            }
                        }
                        c1169810gRE.LIZJ.remove(scene);
                    }
                }
            }
        };
        if (Intrinsics.areEqual(Looper.myLooper(), this.LIZ.getLooper())) {
            runnable.run();
        } else {
            this.LIZ.post(runnable);
        }
    }
}
