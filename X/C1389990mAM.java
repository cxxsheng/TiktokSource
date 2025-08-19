package X;

import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.EcAlbumDetailRootScene;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.logic.EcAssetListViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mAM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389990mAM extends UiComponent<EcAssetListViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final Lazy j;
    public final Function1<Lifecycle, EcAssetListViewModel> k;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EcAssetListViewModel> x0() {
        return this.k;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        this.h.hide((Scene) this.j.getValue());
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
        this.h.show((Scene) this.j.getValue());
    }

    public C1389990mAM(ObjectContainer diContainer, EcAlbumDetailRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.agy;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 464));
        this.k = new ALambdaS913S0100000_29(this, 390);
    }
}
