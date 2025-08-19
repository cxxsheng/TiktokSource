package X;

import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.commercialize.feed.zoom.AdVideoZoomComponent;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdUtils;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.IVideoScaleService;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.VideoScaleServiceImpl;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import com.ss.android.ugc.aweme.util.VideoScalingPanelUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19KN, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19KN implements C19BM {
    public final /* synthetic */ AdVideoZoomComponent LIZ;
    public final /* synthetic */ C146D LIZIZ;

    @Override // X.C19BM
    public final void LIZLLL() {
        C1673830tYA<String> c1673830tYA;
        IFeedViewHolder iFeedViewHolder;
        Aweme aweme;
        if (this.LIZ.LJJLIIIJLJLI()) {
            return;
        }
        Object objLIZIZ = this.LIZIZ.LIZIZ();
        String aid = null;
        if ((objLIZIZ instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) objLIZIZ) != null && (aweme = iFeedViewHolder.getAweme()) != null) {
            aid = aweme.getAid();
        }
        AdFeedPlayerVM adFeedPlayerVMLJJLIIIJL = this.LIZ.LJJLIIIJL();
        if (adFeedPlayerVMLJJLIIIJL != null && (c1673830tYA = adFeedPlayerVMLJJLIIIJL.o) != null) {
            c1673830tYA.setValue(aid);
        }
    }

    @Override // X.C19BM
    public final void LIZJ() {
        IFeedViewHolder iFeedViewHolder;
        boolean z;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        if (this.LIZ.LJJLIIIJLJLI()) {
            return;
        }
        Object objLIZIZ = this.LIZIZ.LIZIZ();
        if ((objLIZIZ instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) objLIZIZ) != null) {
            if (GeneralVideoScalingSettings.LIZ()) {
                VideoScalingPanelUtil.INSTANCE.getClass();
                if (VideoScalingPanelUtil.LIZ(iFeedViewHolder)) {
                    return;
                }
                PanelType panelType = PanelType.UNKNOWN;
                if (C21629519e6.LJJJIL(iFeedViewHolder.getAweme()) && (aweme = iFeedViewHolder.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isOpenLandingPageSheet() && !SearchAdUtils.supportGridsStyle(iFeedViewHolder.getAweme())) {
                    panelType = PanelType.AD_LANDING_PAGE;
                    z = true;
                } else {
                    z = false;
                }
                C21589719Um c21589719Um = new C21589719Um(1.0f, 0.0f, 0, panelType, z);
                IVideoScaleService iVideoScaleServiceLIZ = VideoScaleServiceImpl.LIZ();
                VideoItemParams videoItemParams = iFeedViewHolder.getVideoItemParams();
                Intrinsics.checkNotNullExpressionValue(videoItemParams, "getVideoItemParams(...)");
                iVideoScaleServiceLIZ.setPanelTransYParams(videoItemParams, c21589719Um);
                return;
            }
            VideoScalingPanelUtil.INSTANCE.getClass();
            VideoScalingPanelUtil.LIZJ(iFeedViewHolder);
        }
    }

    @Override // X.C19BM
    public final void onPageExpandedStateChange(boolean z) {
        C1673830tYA<String> c1673830tYA;
        C1673830tYA<String> c1673830tYA2;
        IFeedViewHolder iFeedViewHolder;
        Aweme aweme;
        if (this.LIZ.LJJLIIIJLJLI()) {
            return;
        }
        Object objLIZIZ = this.LIZIZ.LIZIZ();
        String aid = null;
        if ((objLIZIZ instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) objLIZIZ) != null && (aweme = iFeedViewHolder.getAweme()) != null) {
            aid = aweme.getAid();
        }
        if (z) {
            AdFeedPlayerVM adFeedPlayerVMLJJLIIIJL = this.LIZ.LJJLIIIJL();
            if (adFeedPlayerVMLJJLIIIJL != null && (c1673830tYA2 = adFeedPlayerVMLJJLIIIJL.n) != null) {
                c1673830tYA2.setValue(aid);
                return;
            }
            return;
        }
        AdFeedPlayerVM adFeedPlayerVMLJJLIIIJL2 = this.LIZ.LJJLIIIJL();
        if (adFeedPlayerVMLJJLIIIJL2 == null || (c1673830tYA = adFeedPlayerVMLJJLIIIJL2.o) == null) {
            return;
        }
        c1673830tYA.setValue(aid);
    }

    public C19KN(AdVideoZoomComponent adVideoZoomComponent, C146D c146d) {
        this.LIZ = adVideoZoomComponent;
        this.LIZIZ = c146d;
    }

    @Override // X.C19BM
    public final void LIZ(float f, boolean z) {
        IFeedViewHolder iFeedViewHolder;
        PhotoScaleScene photoScaleScene;
        float f2;
        float f3;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        if (this.LIZ.LJJLIIIJLJLI()) {
            return;
        }
        Object objLIZIZ = this.LIZIZ.LIZIZ();
        if ((objLIZIZ instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) objLIZIZ) != null) {
            boolean z2 = true;
            if (C21629519e6.LJJJIL(iFeedViewHolder.getAweme()) && (aweme = iFeedViewHolder.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isOpenLandingPageSheet() && !SearchAdUtils.supportGridsStyle(iFeedViewHolder.getAweme())) {
                photoScaleScene = PhotoScaleScene.AD_LANDING_PAGE;
            } else {
                photoScaleScene = PhotoScaleScene.UNKNOWN;
            }
            PanelType panelType = PanelType.UNKNOWN;
            if (photoScaleScene == PhotoScaleScene.AD_LANDING_PAGE) {
                panelType = PanelType.AD_LANDING_PAGE;
            } else {
                z2 = false;
            }
            if (GeneralVideoScalingSettings.LIZ()) {
                VideoScalingPanelUtil.INSTANCE.getClass();
                if (VideoScalingPanelUtil.LIZ(iFeedViewHolder)) {
                    return;
                }
                float f4 = 0.0f;
                if (z) {
                    f2 = f;
                    f3 = 0.0f;
                    f4 = f;
                } else {
                    f2 = 0.0f;
                    f3 = f;
                }
                C21589719Um c21589719Um = new C21589719Um(f2, f3, 0, panelType, z2);
                IVideoScaleService iVideoScaleServiceLIZ = VideoScaleServiceImpl.LIZ();
                VideoItemParams videoItemParams = iFeedViewHolder.getVideoItemParams();
                Intrinsics.checkNotNullExpressionValue(videoItemParams, "getVideoItemParams(...)");
                iVideoScaleServiceLIZ.setPanelTransYParams(videoItemParams, c21589719Um);
                C21588719Uc c21588719Uc = new C21588719Uc(f4, f, panelType);
                c21588719Uc.LIZLLL = C14HE.LJIJ;
                c21588719Uc.LJ = z2;
                IVideoScaleService iVideoScaleServiceLIZ2 = VideoScaleServiceImpl.LIZ();
                VideoItemParams videoItemParams2 = iFeedViewHolder.getVideoItemParams();
                Intrinsics.checkNotNullExpressionValue(videoItemParams2, "getVideoItemParams(...)");
                iVideoScaleServiceLIZ2.startScaleVideo(videoItemParams2, c21588719Uc);
                return;
            }
            VideoScalingPanelUtil.INSTANCE.getClass();
            VideoScalingPanelUtil.LIZIZ(f, z, iFeedViewHolder, photoScaleScene);
        }
    }

    @Override // X.C19BM
    public final void LIZIZ(float f, float f2) {
        IFeedViewHolder iFeedViewHolder;
        PhotoScaleScene photoScaleScene;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        if (this.LIZ.LJJLIIIJLJLI()) {
            return;
        }
        Object objLIZIZ = this.LIZIZ.LIZIZ();
        if ((objLIZIZ instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) objLIZIZ) != null) {
            boolean z = true;
            if (C21629519e6.LJJJIL(iFeedViewHolder.getAweme()) && (aweme = iFeedViewHolder.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isOpenLandingPageSheet() && !SearchAdUtils.supportGridsStyle(iFeedViewHolder.getAweme())) {
                photoScaleScene = PhotoScaleScene.AD_LANDING_PAGE;
            } else {
                photoScaleScene = PhotoScaleScene.UNKNOWN;
            }
            PanelType panelType = PanelType.UNKNOWN;
            if (photoScaleScene == PhotoScaleScene.AD_LANDING_PAGE) {
                panelType = PanelType.AD_LANDING_PAGE;
            } else {
                z = false;
            }
            if (GeneralVideoScalingSettings.LIZ()) {
                VideoScalingPanelUtil.INSTANCE.getClass();
                if (VideoScalingPanelUtil.LIZ(iFeedViewHolder)) {
                    return;
                }
                C21588719Uc c21588719Uc = new C21588719Uc(f, f2, panelType);
                c21588719Uc.LIZLLL = C14HE.LJIJ;
                c21588719Uc.LJ = z;
                IVideoScaleService iVideoScaleServiceLIZ = VideoScaleServiceImpl.LIZ();
                VideoItemParams videoItemParams = iFeedViewHolder.getVideoItemParams();
                Intrinsics.checkNotNullExpressionValue(videoItemParams, "getVideoItemParams(...)");
                iVideoScaleServiceLIZ.startScaleVideo(videoItemParams, c21588719Uc);
                return;
            }
            VideoScalingPanelUtil.INSTANCE.getClass();
            VideoScalingPanelUtil.LIZLLL(f, f2, iFeedViewHolder, photoScaleScene);
        }
    }
}
