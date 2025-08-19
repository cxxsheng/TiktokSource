package X;

import com.bytedance.android.live.broadcast.preview.widgetloadstrategy.PreviewWidgetPriority;
import com.bytedance.android.live.broadcast.widget.PreviewEndWidget;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.ies.sdk.widgets.Widget;

/* renamed from: X.0nRp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1439260nRp implements InterfaceC1444970nb2 {
    @Override // X.InterfaceC1444970nb2
    public final Integer getContainerId() {
        return null;
    }

    @Override // X.InterfaceC1444970nb2
    public final String getIdentity() {
        return "PreviewEndWidget";
    }

    public C1439260nRp() {
        PreviewWidgetPriority previewWidgetPriority = PreviewWidgetPriority.P0;
    }

    @Override // X.InterfaceC1444970nb2
    public final Widget LIZJ() {
        return new PreviewEndWidget();
    }

    @Override // X.InterfaceC1444970nb2
    public final boolean LIZIZ() {
        return !LivePluginProperties.LIVE_BROADCAST_IS_MEDIA.LIZ().booleanValue();
    }
}
