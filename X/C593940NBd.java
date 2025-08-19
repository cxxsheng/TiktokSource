package X;

import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.util.AsyncKt;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.forest.model.Response;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0NBd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593940NBd extends C593960NBf {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ;
    public final Integer LIZIZ;
    public final IECLynxCardLifeCycle LIZJ;

    @Override // X.C593960NBf
    public final void LIZ(final Response response) {
        IECLynxCardLifeCycle iECLynxCardLifeCycle;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.LJIIJJI && (iECLynxCardLifeCycle = this.LIZJ) != null) {
            iECLynxCardLifeCycle.useCache("gecko_cache");
        }
        AsyncKt.safeAsync(new Runnable() { // from class: X.0NGT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str;
                C0N50 iHybridHostEventService;
                HybridAppInfoService.INSTANCE.getClass();
                if (HybridAppInfoService.LJIIL()) {
                    str = "tobsdk_livesdk_ec_lynx_card_resource_monitor";
                } else {
                    str = "ec_lynx_card_resource_monitor";
                }
                IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                if (iHybridHostServiceObtainECHostService != null && (iHybridHostEventService = iHybridHostServiceObtainECHostService.getIHybridHostEventService()) != null) {
                    JSONObject jSONObject = new JSONObject();
                    Response response2 = response;
                    C593940NBd c593940NBd = this;
                    jSONObject.putOpt("channel", response2.LJIILLIIL.getGeckoModel().getChannel());
                    jSONObject.putOpt("bundle", response2.LJIILLIIL.getGeckoModel().getBundle());
                    jSONObject.putOpt("is_preload", Boolean.valueOf(response2.LJIIJJI));
                    jSONObject.putOpt("res", Boolean.valueOf(response2.isSucceed()));
                    jSONObject.putOpt("from", response2.getFrom());
                    jSONObject.putOpt("page_name", c593940NBd.LIZ);
                    jSONObject.putOpt("item_type", c593940NBd.LIZIZ);
                    jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                    iHybridHostEventService.logV3(str, jSONObject);
                }
            }
        });
    }

    public C593940NBd(String str, Integer num, IECLynxCardLifeCycle iECLynxCardLifeCycle) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = iECLynxCardLifeCycle;
    }
}
