package X;

import com.bytedance.android.live.broadcast.api.model.component.BaseComponentModel;
import com.bytedance.android.live.broadcast.api.model.component.CreateButtonComponent;
import com.bytedance.android.live.broadcast.preview.widgetloadstrategy.PreviewWidgetPriority;
import com.bytedance.android.live.broadcast.widget.StartLiveWidget;
import com.bytedance.android.live.effect.view.EffectLivePreviewActivityProxy;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nXf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1442880nXf implements InterfaceC1444970nb2, InterfaceC1444540naL<C1442930nXk> {
    public final EffectLivePreviewActivityProxy LIZ;

    @Override // X.InterfaceC1444970nb2
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC1444970nb2
    public final String getIdentity() {
        return "StartLiveWidget";
    }

    @Override // X.InterfaceC1444970nb2
    public final Integer getContainerId() {
        return Integer.valueOf(R.id.yyr);
    }

    @Override // X.InterfaceC1444970nb2
    public final Widget LIZJ() {
        StartLiveWidget startLiveWidget = new StartLiveWidget();
        startLiveWidget.q = this.LIZ;
        return startLiveWidget;
    }

    public C1442880nXf(EffectLivePreviewActivityProxy effectLivePreviewActivityProxy) {
        this.LIZ = effectLivePreviewActivityProxy;
        PreviewWidgetPriority previewWidgetPriority = PreviewWidgetPriority.P0;
    }

    @Override // X.InterfaceC1444540naL
    public final InterfaceC1443210nYC LIZLLL(InterfaceC1442890nXg env) {
        String str;
        Map<Integer, String> mapEmptyMap;
        BaseComponentModel baseComponentModel;
        Intrinsics.checkNotNullParameter(env, "env");
        CreateButtonComponent createButtonComponentLIZLLL = env.LIZLLL();
        if (createButtonComponentLIZLLL != null && (baseComponentModel = createButtonComponentLIZLLL.base) != null) {
            str = baseComponentModel.key;
        } else {
            str = null;
        }
        Map mapLIZ = C0AY3.LIZ(str, env.getComponentConfig());
        CreateButtonComponent createButtonComponentLIZLLL2 = env.LIZLLL();
        if (createButtonComponentLIZLLL2 == null || (mapEmptyMap = createButtonComponentLIZLLL2.startBtnText) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        return new C1442930nXk(mapEmptyMap, mapLIZ);
    }
}
