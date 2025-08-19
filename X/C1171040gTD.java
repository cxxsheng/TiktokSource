package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

@Deprecated(message = "该方法废弃", replaceWith = @ReplaceWith(expression = "OnSearchSelectBannerFilterMethod", imports = {}))
/* renamed from: X.0gTD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1171040gTD extends AbstractC1506330pC0 {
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
    public C1171040gTD(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "ecomSearch.onBannerFilterSelect";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            C1181120gjT.LIZLLL("MarketingRitManager", "jsb: ecomSearch.onBannerFilterSelect invoke: " + params);
            MarketingRitService marketingRitServiceLIZJ = C1171070gTG.LIZJ();
            if (marketingRitServiceLIZJ != null) {
                marketingRitServiceLIZJ.LJI(params);
            }
            iReturn.onSuccess(new JSONArray());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.mar.br.ons1", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("MarketingRitManager", "onBannerFilterSelect error", e);
            iReturn.onFailed(0, e.getMessage());
        }
    }
}
