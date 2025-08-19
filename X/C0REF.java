package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.story.EnhanceAddTextScene;
import com.ss.android.ugc.gamora.editor.story.EnhanceAddTextViewModel;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0REF, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0REF extends UiComponent<EnhanceAddTextViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final Function1<Lifecycle, EnhanceAddTextViewModel> j;
    public final EnhanceAddTextScene k;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EnhanceAddTextViewModel> x0() {
        return this.j;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        this.k.l = false;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
        this.k.l = true;
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.h.add(this.i, this.k, "EnhanceAddTextScene");
    }

    public C0REF(ObjectContainer diContainer, EditRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.hfw;
        this.j = AFLambdaS371S0000000_16.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE);
        EnhanceAddTextScene enhanceAddTextScene = new EnhanceAddTextScene(diContainer);
        InterfaceC726790SWc interfaceC726790SWc = (InterfaceC726790SWc) enhanceAddTextScene.a.LJII(null, InterfaceC726790SWc.class);
        Intrinsics.checkNotNullParameter(interfaceC726790SWc, "<set-?>");
        enhanceAddTextScene.b = interfaceC726790SWc;
        this.k = enhanceAddTextScene;
    }
}
