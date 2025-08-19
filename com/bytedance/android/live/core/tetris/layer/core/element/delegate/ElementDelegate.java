package com.bytedance.android.live.core.tetris.layer.core.element.delegate;

import X.C068G;
import X.C06GW;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class ElementDelegate<T extends LayerContext> implements C068G {
    public final ElementType a;
    public T b;
    public ViewProxy c;
    public LifecycleOwner d;
    public C068G e;
    public C06GW f;

    public abstract void LIZJ();

    public abstract void LIZLLL();

    public final T LIZIZ() {
        T t2 = this.b;
        if (t2 != null) {
            return t2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layerContext");
        return null;
    }

    public final C06GW getConstraintRefresh$tetris_release() {
        C06GW c06gw = this.f;
        if (c06gw != null) {
            return c06gw;
        }
        Intrinsics.throwUninitializedPropertyAccessException("constraintRefresh");
        return null;
    }

    public final void setConstraintRefresh$tetris_release(C06GW c06gw) {
        Intrinsics.checkNotNullParameter(c06gw, "<set-?>");
        this.f = c06gw;
    }

    public ElementDelegate(ElementType elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        this.a = elementType;
    }

    public final void LIZ(ElementConstraint elementConstraint) {
        Intrinsics.checkNotNullParameter(elementConstraint, "elementConstraint");
        getConstraintRefresh$tetris_release().LIZ(this.a, elementConstraint);
    }

    /* JADX WARN: Incorrect return type in method signature: <T:Landroidx/lifecycle/ViewModel;>(Ljava/lang/Class<TT;>;)TT; */
    @Override // X.C068G
    public final ViewModel getViewModel(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        C068G c068g = this.e;
        if (c068g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vmProvider");
            c068g = null;
        }
        return c068g.getViewModel(modelClass);
    }
}
