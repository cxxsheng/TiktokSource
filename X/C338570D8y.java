package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.repository.dto.InnerFlowPageStyleDTO;
import com.bytedance.android.shopping.api.IVideoPlayController;
import com.bytedance.android.shopping.api.IVideoZoomController;
import com.bytedance.android.shopping.api.anchorv3.ECUIParam;
import com.bytedance.android.shopping.feed.SearchDataCenter;
import com.bytedance.android.shopping.feed.fragment.VideoProductFeedFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D8y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338570D8y {
    public static VideoProductFeedFragment LIZ(Activity activity, FragmentManager fragmentManager, AnchorV3Param param, InnerFlowPageStyleDTO innerFlowPageStyle, IVideoZoomController iVideoZoomController, IVideoPlayController iVideoPlayController, C0DBH c0dbh, SearchDataCenter searchDataCenter) {
        Integer splitPercent;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(innerFlowPageStyle, "innerFlowPageStyle");
        VideoProductFeedFragment videoProductFeedFragment = new VideoProductFeedFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("param_key", param);
        bundle.putSerializable("page_style", innerFlowPageStyle);
        videoProductFeedFragment.setArguments(bundle);
        videoProductFeedFragment.searchDataCenter = searchDataCenter;
        videoProductFeedFragment.preloadDataCenter = c0dbh;
        videoProductFeedFragment.setVideoPlayController(iVideoPlayController);
        ECUIParam uiParam = param.getUiParam();
        if (uiParam == null || (splitPercent = uiParam.getSplitPercent()) == null || splitPercent.intValue() != 9) {
            videoProductFeedFragment.setVideoZoomController(iVideoZoomController);
        }
        videoProductFeedFragment.showFragment(activity, fragmentManager);
        return videoProductFeedFragment;
    }
}
