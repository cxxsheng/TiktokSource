package com.bytedance.als.ui;

import X.AbstractC2201941Azt;
import X.C689040Qtf;
import Y.AObjectS292S0100000_49;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import com.bytedance.als.ui.state.StateContainer;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.scene.Scene;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* loaded from: classes46.dex */
public abstract class UIScene<STATE, ACTION> extends AbstractC2201941Azt {
    public boolean delayOnShow;
    public ACTION uiActions;
    public StateContainer<STATE> uiStates;

    public void onHide() {
    }

    public void onShow() {
    }

    public final void dispatchHide$als_release() {
        this.delayOnShow = false;
        onHide();
    }

    public final ACTION getUiActions() {
        ACTION action = this.uiActions;
        if (action != null) {
            return action;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiActions");
        return (ACTION) Unit.INSTANCE;
    }

    public final StateContainer<STATE> getUiStates() {
        StateContainer<STATE> stateContainer = this.uiStates;
        if (stateContainer != null) {
            return stateContainer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiStates");
        return null;
    }

    @Override // com.bytedance.scene.Scene
    public void onResume() {
        super.onResume();
        if (this.delayOnShow) {
            this.delayOnShow = false;
            onShow();
        }
    }

    public final void dispatchShow$als_release() {
        if (getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            onShow();
        } else {
            this.delayOnShow = true;
        }
    }

    public final void setUiActions(ACTION action) {
        Intrinsics.checkNotNullParameter(action, "<set-?>");
        this.uiActions = action;
    }

    public final void setUiStates(StateContainer<STATE> stateContainer) {
        Intrinsics.checkNotNullParameter(stateContainer, "<set-?>");
        this.uiStates = stateContainer;
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        List<Scene> sceneList = getSceneList();
        Intrinsics.checkNotNullExpressionValue(sceneList, "sceneList");
        Iterator it = CollectionsKt___CollectionsKt.toList(sceneList).iterator();
        while (it.hasNext()) {
            remove((Scene) it.next());
        }
    }

    public final <TYPE> void observe(C689040Qtf<TYPE> c689040Qtf, Function1<? super TYPE, Unit> observer) {
        Intrinsics.checkNotNullParameter(c689040Qtf, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        c689040Qtf.observe(this, new AObjectS292S0100000_49(observer, 0));
    }

    public final void observe(StateContainer<STATE> stateContainer, Lifecycle.State targetState, Function1<? super STATE, Unit> observer) {
        Intrinsics.checkNotNullParameter(stateContainer, "<this>");
        Intrinsics.checkNotNullParameter(targetState, "targetState");
        Intrinsics.checkNotNullParameter(observer, "observer");
        getUiStates().LJ.observe(this, targetState, new ALambdaS916S0100000_32((Function1) observer, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <K, V> void observeEvent(StateContainer<K> stateContainer, KProperty1<K, UIEvent<V>> property, Lifecycle.State targetState, Function1<? super V, Unit> observer) {
        Intrinsics.checkNotNullParameter(stateContainer, "<this>");
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(targetState, "targetState");
        Intrinsics.checkNotNullParameter(observer, "observer");
        stateContainer.get(property).observe(this, targetState, new ALambdaS930S0100000_46(observer, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <K, V> void observe(StateContainer<K> stateContainer, KProperty1<K, ? extends V> property, Lifecycle.State targetState, Function1<? super V, Unit> observer) {
        Intrinsics.checkNotNullParameter(stateContainer, "<this>");
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(targetState, "targetState");
        Intrinsics.checkNotNullParameter(observer, "observer");
        stateContainer.get(property).observe(this, targetState, new ALambdaS930S0100000_46(observer, 1));
    }

    public static /* synthetic */ void observe$default(UIScene uIScene, StateContainer stateContainer, Lifecycle.State state, Function1 function1, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                state = Lifecycle.State.STARTED;
            }
            uIScene.observe(stateContainer, state, function1);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: observe");
    }

    public static /* synthetic */ void observe$default(UIScene uIScene, StateContainer stateContainer, KProperty1 kProperty1, Lifecycle.State state, Function1 function1, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                state = Lifecycle.State.STARTED;
            }
            uIScene.observe(stateContainer, kProperty1, state, function1);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: observe");
    }

    public static /* synthetic */ void observeEvent$default(UIScene uIScene, StateContainer stateContainer, KProperty1 kProperty1, Lifecycle.State state, Function1 function1, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                state = Lifecycle.State.STARTED;
            }
            uIScene.observeEvent(stateContainer, kProperty1, state, function1);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: observeEvent");
    }
}
