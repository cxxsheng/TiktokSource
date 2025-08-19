package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.VideoScaleServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;

/* renamed from: X.19XY, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19XY implements InterfaceC1914010znY {
    public final FeedItemFragmentVM LIZ;
    public final VideoItemParams LIZIZ;
    public final VideoScalingParams LIZJ = new VideoScalingParams(0.0f, 0.0f, 0, null, 96);
    public final C21588719Uc LIZLLL = new C21588719Uc(0.0f, 0.0f, PanelType.POI);

    public C19XY(VideoItemParams videoItemParams, FeedItemFragmentVM feedItemFragmentVM) {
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
            VideoItemParams videoItemParams = this.LIZIZ;
            if (videoItemParams != null) {
                VideoScaleServiceImpl.LIZ().startScaleVideo(videoItemParams, this.LIZLLL);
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
        FeedItemFragmentVM feedItemFragmentVM = this.LIZ;
        if (feedItemFragmentVM == null || (mutableLiveData = feedItemFragmentVM.d5) == null) {
            return;
        }
        mutableLiveData.setValue(this.LIZJ);
    }
}
