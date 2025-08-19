package X;

import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.view.RoundedCornerMaskView;
import com.ss.android.ugc.gamora.editor.ratio.EditRatioScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerSceneV2;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sg5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731580Sg5 extends LogicComponent<InterfaceC736910Sog> implements InterfaceC736910Sog, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final C731580Sg5 d;
    public final Lazy e;
    public final String f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC736910Sog
    public final int getMaskHeight() {
        RoundedCornerMaskView roundedCornerMaskView = ((EditRatioScene) this.e.getValue()).g;
        if (roundedCornerMaskView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
            roundedCornerMaskView = null;
        }
        return (int) roundedCornerMaskView.getMaskHeight();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.b.add(this.c, (Scene) this.e.getValue(), "EditStickerRatioScene");
    }

    @Override // X.InterfaceC736910Sog
    public final int w3() {
        RoundedCornerMaskView roundedCornerMaskView = ((EditRatioScene) this.e.getValue()).g;
        if (roundedCornerMaskView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
            roundedCornerMaskView = null;
        }
        return (int) roundedCornerMaskView.getMaskTopHeight();
    }

    public C731580Sg5(ObjectContainer diContainer, EditStickerSceneV2 parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = R.id.y5c;
        this.d = this;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1266));
        this.f = "EditStickerRatioComponent";
    }
}
