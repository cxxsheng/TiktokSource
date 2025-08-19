package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.adapter.api.FloatExtra;
import com.bytedance.android.ec.adapter.api.IFloatLiveWindow;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aJp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934580aJp extends Fragment implements IVideoFloatManager.AutoFloatEnable, SceneInterface {
    public final IFloatLiveWindow c;
    public final FloatExtra d;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/ec/adapter/impl/LiveFloatWindowFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveFloatWindowFragment";
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final void finish() {
        this.c.finish();
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final String getRequestPage() {
        return this.d.getRequestPage();
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public final boolean isAutoFloatEnable() {
        return this.c.isAutoFloatEnable();
    }

    public C934580aJp(IFloatLiveWindow floatLiveWindow, FloatExtra floatExtra) {
        Intrinsics.checkNotNullParameter(floatLiveWindow, "floatLiveWindow");
        Intrinsics.checkNotNullParameter(floatExtra, "floatExtra");
        this.c = floatLiveWindow;
        this.d = floatExtra;
    }
}
