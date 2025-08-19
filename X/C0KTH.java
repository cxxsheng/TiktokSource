package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0KTH, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KTH extends AbstractC1506330pC0 {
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
    public C0KTH(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "isCoinClosed";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.handle(params, iReturn);
        try {
            boolean zIsUserClose = CoinGlobalManager.LIZ().isUserClose();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", zIsUserClose);
            CampaignLogger.INSTANCE.i("isCoinClosed", "handle: " + jSONObject);
            iReturn.onSuccess(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.hos.br.get70", "h", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("isCoinClosed", "handle: " + e);
            iReturn.onFailed(0, e.getMessage());
        }
    }
}
