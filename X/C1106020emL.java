package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.specact.f2.KproPopupRequestManager;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import com.ss.android.ugc.campaign.coin.manager.CoinHideManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0emL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106020emL extends AbstractC1506330pC0 {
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
    public C1106020emL(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "showCoin";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.handle(params, iReturn);
        try {
            boolean userClose = true;
            if (params.optBoolean("is_close_user_reopen", false)) {
                C1107610eou.LIZ.set(true);
            }
            CoinHideManager.LIZ = true;
            boolean zIsCoinUsable = CoinGlobalManager.LIZ().isCoinUsable();
            if (zIsCoinUsable) {
                userClose = CoinGlobalManager.LIZ().setUserClose(false, false, true);
            } else {
                CoinGlobalManager.LIZ().setUserClose(false, false, true);
                KproPopupRequestManager.LIZ().doAwemeSettingRequest(true, null, false, false, true, "", "", "", "", "", "", Boolean.TRUE, false, false);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", userClose);
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle: ");
            sb.append(jSONObject);
            sb.append(" hasPendant: ");
            sb.append(zIsCoinUsable);
            campaignLogger.i("showCoin", StringBuilderCache.release(sb));
            iReturn.onSuccess(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.hos.br.sho135", "h", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handle: ");
            sb2.append(e);
            campaignLogger2.e("showCoin", StringBuilderCache.release(sb2));
            iReturn.onFailed(0, e.getMessage());
        }
    }
}
