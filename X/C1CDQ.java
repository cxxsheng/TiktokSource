package X;

import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.minigame.merge.miniapp.ad.model.AdType;

/* renamed from: X.1CDQ, reason: invalid class name */
/* loaded from: classes43.dex */
public interface C1CDQ {
    void LIZ(GameAdModel gameAdModel, AdCallback adCallback);

    void createVideoAd(GameAdModel gameAdModel, AdCallback adCallback);

    AdType getAdType();

    boolean isShowingVideoAd();

    boolean onBackPressed();
}
