package X;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.ComponentManagerABHelper;
import com.bytedance.android.live.core.tetris.layer.view.LayerConfig;
import com.bytedance.android.live.core.tetris.layer.view.LayerManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05rJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1525005rJ {
    public static final C1525005rJ LIZ = new C1525005rJ();

    public final InterfaceC1564405xf LIZJ(FrameLayout masterView, LifecycleOwner lifecycleOwner, LayerConfig config, DataCenter dataCenter, String scene) {
        Intrinsics.checkNotNullParameter(masterView, "masterView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (ComponentManagerABHelper.LIZ() && ComponentManagerABHelper.LJ().getEnableOtherScene()) {
            Context context = masterView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1524905rI c1524905rI = new C1524905rI(masterView);
            getClass();
            return new C1632406Kp(LIZ(context, lifecycleOwner, c1524905rI, config, dataCenter, scene, null));
        }
        LayerManager layerManager = new LayerManager(masterView, lifecycleOwner);
        layerManager.LIZIZ(config, dataCenter);
        return layerManager;
    }

    public static C069J LIZ(Context context, LifecycleOwner lifecycleOwner, InterfaceC1634606Ll masterViewProvider, LayerConfig config, DataCenter dataCenter, String scene, List list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(masterViewProvider, "masterViewProvider");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return new C069J(context, lifecycleOwner, masterViewProvider, config, dataCenter, scene, list);
    }
}
