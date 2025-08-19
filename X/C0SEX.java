package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.creation.edit.EditRootScene;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.EditStickerScene;
import com.ss.android.ugc.aweme.teen.creation.edit.sticker.EditStickerViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SEX, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SEX extends UiComponent<EditStickerViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final Function1<Lifecycle, EditStickerViewModel> i;
    public final Lazy j;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditStickerViewModel> x0() {
        return this.i;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
        ((EditStickerScene) this.j.getValue()).LLJJJIL();
    }

    public C0SEX(ObjectContainer diContainer, EditRootScene parentScene) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = AFLambdaS373S0000000_17.get$arr$(95);
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(182));
        this.j = lazy;
        EditStickerScene editStickerScene = (EditStickerScene) lazy.getValue();
        InterfaceC726790SWc interfaceC726790SWc = (InterfaceC726790SWc) diContainer.LJII(null, InterfaceC726790SWc.class);
        editStickerScene.getClass();
        Intrinsics.checkNotNullParameter(interfaceC726790SWc, "<set-?>");
        editStickerScene.c = interfaceC726790SWc;
        parentScene.add(R.id.hhs, editStickerScene, "EditStickerScene");
    }
}
