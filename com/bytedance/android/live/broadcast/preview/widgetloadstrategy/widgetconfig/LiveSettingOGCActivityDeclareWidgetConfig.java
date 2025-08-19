package com.bytedance.android.live.broadcast.preview.widgetloadstrategy.widgetconfig;

import X.C1441540nVV;
import X.InterfaceC1444970nb2;
import com.bytedance.android.live.broadcast.preview.widgetloadstrategy.PreviewWidgetPriority;
import com.bytedance.android.live.broadcast.widget.LiveSettingOGCActivityDeclareWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;

/* loaded from: classes25.dex */
public final class LiveSettingOGCActivityDeclareWidgetConfig implements InterfaceC1444970nb2 {
    @Override // X.InterfaceC1444970nb2
    public final Integer getContainerId() {
        return null;
    }

    @Override // X.InterfaceC1444970nb2
    public final String getIdentity() {
        return "OGC_ACTIVITY_DECLARE";
    }

    public LiveSettingOGCActivityDeclareWidgetConfig() {
        PreviewWidgetPriority previewWidgetPriority = PreviewWidgetPriority.P0;
    }

    @Override // X.InterfaceC1444970nb2
    public final boolean LIZIZ() {
        return C1441540nVV.LIZIZ();
    }

    @Override // X.InterfaceC1444970nb2
    public final Widget LIZJ() {
        return new LiveSettingOGCActivityDeclareWidget(AFLambdaS328S0000000_30.get$arr$(161));
    }
}
