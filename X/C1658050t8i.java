package X;

import Y.AObjectS166S0100000_29;
import Y.AObjectS170S0100000_33;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.uni.UniOSeekBar;
import com.ss.android.ugc.aweme.pinch.inner.presenter.PinchJXLinearSeekBarPresenter;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.EpisodeHighlight;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t8i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1658050t8i extends AbstractC1072510duI {
    public final ViewGroup k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public UniOSeekBar f3568m;
    public final OSeekbarConfig n;
    public C1684680tpf o;
    public final C1658070t8k p;
    public final AObjectS166S0100000_29 q;
    public int r;
    public float s;

    @Override // X.AbstractC1072510duI
    public final void LJIIL() {
        Fragment fragment;
        UniOSeekBar uniOSeekBar;
        C2337208z1 vm;
        NextLiveData<C2337008yz> nextLiveData;
        Fragment fragment2;
        PinchJXLinearSeekBarPresenter pinchJXLinearSeekBarPresenter = (PinchJXLinearSeekBarPresenter) this;
        C1658410t9I c1658410t9I = pinchJXLinearSeekBarPresenter.f;
        if (c1658410t9I != null) {
            C1658270t94 c1658270t94 = pinchJXLinearSeekBarPresenter.b;
            if (c1658270t94 != null) {
                fragment2 = c1658270t94.LIZIZ;
            } else {
                fragment2 = null;
            }
            c1658410t9I.V30(fragment2, new AObjectS170S0100000_33(pinchJXLinearSeekBarPresenter, 340));
        }
        C1658270t94 c1658270t942 = this.b;
        if (c1658270t942 != null && (fragment = c1658270t942.LIZIZ) != null && (uniOSeekBar = this.f3568m) != null && (vm = uniOSeekBar.getVM()) != null && (nextLiveData = vm.a) != null) {
            nextLiveData.observe(fragment, new C510590JtW(new ALambdaS506S0200000_33(this, fragment, 79)));
        }
    }

    public final boolean LJIIZILJ() {
        if (C21629519e6.LJJJIL(this.h) || C21629519e6.LJIJI(this.h)) {
            return false;
        }
        C1658270t94 c1658270t94 = this.b;
        if (c1658270t94 != null && c1658270t94.LJJIJIL && C21629519e6.LJJIFFI(this.h)) {
            return false;
        }
        C1658410t9I c1658410t9I = this.f;
        if (c1658410t9I != null && c1658410t9I.Sf0()) {
            return false;
        }
        return true;
    }

    public final Float LJIJ() {
        int i;
        C2337208z1 vm;
        NextLiveData<C1366190lXy> nextLiveData;
        C1366190lXy value;
        UniOSeekBar uniOSeekBar = this.f3568m;
        if (uniOSeekBar != null && (vm = uniOSeekBar.getVM()) != null && (nextLiveData = vm.d) != null && (value = nextLiveData.getValue()) != null) {
            i = value.LIZ;
        } else {
            i = 0;
        }
        long jDuration = this.p.a.duration();
        if (jDuration > 0) {
            return Float.valueOf(i / jDuration);
        }
        return Float.valueOf(0.0f);
    }

    public final void LJIJI() {
        C2337208z1 vm;
        NextLiveData<C1366190lXy> nextLiveData;
        IPlayerManager iPlayerManagerLJIIJ;
        int currentPosition;
        FeedPlayerContext feedPlayerContext;
        UniOSeekBar uniOSeekBar = this.f3568m;
        if (uniOSeekBar != null && (vm = uniOSeekBar.getVM()) != null && (nextLiveData = vm.d) != null) {
            C1366190lXy c1366190lXy = new C1366190lXy();
            C1658270t94 c1658270t94 = this.b;
            if (c1658270t94 != null && (feedPlayerContext = c1658270t94.LJIILLIIL) != null) {
                iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ();
            } else {
                iPlayerManagerLJIIJ = null;
            }
            if (iPlayerManagerLJIIJ != null) {
                currentPosition = (int) iPlayerManagerLJIIJ.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            c1366190lXy.LIZ = currentPosition;
            c1366190lXy.LIZIZ = false;
            nextLiveData.postValue(c1366190lXy);
        }
    }

    @Override // X.AbstractC1072510duI
    public final void LJIIJJI() {
        FragmentActivity fragmentActivity;
        C1656370t60 c1656370t60LIZ;
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        Fragment fragment;
        Fragment fragment2;
        C1658410t9I c1658410t9I = this.f;
        Fragment fragment3 = null;
        if (c1658410t9I != null) {
            C1658270t94 c1658270t94 = this.b;
            if (c1658270t94 != null) {
                fragment2 = c1658270t94.LIZIZ;
            } else {
                fragment2 = null;
            }
            c1658410t9I.TI0(fragment2, this.q);
        }
        C1658410t9I c1658410t9I2 = this.f;
        if (c1658410t9I2 != null) {
            C1658270t94 c1658270t942 = this.b;
            if (c1658270t942 != null) {
                fragment = c1658270t942.LIZIZ;
            } else {
                fragment = null;
            }
            c1658410t9I2.IS(fragment, new AObjectS170S0100000_33(this, 341));
        }
        C1658410t9I c1658410t9I3 = this.f;
        if (c1658410t9I3 != null) {
            C1658270t94 c1658270t943 = this.b;
            if (c1658270t943 != null) {
                fragment3 = c1658270t943.LIZIZ;
            }
            c1658410t9I3.Ws(fragment3, new AObjectS166S0100000_29(this, 182));
        }
        C1658270t94 c1658270t944 = this.b;
        if (c1658270t944 != null && (fragmentActivity = c1658270t944.LIZ) != null && (c1656370t60LIZ = C1072590duQ.LIZ(fragmentActivity, this.i)) != null && (mutableLiveData = c1656370t60LIZ.e) != null) {
            mutableLiveData.observe(fragmentActivity, new C510590JtW(new ALambdaS917S0100000_33(this, 534)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0t8j] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1IEY] */
    public C1658050t8i(View rootView, ViewGroup parentView) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.k = parentView;
        this.n = new OSeekbarConfig();
        this.p = new C1658070t8k(new InterfaceC1366030lXi() { // from class: X.1IEY
            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final C2327008xN LIZJ() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final boolean LJI() {
                return true;
            }

            @Override // X.InterfaceC1366030lXi, com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final Pair<Integer, Integer> LIZ() {
                return C1IEU.LJII(this);
            }

            @Override // X.InterfaceC1366030lXi
            public final long LIZIZ() {
                return C1IEU.LJFF(this);
            }

            @Override // X.InterfaceC1366030lXi
            public final long LIZLLL() {
                return C1IEU.LJ(this);
            }

            @Override // X.InterfaceC1366030lXi
            public final List<EpisodeHighlight> LJ() {
                return C1IEU.LIZLLL(this);
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final boolean LJFF() {
                return C1IEU.LJI(this);
            }

            @Override // X.InterfaceC1366030lXi
            public final List<ChapterInfo> LJIIIIZZ() {
                return C1IEU.LIZ(this);
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final long duration() {
                return C1IEU.LIZIZ(this);
            }

            @Override // X.InterfaceC1366030lXi, com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final String getSourceId() {
                return C1IEU.LIZJ(this);
            }

            @Override // X.InterfaceC1366030lXi
            public final Aweme LJII() {
                C1658270t94 c1658270t94 = this.LIZ.b;
                if (c1658270t94 != null) {
                    return c1658270t94.LJII;
                }
                return null;
            }
        }, new InterfaceC1399020mOv() { // from class: X.0t8j
            @Override // X.InterfaceC1399020mOv
            public final ISimPlayer.IVideoInfoProvider LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC1399020mOv
            public final InterfaceC1399030mOw getPlayControl() {
                return null;
            }

            @Override // X.InterfaceC1399020mOv
            public final IPlayerManager getPlayer() {
                FeedPlayerContext feedPlayerContext;
                C1658270t94 c1658270t94 = this.LIZ.b;
                if (c1658270t94 != null && (feedPlayerContext = c1658270t94.LJIILLIIL) != null) {
                    return feedPlayerContext.LJIIJ();
                }
                return null;
            }

            @Override // X.InterfaceC1399020mOv
            public final void LIZJ(InterfaceC1684690tpg listener) {
                C1658270t94 c1658270t94;
                FeedPlayerContext feedPlayerContext;
                Intrinsics.checkNotNullParameter(listener, "listener");
                C1658050t8i c1658050t8i = this.LIZ;
                C1684680tpf c1684680tpf = c1658050t8i.o;
                if (c1684680tpf != null && (c1658270t94 = c1658050t8i.b) != null && (feedPlayerContext = c1658270t94.LJIILLIIL) != null) {
                    feedPlayerContext.removeObserverForever(c1684680tpf);
                }
            }

            @Override // X.InterfaceC1399020mOv
            public final void LIZ(InterfaceC1684690tpg listener) {
                Fragment fragment;
                FeedPlayerContext feedPlayerContext;
                Intrinsics.checkNotNullParameter(listener, "listener");
                C1658050t8i c1658050t8i = this.LIZ;
                C1658270t94 c1658270t94 = c1658050t8i.b;
                if (c1658270t94 != null && (fragment = c1658270t94.LIZIZ) != null) {
                    C1684680tpf c1684680tpf = new C1684680tpf(listener);
                    C1658270t94 c1658270t942 = c1658050t8i.b;
                    if (c1658270t942 != null && (feedPlayerContext = c1658270t942.LJIILLIIL) != null) {
                        feedPlayerContext.observer(fragment, c1684680tpf);
                    }
                    c1658050t8i.o = c1684680tpf;
                }
            }
        });
        this.q = new AObjectS166S0100000_29(this, 183);
    }
}
