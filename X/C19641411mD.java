package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11mD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19641411mD {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String gameId, String jumpReason) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(jumpReason, "jumpReason");
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("jump_reason", jumpReason);
            C124W c124wLIZ = C197349123c.LIZ(gameId);
            if (c124wLIZ != null) {
                linkedHashMap.putAll(c124wLIZ.LJJJJZI());
            }
            InterfaceC19530911Mq hostRouteOutCertDataService = HostProxy.getHostService().getHostRouteOutCertDataService();
            Unit unit = null;
            if (hostRouteOutCertDataService != null) {
                hostRouteOutCertDataService.LJIJ(linkedHashMap, null);
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.ut.CgRouteMonitorUtil", "notifyRouteCertIdOnce", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
