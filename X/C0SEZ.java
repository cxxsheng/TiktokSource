package X;

import android.content.res.Resources;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.EditStickerScene;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.info.EditInfoStickerViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SEZ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SEZ extends UiComponent<EditInfoStickerViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final FrameLayout j;
    public final Function1<Lifecycle, EditInfoStickerViewModel> k;
    public final Lazy l;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditInfoStickerViewModel> x0() {
        return this.k;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        if (!this.h.isAdded((Scene) this.l.getValue())) {
            this.h.add(this.i, (Scene) this.l.getValue(), "EditInfoStickerScene");
        }
    }

    public C0SEZ(ObjectContainer diContainer, EditStickerScene parentScene, FrameLayout borderLayout) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(borderLayout, "borderLayout");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.lus;
        this.j = borderLayout;
        this.k = new ALambdaS901S0100000_17(this, 259);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 338));
    }
}
