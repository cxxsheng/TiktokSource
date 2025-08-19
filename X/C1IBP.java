package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.als.AttachOption;
import com.bytedance.als.LiveValue;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.ThreadUtility;
import com.bytedance.als.exceptions.CreateBeforeContainerCreatedTimingException;
import com.bytedance.als.exceptions.CreateInLifecycleTimingException;
import com.bytedance.als.exceptions.LazyComponentTooLateTimingException;
import com.bytedance.als.exceptions.LazyComponentWithoutAttachTimingException;
import com.bytedance.als.exceptions.NotStartedException;
import com.bytedance.als.feature.FeatureApiComponent;
import com.bytedance.als.monitor.ComponentLifecycle;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.als.ui.Visibility;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.objectcontainer.StringName;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.1IBP, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IBP extends AbstractC1386510m4k implements ByteXGenericLifecycleObserver {
    public final String a;
    public final C0S0P b;
    public final C2274301DtJ c;
    public final StackTraceElement[] d;
    public final Lifecycle e;
    public final List<C1IBO> f;
    public final ArrayList<LogicComponent<?>> g;
    public final List<LogicComponent<?>> h;
    public final LifecycleOwner i;
    public final LifecycleRegistry j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Function1<? super Map<Class<?>, ? extends Map<ComponentLifecycle, Long>>, Unit> f5026m;
    public final C1IBJ n;
    public final C716760RxH o;
    public ObjectContainer p;
    public final ArrayList<Runnable> q;
    public final HashMap<String, C1IBJ> r;
    public final HashMap<String, C716760RxH> s;

    /* renamed from: t, reason: collision with root package name */
    public final HashMap<String, ObjectContainer> f5027t;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onActivityCreated();
            return;
        }
        if (event == Lifecycle.Event.ON_START) {
            onStart();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroyView();
        }
    }

    @Override // X.AbstractC1386510m4k
    public final List<LogicComponent<?>> LIZLLL() {
        return this.h;
    }

    @Override // X.AbstractC1386510m4k
    public final C2274301DtJ LJ() {
        return this.c;
    }

    @Override // X.AbstractC1386510m4k
    public final ObjectContainer LJFF() {
        return this.p;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        Iterator it = CollectionsKt___CollectionsKt.toList(this.g).iterator();
        while (it.hasNext()) {
            LJIIJJI((LogicComponent) it.next(), Lifecycle.State.STARTED);
        }
        this.j.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        Iterator it = CollectionsKt___CollectionsKt.toList(this.g).iterator();
        while (it.hasNext()) {
            LJIIJJI((LogicComponent) it.next(), Lifecycle.State.RESUMED);
        }
        this.j.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        Iterator it = CollectionsKt___CollectionsKt.toList(this.g).iterator();
        while (it.hasNext()) {
            LJIIJJI((LogicComponent) it.next(), Lifecycle.State.STARTED);
        }
        this.j.handleLifecycleEvent(Lifecycle.Event.ON_START);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        Iterator it = CollectionsKt___CollectionsKt.toList(this.g).iterator();
        while (it.hasNext()) {
            LJIIJJI((LogicComponent) it.next(), Lifecycle.State.CREATED);
        }
        this.j.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    public final void LJIIJ() {
        List<C1IBO> list = this.f;
        ArrayList arrayList = new ArrayList();
        for (C1IBO c1ibo : list) {
            if (c1ibo.LJ == AttachOption.IMMEDIATE) {
                arrayList.add(c1ibo);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1IBO c1ibo2 = (C1IBO) it.next();
                LogicComponent<?> logicComponent = null;
                if (c1ibo2.LIZ == null) {
                    ObjectContainer objectContainer = this.p;
                    if (objectContainer != null) {
                        logicComponent = (LogicComponent) objectContainer.LJII(null, c1ibo2.LIZIZ);
                    }
                } else if (FeatureApiComponent.class.isAssignableFrom(c1ibo2.LIZJ)) {
                    ObjectContainer objectContainer2 = this.p;
                    if (objectContainer2 != null) {
                        logicComponent = (LogicComponent) objectContainer2.LJII(null, c1ibo2.LIZIZ);
                    }
                } else {
                    ObjectContainer objectContainer3 = this.f5027t.get(c1ibo2.LIZ);
                    if (objectContainer3 != null) {
                        logicComponent = (LogicComponent) objectContainer3.LJII(null, c1ibo2.LIZIZ);
                    }
                }
                LJIIIIZZ(logicComponent, c1ibo2);
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onActivityCreated() {
        if (!this.k && this.c.LIZ) {
            LJIIJ();
        }
        this.k = true;
        Iterator it = CollectionsKt___CollectionsKt.toList(this.g).iterator();
        while (it.hasNext()) {
            LJIIJJI((LogicComponent) it.next(), Lifecycle.State.CREATED);
        }
        if (!this.i.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            this.j.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroyView() {
        HashMap map = new HashMap();
        for (LogicComponent<?> logicComponent : CollectionsKt___CollectionsKt.toList(this.g)) {
            LJIIJJI(logicComponent, Lifecycle.State.DESTROYED);
            map.put(logicComponent.getClass(), MapsKt__MapsKt.toMap(logicComponent.getPerformanceMonitorCalculate$als_release().LIZIZ));
        }
        this.e.removeObserver(this);
        Function1<? super Map<Class<?>, ? extends Map<ComponentLifecycle, Long>>, Unit> function1 = this.f5026m;
        if (function1 != null) {
            function1.invoke(map);
        }
        this.j.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v33, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v35, types: [T, com.bytedance.objectcontainer.ObjectContainer] */
    /* JADX WARN: Type inference failed for: r0v44, types: [T, com.bytedance.objectcontainer.ObjectContainer] */
    @Override // X.AbstractC1386510m4k
    public final void LJII() {
        ThreadUtility.LIZ();
        if (this.e.getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
            this.k = true;
        }
        this.o.LIZJ(C1IBF.class, this.n.LJ, null);
        C716760RxH c716760RxH = this.o;
        c716760RxH.LJII = this.c.LIZLLL;
        ObjectContainer objectContainerLIZ = c716760RxH.LIZ();
        objectContainerLIZ.LIZ.LIZIZ(this.d);
        this.p = objectContainerLIZ;
        Iterator<Runnable> it = this.q.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.q.clear();
        for (Map.Entry<String, C716760RxH> entry : this.s.entrySet()) {
            C716760RxH value = entry.getValue();
            C1IBJ c1ibj = this.r.get(entry.getKey());
            Intrinsics.checkNotNull(c1ibj);
            value.LIZJ(C1IBF.class, c1ibj.LJ, null);
        }
        for (Map.Entry<String, C716760RxH> entry2 : this.s.entrySet()) {
            HashMap<String, ObjectContainer> map = this.f5027t;
            String key = entry2.getKey();
            ObjectContainer objectContainerLIZ2 = entry2.getValue().LIZ();
            Intrinsics.checkNotNullExpressionValue(objectContainerLIZ2, "it.value.build()");
            map.put(key, objectContainerLIZ2);
        }
        List<C1IBO> list = this.f;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = ((ArrayList) list).iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            AttachOption attachOption = ((C1IBO) next).LJ;
            if (attachOption == AttachOption.LAZY || attachOption == AttachOption.FORCE_LAZY) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            if (!this.i.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                this.j.handleLifecycleEvent(Lifecycle.Event.ON_START);
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                final C1IBO c1ibo = (C1IBO) it3.next();
                final Class<LogicComponent<?>> cls = c1ibo.LIZIZ;
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (c1ibo.LIZ == null) {
                    ?? r0 = this.p;
                    if (r0 != 0) {
                        objectRef.element = r0;
                    } else {
                        throw new IllegalStateException("ALS container not started");
                    }
                } else if (FeatureApiComponent.class.isAssignableFrom(c1ibo.LIZJ)) {
                    ?? r02 = this.p;
                    if (r02 != 0) {
                        objectRef.element = r02;
                    } else {
                        throw new IllegalStateException("ALS container not started");
                    }
                } else {
                    ?? r03 = this.f5027t.get(c1ibo.LIZ);
                    if (r03 != 0) {
                        objectRef.element = r03;
                    } else {
                        throw new IllegalStateException("ALS container not started");
                    }
                }
                final ObjectContainer objectContainer = (ObjectContainer) objectRef.element;
                InterfaceC709880RmB<LogicComponent<?>> interfaceC709880RmB = new InterfaceC709880RmB<LogicComponent<?>>() { // from class: X.1IBK
                    @Override // X.InterfaceC709880RmB
                    public final void LIZ(Class instanceClass, Object obj, boolean z) {
                        LogicComponent<?> instance = (LogicComponent) obj;
                        Intrinsics.checkNotNullParameter(instanceClass, "instanceClass");
                        Intrinsics.checkNotNullParameter(instance, "instance");
                        ObjectContainer objectContainer2 = objectContainer;
                        Class<LogicComponent<?>> cls2 = cls;
                        objectContainer2.getClass();
                        objectContainer2.LJIIZILJ(new C550301yU(null, cls2), this);
                        if (c1ibo.LJ == AttachOption.FORCE_LAZY) {
                            C1IBP c1ibp = this;
                            if (c1ibp.k) {
                                if (c1ibp.l) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(cls.getName());
                                    sb.append(" is registered with AttachOption.FORCE_LAZY, it can not be created in ");
                                    sb.append(this.a);
                                    sb.append(" lifecycle method");
                                    throw new CreateInLifecycleTimingException(StringBuilderCache.release(sb));
                                }
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(cls.getName());
                                sb2.append(" is registered with AttachOption.FORCE_LAZY, it can not be created before ");
                                sb2.append(this.a);
                                sb2.append(" lifecycle method");
                                throw new CreateBeforeContainerCreatedTimingException(StringBuilderCache.release(sb2));
                            }
                        }
                        if (this.c.LIZJ) {
                            C632150Ok6.LIZ(cls);
                        }
                        if (this.e.getCurrentState() != Lifecycle.State.DESTROYED) {
                            this.LJIIIIZZ(instance, c1ibo);
                            return;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(cls.getName());
                        sb3.append(" is registered with AttachOption.LAZY or AttachOption.FORCE_LAZY, it can not be created after ");
                        sb3.append(this.a);
                        sb3.append(" lifecycle onDestroy");
                        throw new LazyComponentTooLateTimingException(StringBuilderCache.release(sb3));
                    }
                };
                objectContainer.getClass();
                objectContainer.LJIILL(new C550301yU(null, cls), interfaceC709880RmB);
                final LiveValue<Boolean> liveValue = c1ibo.LJFF;
                if (liveValue != null) {
                    Class<? extends InterfaceC383470Ety> cls2 = c1ibo.LIZJ;
                    ObjectContainer objectContainer2 = (ObjectContainer) objectRef.element;
                    if (objectContainer2.LIZLLL(cls2)) {
                        Object objLJII = objectContainer2.LJII(null, C1IBF.class);
                        Intrinsics.checkNotNullExpressionValue(objLJII, "diContainer.get(Attached…nentSearcher::class.java)");
                        LogicComponent<?> logicComponentLIZIZ = ((C1IBF) objLJII).LIZIZ(cls2);
                        if (logicComponentLIZIZ == null || logicComponentLIZIZ.getApiComponent() == null) {
                        }
                    }
                    liveValue.observe(this.i, new C08VT<Boolean>() { // from class: X.1IBN
                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object obj) {
                            if (((Boolean) obj).booleanValue()) {
                                C1IBP c1ibp = this.a;
                                ObjectContainer objectContainer3 = objectRef.element;
                                C1IBO c1ibo2 = c1ibo;
                                c1ibp.getClass();
                                if (objectContainer3 != null) {
                                    if (Intrinsics.areEqual(c1ibo2.LIZJ, InterfaceC383470Ety.class)) {
                                        objectContainer3.LJI(c1ibo2.LIZIZ);
                                    } else {
                                        objectContainer3.LJI(c1ibo2.LIZJ);
                                    }
                                    liveValue.LIZ(this);
                                    return;
                                }
                                throw new NotStartedException("componentsInitTiming triggered but alsLogicContainer not stated");
                            }
                        }
                    });
                }
            }
        }
        if (this.k || !this.c.LIZ) {
            LJIIJ();
        }
    }

    @Override // X.AbstractC1386510m4k
    public final void LJI(Function1<? super Map<Class<?>, ? extends Map<ComponentLifecycle, Long>>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f5026m = callback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIIZZ(LogicComponent<?> logicComponent, C1IBO c1ibo) {
        List<Class<? extends InterfaceC383470Ety>> list;
        List<Class<? extends InterfaceC383470Ety>> list2;
        ObjectContainer.Name name;
        List<Class<? extends InterfaceC383470Ety>> list3;
        if (logicComponent == null) {
            return;
        }
        if (logicComponent instanceof UISlotComponent) {
            UISlotComponent uISlotComponent = (UISlotComponent) logicComponent;
            Class<?> cls = c1ibo.LJI;
            Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<*>");
            uISlotComponent.setUiClass$als_release(cls);
            uISlotComponent.setSlotId$als_release(c1ibo.LJII);
            Visibility visibility = c1ibo.LJIIIIZZ;
            Intrinsics.checkNotNull(visibility);
            uISlotComponent.setDefaultVisibility$als_release(visibility);
        } else if (logicComponent instanceof C1EHX) {
            Class<?> cls2 = c1ibo.LJI;
            Intrinsics.checkNotNull(cls2, "null cannot be cast to non-null type java.lang.Class<*>");
            Intrinsics.checkNotNullParameter(cls2, "<set-?>");
            Visibility visibility2 = c1ibo.LJIIIIZZ;
            Intrinsics.checkNotNull(visibility2);
            Intrinsics.checkNotNullParameter(visibility2, "<set-?>");
            ((C1EHX) logicComponent).a = visibility2;
        } else if (logicComponent instanceof UIGroupLogicComponent) {
            UIGroupLogicComponent uIGroupLogicComponent = (UIGroupLogicComponent) logicComponent;
            uIGroupLogicComponent.e = c1ibo.LJII;
            Visibility visibility3 = c1ibo.LJIIIIZZ;
            Intrinsics.checkNotNull(visibility3);
            Intrinsics.checkNotNullParameter(visibility3, "<set-?>");
            uIGroupLogicComponent.f = visibility3;
        }
        if (c1ibo.LIZ == null) {
            this.n.LIZLLL.put(c1ibo.LIZIZ, logicComponent);
            C14P0 c14p0 = c1ibo.LIZLLL;
            if (c14p0 != null && (list3 = c14p0.LIZJ) != null) {
                Iterator<T> it = list3.iterator();
                while (it.hasNext()) {
                    this.n.LIZLLL.put(it.next(), logicComponent);
                }
            }
        } else if (FeatureApiComponent.class.isAssignableFrom(c1ibo.LIZJ)) {
            this.n.LIZLLL.put(c1ibo.LIZIZ, logicComponent);
            C14P0 c14p02 = c1ibo.LIZLLL;
            if (c14p02 != null && (list2 = c14p02.LIZJ) != null) {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    this.n.LIZLLL.put(it2.next(), logicComponent);
                }
            }
        } else {
            C1IBJ c1ibj = this.r.get(c1ibo.LIZ);
            Intrinsics.checkNotNull(c1ibj);
            C1IBJ c1ibj2 = c1ibj;
            c1ibj2.LIZLLL.put(c1ibo.LIZIZ, logicComponent);
            C14P0 c14p03 = c1ibo.LIZLLL;
            if (c14p03 != null && (list = c14p03.LIZJ) != null) {
                Iterator<T> it3 = list.iterator();
                while (it3.hasNext()) {
                    c1ibj2.LIZLLL.put(it3.next(), logicComponent);
                }
            }
        }
        ThreadUtility.LIZ();
        if (this.e.getCurrentState() != Lifecycle.State.DESTROYED) {
            if (!this.g.contains(logicComponent)) {
                this.g.add(logicComponent);
                if (!Intrinsics.areEqual(logicComponent.getApiComponent(), InterfaceC383470Ety.class) && !(logicComponent.getApiComponent() instanceof InterfaceC681150Qgw) && !(logicComponent instanceof InterfaceC1386550m4o)) {
                    this.b.LIZLLL(logicComponent.getApiComponent());
                }
                ObjectContainer objectContainer = this.p;
                if (objectContainer != null) {
                    name = objectContainer.LIZ;
                } else {
                    name = null;
                }
                logicComponent.setRegisteredObjectContainerName$als_release(name);
                if (this.e.getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
                    this.l = true;
                    logicComponent.dispatchOnCreate$als_release();
                    if (this.e.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                        logicComponent.dispatchOnStart$als_release();
                        if (this.e.getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                            logicComponent.dispatchOnResume$als_release();
                        }
                    }
                    this.l = false;
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("LogicComponent already exists");
        }
    }

    public final void LJIIJJI(LogicComponent<?> logicComponent, Lifecycle.State state) {
        this.l = true;
        int i = C792120UvX.LIZ[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        if (logicComponent.getLifecycle().getCurrentState().compareTo(Lifecycle.State.RESUMED) >= 0) {
                            logicComponent.dispatchOnPause$als_release();
                        }
                        if (logicComponent.getLifecycle().getCurrentState().compareTo(Lifecycle.State.STARTED) >= 0) {
                            logicComponent.dispatchOnStop$als_release();
                        }
                        if (logicComponent.getLifecycle().getCurrentState().compareTo(Lifecycle.State.CREATED) >= 0) {
                            logicComponent.dispatchOnDestroy$als_release();
                            InterfaceC383470Ety instance = logicComponent.getApiComponent();
                            if (!Intrinsics.areEqual(instance, InterfaceC383470Ety.class)) {
                                C0S0P c0s0p = this.b;
                                c0s0p.getClass();
                                Intrinsics.checkNotNullParameter(instance, "instance");
                                if (!c0s0p.LIZJ) {
                                    ((HashMap) c0s0p.LIZIZ).remove(instance.getClass());
                                }
                            }
                        }
                    }
                } else if (logicComponent.getLifecycle().getCurrentState().compareTo(Lifecycle.State.RESUMED) < 0) {
                    if (logicComponent.getLifecycle().getCurrentState().compareTo(Lifecycle.State.CREATED) < 0) {
                        logicComponent.dispatchOnCreate$als_release();
                    }
                    if (logicComponent.getLifecycle().getCurrentState().compareTo(Lifecycle.State.STARTED) < 0) {
                        logicComponent.dispatchOnStart$als_release();
                    }
                    logicComponent.dispatchOnResume$als_release();
                }
            } else {
                Lifecycle.State currentState = logicComponent.getLifecycle().getCurrentState();
                Lifecycle.State state2 = Lifecycle.State.STARTED;
                if (currentState.compareTo(state2) < 0) {
                    if (logicComponent.getLifecycle().getCurrentState().compareTo(Lifecycle.State.CREATED) < 0) {
                        logicComponent.dispatchOnCreate$als_release();
                    }
                    logicComponent.dispatchOnStart$als_release();
                } else if (logicComponent.getLifecycle().getCurrentState().compareTo(state2) > 0) {
                    logicComponent.dispatchOnPause$als_release();
                }
            }
        } else {
            Lifecycle.State currentState2 = logicComponent.getLifecycle().getCurrentState();
            Lifecycle.State state3 = Lifecycle.State.CREATED;
            if (currentState2.compareTo(state3) < 0) {
                logicComponent.dispatchOnCreate$als_release();
            } else {
                if (logicComponent.getLifecycle().getCurrentState().compareTo(Lifecycle.State.STARTED) > 0) {
                    logicComponent.dispatchOnPause$als_release();
                }
                if (logicComponent.getLifecycle().getCurrentState().compareTo(state3) > 0) {
                    logicComponent.dispatchOnStop$als_release();
                }
            }
        }
        this.l = false;
    }

    @Override // X.AbstractC1386510m4k
    public final AbstractC1386510m4k LIZ(String str, AttachOption attachOption, LiveValue liveValue, Class apiComponentClazz, Class logicComponentClazz, Function1 provider) {
        Intrinsics.checkNotNullParameter(attachOption, "attachOption");
        Intrinsics.checkNotNullParameter(apiComponentClazz, "apiComponentClazz");
        Intrinsics.checkNotNullParameter(logicComponentClazz, "logicComponentClazz");
        Intrinsics.checkNotNullParameter(provider, "provider");
        LJIIIZ(str, attachOption, liveValue, apiComponentClazz, logicComponentClazz, null, 0, null, provider);
        return this;
    }

    public C1IBP(String containerName, Lifecycle containerLifecycle, C0S0P apiCenter, ObjectContainer objectContainer, C2274301DtJ config, StackTraceElement[] stackTraceElementArr) {
        Intrinsics.checkNotNullParameter(containerName, "containerName");
        Intrinsics.checkNotNullParameter(containerLifecycle, "containerLifecycle");
        Intrinsics.checkNotNullParameter(apiCenter, "apiCenter");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = containerName;
        this.b = apiCenter;
        this.c = config;
        this.d = stackTraceElementArr;
        this.e = containerLifecycle;
        this.f = new ArrayList();
        ArrayList<LogicComponent<?>> arrayList = new ArrayList<>();
        this.g = arrayList;
        this.h = arrayList;
        this.i = new LifecycleOwner() { // from class: X.1IBS
            @Override // androidx.lifecycle.LifecycleOwner
            public final Lifecycle getLifecycle() {
                return this.a.j;
            }
        };
        this.j = new LifecycleRegistry(this.i);
        this.n = new C1IBJ(objectContainer);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(containerName);
        sb.append(" attach{}");
        this.o = new C716760RxH(new StringName(StringBuilderCache.release(sb)), objectContainer);
        this.q = new ArrayList<>();
        this.r = new HashMap<>();
        this.s = new HashMap<>();
        this.f5027t = new HashMap<>();
        containerLifecycle.addObserver(this);
        if (objectContainer == null) {
            C716760RxH c716760RxH = new C716760RxH(new StringName("empty_parent"), null);
            c716760RxH.LJII = config.LIZLLL;
            c716760RxH.LIZ();
        }
    }

    @Override // X.AbstractC1386510m4k
    public final AbstractC1386510m4k LIZJ(String str, AttachOption attachOption, LiveValue liveValue, Class apiComponentClazz, Class logicComponentClazz, int i, Visibility defaultVisibility, Function1 provider) {
        Intrinsics.checkNotNullParameter(attachOption, "attachOption");
        Intrinsics.checkNotNullParameter(apiComponentClazz, "apiComponentClazz");
        Intrinsics.checkNotNullParameter(logicComponentClazz, "logicComponentClazz");
        Intrinsics.checkNotNullParameter(defaultVisibility, "defaultVisibility");
        Intrinsics.checkNotNullParameter(provider, "provider");
        LJIIIZ(str, attachOption, liveValue, apiComponentClazz, logicComponentClazz, null, i, defaultVisibility, provider);
        return this;
    }

    @Override // X.AbstractC1386510m4k
    public final AbstractC1386510m4k LIZIZ(String str, AttachOption attachOption, LiveValue liveValue, Class apiComponentClazz, Class logicComponentClazz, Class uiClazz, int i, Visibility defaultVisibility, Function1 provider) {
        Intrinsics.checkNotNullParameter(attachOption, "attachOption");
        Intrinsics.checkNotNullParameter(apiComponentClazz, "apiComponentClazz");
        Intrinsics.checkNotNullParameter(logicComponentClazz, "logicComponentClazz");
        Intrinsics.checkNotNullParameter(uiClazz, "uiClazz");
        Intrinsics.checkNotNullParameter(defaultVisibility, "defaultVisibility");
        Intrinsics.checkNotNullParameter(provider, "provider");
        LJIIIZ(str, attachOption, liveValue, apiComponentClazz, logicComponentClazz, uiClazz, i, defaultVisibility, provider);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIZ(final String str, AttachOption attachOption, LiveValue liveValue, Class cls, final Class cls2, Class cls3, int i, Visibility visibility, final Function1 function1) {
        if ((Intrinsics.areEqual(cls, InterfaceC383470Ety.class) || Intrinsics.areEqual(cls, FeatureApiComponent.class)) && ((attachOption == AttachOption.LAZY || attachOption == AttachOption.FORCE_LAZY) && liveValue == null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Because ");
            sb.append(cls2);
            sb.append(" only implement ApiComponent or FeatureApiComponent, its attachOption is ");
            sb.append(attachOption);
            sb.append(", its attachTiming can't be null");
            throw new LazyComponentWithoutAttachTimingException(StringBuilderCache.release(sb));
        }
        final C14P0 c14p0LIZ = new C20341714bs(cls).LIZ();
        Intrinsics.checkNotNull(cls2, "null cannot be cast to non-null type java.lang.Class<com.bytedance.als.LogicComponent<*>>");
        final C1IBO c1ibo = new C1IBO(i, attachOption, c14p0LIZ, liveValue, visibility, cls2, cls, cls3, str);
        ((ArrayList) this.f).add(c1ibo);
        if (str == null) {
            this.n.LIZIZ.put(cls2, c1ibo);
            this.n.LIZJ.put(cls2, cls2);
            if (c14p0LIZ != null) {
                this.n.LIZJ.put(c14p0LIZ.LIZ, cls2);
                Iterator<T> it = c14p0LIZ.LIZIZ.iterator();
                while (it.hasNext()) {
                    this.n.LIZJ.put(it.next(), cls2);
                }
            }
            this.o.LIZLLL(cls2, null, new AbstractC716790RxK<Object>() { // from class: X.0Gax
                @Override // X.AbstractC716790RxK
                public final Object LIZIZ(ObjectContainer container) {
                    Intrinsics.checkNotNullParameter(container, "container");
                    return function1.invoke(container);
                }
            });
            if (c14p0LIZ != null) {
                C716760RxH c716760RxH = this.o;
                Class<? extends InterfaceC383470Ety> cls4 = c14p0LIZ.LIZ;
                Intrinsics.checkNotNull(cls4, "null cannot be cast to non-null type java.lang.Class<A of com.bytedance.als.FeatureAlsLogicContainer.attachComponentInternal>");
                C716680Rx9 c716680Rx9LIZLLL = c716760RxH.LIZLLL(cls4, null, new AbstractC716790RxK<Object>() { // from class: X.0R6h
                    @Override // X.AbstractC716790RxK
                    public final Object LIZIZ(ObjectContainer container) {
                        Intrinsics.checkNotNullParameter(container, "container");
                        return ((LogicComponent) container.LJII(null, cls2)).getApiComponent();
                    }
                });
                for (Object obj : c14p0LIZ.LIZIZ) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Class<kotlin.Any?>");
                    c716680Rx9LIZLLL.LIZ(obj);
                }
                return;
            }
            return;
        }
        if (FeatureApiComponent.class.isAssignableFrom(cls)) {
            this.n.LIZIZ.put(cls2, c1ibo);
            this.n.LIZJ.put(cls2, cls2);
            if (c14p0LIZ != null) {
                this.n.LIZJ.put(c14p0LIZ.LIZ, cls2);
                Iterator<T> it2 = c14p0LIZ.LIZIZ.iterator();
                while (it2.hasNext()) {
                    this.n.LIZJ.put(it2.next(), cls2);
                }
            }
            this.o.LIZLLL(cls2, null, new AbstractC716790RxK<Object>() { // from class: X.1Dtm
                @Override // X.AbstractC716790RxK
                public final Object LIZIZ(ObjectContainer container) {
                    Intrinsics.checkNotNullParameter(container, "container");
                    ObjectContainer objectContainer = this.LIZIZ.f5027t.get(str);
                    Intrinsics.checkNotNull(objectContainer);
                    return function1.invoke(objectContainer);
                }
            });
            if (c14p0LIZ != null) {
                C716760RxH c716760RxH2 = this.o;
                Class<? extends InterfaceC383470Ety> cls5 = c14p0LIZ.LIZ;
                Intrinsics.checkNotNull(cls5, "null cannot be cast to non-null type java.lang.Class<A of com.bytedance.als.FeatureAlsLogicContainer.attachComponentInternal>");
                C716680Rx9 c716680Rx9LIZLLL2 = c716760RxH2.LIZLLL(cls5, null, new AbstractC716790RxK<Object>() { // from class: X.0R6i
                    @Override // X.AbstractC716790RxK
                    public final Object LIZIZ(ObjectContainer container) {
                        Intrinsics.checkNotNullParameter(container, "container");
                        return ((LogicComponent) container.LJII(null, cls2)).getApiComponent();
                    }
                });
                for (Object obj2 : c14p0LIZ.LIZIZ) {
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.lang.Class<kotlin.Any?>");
                    c716680Rx9LIZLLL2.LIZ(obj2);
                }
                return;
            }
            return;
        }
        this.q.add(new Runnable() { // from class: X.1IBR
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                C1IBP this$0 = this.a;
                String str2 = str;
                final Class<?> logicComponentClazz = cls2;
                C1IBO componentInfo = c1ibo;
                C14P0 c14p0 = c14p0LIZ;
                final Function1 provider = function1;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(logicComponentClazz, "$logicComponentClazz");
                Intrinsics.checkNotNullParameter(componentInfo, "$componentInfo");
                Intrinsics.checkNotNullParameter(provider, "$provider");
                C1IBJ c1ibj = this$0.r.get(str2);
                if (c1ibj == null) {
                    c1ibj = new C1IBJ(this$0.p);
                    this$0.r.put(str2, c1ibj);
                }
                C1IBJ c1ibj2 = c1ibj;
                c1ibj2.LIZIZ.put(logicComponentClazz, componentInfo);
                c1ibj2.LIZJ.put(logicComponentClazz, logicComponentClazz);
                if (c14p0 != null) {
                    c1ibj2.LIZJ.put(c14p0.LIZ, logicComponentClazz);
                    Iterator<T> it3 = c14p0.LIZIZ.iterator();
                    while (it3.hasNext()) {
                        c1ibj2.LIZJ.put(it3.next(), logicComponentClazz);
                    }
                }
                C716760RxH c716760RxH3 = this$0.s.get(str2);
                if (c716760RxH3 == null) {
                    c716760RxH3 = new C716760RxH(new StringName(str2), this$0.p);
                    c716760RxH3.LJII = this$0.c.LIZLLL;
                    this$0.s.put(str2, c716760RxH3);
                }
                c716760RxH3.LIZLLL(logicComponentClazz, null, new AbstractC716790RxK<Object>() { // from class: X.0Gay
                    @Override // X.AbstractC716790RxK
                    public final Object LIZIZ(ObjectContainer container) {
                        Intrinsics.checkNotNullParameter(container, "container");
                        return provider.invoke(container);
                    }
                });
                if (c14p0 != null) {
                    Class<? extends InterfaceC383470Ety> cls6 = c14p0.LIZ;
                    Intrinsics.checkNotNull(cls6, "null cannot be cast to non-null type java.lang.Class<A of com.bytedance.als.FeatureAlsLogicContainer.attachComponentInternal$lambda$8>");
                    C716680Rx9 c716680Rx9LIZLLL3 = c716760RxH3.LIZLLL(cls6, null, new AbstractC716790RxK<Object>() { // from class: X.0R6g
                        @Override // X.AbstractC716790RxK
                        public final Object LIZIZ(ObjectContainer container) {
                            Intrinsics.checkNotNullParameter(container, "container");
                            return ((LogicComponent) container.LJII(null, logicComponentClazz)).getApiComponent();
                        }
                    });
                    for (Object obj3 : c14p0.LIZIZ) {
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type java.lang.Class<kotlin.Any?>");
                        c716680Rx9LIZLLL3.LIZ(obj3);
                    }
                }
            }
        });
    }
}
