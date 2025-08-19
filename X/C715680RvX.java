package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.editor.text.EditTextRootScene;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RvX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715680RvX extends UiComponent<EditToolbarViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final Lazy i;
    public final Lazy j;
    public final Function1<Lifecycle, EditToolbarViewModel> k;

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditToolbarViewModel> x0() {
        return this.k;
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.h.add(R.id.a2g, (Scene) this.i.getValue(), "StoryEditBottomBarScene");
        this.h.add(R.id.title_bar, (Scene) this.j.getValue(), "TextTopScene");
    }

    public C715680RvX(ObjectContainer diContainer, EditTextRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1034));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1035));
        this.k = AFLambdaS373S0000000_17.get$arr$(304);
    }
}
