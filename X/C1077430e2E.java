package X;

import O.O;
import Y.AObjectS118S0000000_24;
import Y.AObjectS334S0200000_24;
import Y.AObjectS503S0100000_24;
import Y.AObserverS254S0100000_24;
import Y.ARunnableS158S0200000_24;
import Y.ARunnableS360S0100000_24;
import Y.ATListenerS630S0100000_24;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.LruCache;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Interpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextSwitcher;
import android.widget.ViewSwitcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.experiment.FeedQuickCommentExperiment;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV6;
import com.ss.android.ugc.aweme.feed.adapter.NitaOptInflate;
import com.ss.android.ugc.aweme.feed.experiment.FeedRightActionOptAB;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter;
import com.ss.android.ugc.aweme.feed.helper.CommentPreloadHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.older_guide.OlderGuideManager;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.experiment.LeftHandEnlargeAb;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.FeedRightMenuEnlargeHelper;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.feed.utils.LongTouchListener;
import com.ss.android.ugc.aweme.festival.common.FestivalResHandler;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.util.FeedCommentDialogParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_api.scale.ViewZoomApiKt;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.0e2E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1077430e2E extends IExtendBusinessFeedAsyncPresenter<InterfaceC1067180dlh, InterfaceC1077550e2Q> implements InterfaceC1077600e2V<AsyncQuery, InterfaceC1077550e2Q> {
    public C1077540e2P A;
    public C1072830duo B;
    public long C;
    public C0UF5 D;
    public DialogShowingManager G;

    /* renamed from: O, reason: collision with root package name */
    public ViewOnLongClickListenerC1067140dld f2920O;
    public LongTouchListener P;
    public LongTouchListener Q;
    public final InterfaceC792630UwM x;
    public Context z;
    public final C1077470e2I y = new C1077470e2I(this);
    public boolean E = false;
    public boolean F = false;
    public final C144W H = new C144W();
    public String I = null;

    /* renamed from: J, reason: collision with root package name */
    public final HashMap<String, String> f2919J = new HashMap<>();
    public boolean K = false;
    public InterfaceC1056080dTn L = null;
    public VideoCommentPageParam M = null;
    public final C1067830dmk N = new C1067830dmk(this);
    public final C1067200dlj R = new InterfaceC1067190dli() { // from class: X.0dlj
        @Override // X.InterfaceC1067190dli
        public final LongTouchListener LIZ() {
            return this.LIZ.Q;
        }

        @Override // X.InterfaceC1067190dli
        public final LongTouchListener LIZIZ() {
            return this.LIZ.P;
        }
    };
    public final InterfaceC1067110dla S = new InterfaceC1067110dla() { // from class: X.0dlb
        @Override // X.InterfaceC1067110dla
        public final void LIZ(String str) {
            C1077430e2E c1077430e2E = this.LIZ;
            c1077430e2E.I = str;
            c1077430e2E.f2919J.put(c1077430e2E.h.getAid(), str);
        }
    };

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final Class<InterfaceC1067180dlh> LJJJJ() {
        return InterfaceC1067180dlh.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final Class<InterfaceC1077550e2Q> LJJJJI() {
        return InterfaceC1077550e2Q.class;
    }

    @Override // X.InterfaceC1077600e2V
    public final List<InterfaceC1077550e2Q> LJIJJLI() {
        return LJJJJIZL();
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final InterfaceC861103Hy LJJJIL() {
        return new InterfaceC1067180dlh() { // from class: X.0dy9
            @Override // X.InterfaceC1067180dlh
            public final InterfaceC1067110dla LLILL() {
                return this.a.S;
            }

            @Override // X.InterfaceC1067180dlh
            public final InterfaceC1067190dli n() {
                return this.a.R;
            }

            @Override // X.InterfaceC1067180dlh
            public final void LLLLLLL() {
                try {
                    View viewLJJIJL = this.a.b.LJIIJ(R.id.eez).LJJIJL();
                    if (viewLJJIJL != null) {
                        viewLJJIJL.performClick();
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.pre.FeedCommentPresenter$14", "performCommentClick", "java/lang/Throwable", ProfileManager.VERSION);
                    C1278390jGM.LIZIZ("FeedCommentTAG", O.C("comment ability, try click fail, error msg: ", th.getMessage()), null);
                }
            }
        };
    }

    public final CommentRoot<?> LJJJLIIL() {
        return C1050820dLJ.LIZ(this.h);
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter, X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        super.mustUnbind();
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC1077600e2V
    public final AsyncQuery query() {
        AsyncQuery asyncQuery = this.b;
        if (asyncQuery == null) {
            return null;
        }
        return asyncQuery;
    }

    @Override // X.C1348700l5l
    public final void LJJIZ() {
        C144W c144w = this.H;
        c144w.getClass();
        EventBusWrapper.unregister(c144w);
        PhotosScaleService.INSTANCE.resetState();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0dlj] */
    public C1077430e2E() {
    }

    public final Drawable LJJJLL() {
        C792600UwJ c792600UwJLIZ;
        Context context = this.z;
        Aweme aweme = this.h;
        InterfaceC792630UwM interfaceC792630UwM = this.x;
        if (interfaceC792630UwM == null) {
            c792600UwJLIZ = null;
        } else {
            c792600UwJLIZ = interfaceC792630UwM.LIZ();
        }
        int i = C792740UwX.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (c792600UwJLIZ == null) {
            return C792740UwX.LIZ(context, aweme);
        }
        return c792600UwJLIZ.LIZ(context, aweme);
    }

    public final void LJJLIIIIJ() {
        if (!C0W45.LIZLLL()) {
            return;
        }
        LruCache<String, Drawable> lruCache = FestivalResHandler.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show festival icon, drawable: ");
        sb.append((Object) null);
        LJJL(StringBuilderCache.release(sb));
        this.b.LJIIJ(R.id.d_j_res_0x7f0a2055).LJIILL(LJJJLL());
    }

    public final void LJJLIIIJ() {
        C1077610e2W.LIZ.getClass();
        if (C1077610e2W.LIZ() == 0) {
            return;
        }
        TimonTransmit.android_view_View_post(this.c, new ARunnableS158S0200000_24(this, this.b.LJIIJ(R.id.d_j_res_0x7f0a2055).LJJIJIL(), 0));
    }

    public final void LJJJJLI() {
        C1077590e2U c1077590e2U = C1077580e2T.LIZ;
        if (c1077590e2U.LJI() != null && c1077590e2U.LJI().intValue() == 1) {
            if (this.E) {
                this.E = false;
                final String commentCount = C1077650e2a.LIZ.LIZ(this.h.getStatistics().getCommentCount(), "评论");
                C0UF5 c0uf5 = this.D;
                final View view = this.c;
                c0uf5.getClass();
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(commentCount, "commentCount");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_j_res_0x7f0a2055).setPadding(0, 0, 0, 0);
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0BOX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.comment_container);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().cancel();
                        Animation animation = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getAnimation();
                        if (animation != null) {
                            animation.cancel();
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleX(1.0f);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleY(1.0f);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cancel hot comment icon anim. ");
                        sb.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        ALog.i("FeedCommentTAG", StringBuilderCache.release(sb));
                        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_j_res_0x7f0a2055)).setImageResource(R.drawable.__res_0x7f081412);
                        ((TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_k)).setCurrentText(commentCount);
                    }
                });
                return;
            }
            return;
        }
        this.E = false;
    }

    public final void LJJLIIIJILLIZJL() throws Resources.NotFoundException {
        C1025120cfr c1025120cfr;
        FeedItemFragmentVM feedItemFragmentVM;
        Aweme awemeById;
        TextSwitcher textSwitcher = (TextSwitcher) this.b.LJIIJ(R.id.d_k).LJJIJIL();
        if (textSwitcher.getChildCount() == 0) {
            LJJJZ(textSwitcher);
        }
        this.b.LJIIJ(R.id.d_j_res_0x7f0a2055).LJIILL(LJJJLL());
        Aweme aweme = this.h;
        if (aweme != null && aweme.isDelete() && !this.h.isSoftDelete()) {
            this.b.LJIIJ(R.id.d_k).LJJIJLIJ(4);
            return;
        }
        this.b.LJIIJ(R.id.d_k).LJJIJLIJ(0);
        this.b.LJIIJ(R.id.comment_container).LJJIJLIJ(0);
        Aweme aweme2 = this.h;
        if (aweme2 != null && aweme2.getStatistics() != null && (awemeById = AwemeService.LJIJI().getAwemeById(this.h.getAid())) != null && awemeById.getStatistics() != null) {
            this.h.getStatistics().setCommentCount(awemeById.getStatistics().getCommentCount());
        }
        CommentService.LIZ.getClass();
        if (!CommentServiceImpl.LLLL().LLII(this.h) && !C2026907q4.LIZIZ(this.h)) {
            this.C = LJJJJLL(this.h);
        } else {
            this.C = 0L;
        }
        if (CommentServiceImpl.LLLL().LJIIIZ(this.h, this.i) != null) {
            this.C = LJJJJZ(this.h);
        }
        try {
            if (this.C < 0) {
                this.C = 0L;
            }
            String strLIZ = C1077650e2a.LIZ.LIZ(this.C, "评论");
            if (!C1ISK.LIZIZ.LJIIL(this.h)) {
                strLIZ = this.z.getResources().getString(R.string.__res_0x7f111617);
            }
            textSwitcher.setCurrentText(strLIZ);
            LJJLI(strLIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee126", "ucom1v", "java/lang/Exception", ProfileManager.VERSION);
            FeedCommonLogger.LIZ.e(null, e.getMessage(), e);
            textSwitcher.setCurrentText("0");
            LJJLI("0");
        }
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && c1025120cfr.isAdded() && !this.g.feedItemFragment.isDetached() && (feedItemFragmentVM = (FeedItemFragmentVM) this.a.vmOfFragment(FeedItemFragmentVM.class, this.g.feedItemFragment)) != null) {
            feedItemFragmentVM.H6.setValue(Long.valueOf(this.C));
        }
    }

    public long LJJJJLL(Aweme aweme) {
        return C877750YOs.LIZ(aweme);
    }

    public long LJJJJZ(Aweme aweme) {
        AwemeStatistics statistics;
        if (aweme == null || (statistics = aweme.getStatistics()) == null) {
            return 0L;
        }
        return statistics.getCommentCount() + 0;
    }

    @Subscribe
    public void onCommentDialogEvent(C1043940dAD c1043940dAD) {
        if (c1043940dAD != null && c1043940dAD.LIZ == 0 && this.M != null && ViewLeakFixV6.LIZ()) {
            this.M.setCommentTrackNode(null);
            this.M = null;
        }
    }

    public final void LJJL(String str) {
        String nickname;
        Aweme aweme = this.h;
        if (aweme != null && aweme.getAuthor() != null) {
            nickname = this.h.getAuthor().getNickname();
        } else {
            nickname = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("authorName: ");
        sb.append(nickname);
        sb.append(" message: ");
        sb.append(str);
        C1278390jGM.LIZJ("FeedCommentTAG", StringBuilderCache.release(sb));
    }

    public final void LJJLI(String str) {
        this.b.LJIIJ(R.id.eez).LJII(this.z.getString(R.string.__res_0x7f11162d, str));
        this.b.LJIIJ(R.id.d_j_res_0x7f0a2055).LJII(this.z.getString(R.string.__res_0x7f11162d, str));
    }

    @Subscribe
    public void onVideoEvent(C21629419e5 c21629419e5) throws Resources.NotFoundException {
        if (c21629419e5 != null && C1052020dNF.LJIILL(LJJJLIIL()) && 14 == c21629419e5.LIZ) {
            String str = (String) c21629419e5.LIZIZ;
            Aweme aweme = this.h;
            if (aweme != null && StringUtils.equal(aweme.getAid(), str)) {
                LJJLIIIJILLIZJL();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0dlj] */
    public C1077430e2E(InterfaceC792630UwM interfaceC792630UwM) {
        this.x = interfaceC792630UwM;
    }

    public final void LJJJZ(TextSwitcher textSwitcher) {
        if (textSwitcher.getChildCount() != 0) {
            return;
        }
        textSwitcher.setFactory(new ViewSwitcher.ViewFactory() { // from class: X.0VvF
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                float fFloatValue;
                C1077430e2E c1077430e2E = this.LIZ;
                Context activity = c1077430e2E.z;
                if (activity == null) {
                    activity = c1077430e2E.g.feedItemFragment.getActivity();
                }
                DuxTextView duxTextView = new DuxTextView(activity);
                duxTextView.setIncludeFontPadding(false);
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060095));
                Integer num = 12;
                ILargeFontModeService iLargeFontModeService = C817430VvG.LIZ;
                Intrinsics.checkNotNullParameter(num, "<this>");
                if (C817430VvG.LIZJ != 1 && C817430VvG.LIZIZ) {
                    fFloatValue = ViewZoomApiKt.LIZ(num);
                } else {
                    fFloatValue = num.floatValue();
                }
                duxTextView.setTextSize(1, fFloatValue);
                duxTextView.setShadowLayer(2.0f, 0.0f, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060261));
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 17;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
                duxTextView.setGravity(17);
                return duxTextView;
            }
        });
        C1077500e2L.LIZ.getClass();
        AnimationSet animationSet = new AnimationSet(true);
        Interpolator interpolator = C1077500e2L.LIZJ;
        animationSet.setInterpolator(interpolator);
        animationSet.setDuration(400L);
        animationSet.setStartOffset(200L);
        animationSet.setFillAfter(true);
        float f = C1077500e2L.LIZIZ;
        animationSet.addAnimation(new TranslateAnimation(0.0f, 0.0f, -f, 0.0f));
        animationSet.addAnimation(new AlphaAnimation(0.0f, 1.0f));
        textSwitcher.setInAnimation(animationSet);
        AnimationSet animationSet2 = new AnimationSet(true);
        animationSet2.setInterpolator(interpolator);
        animationSet2.setDuration(400L);
        animationSet2.setFillAfter(true);
        animationSet2.addAnimation(new TranslateAnimation(0.0f, 0.0f, 0.0f, f));
        animationSet2.addAnimation(new AlphaAnimation(1.0f, 0.0f));
        textSwitcher.setOutAnimation(animationSet2);
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        C1072830duo c1072830duo;
        FragmentActivity activity;
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) this.a.vmOfFragment(FeedItemFragmentVM.class, fragment);
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLJ();
        C1048150dH0.LIZ.LIZJ(AnonymousClass0857.LIZIZ(this.g.feedItemFragment.getActivity(), this.g), this.N);
        C792950Uws.LIZIZ(feedItemFragmentVM.b, fragment, this.f, new AbstractC1321470kNq<Boolean>() { // from class: X.0e2H
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                if (bool.booleanValue()) {
                    this.a.LJJLIIIIJ();
                    C1077430e2E c1077430e2E = this.a;
                    View view = c1077430e2E.c;
                    if (view != null) {
                        TimonTransmit.android_view_View_post(view, new ARunnableS360S0100000_24(c1077430e2E, 1));
                    }
                    C1077430e2E c1077430e2E2 = this.a;
                    VideoItemParams videoItemParams = c1077430e2E2.g;
                    if (videoItemParams != null && videoItemParams.LJJ() != null && c1077430e2E2.g.LJJ().extra != null && "val_publish_cid".equals(c1077430e2E2.g.LJJ().extra.get("key_publish_cid"))) {
                        c1077430e2E2.g.LJJ().setInsertCid(null);
                        return;
                    }
                    return;
                }
                this.a.LJJLIIIJ();
                this.a.LJJJJLI();
                if (this.a.A == null) {
                    return;
                }
                if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                    this.a.A.c.setValue(Boolean.FALSE);
                } else {
                    this.a.A.c.postValue(Boolean.FALSE);
                }
            }
        });
        feedItemFragmentVM.C.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.0e2R
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                if (bool.booleanValue()) {
                    this.a.LJJLIIIIJ();
                }
            }
        });
        feedItemFragmentVM.E.observe(fragment, new C1077490e2K(this));
        if (ViewLeakFixV3.LIZ()) {
            feedItemFragmentVM.Yk1().observe(fragment, new AObserverS254S0100000_24(this, 10));
        }
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams == null) {
            return;
        }
        C1077540e2P c1077540e2P = (C1077540e2P) ViewModelProviders.of(videoItemParams.fragment).get(C1077540e2P.class);
        this.A = c1077540e2P;
        c1077540e2P.a.observe(fragment, new C1077520e2N(this));
        Fragment fragment2 = this.g.fragment;
        if (fragment2 != null && (activity = fragment2.getActivity()) != null) {
            c1072830duo = (C1072830duo) ViewModelProviders.of(activity).get(C1072830duo.class);
        } else {
            c1072830duo = new C1072830duo();
        }
        this.B = c1072830duo;
        c1072830duo.a.observe(fragment, new C1074440dxP(this));
        this.B.b.observe(fragment, new C1077530e2O(this));
        this.A.b.observe(fragment, new AbstractC1321470kNq<String>() { // from class: X.0e2F
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v17, types: [java.util.List] */
            @Override // X.AbstractC1321470kNq
            public final void LIZ(String str) {
                String str2 = str;
                Boolean value = this.a.A.d.getValue();
                Boolean value2 = this.a.A.d.getValue();
                C1077430e2E c1077430e2E = this.a;
                if (c1077430e2E.h != null && !c1077430e2E.F && !c1077430e2E.G.isDownloadDialogShowing() && !this.a.E) {
                    if (value == null || !value.booleanValue()) {
                        if (value2 == null || !value2.booleanValue()) {
                            C1077430e2E c1077430e2E2 = this.a;
                            if (c1077430e2E2.g != null && str2.equals(c1077430e2E2.h.getAid())) {
                                final C1077430e2E c1077430e2E3 = this.a;
                                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1077430e2E3.c, R.id.comment_container);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    ArrayList arrayList = new ArrayList();
                                    final C1077590e2U c1077590e2U = C1077580e2T.LIZ;
                                    ?? LIZLLL = c1077590e2U.LIZLLL();
                                    if (LIZLLL == 0) {
                                        arrayList.add("https://tosv.byted.org/obj/eden-internal/uhpqbfnuhr/comment/origin_img_v2_0ae347fe-824f-4954-b80c-441f8334114g.png");
                                    } else {
                                        arrayList = LIZLLL;
                                    }
                                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((String) arrayList.get(0));
                                    lightenImageRequestBuilderLoad.with(c1077430e2E3.a.context());
                                    lightenImageRequestBuilderLoad.callerId("MainActivity");
                                    lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0e2G
                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onFailed(Throwable th) {
                                            DmtToast.makeNeutralToast(c1077430e2E3.z, "评论图片加载失败", 0).show();
                                        }

                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onCompleted(Bitmap bitmap) {
                                            boolean z;
                                            Boolean value3 = c1077430e2E3.A.d.getValue();
                                            if (value3 != null && value3.booleanValue()) {
                                                return;
                                            }
                                            Boolean value4 = c1077430e2E3.A.d.getValue();
                                            if (value4 != null && value4.booleanValue()) {
                                                return;
                                            }
                                            c1077430e2E3.b.LJIIJ(R.id.d_j_res_0x7f0a2055).LJIILJJIL(bitmap);
                                            C1077430e2E c1077430e2E4 = c1077430e2E3;
                                            StringBuilder sb = new StringBuilder("hot comment load bitmap is null: ");
                                            if (bitmap == null) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            sb.append(z);
                                            c1077430e2E4.LJJL(sb.toString());
                                            ((TextSwitcher) c1077430e2E3.b.LJIIJ(R.id.d_k).LJJIJIL()).setText(c1077590e2U.LIZJ());
                                            OlderGuideManager.LIZ.getClass();
                                            Keva repo = Keva.getRepo("hot_comment_guide_show");
                                            repo.storeLong("older_guide_comment_show_time", System.currentTimeMillis());
                                            repo.storeInt("hot_comment_guide_mix_count", repo.getInt("hot_comment_guide_mix_count", 0) + 1);
                                            C1077430e2E c1077430e2E5 = c1077430e2E3;
                                            c1077430e2E5.E = true;
                                            C0UF5 c0uf5 = c1077430e2E5.D;
                                            final View commentContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                            c0uf5.getClass();
                                            Intrinsics.checkNotNullParameter(commentContainer, "commentContainer");
                                            commentContainer.animate().scaleX(0.0f).scaleY(0.0f).setDuration(300L).withEndAction(new Runnable() { // from class: X.07lz
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("start hot comment icon zoom in anim. ");
                                                    sb2.append(commentContainer);
                                                    ALog.i("FeedCommentTAG", StringBuilderCache.release(sb2));
                                                    ViewPropertyAnimator duration = commentContainer.animate().scaleX(1.02f).scaleY(1.02f).setDuration(150L);
                                                    final View view = commentContainer;
                                                    duration.withEndAction(new Runnable() { // from class: X.07ly
                                                        public CallbackRunnable _d_p;

                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            ViewPropertyAnimator duration2 = view.animate().scaleX(0.95f).scaleY(0.95f).setDuration(150L);
                                                            final View view2 = view;
                                                            duration2.withEndAction(new Runnable() { // from class: X.0BfF
                                                                public CallbackRunnable _d_p;

                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    ScaleAnimation scaleAnimation = new ScaleAnimation(0.95f, 1.02f, 0.95f, 1.02f, 1, 0.5f, 1, 0.5f);
                                                                    scaleAnimation.setDuration(600L);
                                                                    scaleAnimation.setRepeatMode(2);
                                                                    scaleAnimation.setRepeatCount(-1);
                                                                    view2.startAnimation(scaleAnimation);
                                                                }
                                                            }).start();
                                                        }
                                                    }).start();
                                                }
                                            }).start();
                                            c1077430e2E3.A.c.setValue(Boolean.TRUE);
                                            EventMapBuilder eventMapBuilder = new EventMapBuilder();
                                            eventMapBuilder.appendParam("group_id", c1077430e2E3.h.getAid());
                                            TrackerAttributionWrapper.mobClickHelperOnEventV3("hot_comment_icon_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedCommentPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedCommentPresenter$13", "onCompleted", "(Landroid/graphics/Bitmap;)V", "0");
                                        }
                                    });
                                }
                            }
                        }
                    }
                }
            }
        });
    }

    public final String LJJJJL(boolean z) {
        String insertCid;
        VideoItemParams videoItemParams;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("buildParamToRequest, fromOnTouch = ");
        sb.append(z);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        CommentPreloadHelper.LJII(this.i);
        if (C1041870d6s.LIZ(this.h) && this.I != null && (videoItemParams = this.g) != null && videoItemParams.LJJ() != null) {
            this.g.LJJ().setInsertCid(this.I);
            this.g.LJJ().extra.put("key_publish_cid", "val_publish_cid");
        }
        VideoItemParams videoItemParams2 = this.g;
        if (videoItemParams2 != null && videoItemParams2.LJJ() != null && this.g.LJJ().getInsertCid() != null) {
            insertCid = this.g.LJJ().getInsertCid();
        } else {
            insertCid = null;
        }
        VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(this.h.getAid(), this.i, 0, CommentListScene.CHANNEL);
        videoCommentPageParam.setRequestFromOnTouch(z);
        FeedCommentDialogParam.LJ(videoCommentPageParam, FeedCommentDialogParam.LJIIJ(this.h, insertCid));
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLIILZL(this.a.activity(), this.h, videoCommentPageParam);
        return insertCid;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCommentEvent(X.C1051100dLl r7) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            int r5 = r7.LIZ
            com.ss.android.ugc.aweme.comment.root.CommentRoot r0 = r6.LJJJLIIL()
            boolean r0 = X.C1052020dNF.LJIILL(r0)
            if (r0 != 0) goto Ld
            return
        Ld:
            r2 = 3
            if (r5 == r2) goto L33
            r0 = 4
            if (r5 == r0) goto L33
            r0 = 8
            if (r5 == r0) goto L33
            if (r5 == r2) goto L94
            if (r5 != r2) goto L32
        L1b:
            boolean r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabLandingExperiment.LIZJ
            if (r0 != 0) goto L32
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.h
            java.lang.String r0 = r0.getAid()
            boolean r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy.LJIILJJIL(r0)
            if (r0 != 0) goto L32
            com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideTriggerEventType r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideTriggerEventType.Comment
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
        L32:
            return
        L33:
            java.lang.Object r4 = r7.LIZIZ
            boolean r0 = r4 instanceof java.lang.Object[]
            r3 = 0
            if (r0 == 0) goto L32
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            if (r4 == 0) goto L32
            int r1 = r4.length
            r0 = 2
            if (r1 != r0) goto L32
            r0 = 0
            r1 = r4[r0]
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L4c
            r3 = r1
            java.lang.String r3 = (java.lang.String) r3
        L4c:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.h
            if (r0 == 0) goto Lb9
            if (r3 == 0) goto Lb9
            java.lang.String r0 = r0.getAid()
            boolean r0 = android.text.TextUtils.equals(r0, r3)
            if (r0 == 0) goto Lb9
            r6.LJJLIIIJILLIZJL()
            if (r5 != r2) goto L32
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.g
            java.lang.String r1 = r0.getEventType()
            java.lang.String r0 = "enter_from"
            r2.putString(r0, r1)
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = "comment_guide"
            r2.putString(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r6.h
            java.lang.String r0 = "comment"
            X.C12L3.LIZ(r1, r0)
        L7f:
            r0 = 1
            r2 = r4[r0]
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.comment.model.Comment
            if (r0 == 0) goto L94
            X.0UUL r1 = new X.0UUL
            com.ss.android.ugc.aweme.comment.model.Comment r2 = (com.ss.android.ugc.aweme.comment.model.Comment) r2
            java.lang.String r0 = r2.getText()
            r1.<init>(r3, r0)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r1)
        L94:
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.g
            X.0cfr r0 = r0.feedItemFragment
            if (r0 == 0) goto L1b
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 == 0) goto L1b
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r2 = r6.a
            java.lang.Class<com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM> r1 = com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM.class
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.g
            X.0cfr r0 = r0.feedItemFragment
            com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel r0 = r2.vmOfFragment(r1, r0)
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = (com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM) r0
            if (r0 == 0) goto L1b
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r1 = r0.r
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
            goto L1b
        Lb9:
            if (r5 != r2) goto L32
            goto L7f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1077430e2E.onCommentEvent(X.0dLl):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter, X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        EventBusWrapper.register(this);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0UF5] */
    /* JADX WARN: Type inference failed for: r0v60, types: [X.0dld] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0dle] */
    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        View.OnTouchListener onTouchListener;
        final View viewLJJIJL;
        View viewLJJIJL2;
        this.z = this.a.context();
        this.D = new Object() { // from class: X.0UF5
        };
        this.G = DialogShowingManager.getInstance(this.z);
        this.b.LJIIJ(R.id.eez).LJFF(new ViewOnClickListenerC1072750dug(this));
        boolean z = C01AX.LIZ;
        if (z) {
            final String str = "comment_view_layout";
            this.b.LJIIJ(R.id.eez).LJJIJIIJI(new View.OnTouchListener() { // from class: X.0dxo
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    String str2;
                    C1077430e2E c1077430e2E = this.a;
                    String str3 = str;
                    c1077430e2E.getClass();
                    if (motionEvent.getAction() == 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("touchReqListener-DOWN, from = ");
                        sb.append(str3);
                        C1053000dOp.LJI(StringBuilderCache.release(sb));
                        c1077430e2E.LJJJJL(true);
                        FragmentActivity fragmentActivityActivity = c1077430e2E.a.activity();
                        if (NitaOptInflate.LIZ) {
                            NitaOptInflate.LIZ = false;
                            str2 = "touch_down_first";
                        } else {
                            str2 = "touch_down";
                        }
                        NitaOptInflate.LJ(fragmentActivityActivity, str2);
                    }
                    return false;
                }
            });
        }
        int i = 0;
        this.b.LJIIJ(R.id.eez).LJJIJIL().setFocusableInTouchMode(false);
        this.b.LJIIJ(R.id.d_k).LJFF(new ViewOnClickListenerC1072750dug(this));
        if (z) {
            final String str2 = "comment_count_container";
            this.b.LJIIJ(R.id.d_k).LJJIJIIJI(new View.OnTouchListener() { // from class: X.0dxo
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    String str22;
                    C1077430e2E c1077430e2E = this.a;
                    String str3 = str2;
                    c1077430e2E.getClass();
                    if (motionEvent.getAction() == 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("touchReqListener-DOWN, from = ");
                        sb.append(str3);
                        C1053000dOp.LJI(StringBuilderCache.release(sb));
                        c1077430e2E.LJJJJL(true);
                        FragmentActivity fragmentActivityActivity = c1077430e2E.a.activity();
                        if (NitaOptInflate.LIZ) {
                            NitaOptInflate.LIZ = false;
                            str22 = "touch_down_first";
                        } else {
                            str22 = "touch_down";
                        }
                        NitaOptInflate.LJ(fragmentActivityActivity, str22);
                    }
                    return false;
                }
            });
        }
        this.b.LJJ(new AObjectS503S0100000_24(this, 2));
        C144W c144w = this.H;
        c144w.getClass();
        EventBusWrapper.register(c144w);
        this.b.LJIIJ(R.id.comment_container).LJFF(new ViewOnClickListenerC1072750dug(this));
        if (C1041870d6s.LIZ(this.h)) {
            final ?? r7 = new AbstractC1055390dSg() { // from class: X.0dle
                @Override // X.AbstractC1055390dSg
                public final InterfaceC1052840dOZ LIZ() {
                    return null;
                }

                @Override // X.AbstractC1055390dSg
                public final Integer LIZJ() {
                    return 23;
                }

                @Override // X.AbstractC1055390dSg
                public final String LJ() {
                    return this.LIZ.i;
                }

                @Override // X.AbstractC1055390dSg
                public final CommentRoot<?> LIZLLL() {
                    return C1050820dLJ.LIZ(this.LIZ.h);
                }
            };
            this.Q = new LongTouchListener(this.b.LJIIJ(R.id.comment_container).LJJIJIL(), 300, true, new AObjectS118S0000000_24(2));
            if (LeftHandEnlargeAb.LIZIZ(UGCMonitor.EVENT_COMMENT) && LeftHandEnlargeAb.LIZ(this.g) && (viewLJJIJL2 = this.b.LJIIJ(R.id.eez).LJIJJLI().LJJIJL()) != null) {
                this.P = new LongTouchListener(viewLJJIJL2, 300, true, new AObjectS118S0000000_24(3));
            }
            if (z) {
                final String str3 = "comment_container_long";
                this.Q.j = new View.OnTouchListener() { // from class: X.0dxo
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        String str22;
                        C1077430e2E c1077430e2E = this.a;
                        String str32 = str3;
                        c1077430e2E.getClass();
                        if (motionEvent.getAction() == 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("touchReqListener-DOWN, from = ");
                            sb.append(str32);
                            C1053000dOp.LJI(StringBuilderCache.release(sb));
                            c1077430e2E.LJJJJL(true);
                            FragmentActivity fragmentActivityActivity = c1077430e2E.a.activity();
                            if (NitaOptInflate.LIZ) {
                                NitaOptInflate.LIZ = false;
                                str22 = "touch_down_first";
                            } else {
                                str22 = "touch_down";
                            }
                            NitaOptInflate.LJ(fragmentActivityActivity, str22);
                        }
                        return false;
                    }
                };
                LongTouchListener longTouchListener = this.P;
                if (longTouchListener != null) {
                    longTouchListener.j = new View.OnTouchListener() { // from class: X.0dxo
                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view2, MotionEvent motionEvent) {
                            String str22;
                            C1077430e2E c1077430e2E = this.a;
                            String str32 = str3;
                            c1077430e2E.getClass();
                            if (motionEvent.getAction() == 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("touchReqListener-DOWN, from = ");
                                sb.append(str32);
                                C1053000dOp.LJI(StringBuilderCache.release(sb));
                                c1077430e2E.LJJJJL(true);
                                FragmentActivity fragmentActivityActivity = c1077430e2E.a.activity();
                                if (NitaOptInflate.LIZ) {
                                    NitaOptInflate.LIZ = false;
                                    str22 = "touch_down_first";
                                } else {
                                    str22 = "touch_down";
                                }
                                NitaOptInflate.LJ(fragmentActivityActivity, str22);
                            }
                            return false;
                        }
                    };
                }
            }
            if (FeedQuickCommentExperiment.LIZ()) {
                this.b.LJIIJ(R.id.comment_container).LJJIJIIJI(this.Q);
            }
            this.f2920O = new View.OnLongClickListener() { // from class: X.0dld
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view2);
                    }
                    OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC1067140dld.class.getName());
                    return LIZ(this, view2);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:38:0x0112  */
                /* JADX WARN: Removed duplicated region for block: B:51:0x01c3  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static boolean LIZ(X.ViewOnLongClickListenerC1067140dld r13, android.view.View r14) {
                    /*
                        Method dump skipped, instructions count: 462
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnLongClickListenerC1067140dld.LIZ(X.0dld, android.view.View):boolean");
                }
            };
            this.b.LJIIJ(R.id.comment_container).LJIJI(this.f2920O);
        }
        if (!C1041870d6s.LIZ(this.h) || !FeedQuickCommentExperiment.LIZ()) {
            if (z) {
                final String str4 = "comment_container";
                onTouchListener = new View.OnTouchListener() { // from class: X.0dxo
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        String str22;
                        C1077430e2E c1077430e2E = this.a;
                        String str32 = str4;
                        c1077430e2E.getClass();
                        if (motionEvent.getAction() == 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("touchReqListener-DOWN, from = ");
                            sb.append(str32);
                            C1053000dOp.LJI(StringBuilderCache.release(sb));
                            c1077430e2E.LJJJJL(true);
                            FragmentActivity fragmentActivityActivity = c1077430e2E.a.activity();
                            if (NitaOptInflate.LIZ) {
                                NitaOptInflate.LIZ = false;
                                str22 = "touch_down_first";
                            } else {
                                str22 = "touch_down";
                            }
                            NitaOptInflate.LJ(fragmentActivityActivity, str22);
                        }
                        return false;
                    }
                };
            } else {
                onTouchListener = null;
            }
            this.b.LJIIJ(R.id.comment_container).LJJIJIIJI(new ATListenerS630S0100000_24(onTouchListener, 6));
        }
        this.b.LJIIJ(R.id.d_j_res_0x7f0a2055).LJIILL(LJJJLL());
        TimonTransmit.android_view_View_post(view, new ARunnableS360S0100000_24(view, 0));
        LJJLIIIIJ();
        if (this.g.LJ() != null) {
            Aweme aweme = this.h;
            C1077570e2S.LIZ.getClass();
            if (C1077570e2S.LIZ(aweme) || !CommonAdDataBaseUtils.LJLILLLLZI(aweme)) {
                AsyncQuery asyncQueryLJIIJ = this.b.LJIIJ(R.id.d_k);
                if (aweme == null || aweme.isCmtSwt() || CommonAdDataBaseUtils.LJJIL(aweme)) {
                    i = 4;
                }
                asyncQueryLJIIJ.LJJIJLIJ(i);
            }
            if (aweme != null && aweme.isDelete() && !aweme.isSoftDelete()) {
                this.b.LJIIJ(R.id.d_k).LJJIJLIJ(4);
            }
        }
        this.b.LJJ(new AObjectS503S0100000_24(this, 3));
        this.b.LJJ(new AObjectS334S0200000_24(this, view, 2));
        if (LeftHandEnlargeAb.LIZIZ(UGCMonitor.EVENT_COMMENT) && LeftHandEnlargeAb.LIZ(this.g) && (viewLJJIJL = this.b.LJIIJ(R.id.eez).LJIJJLI().LJJIJL()) != null) {
            final boolean zLIZIZ = FeedRightMenuEnlargeHelper.LIZIZ();
            Runnable runnable = new Runnable() { // from class: X.0e2J
                @Override // java.lang.Runnable
                public final void run() {
                    C1077430e2E c1077430e2E = this.a;
                    boolean z2 = zLIZIZ;
                    View view2 = viewLJJIJL;
                    c1077430e2E.getClass();
                    if (z2 || (FeedRightActionOptAB.LIZ() && c1077430e2E.h.isAd())) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ViewOnClickListenerC1072750dug(c1077430e2E));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view2, c1077430e2E.f2920O);
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view2, c1077430e2E.P);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, null);
                        view2.setClickable(false);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view2, null);
                        view2.setLongClickable(false);
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view2, null);
                    }
                }
            };
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                runnable.run();
            } else {
                TimonTransmit.android_view_View_post(viewLJJIJL, runnable);
            }
        }
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLIFFJFJJ(this.g.fragment, this.g.getAweme(), this.g.mFeedContext.feedPlayerContext());
    }
}
