package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.story.BirthdayBlessViewModel;
import com.ss.android.ugc.gamora.editor.toolbar.BirthdayBlessToolbarScene;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R32, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R32 extends UiComponent<BirthdayBlessViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final Function1<Lifecycle, BirthdayBlessViewModel> j;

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
    public final Function1<Lifecycle, BirthdayBlessViewModel> x0() {
        return this.j;
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.h.add(this.i, new BirthdayBlessToolbarScene(this.g), "BirthdayBlessToolbarScene");
    }

    public C0R32(int i, ObjectContainer diContainer, EditRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = i;
        this.j = AFLambdaS371S0000000_16.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID);
    }
}
