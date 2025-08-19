package X;

import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback;
import com.bytedance.ug.sdk.route.IRouteRequestCallback;
import com.bytedance.ug.sdk.route.LuckyRouteRequest;
import java.util.HashMap;

/* renamed from: X.0g4I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155590g4I implements IRouteRequestCallback, IOpenSchemaCallback {
    public final IOpenSchemaCallback LIZ;
    public LuckyRouteRequest LIZIZ;
    public boolean LIZJ;

    @Override // com.bytedance.ug.sdk.route.IRouteRequestCallback, com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback
    public final void onSuccess() {
        IOpenSchemaCallback iOpenSchemaCallback = this.LIZ;
        if (iOpenSchemaCallback != null) {
            iOpenSchemaCallback.onSuccess();
        }
        LIZ(null, true);
        HashMap map = new HashMap();
        map.put("url", this.LIZIZ.getUrl());
        map.put("is_async", Boolean.valueOf(this.LIZIZ.isAsync));
        C1155580g4H.LJFF(this.LIZIZ.originUrl, "ug route success", map);
    }

    public C1155590g4I(IOpenSchemaCallback iOpenSchemaCallback) {
        this.LIZ = iOpenSchemaCallback;
    }

    @Override // com.bytedance.ug.sdk.route.IRouteRequestCallback, com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback
    public final void onFail(String str) {
        IOpenSchemaCallback iOpenSchemaCallback = this.LIZ;
        if (iOpenSchemaCallback != null) {
            iOpenSchemaCallback.onFail(str);
        }
        LIZ(str, false);
        C1155580g4H.LJ(this.LIZIZ.originUrl, str);
    }

    public final void LIZ(String str, boolean z) {
        String str2;
        LuckyRouteRequest luckyRouteRequest = this.LIZIZ;
        if (luckyRouteRequest != null && !this.LIZJ) {
            String url = luckyRouteRequest.getUrl();
            boolean zLIZLLL = C1154750g2w.LIZLLL(url);
            if (zLIZLLL) {
                str2 = null;
            } else {
                str2 = "not_luckycat_schema";
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            LuckyRouteRequest luckyRouteRequest2 = this.LIZIZ;
            this.LIZJ = C1155660g4P.LIZIZ(jCurrentTimeMillis - luckyRouteRequest2.requestTimeMillis, luckyRouteRequest2.originUrl, url, str2, str, z);
            if (zLIZLLL && z) {
                LuckyCatConfigManager.getInstance().secReport();
            }
        }
    }
}
