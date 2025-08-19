package X;

import Y.AObjectS101S1100000_28;
import Y.AObjectS121S0000000_28;
import Y.AObjectS165S0100000_28;
import Y.AObjectS310S0100000_19;
import Y.AObjectS499S0100000_19;
import Y.AObjectS507S0100000_28;
import Y.AObjectS85S0101000_19;
import Y.AObserverS249S0100000_19;
import Y.ARunnableS364S0100000_28;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.experiment.FeedAnimationObserveOptimizeExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.profile.model.functional.Function;
import com.ss.android.ugc.aweme.profile.model.functional.Optional;
import com.ss.android.ugc.aweme.profile.model.functional.Supplier;
import java.util.HashMap;

/* renamed from: X.0l4R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1347880l4R extends FeedKtAsyncPresenter {
    public static final /* synthetic */ int F = 0;
    public FeedItemFragmentVM A;
    public boolean q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public String f3252t = "";
    public Boolean u = Boolean.FALSE;
    public Long v = 0L;
    public String w = null;
    public final AObjectS507S0100000_28 x = new AObjectS507S0100000_28(this, 10);
    public final AObjectS507S0100000_28 y = new AObjectS507S0100000_28(this, 11);
    public final C815220Vrh z = new C815220Vrh(this);
    public final FeedAnimDelayHelper B = new FeedAnimDelayHelper();
    public final C1347900l4T C = new C1347900l4T(this);
    public final AObjectS165S0100000_28 D = new AObjectS165S0100000_28(this, 52);
    public final AObjectS165S0100000_28 E = new AObjectS165S0100000_28(this, 53);

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        if (FeedAnimationObserveOptimizeExperiment.LIZ()) {
            this.b.LJJ(new AObjectS507S0100000_28(this, 8));
        }
        LJJLI();
        this.B.LIZLLL();
    }

    public final void LJJJJLI() {
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (C1347910l4U.LIZ(this.k) && awemeLJJIJLIJ != null) {
            FeedAnimDelayHelper feedAnimDelayHelper = this.B;
            String aid = awemeLJJIJLIJ.getAid();
            if (aid != null) {
                feedAnimDelayHelper.LIZLLL = aid;
            } else {
                feedAnimDelayHelper.getClass();
            }
        }
        FeedAnimDelayHelper feedAnimDelayHelper2 = this.B;
        ARunnableS364S0100000_28 aRunnableS364S0100000_28 = new ARunnableS364S0100000_28(this, 14);
        feedAnimDelayHelper2.getClass();
        feedAnimDelayHelper2.LIZ(awemeLJJIJLIJ, "MusicTitleAnimation", aRunnableS364S0100000_28, "MusicTitleAnimation");
    }

    public final void LJJJJZ() {
        FeedAnimDelayHelper feedAnimDelayHelper = this.B;
        feedAnimDelayHelper.getClass();
        feedAnimDelayHelper.LJ("MusicTitleAnimation", "MusicTitleAnimation");
        if (!this.r) {
            return;
        }
        this.r = false;
        this.b.LJIL(R.id.rux, new AObjectS121S0000000_28(2));
    }

    public final void LJJLI() {
        FeedAnimDelayHelper feedAnimDelayHelper = this.B;
        feedAnimDelayHelper.getClass();
        feedAnimDelayHelper.LJ("MusicTitleAnimation", "MusicTitleAnimation");
        if (!this.r) {
            return;
        }
        this.r = false;
        this.b.LJIL(R.id.rux, new AObjectS121S0000000_28(3));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        if (this.A != null && FeedAnimationObserveOptimizeExperiment.LIZ()) {
            this.A.f10066m.observeForever(this.C);
        }
    }

    public final void LJJJLL(View.OnClickListener onClickListener) {
        this.b.LJIIJ(R.id.ru3).LJFF(onClickListener);
        this.b.LJIIJ(R.id.rux).LJFF(onClickListener);
    }

    public final void LJJJZ(String str) {
        this.b.LJIIJ(R.id.ru3).LJJIII(str);
        this.b.LJJ(new AObjectS101S1100000_28(this, str, 0));
    }

    public final void LJJJLIIL(String str) {
        this.b.LJIIJ(R.id.rux).LJII(this.a.context().getString(R.string.__res_0x7f115fbf, str));
        this.b.LJIIJ(R.id.rsx).LJII(this.a.context().getString(R.string.__res_0x7f115fbf, str));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter, X.InterfaceC791860Uv7, X.InterfaceC791880Uv9
    public void onLifecycleEvent(FluxComponentLifecycle.Event event) {
        InterfaceC818090VwK interfaceC818090VwK;
        super.onLifecycleEvent(event);
        if (event == FluxComponentLifecycle.Event.ON_CREATE && C815120VrX.LIZ && (interfaceC818090VwK = this.f) != null && interfaceC818090VwK.getView() != null) {
            C922403cJ.LIZ(C0WJ0.LIZIZ(this.f.getView()));
        }
    }

    public final void LJJJJLL(String str) {
        String aid;
        if (!str.isEmpty()) {
            HashMap map = new HashMap();
            map.put("enter_method", str);
            String str2 = "";
            if (LJJIJLIJ() == null) {
                aid = "";
            } else {
                aid = LJJIJLIJ().getAid();
            }
            map.put("group_id", aid);
            String str3 = this.h;
            if (str3 != null) {
                str2 = str3;
            }
            map.put("enter_from", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ticker_entrance_click", map, "com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicTitlePresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicTitlePresenter", "mobClickMusicTitle", "(Ljava/lang/String;)V", "0");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0l4X] */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        Lifecycle lifecycle;
        C1025120cfr c1025120cfr;
        this.A = (FeedItemFragmentVM) this.a.vmOfFragment(FeedItemFragmentVM.class, fragment);
        if (FeedAnimationObserveOptimizeExperiment.LIZ()) {
            this.A.f10066m.observeForever(this.C);
        } else {
            this.A.f10066m.observe(fragment, this.C);
        }
        boolean z = true;
        this.A.y1.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.0l4S
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                boolean z2;
                C1347880l4R c1347880l4R = this.a;
                if (!bool.booleanValue() && !C20037113Li.LIZIZ().LJIIIZ) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                c1347880l4R.q = z2;
                C1347880l4R c1347880l4R2 = this.a;
                c1347880l4R2.LJJL(c1347880l4R2.s);
            }
        }, true);
        QLiveData<Boolean> qLiveData = this.A.b;
        AObserverS249S0100000_19 aObserverS249S0100000_19 = new AObserverS249S0100000_19(this, 23);
        if (qLiveData.getValue() == null || this.f == null) {
            z = false;
        }
        qLiveData.observe(fragment, aObserverS249S0100000_19, z);
        this.A.k.observe(fragment, this.D);
        this.A.h.observe(fragment, this.E);
        if (FeedLargeScreenAdaption.LIZIZ()) {
            this.b.LJJ(new AObjectS499S0100000_19(this, 10));
            C814870Vr8.LIZ(new BreakPointConfig(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.uiManager.rootView(), R.id.jm)), new AObjectS310S0100000_19(this, 11));
        }
        if (isVideoItemParamInitialized()) {
            if (ViewLeakFixV3.LIZ()) {
                if (LJJJ() && (c1025120cfr = LJJIZ().feedItemFragment) != null) {
                    lifecycle = c1025120cfr.getLifecycle();
                } else {
                    return;
                }
            } else {
                lifecycle = (Lifecycle) Optional.LIZJ(this.k).LIZIZ(new Function() { // from class: X.0l4W
                    @Override // com.ss.android.ugc.aweme.profile.model.functional.Function
                    public final Object apply(Object obj) {
                        return ((VideoItemParams) obj).fragment;
                    }
                }).LIZIZ(new Function() { // from class: X.0l4V
                    @Override // com.ss.android.ugc.aweme.profile.model.functional.Function
                    public final Object apply(Object obj) {
                        return ((Fragment) obj).getLifecycle();
                    }
                }).LIZLLL(new Supplier() { // from class: X.0l4X
                });
            }
            if (lifecycle != null) {
                lifecycle.addObserver(this.z);
            }
        }
    }

    public final void LJJL(int i) {
        this.s = i;
        if (NunkiOptAB.LIZ()) {
            if (!this.q && !C20037113Li.LIZIZ().LJIIIZ) {
                NunkiKt.LIZJ("enable_music_widget_anim_degrade", new AObjectS85S0101000_19(this, i, 0));
                this.b.LJIIJ(R.id.rux).LJJIJLIJ(i);
                this.b.LJIIJ(R.id.ru3).LJJIJLIJ(8);
                return;
            } else {
                this.b.LJIIJ(R.id.ru3).LJJIJLIJ(i);
                this.b.LJIIJ(R.id.rux).LJJIJLIJ(8);
                return;
            }
        }
        if (!this.q && !C20037113Li.LIZIZ().LJIIIZ && !BizDegradeStrategy.LIZ("enable_music_widget_anim_degrade")) {
            this.b.LJIIJ(R.id.rux).LJJIJLIJ(i);
            this.b.LJIIJ(R.id.ru3).LJJIJLIJ(8);
        } else {
            this.b.LJIIJ(R.id.ru3).LJJIJLIJ(i);
            this.b.LJIIJ(R.id.rux).LJJIJLIJ(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0132  */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJIL(android.view.View r14, com.ss.android.ugc.aweme.kiwi.model.QModel r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1347880l4R.LJJJIL(android.view.View, com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
