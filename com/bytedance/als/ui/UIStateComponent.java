package com.bytedance.als.ui;

import X.InterfaceC383470Ety;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.exceptions.ComponentNotImplementException;
import com.bytedance.als.ui.UIScene;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.als.ui.state.MutableStateContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* loaded from: classes46.dex */
public abstract class UIStateComponent<API_COMPONENT extends InterfaceC383470Ety, STATE, ACTION> extends LogicComponent<API_COMPONENT> implements InterfaceC383470Ety {
    public final API_COMPONENT apiComponent;
    public final Lazy sceneStatesContainer$delegate;

    public abstract Function0<STATE> getDefaultStates();

    public abstract Function0<ACTION> getSceneActions();

    @Override // com.bytedance.als.LogicComponent
    public API_COMPONENT getApiComponent() {
        return this.apiComponent;
    }

    public final MutableStateContainer<STATE> getSceneStatesContainer() {
        return (MutableStateContainer) this.sceneStatesContainer$delegate.getValue();
    }

    public final STATE getState() {
        return getSceneStatesContainer().getState();
    }

    public final /* synthetic */ <SCENE extends UIScene<STATE, ACTION>> ReadOnlyProperty<Object, SCENE> injectScene() {
        Intrinsics.reifiedOperationMarker(4, "SCENE");
        final Class<UIScene> cls = UIScene.class;
        Intrinsics.needClassReification();
        return (ReadOnlyProperty<Object, SCENE>) new ReadOnlyProperty<Object, SCENE>(this) { // from class: X.1EHW
            public final /* synthetic */ UIStateComponent<API_COMPONENT, STATE, ACTION> a;

            {
                this.a = this;
            }

            @Override // kotlin.properties.ReadOnlyProperty
            public final Object getValue(Object thisRef, KProperty property) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(thisRef, "thisRef");
                Intrinsics.checkNotNullParameter(property, "property");
                UIScene uISceneCreateScene = this.a.createScene(cls);
                Intrinsics.reifiedOperationMarker(1, "SCENE");
                this.a.attachStateAndAction(uISceneCreateScene);
                return uISceneCreateScene;
            }
        };
    }

    public UIStateComponent() {
        try {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type API_COMPONENT of com.bytedance.als.ui.UIStateComponent");
            this.apiComponent = this;
            this.sceneStatesContainer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 8));
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.b.als.ui.UIStateComponent", "<i", "java/lang/ClassCastException", ProfileManager.VERSION);
            throw new ComponentNotImplementException("UIStateComponent must implement target interface", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <V> LiveState<V> get(KProperty1<STATE, ? extends V> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return getSceneStatesContainer().get(property);
    }

    public final void postState(Function1<? super STATE, ? extends STATE> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        MutableStateContainer<STATE> sceneStatesContainer = getSceneStatesContainer();
        sceneStatesContainer.getClass();
        sceneStatesContainer.LIZIZ(block);
    }

    public final void setState(Function1<? super STATE, ? extends STATE> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        getSceneStatesContainer().LIZLLL(block);
    }

    public final void withState(Function1<? super STATE, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(getState());
    }

    public final UIScene<STATE, ACTION> attachStateAndAction(UIScene<STATE, ACTION> instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        instance.setUiStates(getSceneStatesContainer());
        instance.setUiActions(getSceneActions().invoke());
        return instance;
    }

    public final UIScene<STATE, ACTION> createScene(Class<?> clazz) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object objNewInstance = clazz.newInstance();
        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.als.ui.UIScene<STATE of com.bytedance.als.ui.UIStateComponent, ACTION of com.bytedance.als.ui.UIStateComponent>");
        return (UIScene) objNewInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <V> LiveState<V> getState(KProperty1<STATE, ? extends V> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return getSceneStatesContainer().get(property);
    }
}
