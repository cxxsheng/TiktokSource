package X;

import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.api.model.component.BaseComponentModel;
import com.bytedance.android.live.broadcast.api.model.component.CategoryComponent;
import com.bytedance.android.live.broadcast.api.model.component.ComponentDescription;
import com.bytedance.android.live.broadcast.category.viewmodel.PreviewGameCategoryWidget;
import com.bytedance.android.live.broadcast.preview.widgetloadstrategy.PreviewWidgetPriority;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nXZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1442820nXZ implements InterfaceC1444970nb2, InterfaceC1444540naL<C1442870nXe> {
    @Override // X.InterfaceC1444970nb2
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC1444970nb2
    public final String getIdentity() {
        return "PreviewGameCategoryWidget";
    }

    public C1442820nXZ() {
        PreviewWidgetPriority previewWidgetPriority = PreviewWidgetPriority.P0;
    }

    @Override // X.InterfaceC1444970nb2
    public final Widget LIZJ() {
        return new PreviewGameCategoryWidget();
    }

    @Override // X.InterfaceC1444970nb2
    public final Integer getContainerId() {
        return Integer.valueOf(R.id.jqx);
    }

    @Override // X.InterfaceC1444540naL
    public final InterfaceC1443210nYC LIZLLL(InterfaceC1442890nXg env) {
        String str;
        BaseComponentModel baseComponentModel;
        Map<Integer, ? extends CategoryNode> map;
        Intrinsics.checkNotNullParameter(env, "env");
        LiveMode liveMode = LiveMode.SCREEN_RECORD;
        int iLIZ = C1134804Pf.LIZ(liveMode);
        CategoryComponent categoryComponentLIZJ = env.LIZJ();
        if (categoryComponentLIZJ != null && (map = categoryComponentLIZJ.nodeMap) != null) {
            map.get(Integer.valueOf(iLIZ));
        }
        CategoryComponent categoryComponentLIZJ2 = env.LIZJ();
        if (categoryComponentLIZJ2 != null && (baseComponentModel = categoryComponentLIZJ2.base) != null) {
            str = baseComponentModel.key;
        } else {
            str = null;
        }
        final ComponentDescription componentDescriptionLIZ = C1442840nXb.LIZ(str, liveMode, env.getComponentConfig());
        return new C1442850nXc(componentDescriptionLIZ) { // from class: X.0nXe
        };
    }
}
