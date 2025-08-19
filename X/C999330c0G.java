package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.NearbySkyLightEnterManager;
import com.ss.android.ugc.aweme.container.full.NearbyFullScreenFragmentPanel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyChannelGuideStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.SkylightCapsule;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "全屏天窗动画功能已下线，待删除相关代码")
/* renamed from: X.0c0G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999330c0G {
    public static NearbyChannelGuideStruct LIZIZ;
    public static SkylightCapsule LIZJ;
    public static Aweme LIZLLL;
    public static Aweme LJ;
    public static boolean LJI;
    public static boolean LJII;
    public static boolean LJIIIIZZ;
    public static boolean LJIIIZ;
    public static WeakReference<NearbySkyLightEnterManager> LJIIJ;
    public static final C999330c0G LIZ = new C999330c0G();
    public static final C1397490mMS LJFF = new FeedPlayContextObserver() { // from class: X.0mMS
        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
        public final long getFeedPlayerContextFlags() {
            return FeedPlayContextObserver.C0;
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void LI(FeedPausePlayParam feedPausePlayParam) {
            FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
            FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Na(FeedResumePlayParam feedResumePlayParam) {
            FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void eN(FeedPlayingParam feedPlayingParam) {
            FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
            FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
            FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
            FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void wm(FeedResumeParam feedResumeParam) {
            FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void yF(boolean z) {
            FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void I1(FeedTryPreRenderParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void In(FeedPlayReadyParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Ks(FeedSeekStartParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void OG(FeedPlayReadyParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void PJ(FeedSeekEndParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void SL(FeedSubtitleInfoParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void a4(FeedPlayStopParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void yD(FeedResumePlayParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Pz(FeedPlayProgressParam param) {
            MutableLiveData<Integer> mutableLiveData;
            NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel;
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
            Aweme selectedAweme = param.getListFragmentPanel().getSelectedAweme();
            C999330c0G.LIZ.getClass();
            if (!C999330c0G.LIZJ(selectedAweme)) {
                return;
            }
            IBaseListFragmentPanel listFragmentPanel = param.getListFragmentPanel();
            C999310c0E c999310c0E = null;
            if ((listFragmentPanel instanceof NearbyFullScreenFragmentPanel) && (nearbyFullScreenFragmentPanel = (NearbyFullScreenFragmentPanel) listFragmentPanel) != null) {
                c999310c0E = nearbyFullScreenFragmentPanel.l4;
            }
            long jLJFF = (long) ((param.LJFF() / 100) * param.LIZLLL());
            if (c999310c0E != null && (mutableLiveData = c999310c0E.p1) != null && jLJFF > 1200) {
                mutableLiveData.setValue(1);
                C999330c0G.LIZLLL = selectedAweme;
            }
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
            Intrinsics.checkNotNullParameter(param, "param");
        }
    };

    public static boolean LIZ() {
        String outerShowReq;
        if (LJII) {
            SkylightCapsule skylightCapsule = LIZJ;
            String customText = null;
            if (skylightCapsule != null) {
                outerShowReq = skylightCapsule.getOuterShowReq();
            } else {
                outerShowReq = null;
            }
            if (StringUtilKt.isNotNullOrEmpty(outerShowReq)) {
                SkylightCapsule skylightCapsule2 = LIZJ;
                if (skylightCapsule2 != null) {
                    customText = skylightCapsule2.getCustomText();
                }
                if (StringUtilKt.isNotNullOrEmpty(customText)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme) {
        NearbyChannelGuideStruct nearbyChannelGuideStruct;
        NearbyChannelGuideStruct nearbyChannelGuideStruct2;
        SkylightCapsule skylightCapsule;
        String customText;
        NearbyChannelGuideStruct nearbyChannelGuideStruct3;
        SkylightCapsule skylightCapsule2;
        NearbyChannelGuideStruct nearbyChannelGuideStruct4 = null;
        if (aweme != null) {
            nearbyChannelGuideStruct4 = aweme.channelGuideStruct;
        }
        if (nearbyChannelGuideStruct4 == null || (nearbyChannelGuideStruct = aweme.channelGuideStruct) == null || nearbyChannelGuideStruct.getSkylightCapsule() == null || (nearbyChannelGuideStruct2 = aweme.channelGuideStruct) == null || (skylightCapsule = nearbyChannelGuideStruct2.getSkylightCapsule()) == null || (customText = skylightCapsule.getCustomText()) == null || customText.length() == 0 || (nearbyChannelGuideStruct3 = aweme.channelGuideStruct) == null || (skylightCapsule2 = nearbyChannelGuideStruct3.getSkylightCapsule()) == null || skylightCapsule2.getIcon() == null) {
            return false;
        }
        return LJII;
    }

    public static boolean LIZJ(Aweme aweme) {
        NearbyChannelGuideStruct nearbyChannelGuideStruct;
        NearbyChannelGuideStruct nearbyChannelGuideStruct2;
        SkylightCapsule skylightCapsule;
        String customText;
        NearbyChannelGuideStruct nearbyChannelGuideStruct3;
        SkylightCapsule skylightCapsule2;
        if (C994500bsT.LIZ() || !LJII || aweme == null || aweme.channelGuideStruct == null || (nearbyChannelGuideStruct = aweme.channelGuideStruct) == null || nearbyChannelGuideStruct.getSkylightCapsule() == null || (nearbyChannelGuideStruct2 = aweme.channelGuideStruct) == null || (skylightCapsule = nearbyChannelGuideStruct2.getSkylightCapsule()) == null || (customText = skylightCapsule.getCustomText()) == null || customText.length() == 0 || (nearbyChannelGuideStruct3 = aweme.channelGuideStruct) == null || (skylightCapsule2 = nearbyChannelGuideStruct3.getSkylightCapsule()) == null || skylightCapsule2.getIcon() == null || Intrinsics.areEqual(LIZLLL, aweme)) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(C999310c0E c999310c0E) {
        Aweme currentAweme;
        NearbyChannelGuideStruct nearbyChannelGuideStruct;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        if (c999310c0E != null && (mutableLiveData = c999310c0E.p1) != null && (value = mutableLiveData.getValue()) != null && value.intValue() == 1) {
            mutableLiveData.setValue(2);
        }
        SkylightCapsule skylightCapsule = null;
        LIZLLL = null;
        if (c999310c0E != null) {
            currentAweme = c999310c0E.getCurrentAweme();
        } else {
            currentAweme = null;
        }
        LJ = currentAweme;
        if (LIZJ(currentAweme)) {
            Aweme aweme = LJ;
            if (aweme != null) {
                nearbyChannelGuideStruct = aweme.channelGuideStruct;
            } else {
                nearbyChannelGuideStruct = null;
            }
            LIZIZ = nearbyChannelGuideStruct;
            if (nearbyChannelGuideStruct != null) {
                skylightCapsule = nearbyChannelGuideStruct.getSkylightCapsule();
            }
            LIZJ = skylightCapsule;
        } else {
            LIZIZ = null;
            LIZJ = null;
            if (LJIIIIZZ) {
                LJIIIIZZ = false;
                EventBusWrapper.post(new C992970bq0(1));
            }
        }
        LJIIIZ = false;
    }
}
