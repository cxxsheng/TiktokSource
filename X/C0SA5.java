package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.streamedit.StreamEditViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SA5, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SA5 extends UiComponent<StreamEditViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final Function1<Lifecycle, StreamEditViewModel> i;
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
    public final Function1<Lifecycle, StreamEditViewModel> x0() {
        return this.i;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        this.h.add(R.id.hhr, (Scene) this.j.getValue(), "stream-edit-scene");
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        JediViewModel jediViewModelZ0 = z0();
        jediViewModelZ0.getClass();
        jediViewModelZ0.setState(AFLambdaS387S0000000_29.get$arr$(434));
    }

    public C0SA5(ObjectContainer diContainer, EditRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = AFLambdaS373S0000000_17.get$arr$(300);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1030));
    }
}
