package X;

import Y.AObjectS177S0100000_40;
import Y.AObserverS400S0200000_40;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedRewardModel;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.ui.PopupWindowController;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.ui.TimerController;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.utils.CommentManager;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailAwemeQModel;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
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
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19Ob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21573019Ob<T> extends DetailFeedQPresenter<AdDetailFeedParam> {
    public static final /* synthetic */ int i = 0;
    public volatile boolean a;
    public boolean b;
    public int c;
    public final long d;
    public final PopupWindowController e;
    public final TimerController f;
    public final C21573119Oc g;
    public final C21573419Of h;

    public abstract C19OA T();

    public final C19OA U() {
        return getFeedParam().getPendantDelegate();
    }

    public final Aweme getCurrentAweme() {
        return getFeedContext().feedDataContext().getCurrentItem();
    }

    public final void V() {
        int i2 = C21573919Ok.LIZ[this.f.LIZLLL.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                X();
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        W();
    }

    public final void W() {
        if (this.f.LIZJ == TimerController.STRATEGY.FORCE_PROGRESS) {
            return;
        }
        TimerController timerController = this.f;
        TimerController.STAGE stage = TimerController.STAGE.PAUSE;
        timerController.getClass();
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (timerController.LIZJ == TimerController.STRATEGY.DEFAULT) {
            timerController.LIZLLL = stage;
        }
        C19OA c19oaU = U();
        if (c19oaU != null) {
            c19oaU.LJIIJ();
        }
    }

    public final void X() {
        if (this.f.LIZJ == TimerController.STRATEGY.FORCE_PAUSE) {
            return;
        }
        TimerController timerController = this.f;
        TimerController.STAGE stage = TimerController.STAGE.PROGRESS;
        timerController.getClass();
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (timerController.LIZJ == TimerController.STRATEGY.DEFAULT) {
            timerController.LIZLLL = stage;
        }
        C19OA c19oaU = U();
        if (c19oaU != null) {
            c19oaU.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() throws JSONException {
        super.onUnBind();
        EventCenter.unregisterJsEventSubscriber("videoControl", this.g);
        EventCenter.unregisterJsEventSubscriber("timerControl", this.h);
        C19OA pendantDelegate = getFeedParam().getPendantDelegate();
        if (pendantDelegate != null) {
            pendantDelegate.LIZJ();
        }
        getFeedParam().setPendantDelegate(null);
        PopupWindowController windowController = getFeedParam().getWindowController();
        if (windowController != null) {
            windowController.LIZ = null;
        }
        getFeedParam().setWindowController(null);
        TimerController timerController = getFeedParam().getTimerController();
        if (timerController != null) {
            timerController.LIZ = null;
        }
        getFeedParam().setTimerController(null);
        AdDetailFeedRewardModel adDetailFeedRewardModel = getFeedParam().getAdDetailFeedRewardModel();
        if (adDetailFeedRewardModel != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.d;
            boolean z = this.b;
            int i2 = this.c;
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("expect_reward_time", adDetailFeedRewardModel.getViewTime());
            jSONObject.putOpt("real_reward_time", adDetailFeedRewardModel.getRealRewardTime());
            jSONObject.putOpt("stay_time", Long.valueOf(jCurrentTimeMillis));
            jSONObject.putOpt("is_complete", Boolean.valueOf(z));
            jSONObject.putOpt("amount", Integer.valueOf(i2));
            C21488518wS.LIZ(adDetailFeedRewardModel, "bdar_draw_reward", jSONObject);
        }
        CommentManager.LIZIZ = 1;
        CommentManager.LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.19Oh] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.19Oi] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.19Oc] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.19Of] */
    public AbstractC21573019Ob(final IDetailFeedContext<AdDetailFeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.d = System.currentTimeMillis();
        this.e = new PopupWindowController(new InterfaceC21574419Op(this) { // from class: X.19Oh
            public final /* synthetic */ AbstractC21573019Ob<T> LIZ;

            @Override // X.InterfaceC21574419Op
            public final void LIZ() {
                String eventType;
                FeedParam paramP = this.LIZ.getFeedContext().getParamP();
                if (paramP != null && (eventType = paramP.getEventType()) != null) {
                    InterceptVideoPlayImpl.LIZJ().LIZIZ(true, eventType, "BasePendantPresenter", detailFeedContext.getActivity(), false, true, null);
                }
            }

            @Override // X.InterfaceC21574419Op
            public final void onEmpty() {
                String eventType;
                FeedParam paramP = this.LIZ.getFeedContext().getParamP();
                if (paramP != null && (eventType = paramP.getEventType()) != null) {
                    InterceptVideoPlayImpl.LIZJ().LIZIZ(false, eventType, "BasePendantPresenter", detailFeedContext.getActivity(), false, true, null);
                }
            }

            {
                this.LIZ = this;
            }
        });
        this.f = new TimerController(new InterfaceC21574519Oq(this) { // from class: X.19Oi
            public final /* synthetic */ AbstractC21573019Ob<T> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC21574519Oq
            public final void LIZ(TimerController.STRATEGY old, TimerController.STRATEGY strategy) {
                Intrinsics.checkNotNullParameter(old, "old");
                Intrinsics.checkNotNullParameter(strategy, "new");
                int[] iArr = C21573819Oj.LIZ;
                int i2 = iArr[strategy.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            int i3 = iArr[old.ordinal()];
                            if (i3 != 1) {
                                if (i3 != 2) {
                                    return;
                                }
                                this.LIZ.V();
                                return;
                            }
                            this.LIZ.V();
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    this.LIZ.X();
                    return;
                }
                this.LIZ.W();
            }
        });
        this.g = new JsEventSubscriber(this) { // from class: X.19Oc
            public final /* synthetic */ AbstractC21573019Ob<T> a;

            {
                this.a = this;
            }

            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                InterfaceC21574419Op interfaceC21574419Op;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("action");
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, "pause")) {
                    PopupWindowController popupWindowController = this.a.e;
                    PopupWindowController.WINDOW window = PopupWindowController.WINDOW.LIGHT_INTERACTION;
                    popupWindowController.getClass();
                    Intrinsics.checkNotNullParameter(window, "window");
                    boolean zIsEmpty = popupWindowController.LIZIZ.isEmpty();
                    popupWindowController.LIZIZ.add(window);
                    if (zIsEmpty && (interfaceC21574419Op = popupWindowController.LIZ) != null) {
                        interfaceC21574419Op.LIZ();
                        return;
                    }
                    return;
                }
                if (!Intrinsics.areEqual(string, "resume")) {
                    return;
                }
                this.a.e.LIZ(PopupWindowController.WINDOW.LIGHT_INTERACTION);
            }
        };
        this.h = new JsEventSubscriber(this) { // from class: X.19Of
            public final /* synthetic */ AbstractC21573019Ob<T> a;

            {
                this.a = this;
            }

            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                String string2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null && (string = params.getString("strategy")) != null) {
                    XReadableMap params2 = jsEvent.getParams();
                    if (params2 != null) {
                        string2 = params2.getString("action");
                    } else {
                        string2 = null;
                    }
                    if (Intrinsics.areEqual(string2, "apply")) {
                        this.a.f.LIZ(TimerController.LEVEL.LEVEL_1, C21574119Om.LIZ(string), true);
                    } else {
                        if (!Intrinsics.areEqual(string2, "cancel")) {
                            return;
                        }
                        this.a.f.LIZ(TimerController.LEVEL.LEVEL_1, C21574119Om.LIZ(string), false);
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        DetailAwemeQModel detailAwemeQModel;
        InterfaceC21574419Op interfaceC21574419Op;
        super.onBind(qModel);
        if ((qModel instanceof DetailAwemeQModel) && (detailAwemeQModel = (DetailAwemeQModel) qModel) != null) {
            if (!this.a) {
                getFeedParam().setWindowController(this.e);
                getFeedParam().setTimerController(this.f);
                EventCenter.registerJsEventSubscriber("videoControl", this.g);
                EventCenter.registerJsEventSubscriber("timerControl", this.h);
                C19OA c19oaT = T();
                if (c19oaT != null) {
                    this.a = true;
                    getFeedParam().setPendantDelegate(c19oaT);
                    c19oaT.LJIIIIZZ(getDetailFeedContext().getActivity());
                    Fragment fragmentP = getDetailFeedContext().getFeedContext().getFragmentP();
                    if (fragmentP != null && fragmentP.getActivity() != null) {
                        AbstractC21647719h2 scrollSwitchStateManagerP = getFeedContext().getScrollSwitchStateManagerP(getDetailFeedContext().getActivity());
                        if (scrollSwitchStateManagerP != null) {
                            scrollSwitchStateManagerP.ul1(fragmentP, new AObserverS400S0200000_40(scrollSwitchStateManagerP, this, 0));
                        }
                        getDetailFeedContext().getActivity().getLifecycle().addObserver(new ByteXGenericLifecycleObserver(this) { // from class: X.13sW
                            public final /* synthetic */ AbstractC21573019Ob<Object> a;

                            @Override // androidx.lifecycle.LifecycleEventObserver
                            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                if (event == Lifecycle.Event.ON_RESUME) {
                                    onResume();
                                } else if (event == Lifecycle.Event.ON_PAUSE) {
                                    onPause();
                                }
                            }

                            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                            public final void onPause() {
                                Aweme currentAweme;
                                if (AwemeRawAdExtensions.LJIIJ(this.a.getCurrentAweme()) || ((currentAweme = this.a.getCurrentAweme()) != null && currentAweme.isLive())) {
                                    this.a.W();
                                }
                            }

                            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                            public final void onResume() {
                                Aweme currentAweme;
                                if (AwemeRawAdExtensions.LJIIJ(this.a.getCurrentAweme()) || ((currentAweme = this.a.getCurrentAweme()) != null && currentAweme.isLive())) {
                                    this.a.X();
                                }
                            }

                            {
                                this.a = this;
                            }
                        });
                        getDetailFeedContext().getFeedContext().feedPlayerContext().observer(fragmentP, new FeedPlayContextObserver(this) { // from class: X.13sV
                            public final /* synthetic */ AbstractC21573019Ob<Object> a;

                            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i2) {
                            }

                            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i2) {
                            }

                            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                            public final long getFeedPlayerContextFlags() {
                                return FeedPlayContextObserver.FLAG_PausePlay | FeedPlayContextObserver.B0 | FeedPlayContextObserver.G0 | FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.I0;
                            }

                            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
                            }

                            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
                            }

                            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                            public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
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

                            {
                                this.a = this;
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
                            public final void cI(FeedPlayFailedParam param) {
                                Intrinsics.checkNotNullParameter(param, "param");
                                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, param);
                            }

                            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                            public final void LI(FeedPausePlayParam param) {
                                String aid;
                                Intrinsics.checkNotNullParameter(param, "param");
                                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, param);
                                String id = param.getId();
                                Aweme currentAweme = this.a.getCurrentAweme();
                                if (currentAweme != null) {
                                    aid = currentAweme.getAid();
                                } else {
                                    aid = null;
                                }
                                if (Intrinsics.areEqual(id, aid) && !AwemeRawAdExtensions.LJIIJ(this.a.getCurrentAweme())) {
                                    this.a.W();
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                            public final void Na(FeedResumePlayParam param) {
                                String aid;
                                Intrinsics.checkNotNullParameter(param, "param");
                                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
                                String id = param.getId();
                                Aweme currentAweme = this.a.getCurrentAweme();
                                if (currentAweme != null) {
                                    aid = currentAweme.getAid();
                                } else {
                                    aid = null;
                                }
                                if (Intrinsics.areEqual(id, aid) && !AwemeRawAdExtensions.LJIIJ(this.a.getCurrentAweme())) {
                                    this.a.X();
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                            public final void j9(FeedFirstFrameParam param) {
                                String aid;
                                Intrinsics.checkNotNullParameter(param, "param");
                                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                                String id = param.getId();
                                Aweme currentAweme = this.a.getCurrentAweme();
                                if (currentAweme != null) {
                                    aid = currentAweme.getAid();
                                } else {
                                    aid = null;
                                }
                                if (Intrinsics.areEqual(id, aid) && !AwemeRawAdExtensions.LJIIJ(this.a.getCurrentAweme())) {
                                    this.a.X();
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                            public final void pz(FeedPlayCompletedParam param) {
                                String aid;
                                C19OA c19oaU;
                                Intrinsics.checkNotNullParameter(param, "param");
                                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, param);
                                String id = param.getId();
                                Aweme currentAweme = this.a.getCurrentAweme();
                                if (currentAweme != null) {
                                    aid = currentAweme.getAid();
                                } else {
                                    aid = null;
                                }
                                if (Intrinsics.areEqual(id, aid) && !AwemeRawAdExtensions.LJIIJ(this.a.getCurrentAweme()) && (c19oaU = this.a.U()) != null) {
                                    c19oaU.LJIIL(param.getId());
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
                        });
                        CommentService.LIZ.getClass();
                        CommentServiceImpl.LLLL().LJJJJIZL(fragmentP, new AObjectS177S0100000_40(this, 23));
                    }
                    CommentManager.LIZ = null;
                    CommentManager.LIZIZ = 0;
                }
            }
            if (!Intrinsics.areEqual(detailAwemeQModel.getAweme(), detailAwemeQModel.b)) {
                PopupWindowController popupWindowController = this.e;
                if (!popupWindowController.LIZIZ.isEmpty()) {
                    popupWindowController.LIZIZ.clear();
                    if (popupWindowController.LIZIZ.isEmpty() && (interfaceC21574419Op = popupWindowController.LIZ) != null) {
                        interfaceC21574419Op.onEmpty();
                    }
                }
                TimerController timerController = this.f;
                TimerController.STRATEGY strategy = timerController.LIZJ;
                if (strategy != TimerController.STRATEGY.DEFAULT) {
                    for (TimerController.LEVEL level : TimerController.LEVEL.values()) {
                        timerController.LIZIZ.set(level.ordinal(), new Pair<>(Boolean.FALSE, TimerController.STRATEGY.DEFAULT));
                    }
                    InterfaceC21574519Oq interfaceC21574519Oq = timerController.LIZ;
                    if (interfaceC21574519Oq != null) {
                        interfaceC21574519Oq.LIZ(strategy, TimerController.STRATEGY.DEFAULT);
                    }
                }
                C19OA c19oaU = U();
                if (c19oaU != null) {
                    c19oaU.LJ(detailAwemeQModel.getAweme());
                }
                X();
            }
        }
    }
}
