package X;

import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.model.component.BaseComponentModel;
import com.bytedance.android.live.broadcast.api.model.component.TopAreaComponent;
import com.bytedance.android.live.broadcast.api.model.component.VisibilitySubComponent;
import com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityServiceWidget;
import com.bytedance.android.live.broadcast.preview.widgetloadstrategy.PreviewWidgetPriority;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nVb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1441600nVb implements InterfaceC1444970nb2, InterfaceC1444540naL<C1441660nVh> {
    public InterfaceC1440780nUH LIZ;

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
        return "PreviewVisibilityContainerServiceWidget";
    }

    public C1441600nVb() {
        PreviewWidgetPriority previewWidgetPriority = PreviewWidgetPriority.P0;
        BroadcastService.Companion.getClass();
        this.LIZ = ((C1454900nr3) BroadcastService.diComponent).LIZJ().LIZ.LJIILIIL.get();
    }

    @Override // X.InterfaceC1444970nb2
    public final Widget LIZJ() {
        Widget widgetLJ;
        InterfaceC1440780nUH interfaceC1440780nUH = this.LIZ;
        if (interfaceC1440780nUH == null || (widgetLJ = interfaceC1440780nUH.LJ(hashCode())) == null) {
            return new PreviewVisibilityServiceWidget();
        }
        return widgetLJ;
    }

    @Override // X.InterfaceC1444540naL
    public final InterfaceC1443210nYC LIZLLL(InterfaceC1442890nXg env) {
        String str;
        VisibilitySubComponent visibilitySubComponent;
        BaseComponentModel baseComponentModel;
        Intrinsics.checkNotNullParameter(env, "env");
        TopAreaComponent topAreaComponentLJFF = env.LJFF();
        if (topAreaComponentLJFF != null && (visibilitySubComponent = topAreaComponentLJFF.visibilitySubComponent) != null && (baseComponentModel = visibilitySubComponent.base) != null) {
            str = baseComponentModel.key;
        } else {
            str = null;
        }
        return new C1441660nVh(C0AY3.LIZ(str, env.getComponentConfig()));
    }
}
