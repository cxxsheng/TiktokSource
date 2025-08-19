package X;

import android.app.Activity;
import android.content.Intent;
import com.bytedance.caijing.sdk.infra.base.api.router.CJHostRouterMonitorService;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255120iep implements CJHostRouterMonitorService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.router.CJHostRouterMonitorService
    public final void removeNotifiedRouteOutCertId(String certId) {
        Intrinsics.checkNotNullParameter(certId, "certId");
        RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId(certId);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.router.CJHostRouterMonitorService
    public final void injectRouteOutCertIdToIntent(String certId, Intent intent) {
        Intrinsics.checkNotNullParameter(certId, "certId");
        Intrinsics.checkNotNullParameter(intent, "intent");
        RouteOutCertDataHelper.INSTANCE.injectRouteOutCertIdToIntent(certId, intent);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.router.CJHostRouterMonitorService
    public final void notifyRouteOutCertId(String certId, Map<String, ? extends Object> map, Activity activity) {
        Intrinsics.checkNotNullParameter(certId, "certId");
        RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId(certId, map, activity, (Map<String, ? extends Object>) null);
    }
}
