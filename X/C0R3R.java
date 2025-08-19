package X;

import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.component.preview.DraftPreviewViewModel;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R3R, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R3R extends UiComponent<DraftPreviewViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final int j;
    public final ArrayList<AwemeDraft> k;
    public final Function1<Lifecycle, DraftPreviewViewModel> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f2059m;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, DraftPreviewViewModel> x0() {
        return this.l;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        this.h.hide((Scene) this.f2059m.getValue());
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
        this.h.show((Scene) this.f2059m.getValue());
    }

    public C0R3R(ObjectContainer diContainer, C0R19 parentScene, int i, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = i;
        this.j = R.id.gh_;
        this.k = arrayList;
        this.l = new ALambdaS900S0100000_16(this, 985);
        this.f2059m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 976));
    }
}
