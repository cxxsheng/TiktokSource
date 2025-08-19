package X;

import com.bytedance.android.live.broadcast.api.model.component.AudienceLimitSubComponent;
import com.bytedance.android.live.broadcast.api.model.component.BaseComponentModel;
import com.bytedance.android.live.broadcast.api.model.component.TopAreaComponent;
import com.bytedance.android.live.broadcast.preview.container.PreviewRoomMemberCountLimitWidget;
import com.bytedance.android.live.broadcast.preview.widgetloadstrategy.PreviewWidgetPriority;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nVa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1441590nVa implements InterfaceC1444970nb2, InterfaceC1444540naL<C1441660nVh> {
    @Override // X.InterfaceC1444970nb2
    public final Integer getContainerId() {
        return null;
    }

    @Override // X.InterfaceC1444970nb2
    public final String getIdentity() {
        return "PreviewRoomMemberCountLimitWidget";
    }

    public C1441590nVa() {
        PreviewWidgetPriority previewWidgetPriority = PreviewWidgetPriority.P0;
    }

    @Override // X.InterfaceC1444970nb2
    public final Widget LIZJ() {
        return new PreviewRoomMemberCountLimitWidget();
    }

    @Override // X.InterfaceC1444970nb2
    public final boolean LIZIZ() {
        Boolean boolLIZ = C785640Ul5.LIZ.getValue().LIZ();
        if (boolLIZ != null) {
            return boolLIZ.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC1444540naL
    public final InterfaceC1443210nYC LIZLLL(InterfaceC1442890nXg env) {
        String str;
        AudienceLimitSubComponent audienceLimitSubComponent;
        BaseComponentModel baseComponentModel;
        Intrinsics.checkNotNullParameter(env, "env");
        TopAreaComponent topAreaComponentLJFF = env.LJFF();
        if (topAreaComponentLJFF != null && (audienceLimitSubComponent = topAreaComponentLJFF.audienceLimitSubComponent) != null && (baseComponentModel = audienceLimitSubComponent.base) != null) {
            str = baseComponentModel.key;
        } else {
            str = null;
        }
        return new C1441660nVh(C0AY3.LIZ(str, env.getComponentConfig()));
    }
}
