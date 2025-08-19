package X;

import Y.AObserverS238S0100000_4;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.WaterMarkInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08ss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2299108ss extends C818150VwQ {
    public FrameLayout a;
    public SmartImageView b;
    public final C20279914Gs c = new C20279914Gs();
    public FeedItemFragmentVM d;

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        this.a = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p5p);
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p5o);
        T(this.videoItemParams);
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<String> qLiveData;
        QLiveData<Integer> doAdaptation;
        QLiveData<C2299208st> qLiveData2;
        super.observeVM(fragment);
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            Intrinsics.checkNotNull(videoItemParams);
            C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
            if (c1025120cfr != null) {
                if (this.d == null) {
                    this.d = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
                }
                FeedItemFragmentVM feedItemFragmentVM = this.d;
                if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.E5) != null) {
                    qLiveData2.observe(c1025120cfr, new AObserverS238S0100000_4(this, 74));
                }
                FeedItemFragmentVM feedItemFragmentVM2 = this.d;
                if (feedItemFragmentVM2 != null && (doAdaptation = feedItemFragmentVM2.getDoAdaptation()) != null) {
                    doAdaptation.observe(c1025120cfr, new AObserverS238S0100000_4(this, 75));
                }
                FeedItemFragmentVM feedItemFragmentVM3 = this.d;
                if (feedItemFragmentVM3 != null && (qLiveData = feedItemFragmentVM3.k) != null) {
                    qLiveData.observe(c1025120cfr, new AObserverS238S0100000_4(this, 76));
                }
            }
        }
    }

    public final void T(VideoItemParams videoItemParams) {
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct2;
        EpisodeInfoStructNew episodeInfoStructNew2;
        WaterMarkInfo waterMarkInfo;
        UrlModel urlModel;
        int width;
        int height;
        boolean z;
        LVideoBriefStruct lVideoBriefStruct3;
        EpisodeInfoStructNew episodeInfoStructNew3;
        WaterMarkInfo waterMarkInfo2;
        LVideoBriefStruct lVideoBriefStruct4;
        EpisodeInfoStructNew episodeInfoStructNew4;
        WaterMarkInfo waterMarkInfo3;
        LVideoBriefStruct lVideoBriefStruct5;
        EpisodeInfoStructNew episodeInfoStructNew5;
        WaterMarkInfo waterMarkInfo4;
        if (videoItemParams == null) {
            return;
        }
        C20279914Gs c20279914Gs = videoItemParams.mFeedAllScreenHelper;
        if (c20279914Gs == null) {
            c20279914Gs = this.c;
        }
        c20279914Gs.LJIJJLI(getQContext().context(), videoItemParams.getAweme(), this.a, VideoViewHolder.LJJJZ(videoItemParams), VideoViewHolder.LJJLIIIIJ(videoItemParams), videoItemParams.getEventType());
        if (videoItemParams.getAweme() != null) {
            Aweme aweme2 = videoItemParams.getAweme();
            ViewGroup.LayoutParams layoutParams = null;
            if (aweme2 != null && (lVideoBriefStruct = aweme2.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && episodeInfoStructNew.waterMark != null && (aweme = videoItemParams.getAweme()) != null && (lVideoBriefStruct2 = aweme.lvideoBrief) != null && (episodeInfoStructNew2 = lVideoBriefStruct2.episodeInfo) != null && (waterMarkInfo = episodeInfoStructNew2.waterMark) != null && waterMarkInfo.icon != null) {
                Aweme aweme3 = videoItemParams.getAweme();
                if (aweme3 != null && (lVideoBriefStruct5 = aweme3.lvideoBrief) != null && (episodeInfoStructNew5 = lVideoBriefStruct5.episodeInfo) != null && (waterMarkInfo4 = episodeInfoStructNew5.waterMark) != null) {
                    urlModel = waterMarkInfo4.icon;
                } else {
                    urlModel = null;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                lightenImageRequestBuilderLoad.into(this.b);
                lightenImageRequestBuilderLoad.display();
                FrameLayout frameLayout = this.a;
                if (frameLayout != null) {
                    width = frameLayout.getWidth();
                } else {
                    width = 0;
                }
                FrameLayout frameLayout2 = this.a;
                if (frameLayout2 != null) {
                    height = frameLayout2.getHeight();
                } else {
                    height = 0;
                }
                SmartImageView smartImageView = this.b;
                if (smartImageView != null) {
                    layoutParams = smartImageView.getLayoutParams();
                }
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                float f = width;
                float f2 = 1920;
                layoutParams2.width = (int) ((230.0f * f) / f2);
                float f3 = height;
                float f4 = 1080;
                layoutParams2.height = (int) ((48.0f * f3) / f4);
                if (width < height) {
                    layoutParams2.width = DimensUtilKt.LIZIZ(68);
                    layoutParams2.height = DimensUtilKt.LIZIZ(24);
                }
                Aweme aweme4 = videoItemParams.getAweme();
                if (aweme4 != null && (lVideoBriefStruct4 = aweme4.lvideoBrief) != null && (episodeInfoStructNew4 = lVideoBriefStruct4.episodeInfo) != null && (waterMarkInfo3 = episodeInfoStructNew4.waterMark) != null && waterMarkInfo3.position == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    layoutParams2.gravity = 8388659;
                    layoutParams2.topMargin = (int) ((f3 * 92.0f) / f4);
                    layoutParams2.leftMargin = (int) ((f * 100.0f) / f2);
                    if (width < height) {
                        layoutParams2.topMargin = (int) (height * 0.11d);
                        layoutParams2.leftMargin = DimensUtilKt.LIZIZ(36);
                    }
                } else {
                    Aweme aweme5 = videoItemParams.getAweme();
                    if (aweme5 != null && (lVideoBriefStruct3 = aweme5.lvideoBrief) != null && (episodeInfoStructNew3 = lVideoBriefStruct3.episodeInfo) != null && (waterMarkInfo2 = episodeInfoStructNew3.waterMark) != null && waterMarkInfo2.position == 2) {
                        layoutParams2.gravity = 8388661;
                        layoutParams2.topMargin = (int) ((f3 * 92.0f) / f4);
                        layoutParams2.rightMargin = (int) ((f * 100.0f) / f2);
                        if (width < height) {
                            layoutParams2.topMargin = (int) (height * 0.11d);
                            layoutParams2.rightMargin = DimensUtilKt.LIZIZ(36);
                        }
                    }
                }
                SmartImageView smartImageView2 = this.b;
                if (smartImageView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams2);
                }
                SmartImageView smartImageView3 = this.b;
                if (smartImageView3 != null) {
                    smartImageView3.setVisibility(0);
                    return;
                }
                return;
            }
            SmartImageView smartImageView4 = this.b;
            if (smartImageView4 == null) {
                return;
            }
            smartImageView4.setVisibility(8);
        }
    }
}
