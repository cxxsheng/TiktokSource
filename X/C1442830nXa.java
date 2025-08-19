package X;

import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.api.model.component.BaseComponentModel;
import com.bytedance.android.live.broadcast.api.model.component.CategoryComponent;
import com.bytedance.android.live.broadcast.category.viewmodel.PreviewLiveTagWidget;
import com.bytedance.android.live.broadcast.preview.widgetloadstrategy.PreviewWidgetPriority;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nXa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1442830nXa implements InterfaceC1444970nb2, InterfaceC1444540naL<C1442860nXd> {
    @Override // X.InterfaceC1444970nb2
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC1444970nb2
    public final String getIdentity() {
        return "PreviewLiveTagWidget";
    }

    public C1442830nXa() {
        PreviewWidgetPriority previewWidgetPriority = PreviewWidgetPriority.P0;
    }

    @Override // X.InterfaceC1444970nb2
    public final Widget LIZJ() {
        return new PreviewLiveTagWidget();
    }

    @Override // X.InterfaceC1444970nb2
    public final Integer getContainerId() {
        return Integer.valueOf(R.id.o_q_res_0x7f0a6604);
    }

    @Override // X.InterfaceC1444540naL
    public final InterfaceC1443210nYC LIZLLL(InterfaceC1442890nXg env) {
        CategoryNode categoryNode;
        BaseComponentModel baseComponentModel;
        Map<Integer, ? extends CategoryNode> map;
        Intrinsics.checkNotNullParameter(env, "env");
        LiveMode liveMode = LiveMode.VIDEO;
        int iLIZ = C1134804Pf.LIZ(liveMode);
        CategoryComponent categoryComponentLIZJ = env.LIZJ();
        String str = null;
        if (categoryComponentLIZJ != null && (map = categoryComponentLIZJ.nodeMap) != null) {
            categoryNode = map.get(Integer.valueOf(iLIZ));
        } else {
            categoryNode = null;
        }
        CategoryComponent categoryComponentLIZJ2 = env.LIZJ();
        if (categoryComponentLIZJ2 != null && (baseComponentModel = categoryComponentLIZJ2.base) != null) {
            str = baseComponentModel.key;
        }
        return new C1442860nXd(categoryNode, C1442840nXb.LIZ(str, liveMode, env.getComponentConfig()));
    }
}
