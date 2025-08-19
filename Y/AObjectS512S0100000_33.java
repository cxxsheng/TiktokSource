package Y;

import X.C1333820khl;
import X.C1670260tSP;
import X.C1670270tSQ;
import X.C20168413p1;
import X.C21621719cq;
import X.InterfaceC1666790tMo;
import X.InterfaceC1670280tSR;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.feed.adapter.FeedImageViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler;
import com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout;
import kotlin.jvm.functions.Function0;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class AObjectS512S0100000_33 implements Function0 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            default:
                return null;
        }
    }

    public static final Object invoke$10(AObjectS512S0100000_33 aObjectS512S0100000_33) {
        ((IBaseListFragmentPanel) aObjectS512S0100000_33.l0).hideInitBgImg();
        return null;
    }

    public static final Object invoke$11(AObjectS512S0100000_33 aObjectS512S0100000_33) {
        ((FeedItemFragmentVM) aObjectS512S0100000_33.l0).f10066m.setValue("pausePlayAnimation");
        return null;
    }

    public static final Object invoke$12(AObjectS512S0100000_33 aObjectS512S0100000_33) {
        InterfaceC1666790tMo interfaceC1666790tMo = ((VideoItemParams) aObjectS512S0100000_33.l0).commonVideoDelegate;
        if (interfaceC1666790tMo != null) {
            interfaceC1666790tMo.onPlaying();
            return null;
        }
        return null;
    }

    public static final Object invoke$8(AObjectS512S0100000_33 aObjectS512S0100000_33) {
        IFamiliarRecommendTagHandler iFamiliarRecommendTagHandler;
        TagLayout tagLayout = (TagLayout) aObjectS512S0100000_33.l0;
        if (tagLayout != null && (iFamiliarRecommendTagHandler = tagLayout.f8670m) != null) {
            iFamiliarRecommendTagHandler.LJIIIZ();
            return null;
        }
        return null;
    }

    public static final Object invoke$9(AObjectS512S0100000_33 aObjectS512S0100000_33) {
        ((TagLayout) aObjectS512S0100000_33.l0).LIZIZ();
        C1333820khl.LIZ(null, "getPrivateModeChange_public");
        return null;
    }

    public static final Object invoke$5(AObjectS512S0100000_33 aObjectS512S0100000_33) {
        VideoViewHolder videoViewHolder = (VideoViewHolder) aObjectS512S0100000_33.l0;
        videoViewHolder.getClass();
        C1670260tSP c1670260tSP = C1670260tSP.LIZIZ;
        if (c1670260tSP.LIZIZ()) {
            c1670260tSP.LIZJ(videoViewHolder.getAweme(), videoViewHolder.LJIILJJIL());
        }
        return 0;
    }

    public static final Object invoke$6(AObjectS512S0100000_33 aObjectS512S0100000_33) {
        VideoViewHolder videoViewHolder = (VideoViewHolder) aObjectS512S0100000_33.l0;
        videoViewHolder.getClass();
        C1670260tSP c1670260tSP = C1670260tSP.LIZIZ;
        if (c1670260tSP.LIZIZ()) {
            c1670260tSP.LIZJ(videoViewHolder.getAweme(), videoViewHolder.LJIILJJIL());
            return null;
        }
        return null;
    }

    public static final Object invoke$7(AObjectS512S0100000_33 aObjectS512S0100000_33) {
        FeedImageViewHolder feedImageViewHolder = (FeedImageViewHolder) aObjectS512S0100000_33.l0;
        feedImageViewHolder.getClass();
        return Long.valueOf(System.currentTimeMillis() - feedImageViewHolder.U);
    }

    public static final Object invoke$2(AObjectS512S0100000_33 aObjectS512S0100000_33) {
        Aweme aweme;
        PenetrateTouchRelativeLayout penetrateTouchRelativeLayout;
        VideoViewHolder videoViewHolder = (VideoViewHolder) aObjectS512S0100000_33.l0;
        if (!videoViewHolder.LJJLIIIJL() && (aweme = videoViewHolder.mAweme) != null && AwemeRawAdExtensions.LIZIZ(aweme) != null && AwemeRawAdExtensions.LIZIZ(videoViewHolder.mAweme).isAdPoiControl() && (penetrateTouchRelativeLayout = videoViewHolder.x) != null) {
            TimonTransmit.android_view_View_postDelayed(penetrateTouchRelativeLayout, new ARunnableS369S0100000_33(videoViewHolder, 3), AwemeRawAdExtensions.LIZIZ(videoViewHolder.mAweme).getShowPoiMillisecond());
            return null;
        }
        return null;
    }

    public static final Object invoke$3(AObjectS512S0100000_33 aObjectS512S0100000_33) {
        VideoViewHolder videoViewHolder = (VideoViewHolder) aObjectS512S0100000_33.l0;
        videoViewHolder.getClass();
        if (!C21621719cq.LJJ(videoViewHolder) && !C21621719cq.LJIJJLI(videoViewHolder.getViewHolderType())) {
            C1670260tSP.LIZIZ.LJ(videoViewHolder.mAweme, videoViewHolder.LJIILJJIL(), videoViewHolder.H2.isFromCommentAtMsgVideo);
        }
        return 0;
    }

    public static final Object invoke$4(AObjectS512S0100000_33 aObjectS512S0100000_33) {
        VideoViewHolder videoViewHolder = (VideoViewHolder) aObjectS512S0100000_33.l0;
        videoViewHolder.getClass();
        if (!C21621719cq.LJJ(videoViewHolder) && !C21621719cq.LJIJJLI(videoViewHolder.getViewHolderType())) {
            C1670260tSP.LIZIZ.LJ(videoViewHolder.mAweme, videoViewHolder.LJIILJJIL(), videoViewHolder.H2.isFromCommentAtMsgVideo);
            return null;
        }
        return null;
    }

    public static final Object invoke$0(AObjectS512S0100000_33 aObjectS512S0100000_33) {
        final VideoViewHolder videoViewHolder = (VideoViewHolder) aObjectS512S0100000_33.l0;
        if (videoViewHolder.M.getActivity() != null) {
            ((C1670270tSQ) ViewModelProviders.of(videoViewHolder.M.getActivity()).get(C1670270tSQ.class)).Zk1(videoViewHolder.getAweme(), videoViewHolder.LJIILJJIL(), new InterfaceC1670280tSR() { // from class: X.0t0T
                @Override // X.InterfaceC1670280tSR
                public final void LIZ() {
                    ViewGroup viewGroup = videoViewHolder.B;
                    if (viewGroup != null) {
                        viewGroup.setTranslationX(-UIUtils.getScreenWidth(r0.I));
                    }
                }

                @Override // X.InterfaceC1670280tSR
                public final void LIZIZ() {
                    VideoViewHolder videoViewHolder2 = videoViewHolder;
                    if (C1670170tSG.LJIJI(videoViewHolder2.M, videoViewHolder2.getAweme())) {
                        VideoViewHolder videoViewHolder3 = videoViewHolder;
                        C1670170tSG.LJIILJJIL(videoViewHolder3.M, videoViewHolder3.getAweme(), Boolean.TRUE);
                        VideoViewHolder videoViewHolder4 = videoViewHolder;
                        C1670170tSG.LJIILL(true, videoViewHolder4.B, videoViewHolder4.I, videoViewHolder4.M, videoViewHolder4.H2, videoViewHolder4.H0);
                    }
                }
            });
            ((C20168413p1) ViewModelProviders.of(videoViewHolder.M.getActivity()).get(C20168413p1.class)).Yk1(videoViewHolder.getAweme(), new InterfaceC1670280tSR() { // from class: X.0t0V
                @Override // X.InterfaceC1670280tSR
                public final void LIZ() {
                    ViewGroup viewGroup = videoViewHolder.B;
                    if (viewGroup != null) {
                        viewGroup.setTranslationX(-UIUtils.getScreenWidth(r0.I));
                    }
                }

                @Override // X.InterfaceC1670280tSR
                public final void LIZIZ() {
                    VideoViewHolder videoViewHolder2 = videoViewHolder;
                    if (C1670170tSG.LJIJ(videoViewHolder2.M, videoViewHolder2.getAweme())) {
                        VideoViewHolder videoViewHolder3 = videoViewHolder;
                        C1670170tSG.LJIILL(true, videoViewHolder3.B, videoViewHolder3.I, videoViewHolder3.M, videoViewHolder3.H2, videoViewHolder3.H0);
                    }
                }
            });
        }
        return 0;
    }

    public static final Object invoke$1(AObjectS512S0100000_33 aObjectS512S0100000_33) {
        final VideoViewHolder videoViewHolder = (VideoViewHolder) aObjectS512S0100000_33.l0;
        if (videoViewHolder.M.getActivity() != null) {
            ((C1670270tSQ) ViewModelProviders.of(videoViewHolder.M.getActivity()).get(C1670270tSQ.class)).Zk1(videoViewHolder.getAweme(), videoViewHolder.LJIILJJIL(), new InterfaceC1670280tSR() { // from class: X.0t0U
                @Override // X.InterfaceC1670280tSR
                public final void LIZ() {
                    ViewGroup viewGroup = videoViewHolder.B;
                    if (viewGroup != null) {
                        viewGroup.setTranslationX(-UIUtils.getScreenWidth(r0.I));
                    }
                }

                @Override // X.InterfaceC1670280tSR
                public final void LIZIZ() {
                    VideoViewHolder videoViewHolder2 = videoViewHolder;
                    if (C1670170tSG.LJIJI(videoViewHolder2.M, videoViewHolder2.getAweme())) {
                        VideoViewHolder videoViewHolder3 = videoViewHolder;
                        C1670170tSG.LJIILJJIL(videoViewHolder3.M, videoViewHolder3.getAweme(), Boolean.TRUE);
                        VideoViewHolder videoViewHolder4 = videoViewHolder;
                        C1670170tSG.LJIILL(true, videoViewHolder4.B, videoViewHolder4.I, videoViewHolder4.M, videoViewHolder4.H2, videoViewHolder4.H0);
                    }
                }
            });
            ((C20168413p1) ViewModelProviders.of(videoViewHolder.M.getActivity()).get(C20168413p1.class)).Yk1(videoViewHolder.getAweme(), new InterfaceC1670280tSR() { // from class: X.0t0W
                @Override // X.InterfaceC1670280tSR
                public final void LIZ() {
                    ViewGroup viewGroup = videoViewHolder.B;
                    if (viewGroup != null) {
                        viewGroup.setTranslationX(-UIUtils.getScreenWidth(r0.I));
                    }
                }

                @Override // X.InterfaceC1670280tSR
                public final void LIZIZ() {
                    VideoViewHolder videoViewHolder2 = videoViewHolder;
                    if (C1670170tSG.LJIJ(videoViewHolder2.M, videoViewHolder2.getAweme())) {
                        VideoViewHolder videoViewHolder3 = videoViewHolder;
                        C1670170tSG.LJIILL(true, videoViewHolder3.B, videoViewHolder3.I, videoViewHolder3.M, videoViewHolder3.H2, videoViewHolder3.H0);
                    }
                }
            });
            return null;
        }
        return null;
    }

    public AObjectS512S0100000_33(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
