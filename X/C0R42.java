package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtag.edit.HashTagStickerEditViewModel;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R42, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R42 extends UiComponent<HashTagStickerEditViewModel> implements InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final Lazy j;
    public final Function1<Lifecycle, HashTagStickerEditViewModel> k;
    public final String l;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.l;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, HashTagStickerEditViewModel> x0() {
        return this.k;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        this.h.hide((Scene) this.j.getValue());
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        if (!this.h.isAdded((Scene) this.j.getValue())) {
            this.h.add(this.i, (Scene) this.j.getValue(), "HashTagStickerEditScene");
        } else {
            this.h.show((Scene) this.j.getValue());
        }
    }

    public C0R42(int i, ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = i;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1167));
        this.k = AFLambdaS371S0000000_16.get$arr$(521);
        this.l = "HashTagStickerEditComponent";
    }
}
