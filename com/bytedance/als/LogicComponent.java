package com.bytedance.als;

import X.C08VT;
import X.C14OU;
import X.C1882930yzQ;
import X.C1IBD;
import X.C1IBE;
import X.C1IBF;
import X.C2376801HuF;
import X.C550301yU;
import X.C689040Qtf;
import X.C705340Rer;
import X.InterfaceC2376811HuG;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import com.bytedance.als.exceptions.ALSFrameworkInternalException;
import com.bytedance.als.monitor.ComponentLifecycle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.objectcontainer.exceptions.DependencyNotRegisteredException;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes49.dex */
public abstract class LogicComponent<T extends InterfaceC383470Ety> implements LifecycleOwner {
    public final String componentName;
    public ObjectContainer.Name registeredObjectContainerName;
    public final LifecycleRegistry _lifecycle = new LifecycleRegistry(this);
    public final C1882930yzQ performanceMonitorCalculate = new C1882930yzQ(this);

    public abstract T getApiComponent();

    public String getComponentName() {
        return this.componentName;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this._lifecycle;
    }

    public final C1882930yzQ getPerformanceMonitorCalculate$als_release() {
        return this.performanceMonitorCalculate;
    }

    public final ObjectContainer.Name getRegisteredObjectContainerName() {
        return this.registeredObjectContainerName;
    }

    public final ObjectContainer.Name getRegisteredObjectContainerName$als_release() {
        return this.registeredObjectContainerName;
    }

    public void onCreate() {
        this._lifecycle.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    public void onDestroy() {
        this._lifecycle.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    public void onPause() {
        this._lifecycle.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    public void onResume() {
        this._lifecycle.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    public void onStart() {
        this._lifecycle.handleLifecycleEvent(Lifecycle.Event.ON_START);
    }

    public void onStop() {
        this._lifecycle.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    public final StackTraceElement[] getRegisteredObjectContainerStackTrace() {
        ObjectContainer.Name name = this.registeredObjectContainerName;
        if (name != null) {
            return name.LIZ();
        }
        return null;
    }

    public final void dispatchOnCreate$als_release() {
        C1882930yzQ c1882930yzQ = this.performanceMonitorCalculate;
        c1882930yzQ.getClass();
        c1882930yzQ.LIZJ = SystemClock.uptimeMillis();
        onCreate();
        C1882930yzQ c1882930yzQ2 = this.performanceMonitorCalculate;
        c1882930yzQ2.LIZ(c1882930yzQ2.LIZ, ComponentLifecycle.ON_CREATE, SystemClock.uptimeMillis() - c1882930yzQ2.LIZJ);
    }

    public final void dispatchOnDestroy$als_release() {
        C1882930yzQ c1882930yzQ = this.performanceMonitorCalculate;
        c1882930yzQ.getClass();
        c1882930yzQ.LIZJ = SystemClock.uptimeMillis();
        onDestroy();
        C1882930yzQ c1882930yzQ2 = this.performanceMonitorCalculate;
        c1882930yzQ2.LIZ(c1882930yzQ2.LIZ, ComponentLifecycle.ON_DESTROY, SystemClock.uptimeMillis() - c1882930yzQ2.LIZJ);
    }

    public final void dispatchOnPause$als_release() {
        C1882930yzQ c1882930yzQ = this.performanceMonitorCalculate;
        c1882930yzQ.getClass();
        c1882930yzQ.LIZJ = SystemClock.uptimeMillis();
        onPause();
        C1882930yzQ c1882930yzQ2 = this.performanceMonitorCalculate;
        c1882930yzQ2.LIZ(c1882930yzQ2.LIZ, ComponentLifecycle.ON_PAUSE, SystemClock.uptimeMillis() - c1882930yzQ2.LIZJ);
    }

    public final void dispatchOnResume$als_release() {
        C1882930yzQ c1882930yzQ = this.performanceMonitorCalculate;
        c1882930yzQ.getClass();
        c1882930yzQ.LIZJ = SystemClock.uptimeMillis();
        onResume();
        C1882930yzQ c1882930yzQ2 = this.performanceMonitorCalculate;
        c1882930yzQ2.LIZ(c1882930yzQ2.LIZ, ComponentLifecycle.ON_RESUME, SystemClock.uptimeMillis() - c1882930yzQ2.LIZJ);
    }

    public final void dispatchOnStart$als_release() {
        C1882930yzQ c1882930yzQ = this.performanceMonitorCalculate;
        c1882930yzQ.getClass();
        c1882930yzQ.LIZJ = SystemClock.uptimeMillis();
        onStart();
        C1882930yzQ c1882930yzQ2 = this.performanceMonitorCalculate;
        c1882930yzQ2.LIZ(c1882930yzQ2.LIZ, ComponentLifecycle.ON_START, SystemClock.uptimeMillis() - c1882930yzQ2.LIZJ);
    }

    public final void dispatchOnStop$als_release() {
        C1882930yzQ c1882930yzQ = this.performanceMonitorCalculate;
        c1882930yzQ.getClass();
        c1882930yzQ.LIZJ = SystemClock.uptimeMillis();
        onStop();
        C1882930yzQ c1882930yzQ2 = this.performanceMonitorCalculate;
        c1882930yzQ2.LIZ(c1882930yzQ2.LIZ, ComponentLifecycle.ON_STOP, SystemClock.uptimeMillis() - c1882930yzQ2.LIZJ);
    }

    public LogicComponent() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "javaClass.simpleName");
        this.componentName = simpleName;
    }

    public final void setRegisteredObjectContainerName$als_release(ObjectContainer.Name name) {
        this.registeredObjectContainerName = name;
    }

    public final void afterInit$als_release(long j) {
        C1882930yzQ c1882930yzQ = this.performanceMonitorCalculate;
        c1882930yzQ.LIZ(c1882930yzQ.LIZ, ComponentLifecycle.ON_INIT, SystemClock.uptimeMillis() - j);
    }

    public final /* synthetic */ <T extends InterfaceC383470Ety> T findReadyComponent(InterfaceC680210QfQ interfaceC680210QfQ) {
        Intrinsics.checkNotNullParameter(interfaceC680210QfQ, "<this>");
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) findReadyComponent(interfaceC680210QfQ, InterfaceC383470Ety.class);
    }

    public final <TYPE> void observe(LiveData<TYPE> liveData, C08VT<TYPE> observer) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        liveData.observe(this, observer);
    }

    public final <TYPE> void observe(C705340Rer<TYPE> c705340Rer, C08VT<TYPE> observer) {
        Intrinsics.checkNotNullParameter(c705340Rer, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        c705340Rer.observe(this, observer);
    }

    public final <T extends InterfaceC383470Ety> T findReadyComponent(InterfaceC680210QfQ interfaceC680210QfQ, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(interfaceC680210QfQ, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (!interfaceC680210QfQ.getDiContainer().LIZLLL(clazz)) {
            return null;
        }
        Object objLJII = interfaceC680210QfQ.getDiContainer().LJII(null, C1IBF.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "diContainer.get(Attached…nentSearcher::class.java)");
        LogicComponent<?> logicComponentLIZIZ = ((C1IBF) objLJII).LIZIZ(clazz);
        if (logicComponentLIZIZ == null) {
            return null;
        }
        return (T) logicComponentLIZIZ.getApiComponent();
    }

    public final <TYPE> void observe(C689040Qtf<TYPE> c689040Qtf, C08VT<TYPE> observer) {
        Intrinsics.checkNotNullParameter(c689040Qtf, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        c689040Qtf.observe(this, observer);
    }

    public final /* synthetic */ <T extends InterfaceC383470Ety> void whenReady(InterfaceC680210QfQ interfaceC680210QfQ, Function1<? super T, Unit> callback) {
        Intrinsics.checkNotNullParameter(interfaceC680210QfQ, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.reifiedOperationMarker(4, "T");
        if (!interfaceC680210QfQ.getDiContainer().LIZLLL(InterfaceC383470Ety.class)) {
            return;
        }
        ObjectContainer diContainer = interfaceC680210QfQ.getDiContainer();
        Intrinsics.needClassReification();
        whenReadyOrThrowInternal(diContainer, InterfaceC383470Ety.class, new ALambdaS893S0100000_9((Function1) callback, 0));
    }

    public final /* synthetic */ <T extends InterfaceC383470Ety> void whenReadyOrThrow(InterfaceC680210QfQ interfaceC680210QfQ, Function1<? super T, Unit> callback) {
        Intrinsics.checkNotNullParameter(interfaceC680210QfQ, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ObjectContainer diContainer = interfaceC680210QfQ.getDiContainer();
        Intrinsics.reifiedOperationMarker(4, "T");
        Intrinsics.needClassReification();
        whenReadyOrThrowInternal(diContainer, InterfaceC383470Ety.class, new ALambdaS893S0100000_9((Function1) callback, 2));
    }

    public final <T extends InterfaceC383470Ety> void whenReadyOrThrow(InterfaceC680210QfQ interfaceC680210QfQ, Class<T> clazz, Function1<? super T, Unit> callback) {
        Intrinsics.checkNotNullParameter(interfaceC680210QfQ, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(callback, "callback");
        whenReadyOrThrowInternal(interfaceC680210QfQ.getDiContainer(), clazz, new ALambdaS893S0100000_9((Function1) callback, 3));
    }

    public final <T extends InterfaceC383470Ety> void whenReady(InterfaceC680210QfQ interfaceC680210QfQ, Class<T> clazz, Function1<? super T, Unit> callback) {
        Intrinsics.checkNotNullParameter(interfaceC680210QfQ, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!interfaceC680210QfQ.getDiContainer().LIZLLL(clazz)) {
            return;
        }
        whenReadyOrThrowInternal(interfaceC680210QfQ.getDiContainer(), clazz, new ALambdaS893S0100000_9((Function1) callback, 1));
    }

    public final <T extends InterfaceC383470Ety> void whenReadyOrThrowInternal(ObjectContainer diContainer, Class<T> clazz, Function1<? super T, Unit> onReady) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(onReady, "onReady");
        Object objLJII = diContainer.LJII(null, C1IBF.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "diContainer.get(Attached…nentSearcher::class.java)");
        C1IBF c1ibf = (C1IBF) objLJII;
        LogicComponent<?> logicComponentLIZIZ = c1ibf.LIZIZ(clazz);
        if (logicComponentLIZIZ != null) {
            InterfaceC383470Ety apiComponent = logicComponentLIZIZ.getApiComponent();
            Intrinsics.checkNotNull(apiComponent, "null cannot be cast to non-null type T of com.bytedance.als.LogicComponent.whenReadyOrThrowInternal");
            onReady.invoke(apiComponent);
            return;
        }
        if (diContainer.LIZLLL(clazz)) {
            if (getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                return;
            }
            C14OU c14ouLIZ = c1ibf.LIZ(clazz);
            if (c14ouLIZ != null) {
                C2376801HuF c2376801HuF = new C2376801HuF();
                C2376801HuF c2376801HuF2 = new C2376801HuF();
                ALambdaS522S0200000_50 aLambdaS522S0200000_50 = new ALambdaS522S0200000_50(new Ref.BooleanRef(), (Ref.BooleanRef) onReady, 0);
                ALambdaS566S0200000_41 aLambdaS566S0200000_41 = new ALambdaS566S0200000_41(diContainer, c14ouLIZ, 0);
                ALambdaS566S0200000_41 aLambdaS566S0200000_412 = new ALambdaS566S0200000_41(diContainer, c14ouLIZ, 1);
                final C1IBE c1ibe = new C1IBE(c14ouLIZ.LIZ, diContainer, getLifecycle(), aLambdaS522S0200000_50, c2376801HuF, c2376801HuF2, aLambdaS566S0200000_41, aLambdaS566S0200000_412);
                c1ibe.c.addObserver(c1ibe);
                ObjectContainer objectContainer = c1ibe.b;
                Class<?> cls = c1ibe.a;
                Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<com.bytedance.als.LogicComponent<T of com.bytedance.als.lazy.SingleInstanceCreatedCallbackWithLifecycleWrapper>>");
                objectContainer.getClass();
                if (objectContainer.LJIILL(new C550301yU(null, cls), c1ibe)) {
                    c1ibe.e.LIZIZ(new InterfaceC2376811HuG() { // from class: X.1IBH
                        @Override // X.InterfaceC2376811HuG
                        public final void onCancel() {
                            C1IBE this$0 = c1ibe;
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            this$0.LIZIZ();
                        }
                    });
                    if (!(!c14ouLIZ.LIZIZ.isEmpty())) {
                        return;
                    }
                    final C1IBD c1ibd = new C1IBD(c14ouLIZ.LIZIZ, diContainer, getLifecycle(), aLambdaS522S0200000_50, c2376801HuF, c2376801HuF2, aLambdaS566S0200000_41, aLambdaS566S0200000_412);
                    c1ibd.c.addObserver(c1ibd);
                    Iterator<T> it = c1ibd.a.iterator();
                    while (it.hasNext()) {
                        Class cls2 = (Class) it.next();
                        ObjectContainer objectContainer2 = c1ibd.b;
                        Intrinsics.checkNotNull(cls2, "null cannot be cast to non-null type java.lang.Class<T of com.bytedance.als.lazy.MultipleInstanceCreatedCallbackWithLifecycleWrapper.beginListen$lambda$0>");
                        objectContainer2.getClass();
                        if (!objectContainer2.LJIILL(new C550301yU(null, cls2), c1ibd)) {
                            throw new ALSFrameworkInternalException("registerInstanceCreatedCallbacks failed");
                        }
                    }
                    c1ibd.f.LIZIZ(new InterfaceC2376811HuG() { // from class: X.1IBG
                        @Override // X.InterfaceC2376811HuG
                        public final void onCancel() {
                            C1IBD this$0 = c1ibd;
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            this$0.LIZIZ();
                        }
                    });
                    return;
                }
                throw new ALSFrameworkInternalException("registerInstanceCreatedCallbacks failed");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Impossible! Dependency not registered ");
            sb.append(clazz.getName());
            throw new ALSFrameworkInternalException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Dependency not registered ");
        sb2.append(clazz.getName());
        throw new DependencyNotRegisteredException(StringBuilderCache.release(sb2));
    }
}
