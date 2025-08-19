package X;

import android.view.View;
import com.bytedance.android.horizon.vm.HorizonLiveData;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t79, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1657080t79 extends QViewModel implements IFeedSlidesPhotosVM {
    public static final /* synthetic */ int F = 0;
    public boolean B;
    public boolean C;
    public Function0<Integer> E;
    public Function0<C1660520tCh> h;
    public boolean n;
    public Function0<Boolean> o;

    /* renamed from: t, reason: collision with root package name */
    public WeakReference<View> f3567t;
    public Function0<? extends IFeedSlidesPhotosVM> x;
    public InterfaceC1662950tGc y;
    public InterfaceC1657260t7R z;
    public final C1657820t8L<Boolean> a = new C1657820t8L<>();
    public final C1657820t8L<Integer> b = new C1657820t8L<>();
    public final C1657820t8L<Integer> c = new C1657820t8L<>();
    public final C1657820t8L<IFeedSlidesPhotosVM.PhotoScaleMoment> d = new C1657820t8L<>();
    public final C1657820t8L<Boolean> e = new C1657820t8L<>();
    public final C1657820t8L<Boolean> f = new C1657820t8L<>();
    public final C1657820t8L<Boolean> g = new C1657820t8L<>();
    public final C1657820t8L<Set<Integer>> i = new C1657820t8L<>();
    public final C1657820t8L<Boolean> j = new C1657820t8L<>();
    public final C1657820t8L<Boolean> k = new C1657820t8L<>();
    public Pair<String, Boolean> l = new Pair<>("", Boolean.FALSE);

    /* renamed from: m, reason: collision with root package name */
    public final C1657820t8L<String> f3566m = new C1657820t8L<>();
    public final C1657820t8L<Boolean> p = new C1657820t8L<>();
    public final C1657820t8L<Boolean> q = new C1657820t8L<>();
    public final C1657820t8L<Boolean> r = new C1657820t8L<>();
    public final C1657820t8L<Boolean> s = new C1657820t8L<>();
    public final C1657820t8L<ICommonHorizonView> u = new C1657820t8L<>();
    public final QLiveData<ICommonHorizonView> v = new QLiveData<>();
    public final C1657820t8L<InterfaceC818400Vwp> w = new C1657820t8L<>();
    public final C1657820t8L<Pair<Integer, Boolean>> A = new C1657820t8L<>();
    public final C1657820t8L<InterfaceC20120813hL> D = new C1657820t8L<>();

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void Fi0() {
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void Hy() {
        this.n = false;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void ex() {
        this.C = false;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void fd0() {
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final C1657820t8L D31() {
        return this.q;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final C1657820t8L DF0() {
        return this.i;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final boolean EE0() {
        return this.n;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final C1657820t8L GJ() {
        return this.p;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final C1657820t8L HH() {
        return this.D;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final C1657820t8L Hf0() {
        return this.f3566m;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final C1657820t8L NK0() {
        return this.e;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final C1657820t8L Nn() {
        return this.r;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final C1657820t8L UE0() {
        return this.b;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final C1657820t8L Wh0() {
        return this.s;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final boolean X71() {
        return this.C;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final C1657820t8L bh0() {
        return this.u;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final C1657820t8L dO() {
        return this.f;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final Pair<String, Boolean> f80() {
        return this.l;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final C1657820t8L gQ0() {
        return this.A;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final boolean gb1() {
        return this.B;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final Function0<Integer> getPinchDeltaPivotY() {
        return this.E;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final HorizonLiveData<Boolean> isDragging() {
        return this.g;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final C1657820t8L lp0() {
        return this.k;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final C1657820t8L pT0() {
        return this.j;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final C1657820t8L pe1() {
        return this.d;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final C1657820t8L t41() {
        return this.w;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final C1657820t8L wC() {
        return this.c;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final C1657820t8L xZ() {
        return this.a;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final Function0<Boolean> yJ0() {
        return this.o;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final IFeedSlidesPhotosVM XC0() {
        IFeedSlidesPhotosVM iFeedSlidesPhotosVMInvoke;
        Function0<? extends IFeedSlidesPhotosVM> function0 = this.x;
        if (function0 == null || (iFeedSlidesPhotosVMInvoke = function0.invoke()) == null) {
            return this;
        }
        return iFeedSlidesPhotosVMInvoke;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final View getFeedHolderRootView() {
        WeakReference<View> weakReference = this.f3567t;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final C1660520tCh getHorizonPlayInfo() {
        Function0<C1660520tCh> function0 = this.h;
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void Eo0(boolean z) {
        this.B = z;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void N60(Function0<C1660520tCh> function0) {
        this.h = function0;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void h30(Function0<Boolean> function0) {
        this.o = function0;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void le0(Function0<? extends IFeedSlidesPhotosVM> function0) {
        this.x = function0;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void Fe1(InterfaceC1657260t7R accessibilityClickListener) {
        Intrinsics.checkNotNullParameter(accessibilityClickListener, "accessibilityClickListener");
        this.z = accessibilityClickListener;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void setHolderRootView(View view) {
        this.f3567t = new WeakReference<>(view);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void sj1(Pair<String, Boolean> pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        this.l = pair;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void Ry(C1662680tGB renderInfo) {
        Intrinsics.checkNotNullParameter(renderInfo, "renderInfo");
        this.D.LJI(renderInfo);
    }

    public final void Yk1(C1657170t7I playControlManager) {
        Intrinsics.checkNotNullParameter(playControlManager, "playControlManager");
        this.w.LJI(playControlManager);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void x40(boolean z) {
        this.s.LJI(Boolean.valueOf(z));
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void ET(int i) {
        this.A.LJII(new Pair<>(Integer.valueOf(i), Boolean.TRUE));
    }

    public final void Zk1(boolean z) {
        if (z) {
            this.r.LJII(Boolean.TRUE);
        } else {
            this.r.LJI(Boolean.TRUE);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void EW0(Set<Integer> set, boolean z) {
        if (z) {
            this.i.LJII(set);
        } else {
            this.i.LJI(set);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void xz0(String str, boolean z) {
        if (z) {
            this.f3566m.LJII(str);
        } else {
            this.f3566m.LJI(str);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void GC0(boolean z, boolean z2) {
        if (z2) {
            this.a.LJII(Boolean.valueOf(z));
        } else {
            this.a.LJI(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void IH(int i, boolean z) {
        if (z) {
            this.b.LJII(Integer.valueOf(i));
        } else {
            this.b.LJI(Integer.valueOf(i));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void K70(boolean z, boolean z2) {
        if (z2) {
            this.f.LJII(Boolean.valueOf(z));
        } else {
            this.f.LJI(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void QW(boolean z, boolean z2) {
        if (z2) {
            this.q.LJII(Boolean.valueOf(z));
        } else {
            this.q.LJI(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void RV(int i, boolean z) {
        if (z) {
            this.c.LJII(Integer.valueOf(i));
        } else {
            this.c.LJI(Integer.valueOf(i));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void Vp(boolean z, boolean z2) {
        if (z2) {
            this.k.LJII(Boolean.valueOf(z));
        } else {
            this.k.LJI(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void b81(boolean z, boolean z2) {
        if (z2) {
            this.g.LJII(Boolean.valueOf(z));
        } else {
            this.g.LJI(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void cC(boolean z, boolean z2) {
        if (z2) {
            this.p.LJII(Boolean.valueOf(z));
        } else {
            this.p.LJI(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void k21(ICommonHorizonView commonHorizonView, boolean z) {
        Intrinsics.checkNotNullParameter(commonHorizonView, "commonHorizonView");
        if (z) {
            this.u.LJII(commonHorizonView);
            this.v.postValue(commonHorizonView);
        } else {
            this.u.LJI(commonHorizonView);
            this.v.setValue(commonHorizonView);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public void onScaleChangeEvent(IFeedSlidesPhotosVM.PhotoScaleMoment event, boolean z) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (z) {
            this.d.LJII(event);
        } else {
            this.d.LJI(event);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void yA(boolean z, boolean z2) {
        if (z2) {
            this.j.LJII(Boolean.valueOf(z));
        } else {
            this.j.LJI(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM
    public final void yB(boolean z, boolean z2) {
        if (z2) {
            C1657820t8L<Boolean> c1657820t8L = this.e;
            Boolean boolValueOf = Boolean.valueOf(z);
            Intrinsics.checkNotNullParameter(c1657820t8L, "<this>");
            if (!Intrinsics.areEqual(boolValueOf, c1657820t8L.getValue())) {
                c1657820t8L.LJII(boolValueOf);
                return;
            }
            return;
        }
        C1657820t8L<Boolean> c1657820t8L2 = this.e;
        Boolean boolValueOf2 = Boolean.valueOf(z);
        Intrinsics.checkNotNullParameter(c1657820t8L2, "<this>");
        if (Intrinsics.areEqual(boolValueOf2, c1657820t8L2.getValue())) {
            return;
        }
        c1657820t8L2.LJI(boolValueOf2);
    }
}
