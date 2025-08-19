package X;

import android.app.Activity;
import android.graphics.Typeface;
import android.view.ViewTreeObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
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
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideoConfig;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m7F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1388060m7F extends QPresenter {
    public C736340Snl a;
    public InterfaceC1659530tB6 b;
    public FeedPlayerContext c;
    public LocalThemeVideoMemoryAweme d;
    public C727540SYz e;
    public final C1397060mLl f = new FeedPlayContextObserver() { // from class: X.0mLl
        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
        public final long getFeedPlayerContextFlags() {
            return FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.E0 | FeedPlayContextObserver.z0 | FeedPlayContextObserver.C0;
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
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void LLLJ(FeedPlayReadyParam param) {
            String uriString;
            MemoriesThemeVideoServerInfo serverInfo;
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onRenderReady(this, param);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[MemoriesSticker] feed play listener curStage: onRenderReady mAweme:");
            LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme = this.a.d;
            String title = null;
            if (localThemeVideoMemoryAweme != null) {
                uriString = localThemeVideoMemoryAweme.getUriString();
            } else {
                uriString = null;
            }
            sb.append(uriString);
            sb.append(" title:");
            LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme2 = this.a.d;
            if (localThemeVideoMemoryAweme2 != null && (serverInfo = localThemeVideoMemoryAweme2.getServerInfo()) != null) {
                title = serverInfo.getTitle();
            }
            sb.append(title);
            C1387700m6f.LIZJ(StringBuilderCache.release(sb));
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void qe(FeedPlayPrepareParam param) {
            String uriString;
            MemoriesThemeVideoServerInfo serverInfo;
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, param);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[MemoriesSticker] feed play listener curStage: onPlayPrepare mAweme:");
            LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme = this.a.d;
            String title = null;
            if (localThemeVideoMemoryAweme != null) {
                uriString = localThemeVideoMemoryAweme.getUriString();
            } else {
                uriString = null;
            }
            sb.append(uriString);
            sb.append(" title:");
            LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme2 = this.a.d;
            if (localThemeVideoMemoryAweme2 != null && (serverInfo = localThemeVideoMemoryAweme2.getServerInfo()) != null) {
                title = serverInfo.getTitle();
            }
            sb.append(title);
            C1387700m6f.LIZJ(StringBuilderCache.release(sb));
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void j9(FeedFirstFrameParam param) {
            String uriString;
            String title;
            Aweme aweme;
            List<BaseSticker> listLJLLI;
            Aweme aweme2;
            String title2;
            MemoriesThemeVideoServerInfo serverInfo;
            LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme;
            MemoriesThemeVideoServerInfo serverInfo2;
            IFeedViewHolder currentViewHolderP;
            IFeedViewHolder currentViewHolderP2;
            MemoriesThemeVideoServerInfo serverInfo3;
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[MemoriesSticker] feed play listener curStage: onRenderFirstFrame mAweme:");
            LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme2 = this.a.d;
            Integer numValueOf = null;
            title = null;
            String title3 = null;
            numValueOf = null;
            if (localThemeVideoMemoryAweme2 != null) {
                uriString = localThemeVideoMemoryAweme2.getUriString();
            } else {
                uriString = null;
            }
            sb.append(uriString);
            sb.append(" title:");
            LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme3 = this.a.d;
            if (localThemeVideoMemoryAweme3 != null && (serverInfo3 = localThemeVideoMemoryAweme3.getServerInfo()) != null) {
                title = serverInfo3.getTitle();
            } else {
                title = null;
            }
            sb.append(title);
            C1387700m6f.LIZJ(StringBuilderCache.release(sb));
            C1388060m7F c1388060m7F = this.a;
            InterfaceC1659530tB6 interfaceC1659530tB6 = c1388060m7F.b;
            if (interfaceC1659530tB6 != null && (currentViewHolderP2 = interfaceC1659530tB6.getCurrentViewHolderP()) != null) {
                aweme = currentViewHolderP2.getAweme();
            } else {
                aweme = null;
            }
            if (!Intrinsics.areEqual(aweme, c1388060m7F.d)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[MemoriesSticker] onRenderFirstFrame curAweme title:");
                InterfaceC1659530tB6 interfaceC1659530tB62 = c1388060m7F.b;
                if (interfaceC1659530tB62 != null && (currentViewHolderP = interfaceC1659530tB62.getCurrentViewHolderP()) != null) {
                    aweme2 = currentViewHolderP.getAweme();
                } else {
                    aweme2 = null;
                }
                if ((aweme2 instanceof LocalThemeVideoMemoryAweme) && (localThemeVideoMemoryAweme = (LocalThemeVideoMemoryAweme) aweme2) != null && (serverInfo2 = localThemeVideoMemoryAweme.getServerInfo()) != null) {
                    title2 = serverInfo2.getTitle();
                } else {
                    title2 = null;
                }
                sb2.append(title2);
                sb2.append(" mAweme title:");
                LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme4 = c1388060m7F.d;
                if (localThemeVideoMemoryAweme4 != null && (serverInfo = localThemeVideoMemoryAweme4.getServerInfo()) != null) {
                    title3 = serverInfo.getTitle();
                }
                sb2.append(title3);
                C1387700m6f.LIZJ(StringBuilderCache.release(sb2));
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[MemoriesSticker] onRenderFirstFrame start create sticker. curSticker size :");
            C736340Snl c736340Snl = c1388060m7F.a;
            if (c736340Snl != null && (listLJLLI = c736340Snl.LJLLI()) != null) {
                numValueOf = Integer.valueOf(((ArrayList) listLJLLI).size());
            }
            sb3.append(numValueOf);
            C1387700m6f.LIZJ(StringBuilderCache.release(sb3));
            LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme5 = c1388060m7F.d;
            C736340Snl c736340Snl2 = c1388060m7F.a;
            if (localThemeVideoMemoryAweme5 == null || c736340Snl2 == null) {
                return;
            }
            String title4 = localThemeVideoMemoryAweme5.getServerInfo().getTitle();
            String subTitle = localThemeVideoMemoryAweme5.getServerInfo().getSubTitle();
            if (title4 == null || title4.length() == 0 || subTitle == null || subTitle.length() == 0) {
                return;
            }
            TextStickerModel textStickerModel = new TextStickerModel(null, 0.0f, 0.0f, false, -1.0f, true, 0.0f, 1.0f, 0, 0, 0, 0, 1, -1, false, 2, new ArrayList(), 28.0f, null, 4.0f, false, -1, "", 0, null, null, null, null, new ArrayList(), null, false, -1, false, true, false, 1.0f, null, 0, 0, true, true, true, null, "", 0L, 0, false, 0.5f, 0.5f, null, false, -1);
            textStickerModel.setTextList(CollectionsKt__CollectionsJVMKt.listOf(title4));
            textStickerModel.setTextColor(-1);
            Typeface DEFAULT_BOLD = Typeface.DEFAULT_BOLD;
            Intrinsics.checkNotNullExpressionValue(DEFAULT_BOLD, "DEFAULT_BOLD");
            textStickerModel.setTypeface(DEFAULT_BOLD);
            textStickerModel.setFontType("default");
            textStickerModel.setNormalizedCenterY(PastMemoryThemeVideoConfig.LIZ().LJIILJJIL());
            textStickerModel.setCenterY(C734770SlE.LIZLLL(PastMemoryThemeVideoConfig.LIZ().LJIILJJIL(), c736340Snl2.LIZ));
            textStickerModel.setFontSize(PastMemoryThemeVideoConfig.LIZ().LJIILIIL());
            textStickerModel.setEndTime(PastMemoryThemeVideoConfig.LIZ().LJIIL());
            textStickerModel.setUiEndTime(PastMemoryThemeVideoConfig.LIZ().LJIIL());
            c736340Snl2.LJIJ(new TextStickerV2(c1388060m7F.getQContext().context(), 2, new C0SFP(C1388060m7F.T(textStickerModel), textStickerModel), null, c736340Snl2.LIZLLL, 56));
            TextStickerModel textStickerModel2 = new TextStickerModel(null, 0.0f, 0.0f, false, -1.0f, true, 0.0f, 1.0f, 0, 0, 0, 0, 1, -1, false, 2, new ArrayList(), 28.0f, null, 4.0f, false, -1, "", 0, null, null, null, null, new ArrayList(), null, false, -1, false, true, false, 1.0f, null, 0, 0, true, true, true, null, "", 0L, 0, false, 0.5f, 0.5f, null, false, -1);
            textStickerModel2.setTextList(CollectionsKt__CollectionsJVMKt.listOf(subTitle));
            textStickerModel2.setTextColor(-1);
            Typeface DEFAULT_BOLD2 = Typeface.DEFAULT_BOLD;
            Intrinsics.checkNotNullExpressionValue(DEFAULT_BOLD2, "DEFAULT_BOLD");
            textStickerModel2.setTypeface(DEFAULT_BOLD2);
            textStickerModel2.setFontType("default");
            textStickerModel2.setCenterY(C734770SlE.LIZLLL(PastMemoryThemeVideoConfig.LIZ().LJIIJJI(), c736340Snl2.LIZ));
            textStickerModel2.setNormalizedCenterY(PastMemoryThemeVideoConfig.LIZ().LJIIJJI());
            textStickerModel2.setFontSize(PastMemoryThemeVideoConfig.LIZ().LJIIJ());
            textStickerModel2.setEndTime(PastMemoryThemeVideoConfig.LIZ().LJIIIZ());
            textStickerModel2.setUiEndTime(PastMemoryThemeVideoConfig.LIZ().LJIIIZ());
            c736340Snl2.LJIJ(new TextStickerV2(c1388060m7F.getQContext().context(), 2, new C0SFP(C1388060m7F.T(textStickerModel2), textStickerModel2), null, c736340Snl2.LIZLLL, 56));
            C727540SYz c727540SYz = c1388060m7F.e;
            if (c727540SYz == null) {
                return;
            }
            c727540SYz.LIZIZ.post(c727540SYz.LIZJ);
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

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        String uriString;
        MemoriesThemeVideoServerInfo serverInfo;
        super.onUnBind();
        C736340Snl c736340Snl = this.a;
        if (c736340Snl != null) {
            c736340Snl.LJJJJZ();
            StickerContainer stickerContainer = c736340Snl.LIZ;
            if (stickerContainer != null) {
                stickerContainer.LIZLLL();
                C736350Snm.LIZ.getClass();
                C736350Snm.LJIIZILJ(stickerContainer);
            }
            c736340Snl.destroy();
        }
        FeedPlayerContext feedPlayerContext = this.c;
        if (feedPlayerContext != null) {
            feedPlayerContext.removeObserverForever(this.f);
        }
        String title = null;
        this.c = null;
        this.b = null;
        C727540SYz c727540SYz = this.e;
        if (c727540SYz != null) {
            QmiHandler.removeCallbacks2(c727540SYz.LIZIZ, c727540SYz.LIZJ);
        }
        this.e = null;
        this.d = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MemoriesSticker] onUnBind mAweme:");
        LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme = this.d;
        if (localThemeVideoMemoryAweme != null) {
            uriString = localThemeVideoMemoryAweme.getUriString();
        } else {
            uriString = null;
        }
        sb.append(uriString);
        sb.append(" title:");
        LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme2 = this.d;
        if (localThemeVideoMemoryAweme2 != null && (serverInfo = localThemeVideoMemoryAweme2.getServerInfo()) != null) {
            title = serverInfo.getTitle();
        }
        sb.append(title);
        C1387700m6f.LIZJ(StringBuilderCache.release(sb));
    }

    public static C733290Siq T(TextStickerModel textStickerModel) {
        float scale;
        float scale2;
        float normalizedCenterX = textStickerModel.getNormalizedCenterX();
        float normalizedCenterY = textStickerModel.getNormalizedCenterY();
        float scale3 = textStickerModel.getScale();
        float rotation = textStickerModel.getRotation();
        int startTime = textStickerModel.getStartTime();
        int endTime = textStickerModel.getEndTime();
        int uiStartTime = textStickerModel.getUiStartTime();
        int uiEndTime = textStickerModel.getUiEndTime();
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        boolean z = !textStickerModel.isDisallowEdit();
        boolean z2 = !textStickerModel.isDisallowAllInteraction();
        boolean deletable = textStickerModel.getDeletable();
        if (!textStickerModel.getEnableScale()) {
            scale = textStickerModel.getScale();
        } else {
            scale = 0.0f;
        }
        if (!textStickerModel.getEnableScale()) {
            scale2 = textStickerModel.getScale();
        } else {
            scale2 = 0.0f;
        }
        return new C733290Siq(normalizedCenterX, normalizedCenterY, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, rotation, scale3, scale, scale2, 0.0f, 0, startTime, endTime, uiStartTime, uiEndTime, 6, 0, z2, false, z, deletable, false, false, false, false, false, textStickerModel.getEnableRotate(), textStickerModel.getEnablePan(), textStickerModel.getEnablePan(), null, listEmptyList, textStickerModel.getEnableScale(), 0L, false, false, false, false, 0, -1886119812, 2040);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        String uriString;
        String title;
        final StickerContainer stickerContainer;
        String title2;
        Integer numValueOf;
        VideoItemParams videoItemParams;
        List<BaseSticker> listLJLLI;
        MemoriesThemeVideoServerInfo serverInfo;
        MemoriesThemeVideoServerInfo serverInfo2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MemoriesSticker] onBind mAweme:");
        LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme = this.d;
        List list = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        Object[] objArr9 = 0;
        Object[] objArr10 = 0;
        if (localThemeVideoMemoryAweme != null) {
            uriString = localThemeVideoMemoryAweme.getUriString();
        } else {
            uriString = null;
        }
        sb.append(uriString);
        sb.append(" title:");
        LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme2 = this.d;
        if (localThemeVideoMemoryAweme2 != null && (serverInfo2 = localThemeVideoMemoryAweme2.getServerInfo()) != null) {
            title = serverInfo2.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        C1387700m6f.LIZJ(StringBuilderCache.release(sb));
        if (!hasBind() && (stickerContainer = (StickerContainer) getQuery().find(R.id.ro7).viewNullable()) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[MemoriesSticker] onFirstBind title:");
            LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme3 = this.d;
            if (localThemeVideoMemoryAweme3 != null && (serverInfo = localThemeVideoMemoryAweme3.getServerInfo()) != null) {
                title2 = serverInfo.getTitle();
            } else {
                title2 = null;
            }
            sb2.append(title2);
            sb2.append(" all stickers:");
            C736340Snl c736340Snl = this.a;
            if (c736340Snl != null && (listLJLLI = c736340Snl.LJLLI()) != null) {
                numValueOf = Integer.valueOf(((ArrayList) listLJLLI).size());
            } else {
                numValueOf = null;
            }
            sb2.append(numValueOf);
            C1387700m6f.LIZJ(StringBuilderCache.release(sb2));
            C736340Snl c736340Snl2 = this.a;
            if (c736340Snl2 != null) {
                c736340Snl2.LJJJJZ();
            }
            stickerContainer.LIZLLL();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(stickerContainer.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Sfx
                public int a;

                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    int i;
                    if ((stickerContainer.getWidth() == 0 || stickerContainer.getHeight() == 0) && (i = this.a) < 3) {
                        this.a = i + 1;
                        return;
                    }
                    C736350Snm c736350Snm = C736350Snm.LIZ;
                    c736350Snm.getClass();
                    C736350Snm.LIZIZ(null);
                    StickerContainer stickerContainer2 = stickerContainer;
                    C732670Shq c732670Shq = new C732670Shq(3, (Function1) null);
                    c736350Snm.getClass();
                    C736350Snm.LJIILL(stickerContainer2, c732670Shq);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(stickerContainer.getViewTreeObserver(), this);
                }
            });
            C736340Snl c736340Snl3 = new C736340Snl(stickerContainer, 30);
            boolean z = false;
            c736340Snl3.LJJIJIIJIL(new C736370Sno(list, objArr10 == true ? 1 : 0, objArr9 == true ? 1 : 0, stickerContainer, z, new ALambdaS860S0100000_29(this, 541), objArr8 == true ? 1 : 0, objArr7 == true ? 1 : 0, objArr6 == true ? 1 : 0, objArr5 == true ? 1 : 0, objArr4 == true ? 1 : 0, objArr3 == true ? 1 : 0, z, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, 524215), null);
            this.a = c736340Snl3;
            if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
                Aweme aweme = videoItemParams.getAweme();
                if (aweme instanceof LocalThemeVideoMemoryAweme) {
                    LifecycleOwner fragmentP = videoItemParams.mFeedContext.getFragmentP();
                    if (!(fragmentP instanceof LifecycleOwner) || fragmentP == null) {
                        Activity activityP = videoItemParams.mFeedContext.getActivityP();
                        if (!(activityP instanceof LifecycleOwner) || (fragmentP = (LifecycleOwner) activityP) == null) {
                            return;
                        }
                    }
                    videoItemParams.mFeedContext.feedPlayerContext().observerForever(this.f);
                    InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
                    this.b = interfaceC1659530tB6;
                    this.c = interfaceC1659530tB6.feedPlayerContext();
                    C727540SYz c727540SYz = new C727540SYz(fragmentP);
                    c727540SYz.LIZLLL = new C0SZ2() { // from class: X.0m7G
                        @Override // X.C0SZ2
                        public final void LIZ() {
                            C736340Snl c736340Snl4 = this.LIZ.a;
                            if (c736340Snl4 != null) {
                                c736340Snl4.LJIJI();
                            }
                        }
                    };
                    this.e = c727540SYz;
                    this.d = (LocalThemeVideoMemoryAweme) aweme;
                }
            }
        }
    }
}
