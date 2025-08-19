package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0emM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106030emM extends AbstractC1506330pC0 {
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
    public C1106030emM(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "coinUsable";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        boolean zIsCoinUsable;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.handle(params, iReturn);
        try {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            campaignLogger.i("coinUsable", "start handle coinUsable");
            if (LuckyBirdServiceImpl.LIZ().LJIJJLI()) {
                zIsCoinUsable = CoinGlobalManager.LIZ().isCoinUsable();
            } else if (LuckyBirdServiceImpl.LIZ().LJIIIIZZ() != null) {
                zIsCoinUsable = true;
            } else {
                zIsCoinUsable = false;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", zIsCoinUsable);
            campaignLogger.i("coinUsable", "handle: " + jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("result", zIsCoinUsable);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("coin_usable_monitor", jSONObject2, "com.ss.android.ugc.campaign.host.bridge.GetCoinUsable", "com.ss.android.ugc.campaign.host.bridge.GetCoinUsable", "handle", "(Lorg/json/JSONObject;Lcom/ss/android/ugc/aweme/bullet/bridge/BaseBridgeMethod$IReturn;)V", "0");
            iReturn.onSuccess(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.hos.br.get74", "h", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("coinUsable", "handle: " + e);
            iReturn.onFailed(0, e.getMessage());
        }
    }
}
