package X;

import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.apm.ApmAgent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Mwn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC589060Mwn implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ JSONObject a;
    public final /* synthetic */ Integer b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public RunnableC589060Mwn(JSONObject jSONObject, Integer num, boolean z, boolean z2) {
        this.a = jSONObject;
        this.b = num;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        String str;
        IHybridHostABService hostAB;
        C589050Mwm c589050Mwm = C589050Mwm.LIZ;
        JSONObject jSONObject = this.a;
        c589050Mwm.getClass();
        C589050Mwm.LIZJ(jSONObject);
        C589050Mwm.LIZLLL(this.a);
        Integer num = this.b;
        if (num != null && num.intValue() == 1) {
            ApmAgent.monitorEvent("ies_ecommerce_client_custom_log", this.a, null, null);
        }
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && hostAB.LJIIL()) {
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C589390MxK.LIZIZ, "ies_ecommerce_client_custom_log: " + this.a);
        }
        if (this.c) {
            Object objOpt = this.a.opt("type");
            if (Intrinsics.areEqual(objOpt, "PERFORMANCE_LOG")) {
                if (this.d) {
                    str = "ec_perf_duration_mall_homepage";
                } else {
                    str = "ec_perf_duration_mall_gul";
                }
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, this.a, "com.bytedance.android.shopping.mall.homepage.tools.EventUtil", "com.bytedance.android.shopping.mall.homepage.tools.EventUtil$eventEcClientCustomAndSlardar$1", "run", "()V", "0");
                return;
            }
            if (!Intrinsics.areEqual(objOpt, "LOADMORE_PERFORMANCE_LOG")) {
                return;
            }
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("ec_perf_duration_mall_feed_loadmore", this.a, "com.bytedance.android.shopping.mall.homepage.tools.EventUtil", "com.bytedance.android.shopping.mall.homepage.tools.EventUtil$eventEcClientCustomAndSlardar$1", "run", "()V", "0");
        }
    }
}
