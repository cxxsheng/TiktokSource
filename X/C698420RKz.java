package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.mention.edit.MentionStickerEditViewModel;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RKz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698420RKz extends UiComponent<MentionStickerEditViewModel> implements InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final String j;
    public final Lazy k;
    public final Function1<Lifecycle, MentionStickerEditViewModel> l;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.j;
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
    public final Function1<Lifecycle, MentionStickerEditViewModel> x0() {
        return this.l;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        this.h.hide((Scene) this.k.getValue());
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        if (!this.h.isAdded((Scene) this.k.getValue())) {
            this.h.add(this.i, (Scene) this.k.getValue(), "MentionStickerEditScene");
        } else {
            this.h.show((Scene) this.k.getValue());
        }
    }

    public C698420RKz(int i, ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = i;
        this.j = "MentionStickerEditComponent";
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1168));
        this.l = AFLambdaS371S0000000_16.get$arr$(523);
    }
}
