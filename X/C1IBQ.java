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

/* renamed from: X.1IBQ, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IBQ extends AbstractC1386510m4k implements ByteXGenericLifecycleObserver {
    public final String a;
    public final C0S0P b;
    public final ObjectContainer c;
    public final C2274301DtJ d;
    public final StackTraceElement[] e;
    public final Lifecycle f;
    public final List<C1IBO> g;
    public final ArrayList<LogicComponent<?>> h;
    public final List<LogicComponent<?>> i;
    public final LifecycleOwner j;
    public final LifecycleRegistry k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5028m;
    public Function1<? super Map<Class<?>, ? extends Map<ComponentLifecycle, Long>>, Unit> n;
    public final C1IBJ o;
    public final C716760RxH p;
    public ObjectContainer q;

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
        return this.i;
    }

    @Override // X.AbstractC1386510m4k
    public final C2274301DtJ LJ() {
        return this.d;
    }

    @Override // X.AbstractC1386510m4k
    public final ObjectContainer LJFF() {
        return this.q;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlsLogicContainer ");
        sb.append(this.a);
        sb.append(" attach{} onPause");
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        Iterator it = CollectionsKt___CollectionsKt.toList(this.h).iterator();
        while (it.hasNext()) {
            LJIIJJI((LogicComponent) it.next(), Lifecycle.State.STARTED);
        }
        this.k.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlsLogicContainer ");
        sb.append(this.a);
        sb.append(" attach{} onResume");
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        Iterator it = CollectionsKt___CollectionsKt.toList(this.h).iterator();
        while (it.hasNext()) {
            LJIIJJI((LogicComponent) it.next(), Lifecycle.State.RESUMED);
        }
        this.k.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlsLogicContainer ");
        sb.append(this.a);
        sb.append(" attach{} onStart");
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        Iterator it = CollectionsKt___CollectionsKt.toList(this.h).iterator();
        while (it.hasNext()) {
            LJIIJJI((LogicComponent) it.next(), Lifecycle.State.STARTED);
        }
        this.k.handleLifecycleEvent(Lifecycle.Event.ON_START);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlsLogicContainer ");
        sb.append(this.a);
        sb.append(" attach{} onStop");
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        Iterator it = CollectionsKt___CollectionsKt.toList(this.h).iterator();
        while (it.hasNext()) {
            LJIIJJI((LogicComponent) it.next(), Lifecycle.State.CREATED);
        }
        this.k.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    public final void LJIIJ() {
        List<C1IBO> list = this.g;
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
                ObjectContainer objectContainer = this.q;
                LogicComponent<?> logicComponent = null;
                if (objectContainer != null) {
                    logicComponent = (LogicComponent) objectContainer.LJII(null, c1ibo2.LIZIZ);
                }
                LJIIIIZZ(logicComponent, c1ibo2);
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onActivityCreated() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlsLogicContainer ");
        sb.append(this.a);
        sb.append(" attach{} onActivityCreated");
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        if (!this.l && this.d.LIZ) {
            LJIIJ();
        }
        this.l = true;
        Iterator it = CollectionsKt___CollectionsKt.toList(this.h).iterator();
        while (it.hasNext()) {
            LJIIJJI((LogicComponent) it.next(), Lifecycle.State.CREATED);
        }
        if (!this.j.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            this.k.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroyView() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlsLogicContainer ");
        sb.append(this.a);
        sb.append(" attach{} onDestroyView");
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        HashMap map = new HashMap();
        for (LogicComponent<?> logicComponent : CollectionsKt___CollectionsKt.toList(this.h)) {
            LJIIJJI(logicComponent, Lifecycle.State.DESTROYED);
            map.put(logicComponent.getClass(), MapsKt__MapsKt.toMap(logicComponent.getPerformanceMonitorCalculate$als_release().LIZIZ));
        }
        this.f.removeObserver(this);
        Function1<? super Map<Class<?>, ? extends Map<ComponentLifecycle, Long>>, Unit> function1 = this.n;
        if (function1 != null) {
            function1.invoke(map);
        }
        this.k.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    @Override // X.AbstractC1386510m4k
    public final void LJII() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" start");
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        ThreadUtility.LIZ();
        if (this.f.getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
            this.l = true;
        }
        this.p.LIZJ(C1IBF.class, this.o.LJ, null);
        C716760RxH c716760RxH = this.p;
        c716760RxH.LJII = this.d.LIZLLL;
        ObjectContainer objectContainerLIZ = c716760RxH.LIZ();
        objectContainerLIZ.LIZ.LIZIZ(this.e);
        this.q = objectContainerLIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this);
        sb2.append(" ObjectContainer build successfully");
        C2269431DlS.LIZ(StringBuilderCache.release(sb2));
        List<C1IBO> list = this.g;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            AttachOption attachOption = ((C1IBO) next).LJ;
            if (attachOption == AttachOption.LAZY || attachOption == AttachOption.FORCE_LAZY) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            if (!this.j.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                this.k.handleLifecycleEvent(Lifecycle.Event.ON_START);
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                final C1IBO c1ibo = (C1IBO) it2.next();
                final Class<LogicComponent<?>> cls = c1ibo.LIZIZ;
                InterfaceC709880RmB<LogicComponent<?>> interfaceC709880RmB = new InterfaceC709880RmB<LogicComponent<?>>() { // from class: X.1IBL
                    @Override // X.InterfaceC709880RmB
                    public final void LIZ(Class instanceClass, Object obj, boolean z) {
                        LogicComponent<?> instance = (LogicComponent) obj;
                        Intrinsics.checkNotNullParameter(instanceClass, "instanceClass");
                        Intrinsics.checkNotNullParameter(instance, "instance");
                        ObjectContainer objectContainer = this.a.q;
                        if (objectContainer != null) {
                            objectContainer.LJIIZILJ(new C550301yU(null, cls), this);
                        }
                        if (c1ibo.LJ == AttachOption.FORCE_LAZY) {
                            C1IBQ c1ibq = this.a;
                            if (c1ibq.l) {
                                if (c1ibq.f5028m) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(cls.getName());
                                    sb3.append(" is registered with AttachOption.FORCE_LAZY, it can not be created in ");
                                    sb3.append(this.a.a);
                                    sb3.append(" lifecycle method");
                                    throw new CreateInLifecycleTimingException(StringBuilderCache.release(sb3));
                                }
                            } else {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(cls.getName());
                                sb4.append(" is registered with AttachOption.FORCE_LAZY, it can not be created before ");
                                sb4.append(this.a.a);
                                sb4.append(" lifecycle method");
                                throw new CreateBeforeContainerCreatedTimingException(StringBuilderCache.release(sb4));
                            }
                        }
                        if (this.a.d.LIZJ) {
                            C632150Ok6.LIZ(cls);
                        }
                        if (this.a.f.getCurrentState() != Lifecycle.State.DESTROYED) {
                            this.a.LJIIIIZZ(instance, c1ibo);
                            return;
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(cls.getName());
                        sb5.append(" is registered with AttachOption.LAZY or AttachOption.FORCE_LAZY, it can not be created after ");
                        sb5.append(this.a.a);
                        sb5.append(" lifecycle onDestroy");
                        throw new LazyComponentTooLateTimingException(StringBuilderCache.release(sb5));
                    }
                };
                ObjectContainer objectContainer = this.q;
                if (objectContainer != null) {
                    objectContainer.LJIILL(new C550301yU(null, cls), interfaceC709880RmB);
                }
                final LiveValue<Boolean> liveValue = c1ibo.LJFF;
                if (liveValue != null) {
                    Class<? extends InterfaceC383470Ety> clazz = c1ibo.LIZJ;
                    Intrinsics.checkNotNullParameter(clazz, "clazz");
                    ObjectContainer objectContainer2 = this.q;
                    if (objectContainer2 != null) {
                        if (!objectContainer2.LIZLLL(clazz) || this.o.LJ.LIZIZ(clazz) == null) {
                            liveValue.observe(this.j, new C08VT<Boolean>() { // from class: X.1IBM
                                @Override // androidx.lifecycle.Observer
                                public final void onChanged(Object obj) {
                                    if (((Boolean) obj).booleanValue()) {
                                        C1IBQ c1ibq = this.a;
                                        C1IBO c1ibo2 = c1ibo;
                                        if (c1ibq.q != null) {
                                            if (Intrinsics.areEqual(c1ibo2.LIZJ, InterfaceC383470Ety.class)) {
                                                ObjectContainer objectContainer3 = c1ibq.q;
                                                if (objectContainer3 != null) {
                                                    objectContainer3.LJII(null, c1ibo2.LIZIZ);
                                                }
                                            } else {
                                                ObjectContainer objectContainer4 = c1ibq.q;
                                                if (objectContainer4 != null) {
                                                    objectContainer4.LJII(null, c1ibo2.LIZJ);
                                                }
                                            }
                                            liveValue.LIZ(this);
                                            return;
                                        }
                                        throw new NotStartedException("componentsInitTiming triggered but alsLogicContainer not stated");
                                    }
                                }
                            });
                        }
                    } else {
                        throw new IllegalStateException("ALS container not started");
                    }
                }
            }
        }
        if (this.l || !this.d.LIZ) {
            LJIIJ();
        }
    }

    @Override // X.AbstractC1386510m4k
    public final void LJI(Function1<? super Map<Class<?>, ? extends Map<ComponentLifecycle, Long>>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.n = callback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIIZZ(LogicComponent<?> logicComponent, C1IBO c1ibo) {
        ObjectContainer.Name name;
        List<Class<? extends InterfaceC383470Ety>> list;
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
        this.o.LIZLLL.put(c1ibo.LIZIZ, logicComponent);
        C14P0 c14p0 = c1ibo.LIZLLL;
        if (c14p0 != null && (list = c14p0.LIZJ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                this.o.LIZLLL.put(it.next(), logicComponent);
            }
        }
        ThreadUtility.LIZ();
        if (this.f.getCurrentState() != Lifecycle.State.DESTROYED) {
            if (!this.h.contains(logicComponent)) {
                this.h.add(logicComponent);
                if (!Intrinsics.areEqual(logicComponent.getApiComponent(), InterfaceC383470Ety.class) && !(logicComponent.getApiComponent() instanceof InterfaceC681150Qgw) && !(logicComponent instanceof InterfaceC1386550m4o)) {
                    this.b.LIZLLL(logicComponent.getApiComponent());
                }
                ObjectContainer objectContainer = this.q;
                if (objectContainer != null) {
                    name = objectContainer.LIZ;
                } else {
                    name = null;
                }
                logicComponent.setRegisteredObjectContainerName$als_release(name);
                if (this.f.getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
                    this.f5028m = true;
                    logicComponent.dispatchOnCreate$als_release();
                    if (this.f.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                        logicComponent.dispatchOnStart$als_release();
                        if (this.f.getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                            logicComponent.dispatchOnResume$als_release();
                        }
                    }
                    this.f5028m = false;
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("LogicComponent already exists");
        }
    }

    public final void LJIIJJI(LogicComponent<?> logicComponent, Lifecycle.State state) {
        this.f5028m = true;
        int i = C346950DcA.LIZ[state.ordinal()];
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
        this.f5028m = false;
    }

    @Override // X.AbstractC1386510m4k
    public final AbstractC1386510m4k LIZ(String str, AttachOption attachOption, LiveValue liveValue, Class apiComponentClazz, Class logicComponentClazz, Function1 provider) {
        Intrinsics.checkNotNullParameter(attachOption, "attachOption");
        Intrinsics.checkNotNullParameter(apiComponentClazz, "apiComponentClazz");
        Intrinsics.checkNotNullParameter(logicComponentClazz, "logicComponentClazz");
        Intrinsics.checkNotNullParameter(provider, "provider");
        LJIIIZ(attachOption, liveValue, apiComponentClazz, logicComponentClazz, null, 0, null, provider);
        return this;
    }

    public C1IBQ(String containerName, Lifecycle containerLifecycle, C0S0P apiCenter, ObjectContainer objectContainer, C2274301DtJ config, StackTraceElement[] stackTraceElementArr) {
        String string;
        ObjectContainer.Name name;
        Intrinsics.checkNotNullParameter(containerName, "containerName");
        Intrinsics.checkNotNullParameter(containerLifecycle, "containerLifecycle");
        Intrinsics.checkNotNullParameter(apiCenter, "apiCenter");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = containerName;
        this.b = apiCenter;
        this.c = objectContainer;
        this.d = config;
        this.e = stackTraceElementArr;
        this.f = containerLifecycle;
        this.g = new ArrayList();
        ArrayList<LogicComponent<?>> arrayList = new ArrayList<>();
        this.h = arrayList;
        this.i = arrayList;
        this.j = new LifecycleOwner() { // from class: X.1DxD
            @Override // androidx.lifecycle.LifecycleOwner
            public final Lifecycle getLifecycle() {
                return this.a.k;
            }
        };
        this.k = new LifecycleRegistry(this.j);
        this.o = new C1IBJ(objectContainer);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlsLogicContainer ");
        sb.append(containerName);
        sb.append(" attach{} instance init, parentObjectContainer name : ");
        if (objectContainer != null && (name = objectContainer.LIZ) != null) {
            string = name.toString();
        } else {
            string = null;
        }
        sb.append(string);
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        ThreadUtility.LIZ();
        containerLifecycle.addObserver(this);
        if (objectContainer == null) {
            C716760RxH c716760RxH = new C716760RxH(new StringName("empty_parent"), null);
            c716760RxH.LJII = config.LIZLLL;
            this.c = c716760RxH.LIZ();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(containerName);
        sb2.append(" attach{}");
        this.p = new C716760RxH(new StringName(StringBuilderCache.release(sb2)), this.c);
    }

    @Override // X.AbstractC1386510m4k
    public final AbstractC1386510m4k LIZJ(String str, AttachOption attachOption, LiveValue liveValue, Class apiComponentClazz, Class logicComponentClazz, int i, Visibility defaultVisibility, Function1 provider) {
        Intrinsics.checkNotNullParameter(attachOption, "attachOption");
        Intrinsics.checkNotNullParameter(apiComponentClazz, "apiComponentClazz");
        Intrinsics.checkNotNullParameter(logicComponentClazz, "logicComponentClazz");
        Intrinsics.checkNotNullParameter(defaultVisibility, "defaultVisibility");
        Intrinsics.checkNotNullParameter(provider, "provider");
        LJIIIZ(attachOption, liveValue, apiComponentClazz, logicComponentClazz, null, i, defaultVisibility, provider);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIZ(AttachOption attachOption, LiveValue liveValue, Class cls, final Class cls2, Class cls3, int i, Visibility visibility, final Function1 function1) {
        if (Intrinsics.areEqual(cls, InterfaceC383470Ety.class) && ((attachOption == AttachOption.LAZY || attachOption == AttachOption.FORCE_LAZY) && liveValue == null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Because ");
            sb.append(cls2);
            sb.append(" only implement ApiComponent, its attachOption is ");
            sb.append(attachOption);
            sb.append(", its attachTiming can't be null");
            throw new LazyComponentWithoutAttachTimingException(StringBuilderCache.release(sb));
        }
        C14P0 c14p0LIZ = new C20341714bs(cls).LIZ();
        Intrinsics.checkNotNull(cls2, "null cannot be cast to non-null type java.lang.Class<com.bytedance.als.LogicComponent<*>>");
        C1IBO c1ibo = new C1IBO(i, attachOption, c14p0LIZ, liveValue, visibility, cls2, cls, cls3, null);
        ((ArrayList) this.g).add(c1ibo);
        this.o.LIZIZ.put(cls2, c1ibo);
        this.o.LIZJ.put(cls2, cls2);
        if (c14p0LIZ != null) {
            this.o.LIZJ.put(c14p0LIZ.LIZ, cls2);
            Iterator<T> it = c14p0LIZ.LIZIZ.iterator();
            while (it.hasNext()) {
                this.o.LIZJ.put(it.next(), cls2);
            }
        }
        this.p.LIZLLL(cls2, null, new AbstractC716790RxK<Object>() { // from class: X.0Gaw
            @Override // X.AbstractC716790RxK
            public final Object LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return function1.invoke(container);
            }
        });
        if (c14p0LIZ != null) {
            C716760RxH c716760RxH = this.p;
            Class<? extends InterfaceC383470Ety> cls4 = c14p0LIZ.LIZ;
            Intrinsics.checkNotNull(cls4, "null cannot be cast to non-null type java.lang.Class<A of com.bytedance.als.DefaultAlsLogicContainer.attachComponentInternal>");
            C716680Rx9 c716680Rx9LIZLLL = c716760RxH.LIZLLL(cls4, null, new AbstractC716790RxK<Object>() { // from class: X.0R6f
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
        }
    }

    @Override // X.AbstractC1386510m4k
    public final AbstractC1386510m4k LIZIZ(String str, AttachOption attachOption, LiveValue liveValue, Class apiComponentClazz, Class logicComponentClazz, Class uiClazz, int i, Visibility defaultVisibility, Function1 provider) {
        Intrinsics.checkNotNullParameter(attachOption, "attachOption");
        Intrinsics.checkNotNullParameter(apiComponentClazz, "apiComponentClazz");
        Intrinsics.checkNotNullParameter(logicComponentClazz, "logicComponentClazz");
        Intrinsics.checkNotNullParameter(uiClazz, "uiClazz");
        Intrinsics.checkNotNullParameter(defaultVisibility, "defaultVisibility");
        Intrinsics.checkNotNullParameter(provider, "provider");
        LJIIIZ(attachOption, liveValue, apiComponentClazz, logicComponentClazz, uiClazz, i, defaultVisibility, provider);
        return this;
    }
}
