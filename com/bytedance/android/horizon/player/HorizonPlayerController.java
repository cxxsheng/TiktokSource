package com.bytedance.android.horizon.player;

import O.O;
import X.AbstractC1662500tFt;
import X.AbstractC1663820tI1;
import X.C0BRW;
import X.C1657820t8L;
import X.C1660720tD1;
import X.C1660820tDB;
import X.C1660930tDM;
import X.C1661270tDu;
import X.C1661300tDx;
import X.C1661320tDz;
import X.C1662030tF8;
import X.C1662180tFN;
import X.C1664120tIV;
import X.InterfaceC1660290tCK;
import X.InterfaceC1660870tDG;
import X.InterfaceC1660890tDI;
import X.InterfaceC1660900tDJ;
import X.InterfaceC1660910tDK;
import X.InterfaceC1660920tDL;
import X.InterfaceC1661310tDy;
import X.InterfaceC1661330tE0;
import X.InterfaceC1661340tE1;
import X.InterfaceC1661350tE2;
import X.InterfaceC1661360tE3;
import X.InterfaceC1662150tFK;
import X.InterfaceC20181013r3;
import Y.AObserverS263S0100000_33;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.api.IHorizonView;
import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.player.MediaErrorException;
import com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonPlayerController extends BaseHorizonViewPresenter implements InterfaceC1660290tCK, InterfaceC1661310tDy, InterfaceC1661330tE0, InterfaceC1660890tDI {
    public InterfaceC1661310tDy i;
    public final List<InterfaceC1660900tDJ> j;
    public final List<InterfaceC1660910tDK> k;
    public final List<InterfaceC1660920tDL> l;

    /* renamed from: m, reason: collision with root package name */
    public final List<InterfaceC1661360tE3> f5540m;
    public final ViewGroup n;
    public View o;
    public final ViewGroup p;
    public InterfaceC1661340tE1 q;
    public final C1661270tDu r;
    public final C1660820tDB s;

    /* renamed from: t, reason: collision with root package name */
    public final C1661300tDx f5541t;
    public AObserverS263S0100000_33 u;
    public final Lazy v;
    public final C1662030tF8 w;
    public final Function1<Integer, Unit> x;
    public final C1660720tD1 y;

    @Override // X.InterfaceC1661310tDy
    public final InterfaceC1661350tE2 LJIIJJI() {
        return null;
    }

    public final InterfaceC1662150tFK LJJIJIIJI() {
        return (InterfaceC1662150tFK) this.v.getValue();
    }

    @Override // X.InterfaceC1661310tDy
    public final void onUnBind() {
    }

    @Override // X.InterfaceC1661290tDw
    public final C1660930tDM auto() {
        return C1661320tDz.LIZ(this);
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final boolean enableAutoPlay() {
        return getHorizonItemViewModel().f;
    }

    @Override // X.InterfaceC1661310tDy
    public final InterfaceC1660870tDG LJIJ() {
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy != null) {
            return interfaceC1661310tDy.LJIJ();
        }
        return null;
    }

    @Override // X.InterfaceC1661290tDw
    public final float getSpeed() {
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy != null) {
            return interfaceC1661310tDy.getSpeed();
        }
        return 1.0f;
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void initialLoop() {
        InterfaceC1661350tE2 interfaceC1661350tE2LJIIJJI;
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy != null && (interfaceC1661350tE2LJIIJJI = interfaceC1661310tDy.LJIIJJI()) != null) {
            interfaceC1661350tE2LJIIJJI.initialLoop();
        }
    }

    @Override // X.InterfaceC1661290tDw
    public final boolean isPaused() {
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy != null) {
            return interfaceC1661310tDy.isPaused();
        }
        return false;
    }

    @Override // X.InterfaceC1661290tDw
    public final boolean isPlaying() {
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy != null) {
            return interfaceC1661310tDy.isPlaying();
        }
        return false;
    }

    @Override // X.InterfaceC1661290tDw
    public final C1660930tDM pause() {
        C1660930tDM c1660930tDMPause;
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy == null || (c1660930tDMPause = interfaceC1661310tDy.pause()) == null) {
            return C1660930tDM.LIZLLL;
        }
        return c1660930tDMPause;
    }

    @Override // X.InterfaceC1661290tDw
    public final C1660930tDM resume() {
        C1660930tDM c1660930tDMResume;
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy == null || (c1660930tDMResume = interfaceC1661310tDy.resume()) == null) {
            return C1660930tDM.LIZLLL;
        }
        return c1660930tDMResume;
    }

    @Override // X.InterfaceC1661290tDw
    public final C1660930tDM start() {
        C1660930tDM c1660930tDMStart;
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy == null || (c1660930tDMStart = interfaceC1661310tDy.start()) == null) {
            return C1660930tDM.LIZLLL;
        }
        return c1660930tDMStart;
    }

    @Override // X.InterfaceC1661290tDw
    public final C1660930tDM stop() {
        C1660930tDM c1660930tDMStop;
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy == null || (c1660930tDMStop = interfaceC1661310tDy.stop()) == null) {
            return C1660930tDM.LIZLLL;
        }
        return c1660930tDMStop;
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void onConfigChanged() {
        InterfaceC1662150tFK interfaceC1662150tFK;
        super.onConfigChanged();
        if (!getParams$horizon_release().LIZIZ().LJJIZ) {
            LJJIJIIJI().setMute(getParams$horizon_release().LIZIZ().LJJIII);
            return;
        }
        C1661300tDx c1661300tDx = this.f5541t;
        if (c1661300tDx == null || (interfaceC1662150tFK = c1661300tDx.b) == null) {
            return;
        }
        interfaceC1662150tFK.setMute(getParams$horizon_release().LIZIZ().LJJIII);
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void onDragByUser() {
        if (getParams$horizon_release().LIZIZ().LJIJJ && !getHorizonItemViewModel().dl1()) {
            getHorizonItemViewModel().fl1(true);
        }
        getHorizonItemViewModel().h.LJI(Boolean.TRUE);
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void pauseLoop() {
        InterfaceC1660870tDG interfaceC1660870tDGLJIJ;
        InterfaceC1661350tE2 interfaceC1661350tE2LJIIJJI;
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HPC pauseLoop ");
        sb.append(this.i);
        c1664120tIV.LIZJ("horizon_kit", StringBuilderCache.release(sb));
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy != null && (interfaceC1661350tE2LJIIJJI = interfaceC1661310tDy.LJIIJJI()) != null) {
            interfaceC1661350tE2LJIIJJI.pause();
        }
        InterfaceC1661310tDy interfaceC1661310tDy2 = this.i;
        if (interfaceC1661310tDy2 != null) {
            interfaceC1661310tDy2.pause();
        }
        InterfaceC1661310tDy interfaceC1661310tDy3 = this.i;
        if (interfaceC1661310tDy3 != null && (interfaceC1660870tDGLJIJ = interfaceC1661310tDy3.LJIJ()) != null) {
            interfaceC1660870tDGLJIJ.pause();
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void restartLoop() {
        getHorizonItemViewModel().fl1(false);
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HPC restartLoop ");
        sb.append(this.i);
        c1664120tIV.LIZJ("horizon_kit", StringBuilderCache.release(sb));
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy == null) {
            return;
        }
        InterfaceC1661350tE2 interfaceC1661350tE2LJIIJJI = interfaceC1661310tDy.LJIIJJI();
        if (interfaceC1661350tE2LJIIJJI != null) {
            interfaceC1661350tE2LJIIJJI.start(false);
        }
        interfaceC1661310tDy.auto();
        InterfaceC1660870tDG interfaceC1660870tDGLJIJ = interfaceC1661310tDy.LJIJ();
        if (interfaceC1660870tDGLJIJ != null) {
            interfaceC1660870tDGLJIJ.auto();
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void resumeLoop() {
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HPC resumeLoop ");
        sb.append(this.i);
        c1664120tIV.LIZJ("horizon_kit", StringBuilderCache.release(sb));
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy == null) {
            return;
        }
        InterfaceC1661350tE2 interfaceC1661350tE2LJIIJJI = interfaceC1661310tDy.LJIIJJI();
        if (interfaceC1661350tE2LJIIJJI != null) {
            interfaceC1661350tE2LJIIJJI.start(false);
        }
        interfaceC1661310tDy.resume();
        InterfaceC1660870tDG interfaceC1660870tDGLJIJ = interfaceC1661310tDy.LJIJ();
        if (interfaceC1660870tDGLJIJ != null) {
            interfaceC1660870tDGLJIJ.resume();
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void startSingleLoop() {
        InterfaceC1660870tDG interfaceC1660870tDGLJIJ;
        InterfaceC1661350tE2 interfaceC1661350tE2LJIIJJI;
        getHorizonItemViewModel().fl1(true);
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy != null && (interfaceC1661350tE2LJIIJJI = interfaceC1661310tDy.LJIIJJI()) != null) {
            interfaceC1661350tE2LJIIJJI.start(false);
        }
        InterfaceC1661310tDy interfaceC1661310tDy2 = this.i;
        if (interfaceC1661310tDy2 != null && (interfaceC1660870tDGLJIJ = interfaceC1661310tDy2.LJIJ()) != null) {
            interfaceC1660870tDGLJIJ.start();
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void stopLoop() {
        InterfaceC1660870tDG interfaceC1660870tDGLJIJ;
        InterfaceC1661350tE2 interfaceC1661350tE2LJIIJJI;
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HPC stopLoop ");
        sb.append(this.i);
        c1664120tIV.LIZJ("horizon_kit", StringBuilderCache.release(sb));
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy != null && (interfaceC1661350tE2LJIIJJI = interfaceC1661310tDy.LJIIJJI()) != null) {
            interfaceC1661350tE2LJIIJJI.pause();
        }
        InterfaceC1661310tDy interfaceC1661310tDy2 = this.i;
        if (interfaceC1661310tDy2 != null) {
            interfaceC1661310tDy2.stop();
        }
        InterfaceC1661310tDy interfaceC1661310tDy3 = this.i;
        if (interfaceC1661310tDy3 != null && (interfaceC1660870tDGLJIJ = interfaceC1661310tDy3.LJIJ()) != null) {
            interfaceC1660870tDGLJIJ.stop();
        }
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onUnbind() {
        InterfaceC1662150tFK interfaceC1662150tFK;
        C1657820t8L c1657820t8L;
        InterfaceC1661340tE1 interfaceC1661340tE1 = this.q;
        if (interfaceC1661340tE1 != null) {
            interfaceC1661340tE1.reset();
        }
        View view = this.o;
        if (view != null) {
            view.setVisibility(8);
        }
        if (!getParams$horizon_release().LIZIZ().LJJIZ) {
            LJJIJIIJI().LJJIFFI(this.x);
        } else {
            AObserverS263S0100000_33 aObserverS263S0100000_33 = this.u;
            if (aObserverS263S0100000_33 != null) {
                C1661300tDx c1661300tDx = this.f5541t;
                if (c1661300tDx != null && (c1657820t8L = c1661300tDx.d) != null) {
                    c1657820t8L.LJFF(aObserverS263S0100000_33);
                }
                this.u = null;
            }
            C1661300tDx c1661300tDx2 = this.f5541t;
            if (c1661300tDx2 != null && (interfaceC1662150tFK = c1661300tDx2.b) != null) {
                interfaceC1662150tFK.LJJIFFI(this.x);
            }
        }
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy != null) {
            interfaceC1661310tDy.onUnBind();
        }
    }

    @Override // X.InterfaceC1661310tDy
    public final void LJIIIZ(HorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        InterfaceC1661340tE1 interfaceC1661340tE1 = this.q;
        if (interfaceC1661340tE1 != null) {
            interfaceC1661340tE1.onPageScrollStateChanged(i);
        }
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        InterfaceC1661340tE1 interfaceC1661340tE1 = this.q;
        if (interfaceC1661340tE1 != null) {
            interfaceC1661340tE1.onPageSelected(i);
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void setEnableAutoPlay(boolean z) {
        getHorizonItemViewModel().f = z;
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void updateSpeed(float f) {
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy != null) {
            interfaceC1661310tDy.setSpeed(f);
        }
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void onSelected(boolean z) {
        super.onSelected(z);
        if (!z) {
            getHorizonItemViewModel().fl1(false);
        }
    }

    @Override // X.InterfaceC1661290tDw
    public final void setData(HorizonModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy != null) {
            interfaceC1661310tDy.setData(data);
        }
    }

    @Override // X.InterfaceC1661290tDw
    public final C1660930tDM setSpeed(float f) {
        C1660930tDM speed;
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy == null || (speed = interfaceC1661310tDy.setSpeed(f)) == null) {
            return C1660930tDM.LIZLLL;
        }
        return speed;
    }

    @Override // X.InterfaceC1661330tE0
    public final void LIZ(HorizonPagerAdapter.Holder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (!(interfaceC1661310tDy instanceof InterfaceC1661330tE0)) {
            interfaceC1661310tDy = null;
        }
        InterfaceC1661330tE0 interfaceC1661330tE0 = (InterfaceC1661330tE0) interfaceC1661310tDy;
        if (interfaceC1661330tE0 != null) {
            interfaceC1661330tE0.LIZ(holder);
        }
    }

    @Override // X.InterfaceC1661330tE0
    public final void LJIIIIZZ(HorizonPagerAdapter.Holder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (!(interfaceC1661310tDy instanceof InterfaceC1661330tE0)) {
            interfaceC1661310tDy = null;
        }
        InterfaceC1661330tE0 interfaceC1661330tE0 = (InterfaceC1661330tE0) interfaceC1661310tDy;
        if (interfaceC1661330tE0 != null) {
            interfaceC1661330tE0.LJIIIIZZ(holder);
        }
    }

    @Override // X.InterfaceC1661360tE3
    public final C1660930tDM LJIIJ(AbstractC1662500tFt operate) {
        C1660930tDM c1660930tDMLJIIJ;
        Intrinsics.checkNotNullParameter(operate, "operate");
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (!(interfaceC1661310tDy instanceof InterfaceC1660890tDI)) {
            interfaceC1661310tDy = null;
        }
        InterfaceC1661360tE3 interfaceC1661360tE3 = (InterfaceC1661360tE3) interfaceC1661310tDy;
        if (interfaceC1661360tE3 == null || (c1660930tDMLJIIJ = interfaceC1661360tE3.LJIIJ(operate)) == null) {
            return C1660930tDM.LIZJ;
        }
        return c1660930tDMLJIIJ;
    }

    @Override // X.InterfaceC1661330tE0
    public final void LJIILLIIL(AbstractC1663820tI1 preloader) {
        Intrinsics.checkNotNullParameter(preloader, "preloader");
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (!(interfaceC1661310tDy instanceof InterfaceC1661330tE0)) {
            interfaceC1661310tDy = null;
        }
        InterfaceC1661330tE0 interfaceC1661330tE0 = (InterfaceC1661330tE0) interfaceC1661310tDy;
        if (interfaceC1661330tE0 != null) {
            interfaceC1661330tE0.LJIILLIIL(preloader);
        }
    }

    @Override // X.InterfaceC1661310tDy
    public final void LJIIZILJ(InterfaceC1660920tDL listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.l.contains(listener)) {
            return;
        }
        this.l.add(listener);
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy != null) {
            interfaceC1661310tDy.LJIIZILJ(listener);
        }
    }

    @Override // X.InterfaceC1661310tDy
    public final void LJIJJ(InterfaceC1660900tDJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.j.contains(listener)) {
            return;
        }
        this.j.add(listener);
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy != null) {
            interfaceC1661310tDy.LJIJJ(listener);
        }
    }

    @Override // X.InterfaceC1661330tE0
    public final void LJIJJLI(HorizonPagerAdapter.Holder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (!(interfaceC1661310tDy instanceof InterfaceC1661330tE0)) {
            interfaceC1661310tDy = null;
        }
        InterfaceC1661330tE0 interfaceC1661330tE0 = (InterfaceC1661330tE0) interfaceC1661310tDy;
        if (interfaceC1661330tE0 != null) {
            interfaceC1661330tE0.LJIJJLI(holder);
        }
    }

    @Override // X.InterfaceC1661290tDw
    public final void LJIL(InterfaceC1661360tE3 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (this.f5540m.contains(interceptor)) {
            return;
        }
        this.f5540m.add(interceptor);
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy != null) {
            interfaceC1661310tDy.LJIL(interceptor);
        }
    }

    @Override // X.InterfaceC1661310tDy
    public final void LJJ(InterfaceC1660910tDK listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.k.contains(listener)) {
            return;
        }
        this.k.add(listener);
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy != null) {
            interfaceC1661310tDy.LJJ(listener);
        }
    }

    @Override // X.InterfaceC1661330tE0
    public final void LJJI(HorizonPagerAdapter.Holder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (!(interfaceC1661310tDy instanceof InterfaceC1661330tE0)) {
            interfaceC1661310tDy = null;
        }
        InterfaceC1661330tE0 interfaceC1661330tE0 = (InterfaceC1661330tE0) interfaceC1661310tDy;
        if (interfaceC1661330tE0 != null) {
            interfaceC1661330tE0.LJJI(holder);
        }
    }

    @Override // X.InterfaceC1661330tE0
    public final void LJJIJ(HorizonPagerAdapter.Holder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (!(interfaceC1661310tDy instanceof InterfaceC1661330tE0)) {
            interfaceC1661310tDy = null;
        }
        InterfaceC1661330tE0 interfaceC1661330tE0 = (InterfaceC1661330tE0) interfaceC1661310tDy;
        if (interfaceC1661330tE0 != null) {
            interfaceC1661330tE0.LJJIJ(holder);
        }
    }

    @Override // X.InterfaceC1661290tDw
    public final void setMute(boolean z) {
        InterfaceC1660870tDG interfaceC1660870tDGLJIJ;
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy != null) {
            interfaceC1661310tDy.setMute(z);
        }
        InterfaceC1661310tDy interfaceC1661310tDy2 = this.i;
        if (interfaceC1661310tDy2 != null && (interfaceC1660870tDGLJIJ = interfaceC1661310tDy2.LJIJ()) != null) {
            interfaceC1660870tDGLJIJ.setMute(z);
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void setSingleLoop(boolean z) {
        if (z) {
            InterfaceC1661310tDy interfaceC1661310tDy = this.i;
            if (interfaceC1661310tDy != null) {
                interfaceC1661310tDy.pause();
                return;
            }
            return;
        }
        InterfaceC1661310tDy interfaceC1661310tDy2 = this.i;
        if (interfaceC1661310tDy2 == null) {
            return;
        }
        interfaceC1661310tDy2.resume();
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void addIPlayListener(InterfaceC20181013r3 interfaceC20181013r3) {
        if (!getParams$horizon_release().LIZIZ().LJJIZ) {
            LJJIJIIJI().addIPlayListener(interfaceC20181013r3);
            return;
        }
        C1661300tDx c1661300tDx = this.f5541t;
        if (c1661300tDx != null) {
            List<InterfaceC20181013r3> list = c1661300tDx.a;
            if (interfaceC20181013r3 != null) {
                ((ArrayList) list).add(interfaceC20181013r3);
                InterfaceC1662150tFK interfaceC1662150tFK = c1661300tDx.b;
                if (interfaceC1662150tFK != null) {
                    interfaceC1662150tFK.addIPlayListener(interfaceC20181013r3);
                }
            }
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void removeIPlayListener(InterfaceC20181013r3 interfaceC20181013r3) {
        if (!getParams$horizon_release().LIZIZ().LJJIZ) {
            LJJIJIIJI().removeIPlayListener(interfaceC20181013r3);
            return;
        }
        C1661300tDx c1661300tDx = this.f5541t;
        if (c1661300tDx != null) {
            List<InterfaceC20181013r3> list = c1661300tDx.a;
            if (interfaceC20181013r3 != null) {
                ((ArrayList) list).remove(interfaceC20181013r3);
                InterfaceC1662150tFK interfaceC1662150tFK = c1661300tDx.b;
                if (interfaceC1662150tFK != null) {
                    interfaceC1662150tFK.removeIPlayListener(interfaceC20181013r3);
                }
            }
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void startLoop(boolean z) {
        InterfaceC1661350tE2 interfaceC1661350tE2LJIIJJI;
        IHorizonView iHorizonView;
        if (z && (iHorizonView = getParams$horizon_release().LJIIIZ) != null) {
            iHorizonView.setCurrentPosition(0, false, 0L);
        }
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy != null && (interfaceC1661350tE2LJIIJJI = interfaceC1661310tDy.LJIIJJI()) != null) {
            interfaceC1661350tE2LJIIJJI.start(z);
        }
        restartLoop();
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01cc  */
    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindInner$horizon_release(com.bytedance.android.horizon.base.model.HorizonModel r8) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.horizon.player.HorizonPlayerController.onBindInner$horizon_release(com.bytedance.android.horizon.base.model.HorizonModel):void");
    }

    @Override // X.InterfaceC1661330tE0
    public final void LJIIL(HorizonPagerAdapter.Holder holder, InterfaceC1660870tDG interfaceC1660870tDG) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (!(interfaceC1661310tDy instanceof InterfaceC1661330tE0)) {
            interfaceC1661310tDy = null;
        }
        InterfaceC1661330tE0 interfaceC1661330tE0 = (InterfaceC1661330tE0) interfaceC1661310tDy;
        if (interfaceC1661330tE0 != null) {
            interfaceC1661330tE0.LJIIL(holder, interfaceC1660870tDG);
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void seek(float f, boolean z) {
        InterfaceC1660870tDG interfaceC1660870tDGLJIJ;
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy != null && (interfaceC1660870tDGLJIJ = interfaceC1661310tDy.LJIJ()) != null) {
            interfaceC1660870tDGLJIJ.seek(f);
            if (z) {
                interfaceC1660870tDGLJIJ.resume();
            }
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void reset(int i, long j) {
        InterfaceC1661310tDy interfaceC1661310tDy = this.i;
        if (interfaceC1661310tDy != null) {
            interfaceC1661310tDy.stop();
            InterfaceC1660870tDG interfaceC1660870tDGLJIJ = interfaceC1661310tDy.LJIJ();
            if (interfaceC1660870tDGLJIJ != null) {
                interfaceC1660870tDGLJIJ.stop();
            }
        }
        IHorizonView iHorizonView = getParams$horizon_release().LJIIIZ;
        if (iHorizonView != null) {
            iHorizonView.setCurrentPosition(i, false, j);
        }
        InterfaceC1661340tE1 interfaceC1661340tE1 = this.q;
        if (interfaceC1661340tE1 != null) {
            interfaceC1661340tE1.setPosition(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0tDu] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0tDB] */
    public HorizonPlayerController(final HorizonParams params, C1660720tD1 scroller) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Object objCreateFailure;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(scroller, "scroller");
        this.y = scroller;
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.f5540m = new ArrayList();
        View rootView = params.getRootView();
        if (rootView != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u2l);
        } else {
            viewGroup = null;
        }
        this.n = viewGroup;
        View rootView2 = params.getRootView();
        if (rootView2 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.fin);
        } else {
            viewGroup2 = null;
        }
        this.p = viewGroup2;
        this.r = new InterfaceC1660910tDK() { // from class: X.0tDu
            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void LIZLLL(HorizonStruct horizonStruct) {
            }

            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void LJII(HorizonStruct horizonStruct) {
            }

            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void onComplete(HorizonStruct horizonStruct) {
            }

            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void LJFF(HorizonStruct horizonStruct, boolean z) {
            }

            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void LJI(Object obj, MediaErrorException mediaErrorException) {
            }

            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void LJIIIZ(float f, Object obj) {
            }

            @Override // X.InterfaceC1662410tFk
            public final void LIZ(HorizonStruct horizonStruct, C1660930tDM result) {
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // X.InterfaceC1662410tFk
            public final void LIZIZ(HorizonStruct horizonStruct, C1660930tDM result) {
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // X.InterfaceC1662410tFk
            public final void LIZJ(HorizonStruct horizonStruct, C1660930tDM result) {
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // X.InterfaceC1662410tFk
            public final void LJ(HorizonStruct horizonStruct, C1660930tDM result) {
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // X.InterfaceC1662410tFk
            public final void LJIIIIZZ(long j, long j2, Object obj) {
                int iIndexOf;
                if (obj == null) {
                    iIndexOf = this.LIZ.getHorizonItemViewModel().getCurrentPosition();
                } else {
                    iIndexOf = params.LIZJ().indexOf(obj);
                }
                InterfaceC1661340tE1 interfaceC1661340tE1 = this.LIZ.q;
                if (interfaceC1661340tE1 != null) {
                    interfaceC1661340tE1.hB(iIndexOf, j / j2, true, 0L);
                }
            }
        };
        this.s = new InterfaceC1660900tDJ() { // from class: X.0tDB
            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void LIZLLL(HorizonModel horizonModel) {
            }

            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void LJII(HorizonModel horizonModel) {
            }

            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void onComplete(HorizonModel horizonModel) {
            }

            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void LJFF(HorizonModel horizonModel, boolean z) {
            }

            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void LJI(Object obj, MediaErrorException mediaErrorException) {
            }

            @Override // X.InterfaceC1662410tFk
            public final void LIZ(HorizonModel horizonModel, C1660930tDM result) {
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // X.InterfaceC1662410tFk
            public final void LIZIZ(HorizonModel horizonModel, C1660930tDM result) {
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // X.InterfaceC1662410tFk
            public final void LIZJ(HorizonModel horizonModel, C1660930tDM result) {
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // X.InterfaceC1662410tFk
            public final void LJ(HorizonModel horizonModel, C1660930tDM result) {
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // X.InterfaceC1662410tFk
            public final void LJIIIZ(float f, Object obj) {
                this.LIZ.y.LIZ = (int) (params.LIZIZ().LJIILIIL / f);
            }

            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void LJIIIIZZ(long j, long j2, Object obj) {
            }
        };
        this.f5541t = C1662180tFN.LIZIZ(params.LIZLLL());
        this.v = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33(params, 28));
        try {
            new StringBuilder();
            String name = C1662030tF8.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
            String strC = O.C(name, getUniqueKey());
            C0BRW c0brw = new C0BRW();
            LifecycleOwner lifecycleOwner = params.LIZ;
            Fragment fragment = (Fragment) (lifecycleOwner instanceof Fragment ? lifecycleOwner : null);
            if (fragment == null || (objCreateFailure = ViewModelProviders.of(fragment, c0brw).get(strC, (Class<Object>) C1662030tF8.class)) == null) {
                LifecycleOwner lifecycleOwner2 = params.LIZ;
                FragmentActivity fragmentActivity = (FragmentActivity) (lifecycleOwner2 instanceof FragmentActivity ? lifecycleOwner2 : null);
                if (fragmentActivity != null) {
                    objCreateFailure = ViewModelProviders.of(fragmentActivity, c0brw).get(strC, (Class<Object>) C1662030tF8.class);
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.hor.pl.HorizonPlayerController", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        ViewModel viewModel = (ViewModel) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
        Intrinsics.checkNotNull(viewModel);
        this.w = (C1662030tF8) viewModel;
        this.x = new ALambdaS917S0100000_33(this, 13);
        LJJ(this.r);
        LJIJJ(this.s);
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        InterfaceC1661340tE1 interfaceC1661340tE1 = this.q;
        if (interfaceC1661340tE1 != null) {
            interfaceC1661340tE1.onPageScrolled(i, f, i2);
        }
    }
}
