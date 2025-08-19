package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.VideoScaleServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;

/* renamed from: X.16Ei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20783316Ei {
    public boolean LIZ;
    public final boolean LIZIZ;
    public InterfaceC1914010znY LIZJ;
    public final C16BC LIZLLL;
    public final boolean LJ;
    public boolean LJFF;

    public C20783316Ei(int i, FragmentActivity fragmentActivity, final VideoItemParams videoItemParams) {
        InterfaceC1914010znY interfaceC1914010znY;
        boolean z;
        Aweme aweme;
        C1025120cfr c1025120cfr;
        final FeedItemFragmentVM feedItemFragmentVM;
        Integer numValueOf;
        if (videoItemParams == null || (((aweme = videoItemParams.getAweme()) != null && (((numValueOf = Integer.valueOf(aweme.getAwemeType())) != null && ((numValueOf.intValue() == 2 || numValueOf.intValue() == 68) && !PhotosScaleService.INSTANCE.LJIIJ(PhotoScaleScene.POI))) || videoItemParams == null)) || (c1025120cfr = videoItemParams.feedItemFragment) == null || (feedItemFragmentVM = (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class)) == null)) {
            interfaceC1914010znY = null;
        } else {
            interfaceC1914010znY = new InterfaceC1914010znY(videoItemParams, feedItemFragmentVM) { // from class: X.19Xc
                public final FeedItemFragmentVM LIZ;
                public final VideoItemParams LIZIZ;
                public final VideoScalingParams LIZJ = new VideoScalingParams(0.0f, 0.0f, 0, null, 96);
                public final C21588719Uc LIZLLL = new C21588719Uc(0.0f, 0.0f, PanelType.POI);

                {
                    this.LIZ = feedItemFragmentVM;
                    this.LIZIZ = videoItemParams;
                }

                @Override // X.InterfaceC1914010znY
                public final void onShowHeightChange(float f, float f2) {
                    MutableLiveData<VideoScalingParams> mutableLiveData;
                    if (GeneralVideoScalingSettings.LIZ()) {
                        C21588719Uc c21588719Uc = this.LIZLLL;
                        c21588719Uc.LIZ = f;
                        c21588719Uc.LIZIZ = f2;
                        c21588719Uc.LIZLLL = C14HE.LJIJ;
                        VideoItemParams videoItemParams2 = this.LIZIZ;
                        if (videoItemParams2 != null) {
                            VideoScaleServiceImpl.LIZ().startScaleVideo(videoItemParams2, this.LIZLLL);
                            return;
                        }
                        return;
                    }
                    VideoScalingParams videoScalingParams = this.LIZJ;
                    videoScalingParams.LIZ = f;
                    videoScalingParams.LIZIZ = f2;
                    videoScalingParams.LIZJ = C14HE.LJIJ;
                    videoScalingParams.LJFF = false;
                    videoScalingParams.LJI = true;
                    videoScalingParams.LIZ(PhotoScaleScene.POI);
                    FeedItemFragmentVM feedItemFragmentVM2 = this.LIZ;
                    if (feedItemFragmentVM2 == null || (mutableLiveData = feedItemFragmentVM2.d5) == null) {
                        return;
                    }
                    mutableLiveData.setValue(this.LIZJ);
                }
            };
        }
        this.LIZJ = interfaceC1914010znY;
        if (videoItemParams == null && fragmentActivity != null) {
            Object objTryGetCurVideoItemParams = CommonFeedServiceImpl.LJJJ().tryGetCurVideoItemParams(fragmentActivity);
            if (objTryGetCurVideoItemParams instanceof VideoItemParams) {
                videoItemParams = (VideoItemParams) objTryGetCurVideoItemParams;
            } else {
                videoItemParams = null;
            }
        }
        C16BC c16bc = new C16BC(videoItemParams);
        this.LIZLLL = c16bc;
        if (i <= ABManager.getInstance().getIntValue(true, "goods_detail_popup_show_video_height_percent", 31744, 75) && this.LIZJ != null) {
            z = true;
        } else {
            z = false;
        }
        this.LIZ = z;
        this.LIZIZ = i <= ABManager.getInstance().getIntValue(true, "goods_detail_popup_show_video_height_percent", 31744, 75);
        this.LJ = c16bc.LIZ();
    }
}
