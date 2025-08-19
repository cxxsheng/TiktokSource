package X;

import Y.ACListenerS25S0400000_44;
import Y.AObserverS272S0100000_44;
import android.content.Context;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ForegroundActivityMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.AdStyleTemplateData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.playable.interactive.service.InteractivePlayableServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.196S, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class C196S extends AbstractC215261196a {
    public RunnableC215262196b f;
    public boolean g;
    public AdFeedUIControlVM h;
    public final AObserverS272S0100000_44 i;
    public FeedItemFragmentVM j;
    public final ACListenerS25S0400000_44 k;

    @Override // X.AbstractC215261196a
    public final void LJFF() {
        this.b.LJI = false;
        this.g = false;
        this.c.LIZJ();
    }

    @Override // X.AbstractC215261196a
    public final void LJ() {
        C1673830tYA<C1673230tXC> c1673830tYA;
        this.e.setVisibility(8);
        AdFeedUIControlVM adFeedUIControlVM = this.h;
        if (adFeedUIControlVM != null && (c1673830tYA = adFeedUIControlVM.h) != null) {
            c1673830tYA.removeObserver(this.i);
        }
    }

    public final boolean LJIIL() {
        if (this.c.LJIILIIL() != 2 && this.c.LJIILIIL() != 4 && this.c.LJIILIIL() != 3) {
            return false;
        }
        return true;
    }

    public boolean LJIILIIL() {
        AdStyleTemplateData adStyleTemplateData = this.b.LJIIL;
        if (adStyleTemplateData != null && adStyleTemplateData.getAnimationType() == 1) {
            return true;
        }
        AdStyleTemplateData adStyleTemplateData2 = this.b.LJIIL;
        if (adStyleTemplateData2 != null && adStyleTemplateData2.getAnimationType() == 3) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC215261196a
    public final void LJI() {
        float f;
        int i = this.b.LIZLLL;
        if (!this.g && (!LJIILIIL() || C193E.LIZ(this.d))) {
            i = this.b.LIZJ;
            f = 1.0f;
        } else {
            f = 0.6f;
        }
        this.c.LJIIIIZZ(f, i, 0);
    }

    @Override // X.AbstractC215261196a
    public final void LJII() {
        CharSequence charSequenceLJI = this.b.LIZIZ;
        if (AwemeRawAdExtensions.LJIIIIZZ(this.d) && CommonAdDataBaseUtils.LJJJJJL(this.a.getEventType()) && (charSequenceLJI = C877410YNk.LJI(this.a.getContext(), AwemeRawAdExtensions.LIZIZ(this.d), ContextCompat.getDrawable(this.a.getContext(), R.drawable.__res_0x7f081f87))) == null) {
            charSequenceLJI = this.b.LIZIZ;
        }
        Aweme aweme = this.d;
        if (aweme != null && AwemeRawAdExtensions.LJII(aweme)) {
            InterfaceC215275196o interfaceC215275196o = this.c;
            Intrinsics.checkNotNull(interfaceC215275196o, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.IDownloadNativeButtonComponentView");
            ((InterfaceC215281196u) interfaceC215275196o).LJIILL(charSequenceLJI);
            return;
        }
        this.c.setText(charSequenceLJI);
    }

    public final int LJIIJJI() {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo awemeSplashInfoLJIILLIIL;
        AwemeSplashInfo.NewStyleInfo newStyleInfo;
        AwemeSplashInfo awemeSplashInfoLJIILLIIL2;
        AwemeSplashInfo.ClickArea clickArea;
        if (LJIIL() || CommonAdDataBaseUtils.LJJLJ(this.d) || CommonAdDataBaseUtils.LJJJIL(this.d)) {
            return 0;
        }
        if ((CommonAdDataBaseUtils.LJJJ(this.d) && !CommonAdDataBaseUtils.LJJJI(this.d) && (awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(this.d)) != null && (newStyleInfo = awemeSplashInfoLJIILLIIL.getNewStyleInfo()) != null && newStyleInfo.isEcommerceCircleStyle() && (awemeSplashInfoLJIILLIIL2 = CommonAdDataBaseUtils.LJIILLIIL(this.d)) != null && (clickArea = awemeSplashInfoLJIILLIIL2.getClickArea()) != null && clickArea.getStyleEdition() == 2) || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.d)) == null) {
            return 0;
        }
        return awemeRawAdLIZIZ.getShowButtonSeconds() * 1000;
    }

    @Override // X.AbstractC215261196a
    public void LIZJ() {
        int iLJIIJJI;
        long showButtonColorSeconds;
        AdStyleTemplateData adStyleTemplateData;
        AdStyleTemplateData adStyleTemplateData2;
        C1673830tYA<C1673230tXC> c1673830tYA;
        LJII();
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        AdFeedUIControlVM adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ(fragment);
        this.h = adFeedUIControlVMLIZ;
        if (adFeedUIControlVMLIZ != null && (c1673830tYA = adFeedUIControlVMLIZ.h) != null) {
            c1673830tYA.observe(fragment, this.i, false);
        }
        FeedItemFragmentVM feedItemFragmentVM = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ.get(FeedItemFragmentVM.class);
        }
        this.j = feedItemFragmentVM;
        C196U c196u = this.b;
        if (c196u.LJIIJJI) {
            iLJIIJJI = 0;
        } else {
            iLJIIJJI = LJIIJJI();
        }
        c196u.LJ = iLJIIJJI;
        C196U c196u2 = this.b;
        if (AwemeRawAdExtensions.LIZIZ(this.d) != null) {
            showButtonColorSeconds = r0.getShowButtonColorSeconds() * 1000;
        } else {
            showButtonColorSeconds = 0;
        }
        Aweme aweme = this.d;
        if (aweme != null && aweme.isAd() && (((adStyleTemplateData = this.b.LJIIL) != null && adStyleTemplateData.getAnimationType() == 3) || ((adStyleTemplateData2 = this.b.LJIIL) != null && adStyleTemplateData2.getAnimationType() == 1))) {
            long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(showButtonColorSeconds, LJIIJJI());
            long j = this.b.LJ;
            if (jCoerceAtLeast > j) {
                showButtonColorSeconds = jCoerceAtLeast - j;
            }
        }
        c196u2.LJFF = showButtonColorSeconds;
        this.e.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, this.k);
        this.b.LJIILIIL = this.k;
    }

    public final void LJIIIZ(final Runnable runnable) {
        if (runnable == null || !ViewCompat.isAttachedToWindow(this.e)) {
            return;
        }
        if (ViewUtils.LJII(this.e) && !AppMonitor.INSTANCE.isAppBackground() && ForegroundActivityMonitor.LIZ(this.b.LIZIZ()) != 2) {
            runnable.run();
        } else {
            TimonTransmit.android_view_View_postDelayed(this.e, new Runnable() { // from class: X.1971
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIIZ(runnable);
                }
            }, 100L);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.196b] */
    public final void LJIIJ(long j) {
        if (this.g) {
            return;
        }
        RunnableC215262196b runnableC215262196b = this.f;
        if (runnableC215262196b != null) {
            QmiHandler.removeCallbacks2(this.a.LJIIIIZZ(0, null), runnableC215262196b);
        }
        if (this.f == null) {
            this.f = new Runnable() { // from class: X.196b
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Lazy lazy = ComponentTraceHelper.LIZ;
                    ComponentTraceHelper.LJFF(this.a.d, AdFeedComponentEnum.NATIVE_BUTTON_V2, 4, null);
                    if (!this.a.LJIIL()) {
                        C196S c196s = this.a;
                        c196s.c.LJIIIIZZ(1.0f, c196s.b.LIZJ, 300);
                        this.a.g = true;
                        InteractivePlayableServiceImpl.LJI().LIZIZ(this.a.d, true);
                    }
                }
            };
        }
        TimonTransmit.android_view_View_postDelayed(this.e, this.f, j);
    }

    @Override // X.AbstractC215261196a
    public void LJIIIIZZ(final InterfaceC951730alU interfaceC951730alU) {
        QLiveData<VideoItemParams> qLiveData;
        VideoItemParams value = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(this.a.getFragment(), null, true);
        if (viewModelProviderLIZ != null) {
            ((C1573050qvc) viewModelProviderLIZ.get(C1573050qvc.class)).a.setValue(new C20288214Jx("NativeButton", ""));
        }
        if (!this.b.LJI && this.e.getVisibility() != 8) {
            C21426618mT.LIZ("NativeButton", "执行实际展示逻辑");
            Aweme aweme = this.d;
            int i = 0;
            if (aweme != null && aweme.isAd()) {
                LJIIIZ(new Runnable() { // from class: X.196O
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C21404918iy c21404918iy;
                        boolean z;
                        String searchKeyWord;
                        IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
                        Context context = this.a.a.getContext();
                        C146D c146d = this.a.a;
                        InterfaceC951730alU interfaceC951730alU2 = interfaceC951730alU;
                        if (interfaceC951730alU2 instanceof C21404918iy) {
                            c21404918iy = (C21404918iy) interfaceC951730alU2;
                        } else {
                            c21404918iy = null;
                        }
                        if (c21404918iy != null) {
                            z = c21404918iy.LIZ;
                        } else {
                            z = false;
                        }
                        iFeedRawAdLogServiceLJLLI.LJJJZ(context, c146d, z);
                        InteractivePlayableServiceImpl.LJI().LIZIZ(this.a.d, false);
                        if (CommonAdDataBaseUtils.LJJJJJL(this.a.a.getEventType())) {
                            C877950YPm c877950YPm = C877950YPm.LIZ;
                            Aweme aweme2 = this.a.d;
                            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
                            if (awemeRawAdLIZIZ == null || (searchKeyWord = awemeRawAdLIZIZ.getSearchKeyWord()) == null) {
                                searchKeyWord = "";
                            }
                            String strLJIIIIZZ = C877410YNk.LJIIIIZZ(this.a.d);
                            c877950YPm.getClass();
                            C877950YPm.LIZLLL(searchKeyWord, 1, aweme2, strLJIIIIZZ);
                        }
                    }
                });
            }
            if (!this.b.LJIIJJI) {
                i = 300;
            }
            this.c.LJIIIZ(i);
            Aweme aweme2 = this.d;
            String eventType = this.a.getEventType();
            FeedItemFragmentVM feedItemFragmentVM = this.j;
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.H0) != null) {
                value = qLiveData.getValue();
            }
            C1678560tfn.LIZ("mp_show", aweme2, eventType, value);
            this.b.LJI = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C196S(C146D provider, C196U buttonData, InterfaceC215275196o nativeButtonComponentView) {
        super(provider, buttonData, nativeButtonComponentView);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
        Intrinsics.checkNotNullParameter(nativeButtonComponentView, "nativeButtonComponentView");
        this.i = new AObserverS272S0100000_44(nativeButtonComponentView, 2);
        this.k = new ACListenerS25S0400000_44(this, provider, buttonData, nativeButtonComponentView, 0);
    }
}
