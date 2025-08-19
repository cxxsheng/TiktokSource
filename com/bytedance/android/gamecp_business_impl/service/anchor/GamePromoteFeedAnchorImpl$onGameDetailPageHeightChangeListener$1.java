package com.bytedance.android.gamecp_business_impl.service.anchor;

import X.C14HE;
import X.C21588719Uc;
import com.bytedance.android.gamecp.base.core.service.OnGameDetailPageHeightChangeListener;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.VideoScaleServiceImpl;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;

/* loaded from: classes40.dex */
public final class GamePromoteFeedAnchorImpl$onGameDetailPageHeightChangeListener$1 implements OnGameDetailPageHeightChangeListener {
    public VideoItemParams LIZ;

    @Override // com.bytedance.android.gamecp.base.core.service.OnGameDetailPageHeightChangeListener
    public final void onShowHeightChange(float f, float f2) {
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
        OnShowHeightChangeListener onShowHeightChangeListener;
        if (GeneralVideoScalingSettings.LIZ()) {
            C21588719Uc c21588719Uc = new C21588719Uc(f, f2, PanelType.GAMECP_GAME_DETAIL);
            c21588719Uc.LIZLLL = C14HE.LJIJ;
            VideoItemParams videoItemParams = this.LIZ;
            if (videoItemParams != null) {
                VideoScaleServiceImpl.LIZ().startScaleVideo(videoItemParams, c21588719Uc);
                return;
            }
            return;
        }
        VideoItemParams videoItemParams2 = this.LIZ;
        if (videoItemParams2 == null || (contentConsumptionViewHolderDelegate = videoItemParams2.mContentConsumptionViewHolderDelegate) == null || (onShowHeightChangeListener = contentConsumptionViewHolderDelegate.getOnShowHeightChangeListener(AFLambdaS403S0000000_44.get$arr$(2))) == null) {
            return;
        }
        onShowHeightChangeListener.onShowHeightChange(f, f2);
    }
}
