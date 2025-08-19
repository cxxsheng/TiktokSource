package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.creation.edit.EditRootScene;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.panel.EditStickerPanelViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lcI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368870lcI extends UiComponent<EditStickerPanelViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final boolean j;
    public final Lazy k;
    public final Function1<Lifecycle, EditStickerPanelViewModel> l;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditStickerPanelViewModel> x0() {
        return this.l;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        if (!this.h.isAdded((Scene) this.k.getValue())) {
            this.h.add(this.i, (Scene) this.k.getValue(), "EditStickerPanelScene");
        }
    }

    public C1368870lcI(ObjectContainer diContainer, EditRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.ojy;
        this.j = true;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 753));
        this.l = new ALambdaS913S0100000_29(this, 575);
    }
}
