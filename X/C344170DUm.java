package X;

import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DUm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344170DUm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECCommerce ");
        sb.append(str);
        ExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
    }

    public static void LIZLLL(String errorKey) {
        Intrinsics.checkNotNullParameter(errorKey, "errorKey");
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            iECMonitorService.paramsMonitor("mall_live_video_hybrid", "goods_detail", errorKey, "presence", "mall_live_video_hybrid_enter_goods_detail_from_video_cell", "字段为空");
        }
    }

    public static void LIZIZ(String event, HashMap params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            iECMonitorService.customErrorMonitor(event, params);
        }
    }

    public static void LIZ(String path, String errorKeyName, String checkRule, String str, HashMap map) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(errorKeyName, "errorKeyName");
        Intrinsics.checkNotNullParameter(checkRule, "checkRule");
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            iECMonitorService.apiResponseMonitor(path, "", errorKeyName, checkRule, str, map);
        }
    }
}
