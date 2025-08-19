package com.bytedance.android.live.broadcast.preview.widgetloadstrategy.widgetconfig;

import X.C1441540nVV;
import X.InterfaceC1444970nb2;
import com.bytedance.android.live.broadcast.preview.widgetloadstrategy.PreviewWidgetPriority;
import com.bytedance.android.live.broadcast.widget.LiveSettingRoomIntroduceMediaWidget;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;

/* loaded from: classes25.dex */
public final class PreviewRoomIntroMediaWidgetConfig implements InterfaceC1444970nb2 {
    @Override // X.InterfaceC1444970nb2
    public final Integer getContainerId() {
        return null;
    }

    @Override // X.InterfaceC1444970nb2
    public final String getIdentity() {
        return "ROOM_INTRO_MEDIA";
    }

    public PreviewRoomIntroMediaWidgetConfig() {
        PreviewWidgetPriority previewWidgetPriority = PreviewWidgetPriority.P0;
    }

    @Override // X.InterfaceC1444970nb2
    public final Widget LIZJ() {
        return new LiveSettingRoomIntroduceMediaWidget(AFLambdaS328S0000000_30.get$arr$(165));
    }

    @Override // X.InterfaceC1444970nb2
    public final boolean LIZIZ() {
        if (C1441540nVV.LIZIZ() && LivePluginProperties.LIVE_BROADCAST_IS_MEDIA.LIZ().booleanValue()) {
            return true;
        }
        return false;
    }
}
