package X;

import android.content.res.Resources;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.corner.EditCornerScene;
import com.ss.android.ugc.gamora.editor.corner.EditCornerViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R34, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R34 extends UiComponent<EditCornerViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final Lazy j;
    public final Function1<Lifecycle, EditCornerViewModel> k;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditCornerViewModel> x0() {
        return this.k;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        View view = ((EditCornerScene) this.j.getValue()).d;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        view.setVisibility(8);
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
        View view = ((EditCornerScene) this.j.getValue()).d;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        view.setVisibility(0);
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.h.add(this.i, (Scene) this.j.getValue(), "EditCornerScene");
    }

    public C0R34(ObjectContainer diContainer, EditRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.hfm;
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(819));
        this.k = AFLambdaS371S0000000_16.get$arr$(505);
    }
}
