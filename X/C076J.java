package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.room.api.IReportService;
import com.bytedance.android.live.room.api.userinfo.event.ReportConstant$BusinessSource;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.ReportPkParamLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.common.util.NetworkUtils;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.076J, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C076J extends BaseStatelessMethod<C076K, Unit> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Unit invoke(C076K c076k, CallContext context) {
        boolean z;
        C076K params = c076k;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (NetworkUtils.isNetworkAvailable(context.getContext())) {
            IReportService iReportService = (IReportService) ServiceManager.getService(IReportService.class);
            if (iReportService != null) {
                iReportService.report(ReportConstant$BusinessSource.ReportJSB, params.LJIIL(), params.LJIIJJI(), params.LJIIIIZZ(), params.LJIIIZ(), params.LJIIJ(), params);
            }
            User userLJIIL = params.LJIIL();
            Intrinsics.checkNotNull(userLJIIL);
            Intrinsics.checkNotNull(params.LJIIJJI());
            String strLJIIIIZZ = params.LJIIIIZZ();
            Intrinsics.checkNotNull(strLJIIIIZZ);
            String idString = userLJIIL.getIdString();
            Intrinsics.checkNotNullExpressionValue(idString, "<get-idString>(...)");
            String strLJIIJ = params.LJIIJ();
            if (!Intrinsics.areEqual("personal_profile", strLJIIIIZZ) && !Intrinsics.areEqual("live_barrage", strLJIIIIZZ)) {
                z = false;
            } else {
                z = true;
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_live_user_report", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("report_type", ((IReportService) ServiceManager.LJIIJ(IReportService.class)).getReportType(strLJIIIIZZ, strLJIIJ, z)), TuplesKt.to("to_user_id", idString), TuplesKt.to("request_page", ((IReportService) ServiceManager.LJIIJ(IReportService.class)).getRequestPage(strLJIIIIZZ, strLJIIJ))), Room.class, new C274780Aj3(), LiveAdLog.inst(), ReportPkParamLog.Companion.generateFromCompat(((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolderExternal().d0()));
            return Unit.INSTANCE;
        }
        "Check failed.".toString();
        throw new IllegalStateException("Check failed.");
    }
}
