package com.bytedance.android.live.broadcast.preview.widgetloadstrategy.widgetconfig;

import X.InterfaceC1444970nb2;
import com.bytedance.android.live.broadcast.preview.widgetloadstrategy.PreviewWidgetPriority;
import com.bytedance.android.live.broadcast.widget.LiveSettingBetterCdnWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;

/* loaded from: classes25.dex */
public final class PreviewNetWorkDiagnosticsWidgetConfig implements InterfaceC1444970nb2 {
    @Override // X.InterfaceC1444970nb2
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC1444970nb2
    public final Integer getContainerId() {
        return null;
    }

    @Override // X.InterfaceC1444970nb2
    public final String getIdentity() {
        return "NETWORK_DIAGNOSTICS";
    }

    public PreviewNetWorkDiagnosticsWidgetConfig() {
        PreviewWidgetPriority previewWidgetPriority = PreviewWidgetPriority.P0;
    }

    @Override // X.InterfaceC1444970nb2
    public final Widget LIZJ() {
        return new LiveSettingBetterCdnWidget(AFLambdaS328S0000000_30.get$arr$(162));
    }
}
