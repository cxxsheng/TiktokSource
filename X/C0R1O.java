package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.creation.edit.EditRootScene;
import com.ss.android.ugc.aweme.teen.creation.edit.gesture.EditGestureViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R1O, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R1O extends UiComponent<EditGestureViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final Lazy j;
    public final Function1<Lifecycle, EditGestureViewModel> k;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditGestureViewModel> x0() {
        return this.k;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        if (this.h.isAdded((Scene) this.j.getValue())) {
            this.h.hide((Scene) this.j.getValue());
        }
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        if (!this.h.isAdded((Scene) this.j.getValue())) {
            this.h.add(this.i, (Scene) this.j.getValue(), "EditGestureScene");
        }
    }

    public C0R1O(ObjectContainer diContainer, EditRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id._4ie_res_0x7f0ac5fd;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 930));
        this.k = AFLambdaS371S0000000_16.get$arr$(409);
    }
}
