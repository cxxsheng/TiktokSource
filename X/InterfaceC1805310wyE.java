package X;

import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdErrorIntercept;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import org.json.JSONObject;

/* renamed from: X.0wyE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public interface InterfaceC1805310wyE {
    void createBannerView(GameAdModel gameAdModel, AdCallback adCallback);

    void createVideoAd(GameAdModel gameAdModel, AdCallback adCallback);

    void operateBannerView(GameAdModel gameAdModel, AdCallback adCallback);

    void operateInterstitialAd(GameAdModel gameAdModel, AdCallback adCallback);

    void operateVideoAd(GameAdModel gameAdModel, AdCallback adCallback, AdErrorIntercept adErrorIntercept);

    void showECommerceAd(String str, int i, JSONObject jSONObject, AdCallback adCallback);

    void updateBannerView(GameAdModel gameAdModel, AdCallback adCallback);
}
