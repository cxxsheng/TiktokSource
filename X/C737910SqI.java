package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerScene;
import com.ss.android.ugc.gamora.editor.sticker.lyric.EditLyricStickerViewModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerSceneV2;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SqI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C737910SqI extends UiComponent<EditLyricStickerViewModel> implements InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final Lazy j;
    public final String k;
    public final Function1<Lifecycle, EditLyricStickerViewModel> l;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.k;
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
    public final Function1<Lifecycle, EditLyricStickerViewModel> x0() {
        return this.l;
    }

    public final EditLyricStickerScene D0() {
        return (EditLyricStickerScene) this.j.getValue();
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        if (this.h.isAdded(D0())) {
            this.h.hide(D0());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        String str;
        C731290Sfc c731290Sfc;
        if (!this.h.isAdded(D0())) {
            this.h.add(this.i, D0(), "EditLyricStickerScene");
        }
        EditLyricStickerScene editLyricStickerSceneD0 = D0();
        Pair pair = (Pair) ((EditStickerAdaptApi) editLyricStickerSceneD0.L.getValue(editLyricStickerSceneD0, EditLyricStickerScene.U[2])).Ak().getValue();
        if (pair == null || (c731290Sfc = (C731290Sfc) pair.getFirst()) == null || (str = c731290Sfc.LIZJ) == null) {
            str = "";
        }
        editLyricStickerSceneD0.T = str;
    }

    public C737910SqI(ObjectContainer diContainer, EditStickerSceneV2 parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.lus;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1014));
        this.k = "EditLyricStickerComponent";
        this.l = new ALambdaS901S0100000_17(this, 845);
    }
}
