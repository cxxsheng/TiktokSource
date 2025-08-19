package X;

import com.bytedance.android.live.broadcast.api.model.component.BaseComponentModel;
import com.bytedance.android.live.broadcast.api.model.component.LiveTopicComponent;
import com.bytedance.android.live.broadcast.category.viewmodel.PreviewLiveTopicWidget;
import com.bytedance.android.live.broadcast.preview.widgetloadstrategy.PreviewWidgetPriority;
import com.bytedance.android.livesdk.interactivity.api.settings.config.LiveAnchorTopicConfig;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nXi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1442910nXi implements InterfaceC1444970nb2, InterfaceC1444540naL<C1442900nXh> {
    @Override // X.InterfaceC1444970nb2
    public final String getIdentity() {
        return "PreviewLiveTopicWidget";
    }

    public C1442910nXi() {
        PreviewWidgetPriority previewWidgetPriority = PreviewWidgetPriority.P0;
    }

    @Override // X.InterfaceC1444970nb2
    public final boolean LIZIZ() {
        Lazy<LiveAnchorTopicConfig> lazy = LiveAnchorTopicConfig.LIZJ;
        return C1442920nXj.LIZ();
    }

    @Override // X.InterfaceC1444970nb2
    public final Widget LIZJ() {
        return new PreviewLiveTopicWidget();
    }

    @Override // X.InterfaceC1444970nb2
    public final Integer getContainerId() {
        return Integer.valueOf(R.id.o_6_res_0x7f0a6615);
    }

    @Override // X.InterfaceC1444540naL
    public final InterfaceC1443210nYC LIZLLL(InterfaceC1442890nXg env) {
        String str;
        BaseComponentModel baseComponentModel;
        Intrinsics.checkNotNullParameter(env, "env");
        LiveTopicComponent liveTopicComponentLIZ = env.LIZ();
        if (liveTopicComponentLIZ != null && (baseComponentModel = liveTopicComponentLIZ.base) != null) {
            str = baseComponentModel.key;
        } else {
            str = null;
        }
        return new C1442900nXh(str, env.LIZ(), env.getComponentConfig());
    }
}
