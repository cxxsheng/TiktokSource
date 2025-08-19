package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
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

/* renamed from: X.1CDg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2230931CDg extends AbstractC2230951CDi {
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.IAdInterceptor
    public final String getAdType() {
        return "ad_banner_type";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2230931CDg(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.IAdInterceptor
    public final void onAdDestroy(GameAdModel adModel) {
        Intrinsics.checkNotNullParameter(adModel, "adModel");
        if (C2230731CCm.LIZIZ()) {
            ((AbsSidebarRevisitService) this.LIZ.getService(AbsSidebarRevisitService.class)).destroySidebarRevisitView(AbsSidebarRevisitService.AdType.BANNER);
        } else {
            ((AbsRecommendMiniGameService) this.LIZ.getService(AbsRecommendMiniGameService.class)).destroyRecommendGame("four_style_type");
        }
    }

    public static void LJFF(GameAdModel gameAdModel) {
        gameAdModel.onAdStateChanged("loaded", new JSONObject());
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("height", 108);
        sandboxJsonObject.put("width", 312);
        sandboxJsonObject.put("left", 39);
        sandboxJsonObject.put("top", 702);
        gameAdModel.onAdStateChanged("resize", sandboxJsonObject.toJson());
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.IAdOperateCallback
    public final boolean operate(final GameAdModel adModel, final AdCallback<?> adCallback, String adType) {
        Intrinsics.checkNotNullParameter(adModel, "adModel");
        Intrinsics.checkNotNullParameter(adCallback, "adCallback");
        Intrinsics.checkNotNullParameter(adType, "adType");
        if (C2230731CCm.LIZIZ()) {
            if (AbstractC2230951CDi.LIZLLL(adModel)) {
                ((AbsSidebarRevisitService) this.LIZ.getService(AbsSidebarRevisitService.class)).showSidebarRevisitView(AbsSidebarRevisitService.AdType.BANNER, new InterfaceC2230761CCp() { // from class: X.1CDl
                    @Override // X.InterfaceC2230761CCp
                    public final void onShow() {
                        C2230931CDg c2230931CDg = this.LIZ;
                        GameAdModel gameAdModel = adModel;
                        AdCallback<?> adCallback2 = adCallback;
                        c2230931CDg.getClass();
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
                AbsSidebarRevisitService.hideSidebarRevisitView$default((AbsSidebarRevisitService) this.LIZ.getService(AbsSidebarRevisitService.class), AbsSidebarRevisitService.AdType.BANNER, false, false, 6, null);
                AbstractC2230951CDi.LIZIZ(adModel, adCallback);
                return true;
            }
            adCallback.onFailure(0, 8, "F", "The banner advertisement has triggered fallback, but fallback ad can't change style");
            return true;
        }
        BdpPool.runOnMain(new ALambdaS320S0300000_47(this, (C2230931CDg) adModel, (GameAdModel) adCallback, (AdCallback<?>) 16));
        return true;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.IAdInterceptor
    public final boolean intercept(int i, String msg, final GameAdModel adModel, final Runnable failRunnable) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(adModel, "adModel");
        Intrinsics.checkNotNullParameter(failRunnable, "failRunnable");
        if (!C2230731CCm.LIZIZ() && C1783500wP3.LIZ(this.LIZ, 4, "four")) {
            return false;
        }
        if (1003 != i && 1004 != i && 1000 != i && 120002 != i) {
            return false;
        }
        if (!C2230731CCm.LIZIZ()) {
            ((AbsRecommendMiniGameService) this.LIZ.getService(AbsRecommendMiniGameService.class)).fetchRecommendGame("four_style_type", new AbstractC2231011CDo() { // from class: X.1CDn
                @Override // X.AbstractC2231011CDo, X.C1C63
                public void onclick(String str) {
                }

                @Override // X.C1C63
                public final String getAdId() {
                    GameAdModel gameAdModel = this.LIZ.LIZIZ;
                    if (gameAdModel == null) {
                        return null;
                    }
                    return gameAdModel.adUnitId;
                }

                @Override // X.AbstractC2231011CDo, X.C1C65
                public final void onSucceed() {
                    C2230931CDg c2230931CDg = this.LIZ;
                    GameAdModel gameAdModel = adModel;
                    c2230931CDg.getClass();
                    C2230931CDg.LJFF(gameAdModel);
                }

                @Override // X.AbstractC2231011CDo, X.C1C65
                public final void onFailed(int i2, int i3, String errorType, String str) {
                    Intrinsics.checkNotNullParameter(errorType, "errorType");
                    failRunnable.run();
                }
            });
            return true;
        }
        if (((MiniGameLiveCastService) this.LIZ.getService(MiniGameLiveCastService.class)).isLiveAnchor()) {
            return false;
        }
        LJFF(adModel);
        return true;
    }
}
