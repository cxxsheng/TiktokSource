package X;

import O.O;
import Y.AObserverS263S0100000_33;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.horizon.HorizonView;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.api.IHorizonView;
import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.player.MediaErrorException;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0tDE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1660850tDE extends AbstractC1662370tFg<HorizonModel> implements InterfaceC1661310tDy, InterfaceC1661330tE0, InterfaceC1660890tDI {
    public final HorizonItemViewModel o;
    public InterfaceC1660870tDG p;
    public final List<InterfaceC1660910tDK> q;
    public final C1660860tDF r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final Map<InterfaceC1660870tDG, HorizonPagerAdapter.Holder> f3586t;
    public final Map<InterfaceC1660920tDL, List<C1662390tFi>> u;
    public final RunnableC1660840tDD v;
    public boolean w;

    @Override // X.InterfaceC1661310tDy
    public InterfaceC1661350tE2 LJIIJJI() {
        return null;
    }

    public boolean LJJIIZ() {
        return true;
    }

    @Override // X.InterfaceC1661290tDw
    public final long duration() {
        return this.a.getClipCount();
    }

    @Override // X.InterfaceC1661310tDy
    public final void onUnBind() {
        this.w = false;
        TimonTransmit.android_view_View_removeCallbacks(this.a.getHandyViewPager(), this.v);
    }

    @Override // X.InterfaceC1661310tDy
    public final InterfaceC1660870tDG LJIJ() {
        InterfaceC1660870tDG interfaceC1660870tDG = this.p;
        if (interfaceC1660870tDG == null) {
            HorizonPagerAdapter.Holder currentViewHolder = this.a.getCurrentViewHolder();
            if (currentViewHolder != null) {
                return currentViewHolder.h;
            }
            return null;
        }
        return interfaceC1660870tDG;
    }

    @Override // X.AbstractC1662370tFg
    public C1660930tDM LJIJI() {
        if (!this.o.cl1()) {
            return new C1660930tDM(false, "horizonView is not selected");
        }
        InterfaceC1660870tDG interfaceC1660870tDG = this.p;
        if (interfaceC1660870tDG != null) {
            interfaceC1660870tDG.LJJIIJ(this.r);
        }
        return C1660930tDM.LIZJ;
    }

    @Override // X.AbstractC1662370tFg
    public C1660930tDM LJJIFFI() {
        if (!this.o.cl1()) {
            return new C1660930tDM(false, "horizonView is not selected");
        }
        InterfaceC1660870tDG interfaceC1660870tDG = this.p;
        if (interfaceC1660870tDG != null) {
            interfaceC1660870tDG.LJIILJJIL(this.r);
        }
        return C1660930tDM.LIZJ;
    }

    @Override // X.AbstractC1662370tFg
    public C1660930tDM LJJIII() {
        TimonTransmit.android_view_View_removeCallbacks(this.a.getHandyViewPager(), this.v);
        this.a.setCurrentPosition(0, false, 0L);
        LJJIJIIJIL();
        return C1660930tDM.LIZJ;
    }

    public final void LJJIJIIJIL() {
        InterfaceC1660870tDG interfaceC1660870tDG = this.p;
        if (interfaceC1660870tDG == null) {
            return;
        }
        Iterator it = ((ArrayList) this.q).iterator();
        while (it.hasNext()) {
            interfaceC1660870tDG.LJJIIJ((InterfaceC1660910tDK) it.next());
        }
        interfaceC1660870tDG.LJJIIJ(this.r);
        this.p = null;
    }

    @Override // X.InterfaceC1661310tDy
    public void LJIIIZ(HorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // X.InterfaceC1661360tE3
    public final C1660930tDM LJIIJ(AbstractC1662500tFt operate) {
        Intrinsics.checkNotNullParameter(operate, "operate");
        return C1660930tDM.LIZJ;
    }

    @Override // X.InterfaceC1661330tE0
    public final void LJIILLIIL(AbstractC1663820tI1 preloader) {
        Intrinsics.checkNotNullParameter(preloader, "preloader");
    }

    @Override // X.InterfaceC1661330tE0
    public final void LJJIJ(HorizonPagerAdapter.Holder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // X.InterfaceC1661310tDy
    public final void LJIJJ(InterfaceC1660900tDJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZJ(listener);
    }

    @Override // X.InterfaceC1661330tE0
    public final void LJIIIIZZ(HorizonPagerAdapter.Holder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC1660870tDG interfaceC1660870tDG = holder.h;
        InterfaceC1660870tDG interfaceC1660870tDG2 = this.p;
        if (interfaceC1660870tDG != null && interfaceC1660870tDG2 != null && !(!Intrinsics.areEqual(interfaceC1660870tDG, interfaceC1660870tDG2))) {
            LJJIJIIJIL();
        }
    }

    @Override // X.InterfaceC1661310tDy
    public final void LJJ(InterfaceC1660910tDK listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((ArrayList) this.q).contains(listener)) {
            return;
        }
        ((ArrayList) this.q).add(listener);
        InterfaceC1660870tDG interfaceC1660870tDG = this.p;
        if (interfaceC1660870tDG != null) {
            interfaceC1660870tDG.LJIILJJIL(listener);
        }
    }

    @Override // X.InterfaceC1661330tE0
    public final void LIZ(HorizonPagerAdapter.Holder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        int i = holder.f;
        LJJIJIIJI(holder.h);
        long jDuration = duration();
        int i2 = this.s;
        if (i2 != -1 && i2 % jDuration == jDuration - 1) {
            LJI();
        }
        LJIILIIL(i % jDuration);
        this.s = i;
    }

    @Override // X.InterfaceC1661310tDy
    public final void LJIIZILJ(InterfaceC1660920tDL listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.u.containsKey(listener)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.u.put(listener, arrayList);
        for (Map.Entry entry : ((LinkedHashMap) this.f3586t).entrySet()) {
            InterfaceC1660870tDG interfaceC1660870tDG = (InterfaceC1660870tDG) entry.getKey();
            C1662390tFi c1662390tFi = new C1662390tFi((HorizonPagerAdapter.Holder) entry.getValue(), listener, interfaceC1660870tDG);
            interfaceC1660870tDG.LJIILJJIL(c1662390tFi);
            arrayList.add(c1662390tFi);
        }
    }

    @Override // X.InterfaceC1661330tE0
    public final void LJIJJLI(HorizonPagerAdapter.Holder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC1660870tDG interfaceC1660870tDG = holder.h;
        if (interfaceC1660870tDG != null && !this.f3586t.containsKey(interfaceC1660870tDG)) {
            this.f3586t.put(interfaceC1660870tDG, holder);
            for (Map.Entry entry : ((LinkedHashMap) this.u).entrySet()) {
                InterfaceC1660920tDL interfaceC1660920tDL = (InterfaceC1660920tDL) entry.getKey();
                List list = (List) entry.getValue();
                C1662390tFi c1662390tFi = new C1662390tFi(holder, interfaceC1660920tDL, interfaceC1660870tDG);
                interfaceC1660870tDG.LJIILJJIL(c1662390tFi);
                list.add(c1662390tFi);
            }
            if (this.w && Intrinsics.areEqual(this.a.getCurrentViewHolder(), holder)) {
                start();
            }
        }
    }

    @Override // X.InterfaceC1661330tE0
    public final void LJJI(HorizonPagerAdapter.Holder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC1660870tDG interfaceC1660870tDG = holder.h;
        if (interfaceC1660870tDG != null && this.f3586t.containsKey(interfaceC1660870tDG)) {
            this.f3586t.remove(interfaceC1660870tDG);
            Iterator it = ((LinkedHashMap) this.u).entrySet().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
                while (it2.hasNext()) {
                    C1662390tFi c1662390tFi = (C1662390tFi) it2.next();
                    if (Intrinsics.areEqual(c1662390tFi.LIZJ, interfaceC1660870tDG)) {
                        c1662390tFi.LIZJ.LJJIIJ(c1662390tFi);
                        it2.remove();
                    }
                }
            }
        }
    }

    public final void LJJIJIIJI(InterfaceC1660870tDG interfaceC1660870tDG) {
        if (Intrinsics.areEqual(interfaceC1660870tDG, this.p)) {
            if (!this.e && !this.f && interfaceC1660870tDG != null) {
                interfaceC1660870tDG.LJIILJJIL(this.r);
                return;
            }
            return;
        }
        LJJIJIIJIL();
        if (interfaceC1660870tDG == null) {
            return;
        }
        this.p = interfaceC1660870tDG;
        Iterator it = ((ArrayList) this.q).iterator();
        while (it.hasNext()) {
            interfaceC1660870tDG.LJIILJJIL((InterfaceC1660910tDK) it.next());
        }
        if (!this.e && !this.f) {
            interfaceC1660870tDG.LJIILJJIL(this.r);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0tDF] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0tDD] */
    public C1660850tDE(final HorizonParams params) {
        Object objCreateFailure;
        super(params, 1000L);
        Intrinsics.checkNotNullParameter(params, "params");
        IHorizonView iHorizonView = this.a;
        try {
            new StringBuilder();
            String name = HorizonItemViewModel.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
            String strC = O.C(name, iHorizonView.getUniqueKey());
            C0BRW c0brw = new C0BRW();
            LifecycleOwner lifecycleOwner = params.LIZ;
            Fragment fragment = (Fragment) (lifecycleOwner instanceof Fragment ? lifecycleOwner : null);
            if (fragment == null || (objCreateFailure = ViewModelProviders.of(fragment, c0brw).get(strC, (Class<Object>) HorizonItemViewModel.class)) == null) {
                LifecycleOwner lifecycleOwner2 = params.LIZ;
                FragmentActivity fragmentActivity = (FragmentActivity) (lifecycleOwner2 instanceof FragmentActivity ? lifecycleOwner2 : null);
                if (fragmentActivity != null) {
                    objCreateFailure = ViewModelProviders.of(fragmentActivity, c0brw).get(strC, (Class<Object>) HorizonItemViewModel.class);
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.hor.pl.HorizonListPlayer", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        ViewModel viewModel = (ViewModel) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
        Intrinsics.checkNotNull(viewModel);
        HorizonItemViewModel horizonItemViewModel = (HorizonItemViewModel) viewModel;
        this.o = horizonItemViewModel;
        this.q = new ArrayList();
        this.r = new InterfaceC1660910tDK() { // from class: X.0tDF
            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void LIZLLL(HorizonStruct horizonStruct) {
            }

            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void LJII(HorizonStruct horizonStruct) {
            }

            @Override // X.InterfaceC1662410tFk
            public final void onComplete(HorizonStruct horizonStruct) {
                HorizonView progressCallback;
                C1660850tDE c1660850tDE = this.LIZ;
                if (c1660850tDE.c && !c1660850tDE.e && !c1660850tDE.f) {
                    int currentItem = c1660850tDE.a.getCurrentItem() + 1;
                    InterfaceC1660950tDO interfaceC1660950tDO = params.LJIIJ;
                    if (interfaceC1660950tDO != null && (progressCallback = interfaceC1660950tDO.getProgressCallback()) != null) {
                        progressCallback.onPlayCompleted(this.LIZ.a.getCurrentItem());
                    }
                    final C1660850tDE c1660850tDE2 = this.LIZ;
                    if (this.LIZ.LJ(new AbstractC1662500tFt(c1660850tDE2) { // from class: X.0tDH
                        public final InterfaceC1661310tDy LIZ;

                        {
                            Intrinsics.checkNotNullParameter(c1660850tDE2, "player");
                            this.LIZ = c1660850tDE2;
                        }
                    }).LIZ) {
                        if (!this.LIZ.f3593m.LIZIZ().LJIJI && currentItem >= this.LIZ.duration()) {
                            this.LIZ.a.setCurrentPosition(0, false, 0L);
                        } else {
                            C1660850tDE c1660850tDE3 = this.LIZ;
                            c1660850tDE3.a.setCurrentPosition(currentItem, c1660850tDE3.LJJIIZ(), 0L);
                        }
                    }
                }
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
            public final void LJI(Object obj, MediaErrorException mediaErrorException) {
                this.LIZ.LJII(mediaErrorException);
            }

            @Override // X.InterfaceC1662410tFk
            public final void LJFF(HorizonStruct horizonStruct, boolean z) {
                if (z) {
                    this.LIZ.LJIILL(true);
                }
            }

            @Override // X.InterfaceC1662410tFk
            public final /* bridge */ /* synthetic */ void LJIIIIZZ(long j, long j2, Object obj) {
            }
        };
        this.s = -1;
        this.f3586t = new LinkedHashMap();
        this.u = new LinkedHashMap();
        this.v = new Runnable() { // from class: X.0tDD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.a.getHandyViewPager().getChildCount() > 0) {
                    this.a.start();
                } else {
                    TimonTransmit.android_view_View_post(this.a.a.getHandyViewPager(), this);
                }
            }
        };
        horizonItemViewModel.g.LJ(new AObserverS263S0100000_33(this, 19));
    }

    @Override // X.AbstractC1662370tFg
    /* renamed from: LJJIIZI, reason: merged with bridge method [inline-methods] */
    public C1660930tDM LJJII(HorizonModel data) {
        InterfaceC1660870tDG interfaceC1660870tDG;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!this.o.cl1()) {
            return new C1660930tDM(false, "horizonView is not selected");
        }
        if (!this.o.f) {
            return new C1660930tDM(false, "autoPlay not enable");
        }
        if (duration() < 1) {
            return new C1660930tDM(false, "duration < 1");
        }
        if (this.a.getHandyViewPager().getChildCount() == 0) {
            TimonTransmit.android_view_View_post(this.a.getHandyViewPager(), this.v);
            return new C1660930tDM(false, "handyViewPager.childCount == 0");
        }
        HorizonPagerAdapter.Holder currentViewHolder = this.a.getCurrentViewHolder();
        String str = null;
        if (currentViewHolder != null) {
            interfaceC1660870tDG = currentViewHolder.h;
        } else {
            interfaceC1660870tDG = null;
        }
        LJJIJIIJI(interfaceC1660870tDG);
        InterfaceC1660870tDG interfaceC1660870tDG2 = this.p;
        if (interfaceC1660870tDG2 == null) {
            this.w = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cardPlayer is null, holder: ");
            sb.append(currentViewHolder);
            sb.append(", tag: ");
            if (currentViewHolder != null) {
                str = currentViewHolder.i;
            }
            sb.append(str);
            return new C1660930tDM(false, StringBuilderCache.release(sb));
        }
        this.w = false;
        interfaceC1660870tDG2.LJIILJJIL(this.r);
        return C1660930tDM.LIZJ;
    }

    @Override // X.InterfaceC1661330tE0
    public final void LJIIL(HorizonPagerAdapter.Holder holder, InterfaceC1660870tDG interfaceC1660870tDG) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }
}
