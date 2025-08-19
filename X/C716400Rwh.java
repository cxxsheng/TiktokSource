package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene;
import com.ss.android.ugc.gamora.editor.image.imagesthumb.main.ImageEditingThumbsScene;
import com.ss.android.ugc.gamora.editor.image.imagesthumb.main.ImageEditingThumbsViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rwh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C716400Rwh extends UiComponent<ImageEditingThumbsViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final ImageEditingThumbsScene j;
    public final Function1<Lifecycle, ImageEditingThumbsViewModel> k;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, ImageEditingThumbsViewModel> x0() {
        return this.k;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        this.h.hide(this.j);
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        if (!this.h.isAdded(this.j)) {
            this.h.add(this.i, this.j, "ImageEditingThumbsScene");
        }
        this.h.show(this.j);
    }

    public C716400Rwh(ObjectContainer diContainer, ImageEditingRootScene parentScene, Function0 stickerService) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(stickerService, "stickerService");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.hh3;
        this.j = new ImageEditingThumbsScene(diContainer, stickerService);
        this.k = AFLambdaS373S0000000_17.get$arr$(288);
    }
}
