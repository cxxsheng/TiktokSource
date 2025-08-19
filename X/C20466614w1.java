package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14w1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20466614w1 implements InterfaceC20466714w2 {
    public final InterfaceC20466714w2 LIZ;

    public C20466614w1(C20466814w3 proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.LIZ = proxy;
    }

    @Override // X.InterfaceC20466714w2
    public final void LIZ(JSONObject category, JSONObject metric, JSONObject extra) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metric, "metric");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ.LIZ(category, metric, extra);
    }

    public final void LIZIZ(int i, String errorMsg, String bizLine, String action, long j, long j2, long j3, long j4) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(bizLine, "bizLine");
        Intrinsics.checkNotNullParameter(action, "action");
        JSONObject category = new JSONObject().put("bizline", bizLine).put("action", action).put("configID", j);
        JSONObject metric = new JSONObject().put("status", i);
        JSONObject extra = new JSONObject().put("error_msg", errorMsg).put("publishedAt", j2).put("receivedAt", j3).put("createAt", j4);
        Intrinsics.checkNotNullExpressionValue(category, "category");
        Intrinsics.checkNotNullExpressionValue(metric, "metric");
        Intrinsics.checkNotNullExpressionValue(extra, "extra");
        LIZ(category, metric, extra);
    }
}
