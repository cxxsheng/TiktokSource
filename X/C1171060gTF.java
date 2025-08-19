package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0gTF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1171060gTF extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1171060gTF(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "onCouponSelected";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            C1181120gjT.LIZLLL("MarketingRitManager", "jsb: OnCouponSelected invoke");
            String strOptString = params.optString("coupon_id");
            String strOptString2 = params.optString("search_source");
            JSONObject jSONObjectOptJSONObject = params.optJSONObject("log_data");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObjectOptJSONObject.opt(next);
                    if (objOpt == null) {
                        objOpt = "";
                    }
                    linkedHashMap.put(next, objOpt);
                }
            }
            MarketingRitService marketingRitServiceLIZJ = C1171070gTG.LIZJ();
            if (marketingRitServiceLIZJ != null) {
                marketingRitServiceLIZJ.LJIIIZ(strOptString, strOptString2, linkedHashMap);
            }
            iReturn.onSuccess(new JSONArray());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.mar.br.onc1", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("MarketingRitManager", "OnCouponSelected", e);
            iReturn.onFailed(0, e.getMessage());
        }
    }
}
