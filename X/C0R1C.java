package X;

import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.component.bottom.PreviewDraftBottomViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R1C, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R1C extends UiComponent<PreviewDraftBottomViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final Function1<Lifecycle, PreviewDraftBottomViewModel> j;
    public final Lazy k;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, PreviewDraftBottomViewModel> x0() {
        return this.j;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        this.h.hide((Scene) this.k.getValue());
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
        this.h.show((Scene) this.k.getValue());
    }

    public C0R1C(ObjectContainer diContainer, C0R19 parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.gh__res_0x7f0a2e4a;
        this.j = new ALambdaS900S0100000_16(this, 984);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 975));
    }
}
