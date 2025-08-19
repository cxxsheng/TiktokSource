package com.bytedance.android.livesdk.ktvimpl.ksong.base.view;

import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.C0AEI;
import X.C0PV8;
import X.C0PVL;
import X.C0PVZ;
import X.C0PW4;
import X.C0PWA;
import X.C0PZ2;
import X.C0PZC;
import X.C0Q6X;
import X.C0XNL;
import X.C1621630sBy;
import X.C650400PWh;
import X.C651040PYt;
import X.C651070PYw;
import X.C652780PcH;
import X.C653970PeC;
import X.C656340Pi1;
import X.C668970Q5s;
import X.C909610ZfY;
import X.InterfaceC1429805bx;
import X.InterfaceC650270PVu;
import X.InterfaceC669630Q8g;
import X.InterfaceC904270ZSs;
import X.InterfaceC908010Zcy;
import X.InterfaceC908770ZeC;
import X.InterfaceC908870ZeM;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.midi.KtvComponentProgressView;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.sei.KtvSeiProcessor;
import com.bytedance.android.livesdk.ktvimpl.base.view.KtvAudienceLyricsDisplayView;
import com.bytedance.android.livesdk.ktvimpl.feed.KtvComponentFeedViewModel;
import com.bytedance.android.livesdk.ktvimpl.feed.KtvComponentMidiFeedViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.musicreportinfo.KtvComponentMusicReportInfoManager;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.midi.KtvComponentMidiView;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.singer.KtvComponentEmptyView;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.feed.data.FeedViewRoomInfoStore;
import com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView;
import com.bytedance.android.livesdkapi.model.NullableOrderInfo;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.InteractFeedActionCaller;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.livesdkapi.util.IInteractPlayView;
import com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class KtvComponentFeedView extends ConstraintLayout implements IKtvComponentFeedView, InterfaceC1429805bx, InterfaceC650270PVu {
    public boolean a;
    public boolean b;
    public boolean c;
    public final KtvComponentMusicReportInfoManager d;
    public final KtvComponentFeedViewModel e;
    public final LifecycleRegistry f;
    public final Lazy g;
    public IRoom h;
    public Disposable i;
    public final int j;
    public final int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6713m;
    public final C651040PYt n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f6714t;
    public ViewGroup u;
    public ViewGroup.LayoutParams v;
    public final BehaviorSubject<NullableOrderInfo> w;
    public KtvMusic x;

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void A0(String str, String str2) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LIZIZ() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIIIZ() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public final void LJIIJ(List<? extends ILinkPlayerInfoBridge> list) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public final void LJIIJJI() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIJI() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final Observable<InterfaceC908870ZeM> LJJIJIL() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJIJLIJ(String str) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJJ() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJLZIJ(HashMap<String, Boolean> talkStateMap) {
        Intrinsics.checkNotNullParameter(talkStateMap, "talkStateMap");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJLLLL(JSONObject jSONObject) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLIIJLIL(IMultiScenePreviewStatistics iMultiScenePreviewStatistics) {
    }

    @Override // X.InterfaceC650270PVu
    public final void LLJILLL(C0AEI midiSeiModel) {
        Intrinsics.checkNotNullParameter(midiSeiModel, "midiSeiModel");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLLLIIL(Room room) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLLLLLL(int i, int i2) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public HashMap<String, Object> getChatRoomEnterRoomExtraParam() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public Object getCurrentSeiParseResultData() {
        return null;
    }

    public String getFeedViewName() {
        return "KtvComponentFeedView";
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public InterfaceC908770ZeC getIKtvInteractFeedView() {
        return null;
    }

    public C0PZC getIMultiFeedView() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public InterfaceC904270ZSs getIPkFeedView() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public List<String> getImCacheTags() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public IKtvComponentFeedView getKtvComponentFeedView() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public HashMap<String, Object> getKtvEnterRoomExtraParam() {
        return null;
    }

    public ViewGroup getKtvVideoContainer() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public final void onKtvVideoStateChange(VideoStateSeiData videoSei) {
        Intrinsics.checkNotNullParameter(videoSei, "videoSei");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void onSeiUpdated(SeiAppData seiAppData) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void onViewHolderUnSelected() {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setLivePlayerClient(ILivePlayerClient iLivePlayerClient) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setLivePlayerContainerAbility(InterfaceC669630Q8g interfaceC669630Q8g) {
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setLivePlayerView(IRenderView iRenderView) {
    }

    @Override // com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView
    public boolean getKtvComponentLyricsViewShowStatus() {
        return this.l;
    }

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        return this.f;
    }

    public Observable<NullableOrderInfo> getOrderInfoObservable() {
        return this.w;
    }

    private final int getActiveAreaHeight() {
        return this.k - this.j;
    }

    @Override // com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView, com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public final void LJIIIIZZ() {
        this.e.b = null;
    }

    public FeedViewRoomInfoStore getFeedViewRoomInfoStore() {
        return IKtvComponentFeedView.DefaultImpls.getFeedViewRoomInfoStore(this);
    }

    @Override // com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView, com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public Object getKtvSeiModelObject() {
        return this.e.b;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public List<ILinkPlayerInfoBridge> getOnlineList() {
        return new ArrayList();
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public View getViewCompat() {
        return IInteractFeedView.DefaultImpls.LIZ(this);
    }

    private final KtvAudienceLyricsDisplayView getKtvLyricsView() {
        return (KtvAudienceLyricsDisplayView) this.s.getValue();
    }

    private final KtvComponentProgressView getKtvMultipleKtvProgressView() {
        return (KtvComponentProgressView) this.r.getValue();
    }

    private final View getLyricsEmptyView() {
        return (View) this.f6714t.getValue();
    }

    private final KtvComponentMidiView getMidiView() {
        return (KtvComponentMidiView) this.f6713m.getValue();
    }

    private final KtvComponentMidiFeedViewModel getMidiViewModel() {
        return (KtvComponentMidiFeedViewModel) this.g.getValue();
    }

    private final ViewGroup getMultipleAnchorKtvContainer() {
        return (ViewGroup) this.o.getValue();
    }

    private final HSImageView getMultipleKtvAnimationView() {
        return (HSImageView) this.q.getValue();
    }

    private final ImageView getSingingTextView() {
        return (ImageView) this.p.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView, com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public String getCurrentSingUserIdString() {
        String topUserIdString;
        MusicPanel musicPanelLIZIZ = this.e.c.LIZIZ().LIZIZ();
        if (musicPanelLIZIZ == null || (topUserIdString = musicPanelLIZIZ.getTopUserIdString()) == null) {
            return "";
        }
        return topUserIdString;
    }

    public final void Q1() {
        Integer num = this.e.i;
        if (num != null && num.intValue() == 0) {
            HSImageView multipleKtvAnimationView = getMultipleKtvAnimationView();
            if (multipleKtvAnimationView != null) {
                multipleKtvAnimationView.setVisibility(8);
            }
            HSImageView multipleKtvAnimationView2 = getMultipleKtvAnimationView();
            if (multipleKtvAnimationView2 != null) {
                multipleKtvAnimationView2.setController(null);
            }
        }
    }

    public final void T1() {
        if (this.d.LJI.getValue() instanceof C0PZ2) {
            ALogger.i("KtvComponentFeedView", "showLyricView ;; isShowingPrepareSongInfo");
            return;
        }
        if (!this.l) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invoke showLyricView ;; but showLyricsAndMidi=");
            sb.append(this.l);
            ALogger.i("KtvComponentFeedView", StringBuilderCache.release(sb));
            return;
        }
        KtvAudienceLyricsDisplayView ktvLyricsView = getKtvLyricsView();
        if (ktvLyricsView != null) {
            UtilityKotlinExtentionsKt.LJIL(ktvLyricsView);
        }
    }

    @Override // X.InterfaceC650270PVu
    public final void U() {
        KtvAudienceLyricsDisplayView ktvLyricsView;
        C652780PcH config;
        setVisibility(0);
        ViewGroup multipleAnchorKtvContainer = getMultipleAnchorKtvContainer();
        if (multipleAnchorKtvContainer != null) {
            multipleAnchorKtvContainer.setVisibility(0);
        }
        ImageView singingTextView = getSingingTextView();
        if (singingTextView != null) {
            singingTextView.setImageResource(R.drawable.__res_0x7f086dc5);
        }
        KtvAudienceLyricsDisplayView ktvLyricsView2 = getKtvLyricsView();
        if ((ktvLyricsView2 != null && (config = ktvLyricsView2.getConfig()) != null && config.LJIILJJIL == 4) || (ktvLyricsView = getKtvLyricsView()) == null) {
            return;
        }
        ktvLyricsView.LIZJ(AFLambdaS369S0000000_15.get$arr$(208));
    }

    public final void V1() {
        HSImageView multipleKtvAnimationView = getMultipleKtvAnimationView();
        if (multipleKtvAnimationView == null || multipleKtvAnimationView.getController() == null) {
            HSImageView multipleKtvAnimationView2 = getMultipleKtvAnimationView();
            if (multipleKtvAnimationView2 != null) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse((String) C668970Q5s.LLIIJLIL.getValue(null, C668970Q5s.LIZ[114])));
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                multipleKtvAnimationView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            }
            HSImageView multipleKtvAnimationView3 = getMultipleKtvAnimationView();
            if (multipleKtvAnimationView3 != null) {
                multipleKtvAnimationView3.setVisibility(0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        KtvSeiProcessor ktvSeiProcessor;
        super.onDetachedFromWindow();
        if (this.f.getCurrentState().ordinal() > Lifecycle.State.INITIALIZED.ordinal()) {
            this.f.markState(Lifecycle.State.DESTROYED);
        }
        this.d.LIZ();
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
        KtvComponentMidiFeedViewModel midiViewModel = getMidiViewModel();
        if (midiViewModel != null) {
            ScheduledFuture<?> scheduledFuture = midiViewModel.e;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
                midiViewModel.e = null;
            }
            midiViewModel.d = 0L;
            midiViewModel.n = 0L;
            Disposable disposable2 = midiViewModel.l;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            KtvComponentFeedViewModel ktvComponentFeedViewModel = midiViewModel.a;
            if (ktvComponentFeedViewModel != null && (ktvSeiProcessor = ktvComponentFeedViewModel.g) != null) {
                ktvSeiProcessor.LJI(midiViewModel);
            }
            midiViewModel.b = false;
        }
        KtvComponentMidiView midiView = getMidiView();
        if (midiView != null) {
            midiView.onDetach();
        }
    }

    @Override // com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView, com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void reset() {
        KtvSeiProcessor ktvSeiProcessor;
        KtvAudienceLyricsDisplayView ktvLyricsView = getKtvLyricsView();
        if (ktvLyricsView != null) {
            ktvLyricsView.LJI();
        }
        View lyricsEmptyView = getLyricsEmptyView();
        if (lyricsEmptyView != null) {
            lyricsEmptyView.setVisibility(8);
        }
        KtvComponentFeedViewModel ktvComponentFeedViewModel = this.e;
        KtvSeiProcessor ktvSeiProcessor2 = ktvComponentFeedViewModel.g;
        if (ktvSeiProcessor2 != null) {
            ktvSeiProcessor2.LJI(ktvComponentFeedViewModel);
        }
        ktvComponentFeedViewModel.d.LJIIIZ(C0PVL.LIZJ);
        KtvComponentMidiFeedViewModel midiViewModel = getMidiViewModel();
        ScheduledFuture<?> scheduledFuture = midiViewModel.e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            midiViewModel.e = null;
        }
        midiViewModel.d = 0L;
        midiViewModel.k.clear();
        Disposable disposable = midiViewModel.l;
        if (disposable != null) {
            disposable.dispose();
        }
        KtvComponentFeedViewModel ktvComponentFeedViewModel2 = midiViewModel.a;
        if (ktvComponentFeedViewModel2 != null && (ktvSeiProcessor = ktvComponentFeedViewModel2.g) != null) {
            ktvSeiProcessor.LJI(midiViewModel);
        }
        midiViewModel.b = false;
        KtvComponentProgressView ktvMultipleKtvProgressView = getKtvMultipleKtvProgressView();
        if (ktvMultipleKtvProgressView != null) {
            ktvMultipleKtvProgressView.setProgress(100.0f);
        }
        if (getParent() != null) {
            UtilityKotlinExtentionsKt.LJIJI(this);
            ViewGroup viewGroup = this.u;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        MutableLiveData<C0PW4> mutableLiveData;
        MutableLiveData<C656340Pi1> mutableLiveData2;
        MutableLiveData<List<C653970PeC>> mutableLiveData3;
        KtvComponentFeedViewModel ktvComponentFeedViewModel;
        KtvSeiProcessor ktvSeiProcessor;
        super.onAttachedToWindow();
        C650400PWh c650400PWh = this.d.LJFF;
        c650400PWh.LIZ = (KtvComponentEmptyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n2f);
        c650400PWh.LIZIZ = (KtvComponentEmptyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n3f);
        C651070PYw c651070PYw = new C651070PYw();
        ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q___res_0x7f0a7233);
        if (constraintLayout != null) {
            c651070PYw.LIZ(constraintLayout);
        }
        c650400PWh.LJ = c651070PYw;
        KtvComponentMusicReportInfoManager ktvComponentMusicReportInfoManager = this.d;
        ktvComponentMusicReportInfoManager.LJI.observeForever(ktvComponentMusicReportInfoManager.LJII);
        KtvAudienceLyricsDisplayView ktvLyricsView = getKtvLyricsView();
        if (ktvLyricsView != null) {
            ktvLyricsView.LIZ(new ALambdaS899S0100000_15(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        }
        KtvComponentMidiFeedViewModel midiViewModel = getMidiViewModel();
        if (midiViewModel != null && (ktvComponentFeedViewModel = midiViewModel.a) != null && (ktvSeiProcessor = ktvComponentFeedViewModel.g) != null) {
            ktvSeiProcessor.LIZJ(midiViewModel, 5.0f);
        }
        KtvComponentMidiFeedViewModel midiViewModel2 = getMidiViewModel();
        if (midiViewModel2 != null && (mutableLiveData3 = midiViewModel2.f) != null) {
            mutableLiveData3.observe(this, new AObjectS153S0100000_15(this, 134));
        }
        KtvComponentMidiFeedViewModel midiViewModel3 = getMidiViewModel();
        if (midiViewModel3 != null && (mutableLiveData2 = midiViewModel3.j) != null) {
            mutableLiveData2.observe(this, new AObjectS153S0100000_15(this, 135));
        }
        KtvComponentMidiFeedViewModel midiViewModel4 = getMidiViewModel();
        if (midiViewModel4 != null && (mutableLiveData = midiViewModel4.i) != null) {
            mutableLiveData.observe(this, new AObjectS153S0100000_15(this, 136));
        }
        KtvComponentMidiView midiView = getMidiView();
        if (midiView != null) {
            KtvComponentMidiFeedViewModel midiViewModel5 = getMidiViewModel();
            Intrinsics.checkNotNull(midiViewModel5);
            midiView.eb(midiViewModel5, null);
        }
        this.f.markState(Lifecycle.State.STARTED);
        this.e.e.observe(this, new AObjectS153S0100000_15(this, 137));
        C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs> value = this.e.e.getValue();
        if (value != null) {
            this.e.e.setValue(value);
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJLI(JSONObject jSONObject) {
        IKtvComponentFeedView.DefaultImpls.updateRadioTextSei(this, jSONObject);
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void L0(MessageHub hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJIJIIJI(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJIL(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJ(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJI(List<? extends IMessage> msgList) {
        Intrinsics.checkNotNullParameter(msgList, "msgList");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJL(Map<String, ? extends InterfaceC908010Zcy> map) {
        Intrinsics.checkNotNullParameter(map, "map");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJLL(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void e0(InteractFeedActionCaller caller) {
        Intrinsics.checkNotNullParameter(caller, "caller");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IKtvRoomFeedView
    public void setDataMergeCenter(Object dataMergeCenter) {
        Intrinsics.checkNotNullParameter(dataMergeCenter, "dataMergeCenter");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setInteractPlayView(IInteractPlayView interactPlayView) {
        Intrinsics.checkNotNullParameter(interactPlayView, "interactPlayView");
    }

    @Override // com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView, com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJIILJJIL(String str) {
        if (str == null) {
            return;
        }
        KtvComponentFeedViewModel ktvComponentFeedViewModel = this.e;
        ktvComponentFeedViewModel.getClass();
        KtvSeiProcessor ktvSeiProcessor = ktvComponentFeedViewModel.g;
        if (ktvSeiProcessor != null) {
            ktvSeiProcessor.LIZLLL(ktvComponentFeedViewModel, str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView
    public final void LJJII(ViewGroup.LayoutParams layoutParam) {
        Intrinsics.checkNotNullParameter(layoutParam, "layoutParam");
        this.v = layoutParam;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParam);
    }

    @Override // com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView, com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void updateRoom(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.h = room;
        this.e.k = room;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b A[PHI: r1
      0x000b: PHI (r1v1 float) = (r1v0 float), (r1v4 float) binds: [B:3:0x0003, B:5:0x0009] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setPositionByRate(float r3) {
        /*
            r2 = this;
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto Lb
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lc
        Lb:
            r3 = r1
        Lc:
            int r0 = r2.j
            float r1 = (float) r0
            int r0 = r2.getActiveAreaHeight()
            float r0 = (float) r0
            float r3 = r3 * r0
            float r1 = r1 + r3
            r2.setY(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ksong.base.view.KtvComponentFeedView.setPositionByRate(float):void");
    }

    public final void D1(int i) {
        Integer num = this.e.j;
        if ((num != null && num.intValue() == 3) || getVisibility() == i) {
            return;
        }
        setVisibility(i);
    }

    public final void H1(C656340Pi1 c656340Pi1) {
        KtvComponentMidiView midiView;
        KtvComponentMidiView midiView2 = getMidiView();
        if (midiView2 != null && midiView2.getVisibility() == 0 && c656340Pi1 != null && (midiView = getMidiView()) != null) {
            midiView.p1(c656340Pi1, null, false);
        }
    }

    public final void X1(Long l) {
        MutableLiveData<C656340Pi1> mutableLiveData;
        C656340Pi1 value;
        KtvComponentMidiView midiView;
        KtvComponentMidiView midiView2 = getMidiView();
        if (midiView2 != null && midiView2.getVisibility() == 0 && l != null) {
            long jLongValue = l.longValue();
            KtvComponentMidiFeedViewModel midiViewModel = getMidiViewModel();
            if (midiViewModel != null && (mutableLiveData = midiViewModel.j) != null && (value = mutableLiveData.getValue()) != null && (midiView = getMidiView()) != null) {
                midiView.p1(value, l, false);
            }
            KtvComponentMidiView midiView3 = getMidiView();
            if (midiView3 != null) {
                midiView3.V2(jLongValue);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ksong.ba.v.KtvComponentFeedView", "com_bytedance_android_livesdk_ktvimpl_ksong_base_view_KtvComponentFeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView
    public final void updateKtvComponentLyricsViewShowStatus(boolean z) {
        if (!C0Q6X.LIZIZ().LIZIZ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateKtvComponentLyricsViewShowStatus, show=");
        sb.append(z);
        ALogger.i("KtvComponentFeedView", StringBuilderCache.release(sb));
        this.l = z;
        if (z) {
            T1();
            return;
        }
        KtvAudienceLyricsDisplayView ktvLyricsView = getKtvLyricsView();
        if (ktvLyricsView != null) {
            UtilityKotlinExtentionsKt.LJIJI(ktvLyricsView);
        }
        KtvComponentMidiView midiView = getMidiView();
        if (midiView == null) {
            return;
        }
        midiView.setVisibility(8);
    }

    public final void E1(List<C653970PeC> list) {
        Pair<Integer, Integer> pair;
        int iMax = 0;
        if (list != null && !list.isEmpty()) {
            KtvComponentMidiFeedViewModel midiViewModel = getMidiViewModel();
            if (midiViewModel != null) {
                List<C653970PeC> value = midiViewModel.f.getValue();
                int iMin = 100;
                if (value != null) {
                    for (C653970PeC c653970PeC : value) {
                        iMin = Math.min(iMin, c653970PeC.LIZIZ);
                        iMax = Math.max(iMax, c653970PeC.LIZIZ);
                    }
                }
                pair = TuplesKt.to(Integer.valueOf(iMin), Integer.valueOf(iMax));
            } else {
                pair = null;
            }
            KtvComponentMidiView midiView = getMidiView();
            if (midiView != null) {
                midiView.xa(pair);
            }
        }
    }

    public final void P1(C0PW4 c0pw4) {
        String str;
        String str2;
        if (c0pw4 != null && !this.a && c0pw4.LIZLLL() && this.n.LJ() > 0) {
            this.a = true;
            this.d.LIZLLL(c0pw4);
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            currentUserIdStr.toString();
            if (Intrinsics.areEqual(currentUserIdStr, c0pw4.LJIIJ())) {
                str = "oneself";
            } else {
                str = "others";
            }
            int iLJI = (int) c0pw4.LJI();
            String strLJIIJ = c0pw4.LJIIJ();
            if (c0pw4.LJIIL()) {
                str2 = "mark";
            } else {
                str2 = null;
            }
            KtvLoggerHelper.LJJLI(iLJI, strLJIIJ, str, str2);
            KtvComponentMidiFeedViewModel midiViewModel = getMidiViewModel();
            if (midiViewModel != null) {
                midiViewModel.LIZIZ();
            }
        }
    }

    @Override // X.InterfaceC650270PVu
    public final void x0(C0PV8 seiModelCompat) {
        String ownerUserIdString;
        int i;
        Integer numLJIILLIIL;
        KtvAudienceLyricsDisplayView ktvLyricsView;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(seiModelCompat, "seiModelCompat");
        IRoom iRoom = this.h;
        if (iRoom != null) {
            ownerUserIdString = iRoom.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        if (!seiModelCompat.LJJIJIL(ownerUserIdString)) {
            return;
        }
        int iLIZLLL = seiModelCompat.LIZLLL();
        int i2 = 0;
        if (iLIZLLL == 1) {
            if (getParent() == null && (viewGroup = this.u) != null) {
                viewGroup.addView(this, this.v);
            }
            float fLIZJ = seiModelCompat.LIZJ();
            double d = fLIZJ;
            if (0.0d <= d && d <= 1.0d) {
                setPositionByRate(fLIZJ);
            } else {
                setPositionByRate(0.0f);
            }
            setVisibility(0);
            Disposable disposable = this.i;
            if (disposable != null) {
                disposable.dispose();
            }
            Observable<Long> observableTimer = Observable.timer(7000L, TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
            this.i = RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 518), 224));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onKtvSeiCompatResult.ReceiveStartSEI.ShowKtvComponent.");
            sb.append(this);
            ALogger.d("KtvComponentFeedView", StringBuilderCache.release(sb));
        } else if (iLIZLLL != 2) {
            if (iLIZLLL != 6) {
                if (iLIZLLL == 7) {
                    if (seiModelCompat.LJIIIIZZ()) {
                        KtvAudienceLyricsDisplayView ktvLyricsView2 = getKtvLyricsView();
                        if (ktvLyricsView2 != null) {
                            ktvLyricsView2.LJI();
                        }
                        KtvAudienceLyricsDisplayView ktvLyricsView3 = getKtvLyricsView();
                        if (ktvLyricsView3 != null) {
                            ktvLyricsView3.LIZ(new ALambdaS899S0100000_15(this, 515));
                        }
                        i = 8;
                    } else {
                        i = 0;
                    }
                    setVisibility(i);
                }
            } else {
                Q1();
            }
        } else {
            setVisibility(8);
        }
        if (seiModelCompat.LJIILJJIL() && (ktvLyricsView = getKtvLyricsView()) != null) {
            ktvLyricsView.f6705m = seiModelCompat.LJIILIIL();
        }
        if (this.n.LJ() > 0 && (numLJIILLIIL = seiModelCompat.LJIILLIIL()) != null && numLJIILLIIL.intValue() == 1) {
            KtvComponentMidiView midiView = getMidiView();
            if (midiView != null && midiView.getVisibility() == 0) {
                KtvComponentMidiView midiView2 = getMidiView();
                if (midiView2 != null) {
                    Integer numLJIJ = seiModelCompat.LJIJ();
                    if (numLJIJ == null || numLJIJ.intValue() != 1) {
                        i2 = 8;
                    }
                    midiView2.setVisibility(i2);
                    return;
                }
                return;
            }
            KtvComponentMidiView midiView3 = getMidiView();
            if (midiView3 == null) {
                return;
            }
            Integer numLJIJ2 = seiModelCompat.LJIJ();
            if (numLJIJ2 == null || numLJIJ2.intValue() != 1 || !(this.e.c.LIZIZ() instanceof C0PWA) || !this.l) {
                i2 = 8;
            }
            midiView3.setVisibility(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x037d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I1(X.C909610ZfY<? extends X.C0PVZ, ? extends X.AbstractC650090PVc, ? extends X.AbstractC650250PVs> r19) {
        /*
            Method dump skipped, instructions count: 1144
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ksong.base.view.KtvComponentFeedView.I1(X.0ZfY):void");
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLLLLLJ(int i, int i2) {
        IKtvComponentFeedView.DefaultImpls.onScreenSizeChange(this, i, i2);
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LLF(Object obj, String syncKey) {
        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
    }

    public static boolean L1(C0PVZ c0pvz, C0PVZ c0pvz2) {
        if (Intrinsics.areEqual(c0pvz.getClass(), c0pvz2.getClass()) && Intrinsics.areEqual(c0pvz.getClass().getClassLoader(), c0pvz2.getClass().getClassLoader())) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView
    public final void LJJLJ(ViewGroup viewGroup, ViewGroup.LayoutParams layoutParam) {
        MutableLiveData<C0PW4> mutableLiveData;
        MutableLiveData<C656340Pi1> mutableLiveData2;
        MutableLiveData<List<C653970PeC>> mutableLiveData3;
        KtvComponentFeedViewModel ktvComponentFeedViewModel;
        KtvSeiProcessor ktvSeiProcessor;
        Intrinsics.checkNotNullParameter(layoutParam, "layoutParam");
        this.u = viewGroup;
        this.v = layoutParam;
        C650400PWh c650400PWh = this.d.LJFF;
        c650400PWh.LIZ = (KtvComponentEmptyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n2f);
        c650400PWh.LIZIZ = (KtvComponentEmptyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n3f);
        C651070PYw c651070PYw = new C651070PYw();
        ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.q___res_0x7f0a7233);
        if (constraintLayout != null) {
            c651070PYw.LIZ(constraintLayout);
        }
        c650400PWh.LJ = c651070PYw;
        c650400PWh.LJFF = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qbn);
        KtvComponentMusicReportInfoManager ktvComponentMusicReportInfoManager = this.d;
        ktvComponentMusicReportInfoManager.LJI.observeForever(ktvComponentMusicReportInfoManager.LJII);
        KtvComponentMidiFeedViewModel midiViewModel = getMidiViewModel();
        if (midiViewModel != null && (ktvComponentFeedViewModel = midiViewModel.a) != null && (ktvSeiProcessor = ktvComponentFeedViewModel.g) != null) {
            ktvSeiProcessor.LIZJ(midiViewModel, 5.0f);
        }
        KtvComponentMidiFeedViewModel midiViewModel2 = getMidiViewModel();
        if (midiViewModel2 != null && (mutableLiveData3 = midiViewModel2.f) != null) {
            mutableLiveData3.observe(this, new AObjectS153S0100000_15(this, 138));
        }
        KtvComponentMidiFeedViewModel midiViewModel3 = getMidiViewModel();
        if (midiViewModel3 != null && (mutableLiveData2 = midiViewModel3.j) != null) {
            mutableLiveData2.observe(this, new AObjectS153S0100000_15(this, 139));
        }
        KtvComponentMidiFeedViewModel midiViewModel4 = getMidiViewModel();
        if (midiViewModel4 != null && (mutableLiveData = midiViewModel4.i) != null) {
            mutableLiveData.observe(this, new AObjectS153S0100000_15(this, 140));
        }
        KtvComponentMidiView midiView = getMidiView();
        if (midiView != null) {
            KtvComponentMidiFeedViewModel midiViewModel5 = getMidiViewModel();
            Intrinsics.checkNotNull(midiViewModel5);
            midiView.eb(midiViewModel5, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvComponentFeedView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R.layout.__res_0x7f0d3d85, this);
        this.d = new KtvComponentMusicReportInfoManager();
        this.e = new KtvComponentFeedViewModel(this);
        this.f = new LifecycleRegistry(this);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 412));
        this.j = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c39);
        this.k = ((C1621630sBy.LJIL() - C1621630sBy.LJJII()) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070da7)) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c51);
        this.l = true;
        this.f6713m = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 411));
        this.n = new C651040PYt(this);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 413));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 415));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 414));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 409));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 408));
        this.f6714t = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 410));
        BehaviorSubject<NullableOrderInfo> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.w = behaviorSubjectCreate;
    }
}
