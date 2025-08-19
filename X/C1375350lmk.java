package X;

import android.content.res.Resources;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.keva.Keva;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.effectsticker.guide.SlideEffectGuideScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lmk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375350lmk extends LogicComponent<InterfaceC771570U8i> implements InterfaceC771570U8i, InterfaceC680210QfQ {
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final String d;
    public final String e;
    public final Lazy f;
    public final Lazy g;
    public final MutableLiveData<Boolean> h;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // X.InterfaceC771570U8i
    public final LiveData<Boolean> getShowStatus() {
        return this.h;
    }

    @Override // X.InterfaceC771570U8i
    public final void LIZ(boolean z) throws Resources.NotFoundException {
        if (!this.a.isAdded((Scene) this.f.getValue())) {
            this.a.add(this.b, (Scene) this.f.getValue(), "SlideEffectGuideScene");
            SlideEffectGuideScene slideEffectGuideScene = (SlideEffectGuideScene) this.f.getValue();
            InterfaceC1375330lmi interfaceC1375330lmi = new InterfaceC1375330lmi() { // from class: X.0lml
                @Override // X.InterfaceC1375330lmi
                public final void hide() {
                    this.LIZ.h.setValue(Boolean.FALSE);
                }

                @Override // X.InterfaceC1375330lmi
                public final void show() {
                    this.LIZ.h.setValue(Boolean.TRUE);
                }
            };
            slideEffectGuideScene.getClass();
            slideEffectGuideScene.i = interfaceC1375330lmi;
        }
        if (z) {
            ((SlideEffectGuideScene) this.f.getValue()).LLJJIJIL();
            Object value = this.g.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((Keva) value).storeBoolean(this.e, true);
            return;
        }
        ((SlideEffectGuideScene) this.f.getValue()).LLJJIJIIJIL();
    }

    public C1375350lmk(ObjectContainer diContainer, EditRootScene parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.yi_;
        this.c = diContainer;
        this.d = "EDIT_SLIDE_EFFECT_KEVA";
        this.e = "SHOW_STATUS";
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1185));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS860S0100000_29(this, 1183));
        this.g = lazy;
        Intrinsics.checkNotNullExpressionValue(lazy.getValue(), "getValue(...)");
        this.h = new MutableLiveData<>(Boolean.valueOf(!((Keva) r1).getBoolean("SHOW_STATUS", false)));
    }
}
