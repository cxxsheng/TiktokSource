package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.ktv.edit.tuning.KtvTuningViewModel;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.ktv.tuning.KtvTuningDefaultConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rwg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C716390Rwg extends UiComponent<KtvTuningViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final InterfaceC714740Ru1 j;
    public final Lazy k;
    public final Function1<Lifecycle, KtvTuningViewModel> l;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, KtvTuningViewModel> x0() {
        return this.l;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        AbstractC2274651Dts abstractC2274651Dts = this.h;
        Scene scene = (Scene) this.k.getValue();
        Intrinsics.checkNotNull(scene, "null cannot be cast to non-null type com.bytedance.scene.Scene");
        if (abstractC2274651Dts.isAdded(scene)) {
            this.h.hide((Scene) this.k.getValue());
        }
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        AbstractC2274651Dts abstractC2274651Dts = this.h;
        Scene scene = (Scene) this.k.getValue();
        Intrinsics.checkNotNull(scene, "null cannot be cast to non-null type com.bytedance.scene.Scene");
        if (!abstractC2274651Dts.isAdded(scene)) {
            AbstractC2274651Dts abstractC2274651Dts2 = this.h;
            int i = this.i;
            Scene scene2 = (Scene) this.k.getValue();
            Intrinsics.checkNotNull(scene2, "null cannot be cast to non-null type com.bytedance.scene.Scene");
            abstractC2274651Dts2.add(i, scene2, "KtvTuningPanelScene");
            return;
        }
        this.h.show((Scene) this.k.getValue());
    }

    public C716390Rwg(ObjectContainer diContainer, EditRootScene parentScene, KtvTuningDefaultConfig config) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(config, "config");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.ojy;
        this.j = config;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 857));
        this.l = new ALambdaS901S0100000_17(this, 751);
    }
}
