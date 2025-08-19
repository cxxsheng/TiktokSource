package X;

import android.app.Activity;
import android.content.Intent;
import com.bytedance.bdp.serviceapi.hostimpl.ug.BdpUGRouteService;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ieo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255110ieo implements BdpUGRouteService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.ug.BdpUGRouteService
    public final void removeNotifiedRouteOutCertId(String certId) {
        Intrinsics.checkNotNullParameter(certId, "certId");
        RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId(certId);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ug.BdpUGRouteService
    public final void notifyRouteOutCertId(String certId, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(certId, "certId");
        RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId(certId, map, (Activity) null, (Map<String, ? extends Object>) null);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ug.BdpUGRouteService
    public final void notifyRouteOutCertIdOnce(String certId, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(certId, "certId");
        RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertIdOnce(certId, map, map2);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ug.BdpUGRouteService
    public final void injectRouteOutParamIntent(String certId, String scene, Intent intent) {
        Intrinsics.checkNotNullParameter(certId, "certId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(intent, "intent");
        RouteOutCertDataHelper routeOutCertDataHelper = RouteOutCertDataHelper.INSTANCE;
        routeOutCertDataHelper.injectRouteOutCertIdToIntent(certId, intent);
        routeOutCertDataHelper.injectBizReportParamsToIntent(intent, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, scene)));
    }
}
