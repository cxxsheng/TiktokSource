package X;

import O.O;
import Y.AObserverS263S0100000_33;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.horizon.api.IHorizonView;
import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.player.MediaErrorException;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.bytedance.android.horizon.vm.HorizonVHOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1662360tFf extends AbstractC1662370tFg<HorizonStruct> implements InterfaceC1660870tDG, InterfaceC1663610tHg {
    public final View o;
    public final InterfaceC1660220tCD p;
    public final HorizonVHOwner q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public C1662470tFq f3592t;
    public final HorizonItemViewModel u;
    public long v;

    public abstract long LJJIIZ();

    public void onPageScrollStateChanged(int i) {
    }

    @Override // X.InterfaceC1663610tHg, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // X.InterfaceC1663610tHg, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
    }

    @Override // X.InterfaceC1660690tCy
    public void onViewHolderUnSelected() {
        stop();
        this.s = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0tFq, androidx.lifecycle.LifecycleObserver] */
    public void LJJIJIIJI() {
        ?? r1 = new LifecycleEventObserver() { // from class: X.0tFq
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_PAUSE) {
                    this.a.pause();
                } else {
                    if (event != Lifecycle.Event.ON_RESUME) {
                        return;
                    }
                    this.a.resume();
                }
            }
        };
        this.f3592t = r1;
        this.p.getLifecycle().addObserver(r1);
    }

    public void LJJIJIIJIL() {
        InterfaceC1661310tDy horizonListPlayer = this.a.getHorizonListPlayer();
        Intrinsics.checkNotNull(horizonListPlayer);
        setSpeed(horizonListPlayer.getSpeed());
        horizonListPlayer.LJIJJ(new InterfaceC1660900tDJ() { // from class: X.0tFs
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
                this.LIZ.setSpeed(f);
            }

            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void LJIIIIZZ(long j, long j2, Object obj) {
            }
        });
    }

    @Override // X.InterfaceC1661290tDw
    public final long duration() {
        if (this.v < 0) {
            this.v = LJJIIZ();
        }
        return this.v;
    }

    @Override // X.InterfaceC1660690tCy
    public void onViewHolderSelected(int i) {
        this.s = true;
        start();
    }

    @Override // X.InterfaceC1660870tDG
    public final void LJIILJJIL(InterfaceC1660910tDK listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZJ(listener);
    }

    @Override // X.InterfaceC1660870tDG
    public final void LJJIIJ(InterfaceC1660910tDK listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.j.remove(listener);
    }

    public void LIZLLL(boolean z) {
        this.b = null;
        this.s = false;
        this.c = false;
        this.d = null;
        this.e = false;
        this.f = false;
        this.h = -1L;
        this.i = false;
        this.v = -1L;
        C1662470tFq c1662470tFq = this.f3592t;
        if (z && c1662470tFq != null) {
            this.p.getLifecycle().removeObserver(c1662470tFq);
            this.f3592t = null;
        }
    }

    @Override // X.AbstractC1662370tFg
    public final C1660930tDM LJ(AbstractC1662500tFt operate) {
        Intrinsics.checkNotNullParameter(operate, "operate");
        if ((operate instanceof C1662440tFn) || (operate instanceof C1662420tFl) || (operate instanceof C1662430tFm) || (operate instanceof C1662450tFo)) {
            if (!this.s) {
                return new C1660930tDM(false, "current holder is unselected");
            }
            if (!(operate instanceof C1662450tFo) && !this.u.cl1()) {
                return new C1660930tDM(false, "current horizon is unselected");
            }
        }
        return super.LJ(operate);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1662360tFf(C1662890tGW vhContext, long j) {
        Object objCreateFailure;
        super(vhContext.LIZLLL, j);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        View view = vhContext.LIZIZ;
        this.o = view;
        this.p = vhContext.LIZJ;
        this.q = vhContext.LJ;
        view.getContext();
        IHorizonView iHorizonView = this.a;
        HorizonParams horizonParams = this.f3593m;
        try {
            new StringBuilder();
            String name = HorizonItemViewModel.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
            String strC = O.C(name, iHorizonView.getUniqueKey());
            C0BRW c0brw = new C0BRW();
            LifecycleOwner lifecycleOwner = horizonParams.LIZ;
            Fragment fragment = (Fragment) (lifecycleOwner instanceof Fragment ? lifecycleOwner : null);
            if (fragment == null || (objCreateFailure = ViewModelProviders.of(fragment, c0brw).get(strC, (Class<Object>) HorizonItemViewModel.class)) == null) {
                LifecycleOwner lifecycleOwner2 = horizonParams.LIZ;
                FragmentActivity fragmentActivity = (FragmentActivity) (lifecycleOwner2 instanceof FragmentActivity ? lifecycleOwner2 : null);
                if (fragmentActivity != null) {
                    objCreateFailure = ViewModelProviders.of(fragmentActivity, c0brw).get(strC, (Class<Object>) HorizonItemViewModel.class);
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.hor.pl.AbsHorizonCardPlayer", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        ViewModel viewModel = (ViewModel) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
        Intrinsics.checkNotNull(viewModel);
        this.u = (HorizonItemViewModel) viewModel;
        this.v = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1663700tHp
    /* renamed from: LJJIIZI, reason: merged with bridge method [inline-methods] */
    public void LIZIZ(int i, HorizonStruct data) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(data, "data");
        this.b = data;
        this.r = i;
        IHorizonView iHorizonView = this.a;
        HorizonParams horizonParams = this.f3593m;
        Object obj = null;
        try {
            new StringBuilder();
            String name = HorizonItemViewModel.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
            String strC = O.C(name, iHorizonView.getUniqueKey());
            C0BRW c0brw = new C0BRW();
            LifecycleOwner lifecycleOwner = horizonParams.LIZ;
            if (!(lifecycleOwner instanceof Fragment)) {
                lifecycleOwner = null;
            }
            Fragment fragment = (Fragment) lifecycleOwner;
            if (fragment == null || (objCreateFailure = ViewModelProviders.of(fragment, c0brw).get(strC, (Class<Object>) HorizonItemViewModel.class)) == null) {
                LifecycleOwner lifecycleOwner2 = horizonParams.LIZ;
                if (!(lifecycleOwner2 instanceof FragmentActivity)) {
                    lifecycleOwner2 = null;
                }
                FragmentActivity fragmentActivity = (FragmentActivity) lifecycleOwner2;
                if (fragmentActivity != null) {
                    objCreateFailure = ViewModelProviders.of(fragmentActivity, c0brw).get(strC, (Class<Object>) HorizonItemViewModel.class);
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.hor.pl.AbsHorizonCardPlayer", "playObserveSelected", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        ViewModel viewModel = (ViewModel) obj;
        Intrinsics.checkNotNull(viewModel);
        C1657820t8L<Boolean> c1657820t8L = ((HorizonItemViewModel) viewModel).e;
        HorizonVHOwner owner = this.q;
        AObserverS263S0100000_33 aObserverS263S0100000_33 = new AObserverS263S0100000_33(this, 16);
        Intrinsics.checkNotNullParameter(owner, "owner");
        c1657820t8L.LIZ(owner, aObserverS263S0100000_33, true, AFLambdaS377S0000000_19.get$arr$(33));
    }
}
