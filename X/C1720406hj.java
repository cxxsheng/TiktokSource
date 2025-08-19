package X;

import X.AnonymousClass0731;
import X.C06XK;
import X.C0XNL;
import X.C1720406hj;
import X.C289910BHu;
import X.InterfaceC1716506h6;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.progressbar.ui.PlayerSeekBar;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.06hj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1720406hj implements InterfaceC1716006h1 {
    public static final int LJIIZILJ = (int) UtilityKotlinExtentionsKt.LJIIIZ(2.5f);
    public final View LIZ;
    public final View LIZIZ;
    public final PlayerSeekBar LIZJ;
    public final DataCenter LIZLLL;
    public final String LJ = "VSProgressBarWidget";
    public Disposable LJFF;
    public Disposable LJI;
    public EpisodeHighLight LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public int LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;

    @Override // X.InterfaceC1716006h1
    public final EpisodeHighLight LIZ() {
        return this.LJII;
    }

    @Override // X.InterfaceC1716006h1
    public final void release() {
        LIZLLL();
    }

    @Override // X.InterfaceC1716006h1
    public final boolean isShowing() {
        return LJII();
    }

    public final IPlayerProgressService LJFF() {
        return (IPlayerProgressService) this.LJIILJJIL.getValue();
    }

    public final View LJI() {
        return (View) this.LJIIIIZZ.getValue();
    }

    public final boolean LJII() {
        View viewLJI = LJI();
        if (viewLJI == null || viewLJI.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1716006h1
    public final void LIZIZ() {
        View view;
        View view2 = this.LIZIZ;
        if (view2 != null) {
            this.LJIILIIL = view2.getVisibility();
        }
        if (LJII() && (view = this.LIZIZ) != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1716006h1
    public final void LIZLLL() {
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        if (!LJII()) {
            return;
        }
        View viewLJI = LJI();
        if (viewLJI != null) {
            UtilityKotlinExtentionsKt.LJIJJ(viewLJI);
        }
        View view = this.LIZIZ;
        if (view != null) {
            view.setVisibility(this.LJIILIIL);
        }
    }

    public final <T extends View> T LJ(int i) {
        View view = this.LIZ;
        if (view != null) {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        }
        return null;
    }

    @Override // X.InterfaceC1716006h1
    public final void LIZJ(final C1827406yz mark) {
        boolean z;
        C06YB c06ybProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC1162704Zy<List<EpisodeHighLight>> interfaceC1162704ZyCl1;
        List<EpisodeHighLight> value;
        Object next;
        Intrinsics.checkNotNullParameter(mark, "mark");
        C06XK c06xk = (C06XK) this.LJIILLIIL.getValue();
        if (c06xk != null) {
            c06xk.resetHideTask();
        }
        if (!LJII()) {
            LIZIZ();
        }
        View view = this.LIZIZ;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIJI(view);
        }
        View viewLJI = LJI();
        if (viewLJI != null) {
            UtilityKotlinExtentionsKt.LJIJJ(viewLJI);
        }
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        IPlayerProgressService iPlayerProgressServiceLJFF = LJFF();
        if (iPlayerProgressServiceLJFF != null && iPlayerProgressServiceLJFF.getHighLightDisplayStatus() && this.LJIILL.getValue() != null) {
            z = true;
        } else {
            z = false;
        }
        Disposable disposableSubscribe = null;
        if (z) {
            C1718006hL c1718006hL = (C1718006hL) this.LJIILL.getValue();
            if (c1718006hL != null && (interfaceC1162704ZyCl1 = c1718006hL.cl1()) != null && (value = interfaceC1162704ZyCl1.getValue()) != null) {
                Iterator<T> it = value.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((EpisodeHighLight) next).description, mark.a)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                final EpisodeHighLight episodeHighLight = (EpisodeHighLight) next;
                if (episodeHighLight != null) {
                    if (!Intrinsics.areEqual(this.LJII, episodeHighLight)) {
                        TextView textView = (TextView) this.LJIIJ.getValue();
                        if (textView != null) {
                            textView.setText(episodeHighLight.description);
                        }
                        IImageModel iImageModel = episodeHighLight.image;
                        if (iImageModel != null && iImageModel.isValid()) {
                            ImageLoader.LJFF((HSImageView) this.LJIIIZ.getValue(), episodeHighLight.image);
                            View view2 = (View) this.LJIIIZ.getValue();
                            if (view2 != null) {
                                UtilityKotlinExtentionsKt.LJIL(view2);
                            }
                        } else {
                            View view3 = (View) this.LJIIIZ.getValue();
                            if (view3 != null) {
                                UtilityKotlinExtentionsKt.LJIJI(view3);
                            }
                        }
                        View view4 = (View) this.LJIIL.getValue();
                        if (view4 != null) {
                            UtilityKotlinExtentionsKt.LJJIFFI(view4, episodeHighLight.hot);
                        }
                        View viewLJI2 = LJI();
                        if (viewLJI2 != null) {
                            UtilityKotlinExtentionsKt.LJIL(viewLJI2);
                        }
                        View view5 = (View) this.LJIIJJI.getValue();
                        if (view5 != null) {
                            LayoutParamExtensionsKt.LJIIL(view5, 0);
                        }
                        View viewLJI3 = LJI();
                        if (viewLJI3 != null) {
                            viewLJI3.setAlpha(0.0f);
                        }
                        View viewLJI4 = LJI();
                        if (viewLJI4 != null) {
                            TimonTransmit.android_view_View_post(viewLJI4, new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.progressbar.highlight.MatchHighLightPopHolder$showHighLightBubbleView$1
                                public CallbackRunnable _d_p;
                                public final /* synthetic */ boolean d = true;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    int width;
                                    int width2;
                                    float mCurrentProgressLength;
                                    View view6 = this.a.LIZ;
                                    int width3 = 0;
                                    if (view6 != null) {
                                        width = view6.getWidth();
                                    } else {
                                        width = 0;
                                    }
                                    View viewLJI5 = this.a.LJI();
                                    if (viewLJI5 != null) {
                                        width2 = viewLJI5.getWidth();
                                    } else {
                                        width2 = 0;
                                    }
                                    int i = width - width2;
                                    float f = mark.n;
                                    PlayerSeekBar playerSeekBar = this.a.LIZJ;
                                    if (playerSeekBar != null) {
                                        mCurrentProgressLength = playerSeekBar.getMCurrentProgressLength();
                                    } else {
                                        mCurrentProgressLength = 1.0f;
                                    }
                                    int iCoerceIn = (int) (RangesKt___RangesKt.coerceIn(f / mCurrentProgressLength, 0.0f, 1.0f) * i);
                                    View viewLJI6 = this.a.LJI();
                                    if (viewLJI6 != null && viewLJI6.getWidth() - 7 >= 7) {
                                        int i2 = C1720406hj.LJIIZILJ;
                                        int i3 = ((int) mark.n) - iCoerceIn;
                                        View viewLJI7 = this.a.LJI();
                                        if (viewLJI7 != null) {
                                            width3 = viewLJI7.getWidth();
                                        }
                                        int iCoerceIn2 = RangesKt___RangesKt.coerceIn(i3, 7, width3 - 7) - i2;
                                        View viewLJI8 = this.a.LJI();
                                        if (viewLJI8 != null) {
                                            LayoutParamExtensionsKt.LJIIL(viewLJI8, iCoerceIn);
                                        }
                                        View view7 = (View) this.a.LJIIJJI.getValue();
                                        if (view7 != null) {
                                            LayoutParamExtensionsKt.LJIIL(view7, iCoerceIn2);
                                        }
                                        View viewLJI9 = this.a.LJI();
                                        if (viewLJI9 != null) {
                                            viewLJI9.setAlpha(1.0f);
                                        }
                                        IPlayerProgressService iPlayerProgressServiceLJFF2 = this.a.LJFF();
                                        if (iPlayerProgressServiceLJFF2 != null) {
                                            iPlayerProgressServiceLJFF2.handleProgressListener3(AnonymousClass1.INSTANCE, episodeHighLight, new Pair(1, Boolean.valueOf(this.d)));
                                            return;
                                        }
                                        return;
                                    }
                                    ALogger.e(this.a.LJ, "showHighLightBubbleView: wrong view status");
                                }

                                /* renamed from: com.bytedance.android.livesdk.chatroom.progressbar.highlight.MatchHighLightPopHolder$showHighLightBubbleView$1$1, reason: invalid class name */
                                public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<InterfaceC1716506h6, EpisodeHighLight, Pair<? extends Integer, ? extends Boolean>, Unit> {
                                    public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                                    public AnonymousClass1() {
                                        super(3, InterfaceC1716506h6.class, "onHighLightPopShow", "onHighLightPopShow(Lcom/bytedance/android/livesdkapi/depend/model/live/episode/EpisodeHighLight;Lkotlin/Pair;)V", 0);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1716506h6 interfaceC1716506h6, EpisodeHighLight episodeHighLight, Pair<? extends Integer, ? extends Boolean> pair) {
                                        invoke2(interfaceC1716506h6, episodeHighLight, (Pair<Integer, Boolean>) pair);
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(InterfaceC1716506h6 p0, EpisodeHighLight p1, Pair<Integer, Boolean> p2) {
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                        Intrinsics.checkNotNullParameter(p1, "p1");
                                        Intrinsics.checkNotNullParameter(p2, "p2");
                                        p0.V(p1, p2);
                                    }
                                }
                            });
                        }
                        this.LJII = episodeHighLight;
                    } else {
                        View viewLJI5 = LJI();
                        if (viewLJI5 != null) {
                            UtilityKotlinExtentionsKt.LJIL(viewLJI5);
                        }
                        View viewLJI6 = LJI();
                        if (viewLJI6 != null) {
                            viewLJI6.setAlpha(1.0f);
                        }
                        View viewLJI7 = LJI();
                        if (viewLJI7 != null) {
                            TimonTransmit.android_view_View_post(viewLJI7, new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.progressbar.highlight.MatchHighLightPopHolder$showHighLightBubbleView$2
                                public CallbackRunnable _d_p;
                                public final /* synthetic */ boolean c = true;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    IPlayerProgressService iPlayerProgressServiceLJFF2 = this.a.LJFF();
                                    if (iPlayerProgressServiceLJFF2 != null) {
                                        iPlayerProgressServiceLJFF2.handleProgressListener3(AnonymousClass1.INSTANCE, episodeHighLight, new Pair(1, Boolean.valueOf(this.c)));
                                    }
                                }

                                /* renamed from: com.bytedance.android.livesdk.chatroom.progressbar.highlight.MatchHighLightPopHolder$showHighLightBubbleView$2$1, reason: invalid class name */
                                public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<InterfaceC1716506h6, EpisodeHighLight, Pair<? extends Integer, ? extends Boolean>, Unit> {
                                    public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                                    public AnonymousClass1() {
                                        super(3, InterfaceC1716506h6.class, "onHighLightPopShow", "onHighLightPopShow(Lcom/bytedance/android/livesdkapi/depend/model/live/episode/EpisodeHighLight;Lkotlin/Pair;)V", 0);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1716506h6 interfaceC1716506h6, EpisodeHighLight episodeHighLight, Pair<? extends Integer, ? extends Boolean> pair) {
                                        invoke2(interfaceC1716506h6, episodeHighLight, (Pair<Integer, Boolean>) pair);
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(InterfaceC1716506h6 p0, EpisodeHighLight p1, Pair<Integer, Boolean> p2) {
                                        Intrinsics.checkNotNullParameter(p0, "p0");
                                        Intrinsics.checkNotNullParameter(p1, "p1");
                                        Intrinsics.checkNotNullParameter(p2, "p2");
                                        p0.V(p1, p2);
                                    }
                                }
                            });
                        }
                    }
                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.progressbar.highlight.MatchHighLightPopHolder$showHighLightBubbleView$onClickListener$1
                        public final /* synthetic */ boolean c = true;

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view6) {
                            ViewEventTracker.onViewClick(view6);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view6);
                            } else {
                                OperateMonitor.onClick(view6, MatchHighLightPopHolder$showHighLightBubbleView$onClickListener$1.class.getName());
                                LIZ(this, view6);
                            }
                        }

                        public static void LIZ(MatchHighLightPopHolder$showHighLightBubbleView$onClickListener$1 matchHighLightPopHolder$showHighLightBubbleView$onClickListener$1, View view6) {
                            String simpleName;
                            C06XK c06xkProvideVSPlayerViewControlService;
                            matchHighLightPopHolder$showHighLightBubbleView$onClickListener$1.a.LIZLLL();
                            IPlayerProgressService iPlayerProgressServiceLJFF2 = matchHighLightPopHolder$showHighLightBubbleView$onClickListener$1.a.LJFF();
                            if (iPlayerProgressServiceLJFF2 != null) {
                                iPlayerProgressServiceLJFF2.handleProgressListener3(AnonymousClass1.INSTANCE, episodeHighLight, new Pair(1, Boolean.valueOf(matchHighLightPopHolder$showHighLightBubbleView$onClickListener$1.c)));
                            }
                            IPlayerProgressService iPlayerProgressServiceLJFF3 = matchHighLightPopHolder$showHighLightBubbleView$onClickListener$1.a.LJFF();
                            if (iPlayerProgressServiceLJFF3 != null) {
                                iPlayerProgressServiceLJFF3.seekTo(episodeHighLight.location * 1000);
                            }
                            IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
                            if (iVSPlayerService != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(matchHighLightPopHolder$showHighLightBubbleView$onClickListener$1.a.LIZLLL)) != null) {
                                c06xkProvideVSPlayerViewControlService.resetHideTask();
                            }
                            PluginProperty<Integer> pluginProperty = AnonymousClass0731.LJIJ;
                            pluginProperty.getClass();
                            C289910BHu.LJ(pluginProperty, 0);
                            PluginProperty<Long> pluginProperty2 = AnonymousClass0731.LJIJI;
                            pluginProperty2.getClass();
                            C289910BHu.LJ(pluginProperty2, 0L);
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(matchHighLightPopHolder$showHighLightBubbleView$onClickListener$1.toString());
                                    sb.append(',');
                                    if (view6 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view6.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.pro35.highlight.MatchHighLightPopHolder$showHighLightBubbleView$onClickListener$1", "com_bytedance_android_livesdk_chatroom_progressbar_highlight_MatchHighLightPopHolder$showHighLightBubbleView$onClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }

                        /* renamed from: com.bytedance.android.livesdk.chatroom.progressbar.highlight.MatchHighLightPopHolder$showHighLightBubbleView$onClickListener$1$1, reason: invalid class name */
                        public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<InterfaceC1716506h6, EpisodeHighLight, Pair<? extends Integer, ? extends Boolean>, Unit> {
                            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                            public AnonymousClass1() {
                                super(3, InterfaceC1716506h6.class, "onHighLightPopClick", "onHighLightPopClick(Lcom/bytedance/android/livesdkapi/depend/model/live/episode/EpisodeHighLight;Lkotlin/Pair;)V", 0);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1716506h6 interfaceC1716506h6, EpisodeHighLight episodeHighLight, Pair<? extends Integer, ? extends Boolean> pair) {
                                invoke2(interfaceC1716506h6, episodeHighLight, (Pair<Integer, Boolean>) pair);
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(InterfaceC1716506h6 p0, EpisodeHighLight p1, Pair<Integer, Boolean> p2) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                                Intrinsics.checkNotNullParameter(p1, "p1");
                                Intrinsics.checkNotNullParameter(p2, "p2");
                                p0.T(p1, p2);
                            }
                        }
                    };
                    View viewLJI8 = LJI();
                    if (viewLJI8 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJI8, onClickListener);
                    }
                }
            }
            String str = this.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showHighLightBubbleView: can not find highLightItem for ");
            sb.append(mark.a);
            ALogger.e(str, StringBuilderCache.release(sb));
            this.LJII = null;
            return;
        }
        C06XK c06xkProvideVSPlayerViewControlService = ((IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class)).provideVSPlayerViewControlService(this.LIZLLL);
        if (c06xkProvideVSPlayerViewControlService != null && (c06ybProvideContext = c06xkProvideVSPlayerViewControlService.provideContext()) != null && (interfaceC1162204ZtCl1 = c06ybProvideContext.cl1()) != null && (observableOnValueChanged = interfaceC1162204ZtCl1.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 223), 134));
        }
        this.LJFF = disposableSubscribe;
        Observable<Long> observableTimer = Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LJI = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 224), 134));
    }

    public C1720406hj(View view, View view2, PlayerSeekBar playerSeekBar, DataCenter dataCenter) {
        this.LIZ = view;
        this.LIZIZ = view2;
        this.LIZJ = playerSeekBar;
        this.LIZLLL = dataCenter;
        new CompositeDisposable();
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 91));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 90));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 92));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 88));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS834S0100000_3(this, 89));
        this.LJIILIIL = 8;
        this.LJIILJJIL = C18444074d.LIZ(new ALambdaS834S0100000_3(this, 87));
        this.LJIILL = C18444074d.LIZ(new ALambdaS834S0100000_3(this, 93));
        this.LJIILLIIL = C18444074d.LIZ(new ALambdaS834S0100000_3(this, 86));
    }
}
