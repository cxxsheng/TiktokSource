package X;

import Y.AConsumerS116S0100000_29;
import Y.AObserverS259S0100000_29;
import Y.AObserverS272S0100000_44;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ad.base.component.AdSelectDelay2FirstFrame;
import com.ss.android.ugc.aweme.ad.base.component.AdSelectDelay2FirstFramePythiaOpt;
import com.ss.android.ugc.aweme.ad.base.component.AdSelectDelay2SecondFrame;
import com.ss.android.ugc.aweme.ad.base.component.AdSelectDelayIgnoreTopView;
import com.ss.android.ugc.aweme.ad.base.exp.AdLiveDataObserveScatterExp;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.base.settings.BaseFeedLifecycleExperiment;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.commercialize.feed.lifecycle.AdFeedPlayerDelegate;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.pythia.PythiaPerfLevel;
import com.ss.android.ugc.aweme.share.viewmodel.FeedPanelStateViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18iN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21401218iN implements InterfaceC21402318iY {
    public final FragmentActivity LIZ;
    public final IFeedViewHolder LIZIZ;
    public final Fragment LIZJ;
    public final Fragment LIZLLL;
    public final InterfaceC21401718iS LJ;
    public final C1673740tY1 LJFF;
    public final AdFeedUIControlVM LJI;
    public final AnonymousClass1911 LJII;
    public final Disposable LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final C21401618iR LJIIJ;
    public volatile boolean LJIIJJI;
    public int LJIIL;
    public final HashMap<String, Integer> LJIILIIL;
    public volatile boolean LJIILJJIL;
    public boolean LJIILL;
    public final AtomicInteger LJIILLIIL;

    @Override // X.InterfaceC21402318iY
    public final void LIZLLL() {
        C1673830tYA<Boolean> c1673830tYA;
        C1673740tY1 c1673740tY1 = this.LJFF;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.i) != null) {
            c1673830tYA.setValue(Boolean.TRUE);
        }
    }

    public final AdFeedPlayerDelegate LJI() {
        return (AdFeedPlayerDelegate) this.LJIIIZ.getValue();
    }

    @Override // X.InterfaceC21402318iY
    public final void LIZIZ() {
        Long creativeId;
        AwemeRawAd awemeRawAdLIZIZ;
        Disposable disposable;
        Lifecycle lifecycle;
        C1673830tYA<Boolean> c1673830tYA;
        String aid;
        AwemeRawAd awemeRawAdLIZIZ2;
        Aweme aweme = this.LJ.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            creativeId = awemeRawAdLIZIZ2.getCreativeId();
        } else {
            creativeId = null;
        }
        if (creativeId != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatch Destroy event, awemeId:");
            Aweme aweme2 = this.LJ.getAweme();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(", cid:");
            sb.append(creativeId);
            AdALogHelper.LJIIIIZZ("AdFeedLifecycleDelegate", StringBuilderCache.release(sb));
        }
        Lazy lazy = ComponentTraceHelper.LIZ;
        Aweme aweme3 = this.LJ.getAweme();
        if (aweme3 != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3);
        } else {
            awemeRawAdLIZIZ = null;
        }
        ComponentTraceHelper.LJIIIZ(awemeRawAdLIZIZ, "AdFeedLifecycleDelegate", ComponentTraceHelper.CommonProcess.DESTROY.getProcess(), null);
        C1673740tY1 c1673740tY1 = this.LJFF;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.h) != null) {
            c1673830tYA.setValue(Boolean.TRUE);
        }
        Disposable disposable2 = this.LJIIIIZZ;
        if ((disposable2 == null || !disposable2.isDisposed()) && (disposable = this.LJIIIIZZ) != null) {
            disposable.dispose();
        }
        LJI().LJII();
        if (ViewLeakFixV3.LIZ()) {
            lifecycle = this.LIZJ.getLifecycle();
        } else {
            lifecycle = this.LIZ.getLifecycle();
        }
        Intrinsics.checkNotNull(lifecycle);
        lifecycle.removeObserver(this.LJIIJ);
    }

    @Override // X.InterfaceC21402318iY
    public final void LJ() {
        String aid;
        Long creativeId;
        AwemeRawAd awemeRawAdLIZIZ;
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        AwemeRawAd awemeRawAdLIZIZ2;
        AdFeedPlayerVM adFeedPlayerVM;
        C1673830tYA<String> c1673830tYA3;
        C1673830tYA<Boolean> c1673830tYA4;
        AwemeRawAd awemeRawAdLIZIZ3;
        Aweme aweme = this.LJ.getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        Aweme aweme2 = this.LJ.getAweme();
        if (aweme2 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            creativeId = awemeRawAdLIZIZ3.getCreativeId();
        } else {
            creativeId = null;
        }
        if (creativeId != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatch UnBind event, awemeId:");
            sb.append(aid);
            sb.append(", cid:");
            sb.append(creativeId);
            AdALogHelper.LJIIIIZZ("AdFeedLifecycleDelegate", StringBuilderCache.release(sb));
        }
        if (this.LJIIJJI) {
            if (creativeId != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("on Select state,about to UnBind, need re-send UnSelect event!!, awemeId:");
                sb2.append(aid);
                sb2.append(", cid:");
                sb2.append(creativeId);
                AdALogHelper.LIZJ("AdFeedLifecycleDelegate", StringBuilderCache.release(sb2));
            }
            LJIIIIZZ(false);
        }
        if (AdLiveDataObserveScatterExp.LIZIZ("isViewHolderSelect") != -1) {
            Lazy lazy = ComponentTraceHelper.LIZ;
            Aweme aweme3 = this.LJ.getAweme();
            if (aweme3 != null) {
                awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3);
            } else {
                awemeRawAdLIZIZ2 = null;
            }
            ComponentTraceHelper.LJIIIZ(awemeRawAdLIZIZ2, "AdFeedLifecycleDelegate", ComponentTraceHelper.CommonProcess.UN_SELECT_UN_BIND.getProcess(), null);
            C1673740tY1 c1673740tY1 = this.LJFF;
            if (c1673740tY1 != null && (c1673830tYA4 = c1673740tY1.d) != null) {
                c1673830tYA4.LIZIZ(true);
            }
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(this.LIZJ, null, true);
            if (viewModelProviderLIZ != null && (adFeedPlayerVM = (AdFeedPlayerVM) viewModelProviderLIZ.get(AdFeedPlayerVM.class)) != null && (c1673830tYA3 = adFeedPlayerVM.d) != null) {
                c1673830tYA3.LIZIZ(false);
            }
        }
        Lazy lazy2 = ComponentTraceHelper.LIZ;
        Aweme aweme4 = this.LJ.getAweme();
        if (aweme4 != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4);
        } else {
            awemeRawAdLIZIZ = null;
        }
        ComponentTraceHelper.LJIIIZ(awemeRawAdLIZIZ, "AdFeedLifecycleDelegate", ComponentTraceHelper.CommonProcess.UN_BIND.getProcess(), null);
        C1673740tY1 c1673740tY12 = this.LJFF;
        if (c1673740tY12 != null && (c1673830tYA2 = c1673740tY12.b) != null) {
            c1673830tYA2.setValue(Boolean.FALSE);
        }
        LJI().LJII();
        C1673740tY1 c1673740tY13 = this.LJFF;
        if (c1673740tY13 != null && (c1673830tYA = c1673740tY13.c) != null) {
            c1673830tYA.setValue(Boolean.FALSE);
        }
        if (this.LJIILLIIL.get() != -1) {
            this.LJIILLIIL.set(-1);
        }
    }

    @Override // X.InterfaceC21402318iY
    public final void LIZ() {
        Long creativeId;
        QPlayVM qPlayVM;
        AwemeRawAd awemeRawAdLIZIZ;
        AdFeedPlayerVM adFeedPlayerVM;
        C1673830tYA<String> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        C1673830tYA<Boolean> c1673830tYA3;
        C1673830tYA<Boolean> c1673830tYA4;
        C1673830tYA<Boolean> c1673830tYA5;
        String aid;
        AwemeRawAd awemeRawAdLIZIZ2;
        Aweme aweme = this.LJ.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            creativeId = awemeRawAdLIZIZ2.getCreativeId();
        } else {
            creativeId = null;
        }
        if (creativeId != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatch Bind event, awemeId:");
            Aweme aweme2 = this.LJ.getAweme();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(", cid:");
            sb.append(creativeId);
            AdALogHelper.LJIIIIZZ("AdFeedLifecycleDelegate", StringBuilderCache.release(sb));
        }
        C1673740tY1 c1673740tY1 = this.LJFF;
        if (c1673740tY1 != null && (c1673830tYA5 = c1673740tY1.i) != null) {
            c1673830tYA5.setValue(Boolean.FALSE);
        }
        C1673740tY1 c1673740tY12 = this.LJFF;
        if (c1673740tY12 != null && (c1673830tYA4 = c1673740tY12.b) != null) {
            c1673830tYA4.setValue(Boolean.TRUE);
        }
        AdFeedPlayerDelegate adFeedPlayerDelegateLJI = LJI();
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(adFeedPlayerDelegateLJI.LIZJ, null, true);
        if (viewModelProviderLIZ != null) {
            qPlayVM = (QPlayVM) viewModelProviderLIZ.get(QPlayVM.class);
        } else {
            qPlayVM = null;
        }
        adFeedPlayerDelegateLJI.LJII = qPlayVM;
        if (qPlayVM != null) {
            qPlayVM.c.observe(adFeedPlayerDelegateLJI.LIZIZ, (Observer) adFeedPlayerDelegateLJI.LJIIJ.getValue());
            qPlayVM.e.observe(adFeedPlayerDelegateLJI.LIZIZ, (Observer) adFeedPlayerDelegateLJI.LJIILIIL.getValue());
            qPlayVM.mPausePlay.observe(adFeedPlayerDelegateLJI.LIZIZ, (Observer) adFeedPlayerDelegateLJI.LJIILJJIL.getValue());
            qPlayVM.f.observe(adFeedPlayerDelegateLJI.LIZIZ, (Observer) adFeedPlayerDelegateLJI.LJIILL.getValue());
            qPlayVM.h.observe(adFeedPlayerDelegateLJI.LIZIZ, (Observer) adFeedPlayerDelegateLJI.LJIILLIIL.getValue());
            qPlayVM.f10002m.observe(adFeedPlayerDelegateLJI.LIZIZ, (Observer) adFeedPlayerDelegateLJI.LJIIZILJ.getValue());
            qPlayVM.l.observe(adFeedPlayerDelegateLJI.LIZIZ, (Observer) adFeedPlayerDelegateLJI.LJIJ.getValue());
            qPlayVM.n.observe(adFeedPlayerDelegateLJI.LIZIZ, (Observer) adFeedPlayerDelegateLJI.LJIJI.getValue());
            qPlayVM.q.observe(adFeedPlayerDelegateLJI.LIZIZ, (Observer) adFeedPlayerDelegateLJI.LJIJJ.getValue());
            if (((Boolean) AdSelectDelay2SecondFrame.LIZ.getValue()).booleanValue()) {
                C20091913cg.LJIJI.LJIILL.LIZIZ(adFeedPlayerDelegateLJI.LJIIJJI);
            }
        }
        C1673740tY1 c1673740tY13 = this.LJFF;
        if (c1673740tY13 != null && (c1673830tYA3 = c1673740tY13.c) != null) {
            c1673830tYA3.setValue(Boolean.TRUE);
        }
        boolean z = false;
        this.LJIIL = 0;
        this.LJIILJJIL = false;
        if (((Boolean) AdSelectDelayIgnoreTopView.LIZ.getValue()).booleanValue() && CommonAdDataBaseUtils.LJJJ(this.LJ.getAweme())) {
            z = true;
        }
        C1673740tY1 c1673740tY14 = this.LJFF;
        if (c1673740tY14 != null && (c1673830tYA2 = c1673740tY14.d) != null) {
            c1673830tYA2.e = z;
        }
        ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(this.LIZJ, null, true);
        if (viewModelProviderLIZ2 != null && (adFeedPlayerVM = (AdFeedPlayerVM) viewModelProviderLIZ2.get(AdFeedPlayerVM.class)) != null && (c1673830tYA = adFeedPlayerVM.d) != null) {
            c1673830tYA.e = z;
        }
        Aweme aweme3 = this.LJ.getAweme();
        if (aweme3 != null && aweme3.isAd()) {
            Lazy lazy = ComponentTraceHelper.LIZ;
            InterfaceC929310aBK interfaceC929310aBKLIZIZ = ComponentTraceHelper.LIZIZ();
            if (interfaceC929310aBKLIZIZ != null) {
                interfaceC929310aBKLIZIZ.LIZIZ(new C938260aPl(aweme3));
            }
            ComponentTraceHelper.LIZ(AwemeRawAdExtensions.LIZIZ(aweme3), "AdFeedLifecycleDelegate");
            Aweme aweme4 = this.LJ.getAweme();
            if (aweme4 != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4);
            } else {
                awemeRawAdLIZIZ = null;
            }
            ComponentTraceHelper.LJIIIZ(awemeRawAdLIZIZ, "AdFeedLifecycleDelegate", ComponentTraceHelper.CommonProcess.BIND.getProcess(), null);
        }
    }

    public final void LJII(boolean z) {
        C1673740tY1 c1673740tY1;
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        LIZJ(null, z);
        C1673740tY1 c1673740tY12 = this.LJFF;
        if ((c1673740tY12 == null || (c1673830tYA2 = c1673740tY12.p) == null || !Intrinsics.areEqual(c1673830tYA2.getValue(), Boolean.valueOf(z))) && (c1673740tY1 = this.LJFF) != null && (c1673830tYA = c1673740tY1.p) != null) {
            c1673830tYA.setValue(Boolean.valueOf(z));
        }
    }

    public final void LJIIIZ(boolean z) {
        C1673830tYA<Boolean> c1673830tYA;
        LIZJ(null, z);
        C1673740tY1 c1673740tY1 = this.LJFF;
        if (c1673740tY1 == null || (c1673830tYA = c1673740tY1.d) == null || !Intrinsics.areEqual(c1673830tYA.getValue(), Boolean.TRUE) || Intrinsics.areEqual(this.LJFF.q.getValue(), Boolean.valueOf(z))) {
            return;
        }
        this.LJFF.q.setValue(Boolean.valueOf(z));
    }

    public final void LJIIIIZZ(final boolean z) {
        C1673830tYA<C2133008Hd> c1673830tYA;
        C1673830tYA<String> c1673830tYA2;
        C1673830tYA<String> c1673830tYA3;
        C1673830tYA<C01LG> c1673830tYA4;
        C1673830tYA<String> c1673830tYA5;
        C1673830tYA<String> c1673830tYA6;
        C1673830tYA<String> c1673830tYA7;
        AdFeedUIControlVM adFeedUIControlVM;
        C1673830tYA<C21401518iQ> c1673830tYA8;
        C21401518iQ value;
        C1673830tYA<Boolean> c1673830tYA9;
        C1673830tYA<Boolean> c1673830tYA10;
        C1673830tYA<Boolean> c1673830tYA11;
        C1673830tYA<C929260aBF> c1673830tYA12;
        C1673830tYA<C2133008Hd> c1673830tYA13;
        C1673830tYA<String> c1673830tYA14;
        C1673830tYA<String> c1673830tYA15;
        C1673830tYA<C01LG> c1673830tYA16;
        C1673830tYA<String> c1673830tYA17;
        C1673830tYA<String> c1673830tYA18;
        C1673830tYA<String> c1673830tYA19;
        AdFeedPlayerDelegate adFeedPlayerDelegateLJI = LJI();
        AdFeedPlayerVM adFeedPlayerVMLJ = adFeedPlayerDelegateLJI.LJ();
        if (adFeedPlayerVMLJ != null) {
            adFeedPlayerVMLJ.B = 0;
        }
        if (z) {
            adFeedPlayerDelegateLJI.LJJIIJ = new ArrayList<>();
            AdFeedPlayerVM adFeedPlayerVMLJ2 = adFeedPlayerDelegateLJI.LJ();
            if (adFeedPlayerVMLJ2 != null) {
                adFeedPlayerVMLJ2.C = adFeedPlayerDelegateLJI;
            }
            AdFeedPlayerVM adFeedPlayerVMLJ3 = adFeedPlayerDelegateLJI.LJ();
            if (adFeedPlayerVMLJ3 != null && (c1673830tYA19 = adFeedPlayerVMLJ3.f8460m) != null) {
                c1673830tYA19.observe(adFeedPlayerDelegateLJI.LIZIZ, (Observer) adFeedPlayerDelegateLJI.LJIJJLI.getValue(), false);
            }
            AdFeedPlayerVM adFeedPlayerVMLJ4 = adFeedPlayerDelegateLJI.LJ();
            if (adFeedPlayerVMLJ4 != null && (c1673830tYA18 = adFeedPlayerVMLJ4.n) != null) {
                c1673830tYA18.observe(adFeedPlayerDelegateLJI.LIZIZ, (Observer) adFeedPlayerDelegateLJI.LJIL.getValue(), false);
            }
            AdFeedPlayerVM adFeedPlayerVMLJ5 = adFeedPlayerDelegateLJI.LJ();
            if (adFeedPlayerVMLJ5 != null && (c1673830tYA17 = adFeedPlayerVMLJ5.o) != null) {
                c1673830tYA17.observe(adFeedPlayerDelegateLJI.LIZIZ, (Observer) adFeedPlayerDelegateLJI.LJJ.getValue(), false);
            }
            AdFeedPlayerVM adFeedPlayerVMLJ6 = adFeedPlayerDelegateLJI.LJ();
            if (adFeedPlayerVMLJ6 != null && (c1673830tYA16 = adFeedPlayerVMLJ6.p) != null) {
                c1673830tYA16.observe(adFeedPlayerDelegateLJI.LIZIZ, (Observer) adFeedPlayerDelegateLJI.LJJI.getValue(), false);
            }
            AdFeedPlayerVM adFeedPlayerVMLJ7 = adFeedPlayerDelegateLJI.LJ();
            if (adFeedPlayerVMLJ7 != null && (c1673830tYA15 = adFeedPlayerVMLJ7.q) != null) {
                c1673830tYA15.observe(adFeedPlayerDelegateLJI.LIZIZ, (Observer) adFeedPlayerDelegateLJI.LJJIFFI.getValue(), false);
            }
            AdFeedPlayerVM adFeedPlayerVMLJ8 = adFeedPlayerDelegateLJI.LJ();
            if (adFeedPlayerVMLJ8 != null && (c1673830tYA14 = adFeedPlayerVMLJ8.r) != null) {
                c1673830tYA14.observe(adFeedPlayerDelegateLJI.LIZIZ, (Observer) adFeedPlayerDelegateLJI.LJJII.getValue(), false);
            }
            AdFeedPlayerVM adFeedPlayerVMLJ9 = adFeedPlayerDelegateLJI.LJ();
            if (adFeedPlayerVMLJ9 != null && (c1673830tYA13 = adFeedPlayerVMLJ9.x) != null) {
                c1673830tYA13.observe(adFeedPlayerDelegateLJI.LIZIZ, (Observer) adFeedPlayerDelegateLJI.LJJIII.getValue(), false);
            }
        } else {
            AdFeedPlayerVM adFeedPlayerVMLJ10 = adFeedPlayerDelegateLJI.LJ();
            if (adFeedPlayerVMLJ10 != null && (c1673830tYA7 = adFeedPlayerVMLJ10.f8460m) != null) {
                c1673830tYA7.removeObserver((Observer) adFeedPlayerDelegateLJI.LJIJJLI.getValue());
            }
            AdFeedPlayerVM adFeedPlayerVMLJ11 = adFeedPlayerDelegateLJI.LJ();
            if (adFeedPlayerVMLJ11 != null && (c1673830tYA6 = adFeedPlayerVMLJ11.n) != null) {
                c1673830tYA6.removeObserver((Observer) adFeedPlayerDelegateLJI.LJIL.getValue());
            }
            AdFeedPlayerVM adFeedPlayerVMLJ12 = adFeedPlayerDelegateLJI.LJ();
            if (adFeedPlayerVMLJ12 != null && (c1673830tYA5 = adFeedPlayerVMLJ12.o) != null) {
                c1673830tYA5.removeObserver((Observer) adFeedPlayerDelegateLJI.LJJ.getValue());
            }
            AdFeedPlayerVM adFeedPlayerVMLJ13 = adFeedPlayerDelegateLJI.LJ();
            if (adFeedPlayerVMLJ13 != null && (c1673830tYA4 = adFeedPlayerVMLJ13.p) != null) {
                c1673830tYA4.removeObserver((Observer) adFeedPlayerDelegateLJI.LJJI.getValue());
            }
            AdFeedPlayerVM adFeedPlayerVMLJ14 = adFeedPlayerDelegateLJI.LJ();
            if (adFeedPlayerVMLJ14 != null && (c1673830tYA3 = adFeedPlayerVMLJ14.q) != null) {
                c1673830tYA3.removeObserver((Observer) adFeedPlayerDelegateLJI.LJJIFFI.getValue());
            }
            AdFeedPlayerVM adFeedPlayerVMLJ15 = adFeedPlayerDelegateLJI.LJ();
            if (adFeedPlayerVMLJ15 != null && (c1673830tYA2 = adFeedPlayerVMLJ15.r) != null) {
                c1673830tYA2.removeObserver((Observer) adFeedPlayerDelegateLJI.LJJII.getValue());
            }
            AdFeedPlayerVM adFeedPlayerVMLJ16 = adFeedPlayerDelegateLJI.LJ();
            if (adFeedPlayerVMLJ16 != null && (c1673830tYA = adFeedPlayerVMLJ16.x) != null) {
                c1673830tYA.removeObserver((Observer) adFeedPlayerDelegateLJI.LJJIII.getValue());
            }
            AdFeedPlayerVM adFeedPlayerVMLJ17 = adFeedPlayerDelegateLJI.LJ();
            if (adFeedPlayerVMLJ17 != null) {
                adFeedPlayerVMLJ17.C = null;
            }
        }
        C1673740tY1 c1673740tY1 = this.LJFF;
        if (c1673740tY1 != null && (c1673830tYA12 = c1673740tY1.j) != null) {
            c1673830tYA12.setValue(new C929260aBF(z, 5));
        }
        if (!this.LIZJ.isResumed()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AdFeedLifecycleDelegate_onSelectChanged");
            transmitHandler.post(new Runnable() { // from class: X.18iO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AdFeedUIControlVM adFeedUIControlVM2;
                    C1673830tYA<C21401518iQ> c1673830tYA20;
                    C21401518iQ value2;
                    C1673830tYA<Boolean> c1673830tYA21;
                    C1673830tYA<Boolean> c1673830tYA22;
                    C1673830tYA<Boolean> c1673830tYA23;
                    this.a.LJI().getClass();
                    AdFeedPlayerDelegate.LIZJ("clearTask");
                    if ((BaseFeedLifecycleExperiment.LIZ() == 0 || BaseFeedLifecycleExperiment.LIZ() == 2) && !z && (adFeedUIControlVM2 = this.a.LJI) != null && (c1673830tYA20 = adFeedUIControlVM2.f) != null && (value2 = c1673830tYA20.getValue()) != null && value2.LIZ) {
                        this.a.LJI.f.setValue(new C21401518iQ(false));
                    }
                    C1673740tY1 c1673740tY12 = this.a.LJFF;
                    if (c1673740tY12 != null && (c1673830tYA23 = c1673740tY12.e) != null) {
                        c1673830tYA23.setValue(Boolean.valueOf(z));
                    }
                    C1673740tY1 c1673740tY13 = this.a.LJFF;
                    if (c1673740tY13 != null && (c1673830tYA22 = c1673740tY13.d) != null) {
                        c1673830tYA22.setValue(Boolean.valueOf(z));
                    }
                    C1673740tY1 c1673740tY14 = this.a.LJFF;
                    if (c1673740tY14 != null && (c1673830tYA21 = c1673740tY14.f) != null) {
                        c1673830tYA21.setValue(Boolean.valueOf(z));
                    }
                    if (z) {
                        this.a.LJIILJJIL = true;
                    }
                }
            });
            return;
        }
        LJI().getClass();
        AdFeedPlayerDelegate.LIZJ("clearTask");
        if ((BaseFeedLifecycleExperiment.LIZ() == 0 || BaseFeedLifecycleExperiment.LIZ() == 2) && !z && (adFeedUIControlVM = this.LJI) != null && (c1673830tYA8 = adFeedUIControlVM.f) != null && (value = c1673830tYA8.getValue()) != null && value.LIZ) {
            this.LJI.f.setValue(new C21401518iQ(false));
        }
        C1673740tY1 c1673740tY12 = this.LJFF;
        if (c1673740tY12 != null && (c1673830tYA11 = c1673740tY12.e) != null) {
            c1673830tYA11.setValue(Boolean.valueOf(z));
        }
        C1673740tY1 c1673740tY13 = this.LJFF;
        if (c1673740tY13 != null && (c1673830tYA10 = c1673740tY13.d) != null) {
            c1673830tYA10.setValue(Boolean.valueOf(z));
        }
        C1673740tY1 c1673740tY14 = this.LJFF;
        if (c1673740tY14 != null && (c1673830tYA9 = c1673740tY14.f) != null) {
            c1673830tYA9.setValue(Boolean.valueOf(z));
        }
        if (!z) {
            return;
        }
        this.LJIILJJIL = true;
    }

    @Override // X.InterfaceC21402318iY
    public final void LIZJ(String str, boolean z) {
        AdFeedUIControlVM adFeedUIControlVM;
        C1673830tYA<C21401518iQ> c1673830tYA;
        AwemeRawAd awemeRawAdLIZIZ;
        C1673830tYA<C21401518iQ> c1673830tYA2;
        C21401518iQ value;
        C1673830tYA<Boolean> c1673830tYA3;
        C1673740tY1 c1673740tY1 = this.LJFF;
        if ((c1673740tY1 == null || (c1673830tYA3 = c1673740tY1.d) == null || !Intrinsics.areEqual(c1673830tYA3.getValue(), Boolean.TRUE)) && !Intrinsics.areEqual(str, "boot_module_delay")) {
            return;
        }
        AdFeedUIControlVM adFeedUIControlVM2 = this.LJI;
        if (adFeedUIControlVM2 != null && (c1673830tYA2 = adFeedUIControlVM2.f) != null && (value = c1673830tYA2.getValue()) != null && value.LIZ == z) {
            return;
        }
        Aweme aweme = this.LJ.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isSimilarAdShowing() && !z) {
            return;
        }
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        Fragment fragment = this.LIZLLL;
        c788130Up6.getClass();
        C096W c096w = (C096W) C788130Up6.LJFF(C096W.class, fragment);
        if ((((c096w == null || !c096w.Rj1()) && !CleanModeService.INSTANCE.isCleanModeOn(this.LIZJ, "homepage_hot")) || z) && (adFeedUIControlVM = this.LJI) != null && (c1673830tYA = adFeedUIControlVM.f) != null) {
            if (str == null) {
                str = "ad";
            }
            c1673830tYA.setValue(new C21401518iQ(z, str));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final boolean LJFF(Aweme aweme, boolean z) {
        ?? r2 = 0;
        r2 = 0;
        if (((Boolean) AdSelectDelayIgnoreTopView.LIZ.getValue()).booleanValue() && CommonAdDataBaseUtils.LJJJ(aweme)) {
            return false;
        }
        if (((Boolean) AdSelectDelay2SecondFrame.LIZ.getValue()).booleanValue()) {
            return true;
        }
        C785400Ukh c785400Ukh = (C785400Ukh) AdSelectDelay2FirstFramePythiaOpt.LIZIZ.getValue();
        if (c785400Ukh.LIZ()) {
            if (this.LJIILLIIL.get() != -1) {
                if (this.LJIILLIIL.get() != 1) {
                    return false;
                }
            } else if (!z) {
                C1017460cTV c1017460cTV = PythiaPerfLevel.Companion;
                int iLJ = c785400Ukh.LJ();
                c1017460cTV.getClass();
                float fLIZ = C1017470cTW.LIZ(C1017460cTV.LIZ(iLJ));
                if (fLIZ <= 0.0f || fLIZ >= 100.0f || (fLIZ >= c785400Ukh.LIZJ() && fLIZ <= c785400Ukh.LIZIZ())) {
                    r2 = 1;
                }
                this.LJIILLIIL.set(r2);
                return r2;
            }
            return true;
        }
        return ((Boolean) AdSelectDelay2FirstFrame.LIZ.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.18iR, androidx.lifecycle.LifecycleObserver] */
    public C21401218iN(FragmentActivity activity, IFeedViewHolder viewHolder, Fragment feedItemFragment, Fragment feedFragment, InterfaceC21402018iV dataProvider) {
        AnonymousClass1911 anonymousClass1911;
        Lifecycle lifecycle;
        C1673830tYA<C21401418iP> c1673830tYA;
        FeedPanelStateViewModel feedPanelStateViewModel;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
        Intrinsics.checkNotNullParameter(feedFragment, "feedFragment");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.LIZ = activity;
        this.LIZIZ = viewHolder;
        this.LIZJ = feedItemFragment;
        this.LIZLLL = feedFragment;
        this.LJ = dataProvider;
        this.LJFF = C08OV.LIZ(feedItemFragment, 6);
        AdFeedUIControlVM adFeedUIControlVMLIZ = AdFeedUIControlVM.Companion.LIZ(feedItemFragment);
        this.LJI = adFeedUIControlVMLIZ;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(feedItemFragment, null, true);
        if (viewModelProviderLIZ != null) {
            anonymousClass1911 = (AnonymousClass1911) viewModelProviderLIZ.get(AnonymousClass1911.class);
        } else {
            anonymousClass1911 = null;
        }
        this.LJII = anonymousClass1911;
        Intrinsics.checkNotNull(feedItemFragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner");
        ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(feedItemFragment, ((QViewModelOwner) feedItemFragment).getFactory(), true);
        FeedItemFragmentVM feedItemFragmentVM = viewModelProviderLIZ2 != null ? (FeedItemFragmentVM) viewModelProviderLIZ2.get(FeedItemFragmentVM.class) : null;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 215));
        ?? r3 = new ByteXGenericLifecycleObserver() { // from class: X.18iR
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.a.LIZIZ();
            }
        };
        this.LJIIJ = r3;
        this.LJIILIIL = new HashMap<>();
        if (feedItemFragmentVM != null) {
            QArchLiveData<C1690660tzJ> qArchLiveData = feedItemFragmentVM.N4;
            if (qArchLiveData != null) {
                qArchLiveData.observe(feedItemFragment, new C509040Jr1(new ALambdaS928S0100000_44(this, 63)));
            }
            QArchLiveData<C1690660tzJ> qArchLiveData2 = feedItemFragmentVM.M4;
            if (qArchLiveData2 != null) {
                qArchLiveData2.observe(feedItemFragment, new C509040Jr1(new ALambdaS928S0100000_44(this, 64)));
            }
            QArchLiveData<Boolean> qArchLiveData3 = feedItemFragmentVM.C3;
            if (qArchLiveData3 != null) {
                qArchLiveData3.observe(feedItemFragment, new C509040Jr1(new ALambdaS928S0100000_44(this, 65)));
            }
            MutableLiveData<Boolean> mutableLiveData = feedItemFragmentVM.Q5;
            if (mutableLiveData != null) {
                mutableLiveData.observe(feedItemFragment, new C509040Jr1(new ALambdaS913S0100000_29(this, 284)));
            }
            QLiveData<Pair<Integer, Integer>> qLiveData = feedItemFragmentVM.N5;
            if (qLiveData != null) {
                qLiveData.observe(feedItemFragment, new AObserverS259S0100000_29(this, 61));
            }
            QLiveData<Boolean> qLiveData2 = feedItemFragmentVM.x5;
            if (qLiveData2 != null) {
                qLiveData2.observe(feedItemFragment, new AObserverS259S0100000_29(this, 62));
            }
            QLiveData<Boolean> qLiveData3 = feedItemFragmentVM.R4;
            if (qLiveData3 != null) {
                qLiveData3.observe(feedItemFragment, new AObserverS272S0100000_44(this, 4));
            }
        }
        this.LJIIIIZZ = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS906S0100000_22(new WeakReference(this.LJFF), (WeakReference<C1673740tY1>) 350), 45));
        ViewModelProvider viewModelProviderLIZIZ = C951690alQ.LIZIZ(activity, null, true);
        if (viewModelProviderLIZIZ != null && (feedPanelStateViewModel = (FeedPanelStateViewModel) viewModelProviderLIZIZ.get(FeedPanelStateViewModel.class)) != null) {
            feedPanelStateViewModel.getCommentPanelShowing().observe(feedItemFragment, new C509040Jr1(new ALambdaS913S0100000_29(this, 285)));
            feedPanelStateViewModel.getSharePanelShowing().observe(feedItemFragment, new C509040Jr1(new ALambdaS913S0100000_29(this, 286)));
            feedPanelStateViewModel.getLongPressLayerShowing().observe(feedItemFragment, new C509040Jr1(new ALambdaS913S0100000_29(this, 287)));
        }
        if (adFeedUIControlVMLIZ != null && (c1673830tYA = adFeedUIControlVMLIZ.e) != null) {
            c1673830tYA.observe(feedItemFragment, new C509040Jr1(new ALambdaS928S0100000_44(this, 60)), false);
        }
        if (anonymousClass1911 != null) {
            MutableLiveData<Boolean> mutableLiveData2 = anonymousClass1911.c;
            if (mutableLiveData2 != null) {
                mutableLiveData2.observe(feedItemFragment, new C509040Jr1(new ALambdaS928S0100000_44(this, 61)));
            }
            MutableLiveData<C1572500quj> mutableLiveData3 = anonymousClass1911.b;
            if (mutableLiveData3 != null) {
                mutableLiveData3.observe(feedItemFragment, new C509040Jr1(new ALambdaS928S0100000_44(this, 62)));
            }
        }
        if (ViewLeakFixV3.LIZ()) {
            lifecycle = feedItemFragment.getLifecycle();
        } else {
            lifecycle = activity.getLifecycle();
        }
        Intrinsics.checkNotNull(lifecycle);
        lifecycle.addObserver(r3);
        this.LJIILLIIL = new AtomicInteger(-1);
    }
}
