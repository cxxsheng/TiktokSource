package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.locallife.poi.fragment.PoiDetailBizContainerFragment;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0znc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1914050znc extends PoiDetailBizContainerFragment implements IVideoFloatManager.AutoFloatEnable {
    @Override // com.bytedance.locallife.poi.fragment.PoiDetailBizContainerFragment, com.bytedance.locallife.dito.common.DefaultDitoFragment, com.bytedance.locallife.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/locallife/page/poi/LifePoiDialogFragment";
    }

    @Override // com.bytedance.locallife.poi.fragment.PoiDetailBizContainerFragment, com.bytedance.locallife.dito.common.DefaultDitoFragment, com.bytedance.locallife.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LifePoiDialogFragment";
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final boolean isAutoFloatEnable() {
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final String getRequestPage() {
        String name = C1914050znc.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final void finish() {
        if (!this.U && (!this.W || this.V)) {
            C207611165u.LIZ(new C1914060znd());
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.bytedance.locallife.poi.fragment.PoiDetailBizContainerFragment, com.bytedance.locallife.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1913900znN c1913900znNLW = LW();
        if (c1913900znNLW != null && c1913900znNLW.LIZ()) {
            return;
        }
        PV().LJJJJI().observe(this, new C868303Ks(new ALambdaS921S0100000_37(this, 258)));
    }
}
