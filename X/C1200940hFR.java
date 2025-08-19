package X;

import android.view.View;
import android.widget.ImageView;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.search.abtest.experiment.GeneralAbstractUpgrade;
import com.ss.android.ugc.aweme.search.generalabstract.SearchGeneralAbstractDialogFragment;
import com.ss.android.ugc.aweme.util.VideoScalingPanelUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hFR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200940hFR {
    public final /* synthetic */ SearchGeneralAbstractDialogFragment LIZ;

    public C1200940hFR(SearchGeneralAbstractDialogFragment searchGeneralAbstractDialogFragment) {
        this.LIZ = searchGeneralAbstractDialogFragment;
    }

    public final void LIZIZ(View bottomSheet, int i) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        if (GeneralAbstractUpgrade.LIZ()) {
            SearchGeneralAbstractDialogFragment searchGeneralAbstractDialogFragment = this.LIZ;
            if (searchGeneralAbstractDialogFragment.lastState != i) {
                if (i == 3 || i == 4) {
                    searchGeneralAbstractDialogFragment.mobSplitScreenSwitch();
                    SearchGeneralAbstractDialogFragment searchGeneralAbstractDialogFragment2 = this.LIZ;
                    searchGeneralAbstractDialogFragment2.lastState = i;
                    if (i == 3) {
                        ImageView ivExpand = searchGeneralAbstractDialogFragment2.getIvExpand();
                        if (ivExpand != null) {
                            ivExpand.setImageResource(R.drawable.__res_0x7f0827cd);
                            return;
                        }
                        return;
                    }
                    ImageView ivExpand2 = searchGeneralAbstractDialogFragment2.getIvExpand();
                    if (ivExpand2 == null) {
                        return;
                    }
                    ivExpand2.setImageResource(R.drawable.__res_0x7f0827ce);
                }
            }
        }
    }

    public final void LIZ(View bottomSheet, float f) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedViewHolder currentViewHolderP;
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        if (!this.LIZ.isShowing) {
            return;
        }
        if (f >= 0.0f && GeneralAbstractUpgrade.LIZ()) {
            this.LIZ.updateHeight(f);
        }
        if (f < 0.0f) {
            VideoItemParams videoItemParams = this.LIZ.getVideoItemParams();
            if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null) {
                float initSize = this.LIZ.getInitSize();
                VideoScalingPanelUtil videoScalingPanelUtil = VideoScalingPanelUtil.INSTANCE;
                PhotoScaleScene photoScaleScene = PhotoScaleScene.UNKNOWN;
                videoScalingPanelUtil.getClass();
                VideoScalingPanelUtil.LIZLLL((1 + f) * initSize, initSize, currentViewHolderP, photoScaleScene);
            }
            if (f <= -0.95d) {
                C1201010hFY viewModel = this.LIZ.getViewModel();
                if (viewModel != null) {
                    viewModel.d = "slide";
                }
                this.LIZ.dismissAllowingStateLoss();
                this.LIZ.closeDialog();
            }
        }
    }
}
