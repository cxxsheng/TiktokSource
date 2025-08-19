package X;

import com.bytedance.android.gamecp.business.download.predownload.ResQueryReason;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostLogService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11PQ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11PQ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z, String str, ResQueryReason queryReason, Map eventMap) {
        String str2;
        Intrinsics.checkNotNullParameter(queryReason, "queryReason");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        IHostLogService logService = HostProxy.getHostService().getLogService();
        if (str == null) {
            str = "";
        }
        eventMap.put("game_id", str);
        eventMap.put("fail_reason", String.valueOf(queryReason.getFailureCode()));
        if (z) {
            str2 = "success";
        } else {
            str2 = "fail";
        }
        eventMap.put("result", str2);
        eventMap.put("product_type", "live_union");
        eventMap.put("biz_type", "douyingame");
        logService.logV3("pre_download_resource_queryed", eventMap);
    }
}
