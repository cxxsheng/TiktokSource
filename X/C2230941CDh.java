package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService;
import com.minigame.merge.miniapp.business.route.AbsSidebarRevisitService;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import kotlin.jvm.internal.ALambdaS320S0300000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1CDh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2230941CDh extends AbstractC2230951CDi {
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.IAdInterceptor
    public final String getAdType() {
        return "ad_interstitial_type";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2230941CDh(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.IAdInterceptor
    public final void onAdDestroy(GameAdModel adModel) {
        Intrinsics.checkNotNullParameter(adModel, "adModel");
        if (C2230731CCm.LIZJ()) {
            ((AbsSidebarRevisitService) this.LIZ.getService(AbsSidebarRevisitService.class)).destroySidebarRevisitView(AbsSidebarRevisitService.AdType.INTERSTITIAL);
        } else {
            ((AbsRecommendMiniGameService) this.LIZ.getService(AbsRecommendMiniGameService.class)).destroyRecommendGame("nine_style_type");
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.IAdOperateCallback
    public final boolean operate(final GameAdModel adModel, final AdCallback<?> adCallback, String adType) {
        Intrinsics.checkNotNullParameter(adModel, "adModel");
        Intrinsics.checkNotNullParameter(adCallback, "adCallback");
        Intrinsics.checkNotNullParameter(adType, "adType");
        if (C2230731CCm.LIZJ()) {
            if (AbstractC2230951CDi.LIZLLL(adModel)) {
                ((AbsSidebarRevisitService) this.LIZ.getService(AbsSidebarRevisitService.class)).showSidebarRevisitView(AbsSidebarRevisitService.AdType.INTERSTITIAL, new InterfaceC2230761CCp() { // from class: X.1CDm
                    @Override // X.InterfaceC2230761CCp
                    public final void onShow() {
                        C2230941CDh c2230941CDh = this.LIZ;
                        GameAdModel gameAdModel = adModel;
                        AdCallback<?> adCallback2 = adCallback;
                        c2230941CDh.getClass();
                        AbstractC2230951CDi.LJ(gameAdModel, adCallback2);
                    }

                    @Override // X.InterfaceC2230761CCp
                    public final void LIZ(int i, String closeType) throws JSONException {
                        Intrinsics.checkNotNullParameter(closeType, "closeType");
                        JSONObject jSONObject = new JSONObject();
                        if (i > 0) {
                            jSONObject.put("count", i);
                        }
                        adModel.onAdStateChanged(closeType, jSONObject);
                    }
                });
                return true;
            }
            if (AbstractC2230951CDi.LIZJ(adModel)) {
                AbsSidebarRevisitService.hideSidebarRevisitView$default((AbsSidebarRevisitService) this.LIZ.getService(AbsSidebarRevisitService.class), AbsSidebarRevisitService.AdType.INTERSTITIAL, false, false, 6, null);
                AbstractC2230951CDi.LIZIZ(adModel, adCallback);
                return true;
            }
            adCallback.onFailure(0, 91, "F", "this operate fail");
            return true;
        }
        BdpPool.runOnMain(new ALambdaS320S0300000_47(this, (C2230941CDh) adModel, (GameAdModel) adCallback, (AdCallback<?>) 17));
        return true;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.IAdInterceptor
    public final boolean intercept(int i, String msg, GameAdModel adModel, Runnable failRunnable) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(adModel, "adModel");
        Intrinsics.checkNotNullParameter(failRunnable, "failRunnable");
        if (!C2230731CCm.LIZJ() && C1783500wP3.LIZ(this.LIZ, 6, "nine")) {
            return false;
        }
        if ((1003 != i && 1004 != i) || ((MiniGameLiveCastService) this.LIZ.getService(MiniGameLiveCastService.class)).isLiveAnchor()) {
            return false;
        }
        return true;
    }
}
