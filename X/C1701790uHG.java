package X;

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
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.ugc.aweme.RelatedVideoStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uHG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701790uHG {
    public final VideoItemParams LIZ;
    public final RelatedVideoStruct LIZIZ;
    public final C1701750uHC LIZJ;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0uHC] */
    public C1701790uHG(VideoItemParams videoItemParams) {
        RelatedVideoStruct relatedVideoStruct;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.LIZ = videoItemParams;
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null) {
            relatedVideoStruct = aweme.relatedVideo;
        } else {
            relatedVideoStruct = null;
        }
        this.LIZIZ = relatedVideoStruct;
        this.LIZJ = new FeedPlayContextObserver() { // from class: X.0uHC
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.D0;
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
            public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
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

            /* JADX WARN: Removed duplicated region for block: B:48:0x00d7  */
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void VC(com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam r10, java.lang.String r11) {
                /*
                    r9 = this;
                    java.lang.String r0 = "param"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(r9, r10, r11)
                    X.0uHG r0 = r9.a
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.LIZ
                    r8 = 0
                    if (r0 == 0) goto L20
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
                    if (r0 == 0) goto L20
                    java.lang.String r0 = r0.getAid()
                L19:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
                    if (r0 != 0) goto L22
                    return
                L20:
                    r0 = r8
                    goto L19
                L22:
                    X.0uHG r0 = r9.a
                    long r3 = r10.LJ()
                    r0.getClass()
                    com.ss.android.ugc.aweme.IRelatedVideoService$Companion r5 = com.ss.android.ugc.aweme.IRelatedVideoService.Companion
                    com.ss.android.ugc.aweme.IRelatedVideoService r0 = r5.get()
                    r0.LJJIJIL()
                    r0 = -1000(0xfffffffffffffc18, float:NaN)
                    long r1 = (long) r0
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    r4 = 1
                    r7 = 0
                    if (r0 < 0) goto Lcd
                    X.0uHG r6 = r9.a
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.LIZ
                    if (r0 == 0) goto Lb8
                    com.ss.android.ugc.aweme.feed.model.Aweme r3 = r0.getAweme()
                    if (r3 == 0) goto Lb8
                    com.ss.ugc.aweme.RelatedVideoStruct r0 = r6.LIZIZ
                    if (r0 == 0) goto Lb8
                    java.lang.String r1 = r0.awemeId
                    if (r1 == 0) goto Lb8
                    com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r0 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAwemeById(r1)
                    if (r0 != 0) goto Lb8
                    com.ss.android.ugc.aweme.IRelatedVideoService r2 = r5.get()
                    com.ss.ugc.aweme.RelatedVideoStruct r0 = r6.LIZIZ
                    if (r0 == 0) goto L69
                    int r0 = r0.type
                    java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
                L69:
                    java.lang.String r1 = ""
                    if (r8 == 0) goto Ld7
                    int r0 = r8.intValue()
                    if (r0 != 0) goto Lce
                    java.lang.String r5 = "medium_video"
                L75:
                    java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
                    r4.<init>()
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.LIZ
                    if (r0 == 0) goto L85
                    java.lang.String r0 = r0.getEventType()
                    if (r0 == 0) goto L85
                    r1 = r0
                L85:
                    java.lang.String r0 = "related_item_entrance_source"
                    r4.put(r0, r1)
                    java.lang.String r1 = "related_item_jump_count"
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
                    r4.put(r1, r0)
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    java.lang.String r0 = "related_item_jump_gid_list"
                    r4.put(r0, r1)
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    java.lang.String r0 = "is_related_item_jump_gid_aweme"
                    r4.put(r0, r1)
                    java.lang.String r1 = "biz_entrance"
                    java.lang.String r0 = "bar"
                    r4.put(r1, r0)
                    java.lang.String r1 = "column"
                    java.lang.String r0 = "1"
                    r4.put(r1, r0)
                    r2.LJIIZILJ(r3, r5, r4)
                Lb8:
                    X.0uHG r2 = r9.a
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r2.LIZ
                    if (r0 == 0) goto Lcd
                    X.0tB6 r0 = r0.mFeedContext
                    if (r0 == 0) goto Lcd
                    com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext r1 = r0.feedPlayerContext()
                    if (r1 == 0) goto Lcd
                    X.0uHC r0 = r2.LIZJ
                    r1.removeObserverForever(r0)
                Lcd:
                    return
                Lce:
                    int r0 = r8.intValue()
                    if (r0 != r4) goto Ld7
                    java.lang.String r5 = "long_video"
                    goto L75
                Ld7:
                    r5 = r1
                    goto L75
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1701750uHC.VC(com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam, java.lang.String):void");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
    }
}
