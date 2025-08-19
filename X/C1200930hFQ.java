package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment;
import com.ss.android.ugc.aweme.util.VideoScalingPanelUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hFQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200930hFQ {
    public static void LIZIZ(C1200960hFT enterParam) {
        VideoItemParams videoItemParams;
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        Object obj = enterParam.LIZIZ;
        if ((obj instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) obj) != null) {
            LIZ(enterParam.LIZ, videoItemParams, enterParam.LIZJ, enterParam);
        }
    }

    public static void LIZ(FragmentActivity activity, VideoItemParams videoItemParams, Integer num, C1200960hFT c1200960hFT) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        IFeedViewHolder currentViewHolderP = videoItemParams.mFeedContext.getCurrentViewHolderP();
        if (currentViewHolderP != null) {
            VideoScalingPanelUtil videoScalingPanelUtil = VideoScalingPanelUtil.INSTANCE;
            PhotoScaleScene photoScaleScene = PhotoScaleScene.UNKNOWN;
            videoScalingPanelUtil.getClass();
            VideoScalingPanelUtil.LIZIZ(0.73f * ScreenUtils.getWindowContentHeight(activity), true, currentViewHolderP, photoScaleScene);
        }
        SearchGeneralAbstractDialogFragment searchGeneralAbstractDialogFragment = new SearchGeneralAbstractDialogFragment();
        searchGeneralAbstractDialogFragment.setEnterParam(c1200960hFT);
        Bundle bundle = new Bundle();
        if (num != null) {
            bundle.putInt("scroll_to_rank", num.intValue());
        }
        searchGeneralAbstractDialogFragment.setArguments(bundle);
        C1191090gzY.LIZ(activity).a = videoItemParams;
        C1200950hFS.LIZ("SearchGeneralAbstractDialog", activity, searchGeneralAbstractDialogFragment);
    }
}
