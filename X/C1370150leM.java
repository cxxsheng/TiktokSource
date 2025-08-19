package X;

import android.content.res.Resources;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.template.text.TemplateTextLayerEditScene;
import com.ss.android.ugc.aweme.template.text.TextLayerInputLayout;
import com.ss.android.ugc.gamora.editor.image.simple.SimpleImageEditRootScene;
import com.ss.android.ugc.gamora.editor.image.simple.SimpleImageEditRootScene$registerComponents$2$12$1;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0leM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1370150leM extends LogicComponent<C0SDY> implements InterfaceC680210QfQ, C0SDY {
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final InterfaceC1381200lwB d;
    public final MutableLiveData<Layer> e;
    public final Lazy f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0SDY
    public final void Xp0(Layer layer) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(layer, "layer");
        if (!this.b.isAdded((Scene) this.f.getValue())) {
            this.b.add(this.c, (Scene) this.f.getValue(), "TemplateTextLayerEditScene");
        }
        if (!this.b.isShowing((Scene) this.f.getValue())) {
            this.b.show((Scene) this.f.getValue());
        }
        TemplateTextLayerEditScene templateTextLayerEditScene = (TemplateTextLayerEditScene) this.f.getValue();
        templateTextLayerEditScene.getClass();
        TextLayerInputLayout textLayerInputLayout = (TextLayerInputLayout) templateTextLayerEditScene.e.getValue();
        ALambdaS966S0100000_29 aLambdaS966S0100000_29 = new ALambdaS966S0100000_29(templateTextLayerEditScene, 32);
        textLayerInputLayout.getClass();
        textLayerInputLayout.setMInputLayer(layer);
        textLayerInputLayout.setMResultUnit(aLambdaS966S0100000_29);
        textLayerInputLayout.getMEditText().requestFocus();
        textLayerInputLayout.LJIIL(textLayerInputLayout.getMEditText());
        this.e.setValue(layer);
    }

    public C1370150leM(ObjectContainer diContainer, SimpleImageEditRootScene parentScene, SimpleImageEditRootScene$registerComponents$2$12$1 callback) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = diContainer;
        this.b = parentScene;
        this.c = R.id._4sd_res_0x7f0ac78e;
        this.d = callback;
        this.e = new MutableLiveData<>();
        this.f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS860S0100000_29(this, 756));
    }
}
