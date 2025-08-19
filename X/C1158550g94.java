package X;

import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0g94, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158550g94 {
    public static void LIZ(String serviceName, JSONObject metric, String aid, int i) {
        JSONObject category;
        JSONObject logExtra = null;
        if ((i & 2) != 0) {
            category = new JSONObject();
        } else {
            category = null;
        }
        if ((i & 4) != 0) {
            metric = new JSONObject();
        }
        if ((i & 8) != 0) {
            logExtra = new JSONObject();
        }
        if ((i & 16) != 0) {
            aid = "2022";
        }
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metric, "metric");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Intrinsics.checkNotNullParameter(aid, "aid");
        SDKMonitorUtils.getInstance(aid).monitorEvent(serviceName, category, metric, logExtra);
    }
}
