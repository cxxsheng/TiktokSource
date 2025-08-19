package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.editor.text.EditTextRootScene;
import com.ss.android.ugc.gamora.editor.text.content.TextContentScene;
import com.ss.android.ugc.gamora.editor.text.content.TextContentViewModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R13, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R13 extends UiComponent<TextContentViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final Function1<Lifecycle, TextContentViewModel> i;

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
    public final Function1<Lifecycle, TextContentViewModel> x0() {
        return this.i;
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.h.add(R.id.fnr, new TextContentScene(this.g), "TextContentScene");
    }

    public C0R13(ObjectContainer diContainer, EditTextRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = AFLambdaS371S0000000_16.get$arr$(517);
    }
}
