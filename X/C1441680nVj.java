package X;

import com.bytedance.android.live.broadcast.api.model.component.BaseComponentModel;
import com.bytedance.android.live.broadcast.api.model.component.CustomerServiceComponent;
import com.bytedance.android.live.broadcast.preview.widgetloadstrategy.PreviewWidgetPriority;
import com.bytedance.android.live.broadcast.widget.PreviewCustomerServiceWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nVj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1441680nVj implements InterfaceC1444970nb2, InterfaceC1444540naL<C1441660nVh> {
    @Override // X.InterfaceC1444970nb2
    public final String getIdentity() {
        return "PreviewCustomerServiceCompanionWidget";
    }

    public C1441680nVj() {
        PreviewWidgetPriority previewWidgetPriority = PreviewWidgetPriority.P0;
    }

    @Override // X.InterfaceC1444970nb2
    public final Widget LIZJ() {
        return new PreviewCustomerServiceWidget();
    }

    @Override // X.InterfaceC1444970nb2
    public final Integer getContainerId() {
        return Integer.valueOf(R.id.fkf);
    }

    @Override // X.InterfaceC1444970nb2
    public final boolean LIZIZ() {
        Boolean value = C1408550meI.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @Override // X.InterfaceC1444540naL
    public final InterfaceC1443210nYC LIZLLL(InterfaceC1442890nXg env) {
        String str;
        BaseComponentModel baseComponentModel;
        Intrinsics.checkNotNullParameter(env, "env");
        CustomerServiceComponent customerServiceComponentLIZIZ = env.LIZIZ();
        if (customerServiceComponentLIZIZ != null && (baseComponentModel = customerServiceComponentLIZIZ.base) != null) {
            str = baseComponentModel.key;
        } else {
            str = null;
        }
        return new C1441660nVh(C0AY3.LIZ(str, env.getComponentConfig()));
    }
}
