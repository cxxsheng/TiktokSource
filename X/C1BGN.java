package X;

import O.O;
import Y.ARunnableS0S0210100_46;
import Y.ARunnableS45S1200000_46;
import Y.ASListenerS2S0300000_26;
import android.app.Application;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TabHost;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.ComponentActivity;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1BGN, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BGN implements View.OnAttachStateChangeListener {
    public Boolean a;
    public final /* synthetic */ C1BGL b;
    public final /* synthetic */ InterfaceC2206281BGl c;
    public final /* synthetic */ InterfaceC2206251BGi d;
    public final /* synthetic */ ComponentActivity e;
    public final /* synthetic */ long f;
    public final /* synthetic */ C1BFL g;
    public final /* synthetic */ long h;
    public final /* synthetic */ boolean i;

    public final void LIZ() {
        if (this.b.LJI.isEmpty()) {
            return;
        }
        this.b.LJIIIIZZ();
        Iterator<T> it = this.b.LJI.iterator();
        while (it.hasNext()) {
            ((AbstractC2206101BFt) it.next()).LJFF();
        }
        this.b.LJI.clear();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Application application;
        if (!Intrinsics.areEqual(this.a, Boolean.TRUE)) {
            return;
        }
        this.a = Boolean.FALSE;
        InterfaceC2206251BGi interfaceC2206251BGi = this.d;
        if (interfaceC2206251BGi != null) {
            interfaceC2206251BGi.log("onViewDetached");
        }
        LIZ();
        if (C1BFM.LJIIIIZZ) {
            C1BGQ c1bgq = this.b.LJIILJJIL;
            List<C1BFI> list = C1BFM.LIZIZ;
            if (c1bgq != null) {
                ((ArrayList) list).remove(c1bgq);
            }
            ComponentActivity componentActivity = this.e;
            if (componentActivity != null && (application = componentActivity.getApplication()) != null) {
                application.unregisterActivityLifecycleCallbacks(this.b.LJIILIIL);
            }
        }
        C1BGL c1bgl = this.b;
        if (!c1bgl.LJIIIIZZ) {
            c1bgl.LJ.LJFF(new C1298000jlz(c1bgl.LIZ));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object objProvide;
        View view2;
        ComponentActivity componentActivity;
        C1BGL c1bgl;
        C1BGQ c1bgq;
        final ViewGroup viewGroup;
        Boolean bool = this.a;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return;
        }
        this.a = bool2;
        LIZ();
        C1BGL c1bgl2 = this.b;
        InterfaceC2206281BGl interfaceC2206281BGl = this.c;
        if (interfaceC2206281BGl == null) {
            objProvide = null;
        } else {
            objProvide = interfaceC2206281BGl.provide();
        }
        c1bgl2.LJIIIZ = objProvide;
        C1BGL c1bgl3 = this.b;
        if (c1bgl3.LJIIIZ != null) {
            View view3 = c1bgl3.LIZ;
            String str = c1bgl3.LJIIJ;
            Intrinsics.checkNotNullParameter(view3, "view");
            if (str == null) {
                ViewParent parent = view3.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null && viewGroup.getTag(R.id.ybp) == null) {
                    View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: X.0uJi
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View view4) {
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View view4) {
                            viewGroup.setTag(R.id.ybp, null);
                            viewGroup.removeOnAttachStateChangeListener(this);
                            C1703300uJh.LIZIZ(String.valueOf(viewGroup.hashCode()));
                        }
                    };
                    viewGroup.setTag(R.id.ybp, onAttachStateChangeListener);
                    viewGroup.addOnAttachStateChangeListener(onAttachStateChangeListener);
                }
            }
        }
        C1BGL c1bgl4 = this.b;
        View view4 = c1bgl4.LIZ;
        Object parent2 = view4.getParent();
        if (parent2 instanceof View) {
            view2 = (View) parent2;
        } else {
            view2 = null;
        }
        ArrayList arrayList = new ArrayList();
        final View view5 = view4;
        while (view2 != null) {
            Iterator<InterfaceC2206161BFz> it = c1bgl4.LJFF.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InterfaceC2206161BFz next = it.next();
                AbstractC2206101BFt abstractC2206101BFtLIZ = next.LIZ(view2);
                if (abstractC2206101BFtLIZ != null && Boolean.valueOf(arrayList.add(abstractC2206101BFtLIZ)) != null) {
                    if (next == null) {
                        break;
                    }
                }
            }
            Iterator it2 = ((ArrayList) C1BFM.LIZ).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                AbstractC2206101BFt abstractC2206101BFtLIZ2 = ((InterfaceC2206161BFz) next2).LIZ(view2);
                if (abstractC2206101BFtLIZ2 != null && Boolean.valueOf(arrayList.add(abstractC2206101BFtLIZ2)) != null) {
                    if (next2 == null) {
                        break;
                    }
                }
            }
            if (view2 instanceof RecyclerView) {
                final RecyclerView recyclerView = (RecyclerView) view2;
                arrayList.add(new AbstractC2206101BFt(recyclerView) { // from class: X.0i03
                    public final RecyclerView LJFF;
                    public ASListenerS2S0300000_26 LJI;

                    @Override // X.AbstractC2206101BFt
                    public final void LJ() {
                        ASListenerS2S0300000_26 aSListenerS2S0300000_26 = this.LJI;
                        if (aSListenerS2S0300000_26 != null) {
                            this.LJFF.removeOnScrollListener(aSListenerS2S0300000_26);
                            this.LJI = null;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(recyclerView);
                        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                        this.LJFF = recyclerView;
                    }

                    @Override // X.AbstractC2206101BFt
                    public final void LIZJ(ARunnableS45S1200000_46 callback) {
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        ASListenerS2S0300000_26 aSListenerS2S0300000_26 = new ASListenerS2S0300000_26(new Ref.IntRef(), new Ref.IntRef(), callback, 2);
                        this.LJFF.addOnScrollListener(aSListenerS2S0300000_26);
                        this.LJI = aSListenerS2S0300000_26;
                    }
                });
            } else if (view2 instanceof ViewPager) {
                arrayList.add(new C1BGV((ViewPager) view2, view5));
            } else if (view2 instanceof ViewPager2) {
                final ViewPager2 viewPager2 = (ViewPager2) view2;
                arrayList.add(new AbstractC2206101BFt(viewPager2, view5) { // from class: X.1BGb
                    public final ViewPager2 LJFF;
                    public final View LJI;
                    public C2206171BGa LJII;

                    @Override // X.AbstractC2206101BFt
                    public final void LJ() {
                        C2206171BGa c2206171BGa = this.LJII;
                        if (c2206171BGa != null) {
                            this.LJFF.unregisterOnPageChangeCallback(c2206171BGa);
                            this.LJII = null;
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v0, types: [X.1BGa, androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback] */
                    @Override // X.AbstractC2206101BFt
                    public final void LIZJ(final ARunnableS45S1200000_46 callback) {
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        ?? r1 = new ViewPager2.OnPageChangeCallback() { // from class: X.1BGa
                            public Integer a;
                            public Integer b;

                            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                            public final void onPageSelected(int i) {
                                Integer num = this.a;
                                if (num != null && num.intValue() == i) {
                                    this.a = null;
                                    this.b = null;
                                } else {
                                    this.a = Integer.valueOf(i);
                                    this.b = Integer.valueOf(i);
                                    callback.run();
                                }
                            }

                            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                            public final void onPageScrolled(int i, float f, int i2) {
                                Integer num = this.b;
                                if (num != null && i == num.intValue() && f == 0.0f) {
                                    C2206181BGb c2206181BGb = this;
                                    boolean z = c2206181BGb.LIZIZ;
                                    c2206181BGb.LIZIZ = false;
                                    callback.run();
                                    this.LIZIZ = z;
                                    this.b = null;
                                }
                            }
                        };
                        this.LJFF.registerOnPageChangeCallback(r1);
                        this.LJII = r1;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewPager2);
                        Intrinsics.checkNotNullParameter(viewPager2, "viewPager");
                        Intrinsics.checkNotNullParameter(view5, "page");
                        this.LJFF = viewPager2;
                        this.LJI = view5;
                    }
                });
            } else if (view2 instanceof CoordinatorLayout) {
                final CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view2;
                arrayList.add(new AbstractC2206101BFt(coordinatorLayout) { // from class: X.0hzt
                    public final CoordinatorLayout LJFF;
                    public C1229750hzu LJI;

                    @Override // X.AbstractC2206101BFt
                    public final void LJ() {
                        AppBarLayout appBarLayoutLJI;
                        C1229750hzu c1229750hzu = this.LJI;
                        if (c1229750hzu != null && (appBarLayoutLJI = LJI()) != null) {
                            appBarLayoutLJI.removeOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) c1229750hzu);
                            this.LJI = null;
                        }
                    }

                    public final AppBarLayout LJI() {
                        Iterator<Integer> it3 = RangesKt___RangesKt.until(0, this.LJFF.getChildCount()).iterator();
                        while (it3.hasNext()) {
                            View childAt = this.LJFF.getChildAt(((IntIterator) it3).nextInt());
                            if (childAt instanceof AppBarLayout) {
                                return (AppBarLayout) childAt;
                            }
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(coordinatorLayout);
                        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
                        this.LJFF = coordinatorLayout;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0hzu, com.google.android.material.appbar.AppBarLayout$OnOffsetChangedListener] */
                    @Override // X.AbstractC2206101BFt
                    public final void LIZJ(final ARunnableS45S1200000_46 callback) {
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        AppBarLayout appBarLayoutLJI = LJI();
                        if (appBarLayoutLJI == 0) {
                            return;
                        }
                        final Ref.IntRef intRef = new Ref.IntRef();
                        ?? r0 = new AppBarLayout.OnOffsetChangedListener() { // from class: X.0hzu
                            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                                Ref.IntRef lastOffset = intRef;
                                Runnable callback2 = callback;
                                Intrinsics.checkNotNullParameter(lastOffset, "$lastOffset");
                                Intrinsics.checkNotNullParameter(callback2, "$callback");
                                if (i != lastOffset.element) {
                                    callback2.run();
                                    lastOffset.element = i;
                                }
                            }
                        };
                        appBarLayoutLJI.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) r0);
                        this.LJI = r0;
                    }
                });
            } else if (!view2.canScrollVertically(1) && !view2.canScrollVertically(-1) && !view2.canScrollHorizontally(1) && !view2.canScrollHorizontally(-1)) {
                if (!(view2 instanceof NestedScrollingParent) && !(view2.getParent() instanceof NestedScrollingParent) && !(view2 instanceof NestedScrollingChild)) {
                    if (view2 instanceof TabHost) {
                        arrayList.add(new C2397391ImM((TabHost) view2));
                    }
                } else {
                    arrayList.add(new C19805812Uj(view2));
                }
            } else {
                arrayList.add(new C19805612Uh(view2));
            }
            Object parent3 = view2.getParent();
            if (!(parent3 instanceof View)) {
                break;
            }
            view5 = view2;
            view2 = (View) parent3;
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            AbstractC2206101BFt abstractC2206101BFt = (AbstractC2206101BFt) it3.next();
            abstractC2206101BFt.LIZLLL = c1bgl4;
            abstractC2206101BFt.LJ = view4;
        }
        List<AbstractC2206101BFt> list = this.b.LJI;
        C1BFL check = this.g;
        ArrayList arrayList2 = new ArrayList();
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            Object next3 = it4.next();
            AbstractC2206101BFt abstractC2206101BFt2 = (AbstractC2206101BFt) next3;
            Intrinsics.checkNotNullParameter(check, "check");
            C1BE4 c1be4LIZ = check.LIZ(abstractC2206101BFt2.LIZ);
            abstractC2206101BFt2.LIZIZ = c1be4LIZ.LIZIZ;
            abstractC2206101BFt2.LIZJ = c1be4LIZ.LIZJ;
            if (c1be4LIZ.LIZ) {
                arrayList2.add(next3);
            }
        }
        ((ArrayList) list).addAll(arrayList2);
        if (this.d != null) {
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(this.b.LJI, null, null, null, 0, null, null, 63, null);
            C1BGL c1bgl5 = this.b;
            ArrayList arrayList3 = new ArrayList();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                Object next4 = it5.next();
                if (!((ArrayList) c1bgl5.LJI).contains(next4)) {
                    arrayList3.add(next4);
                }
            }
            this.d.log(O.C("detectors: ", strJoinToString$default, ", not pass: ", CollectionsKt___CollectionsKt.joinToString$default(arrayList3, null, null, null, 0, null, null, 63, null)));
        }
        if (C1BFM.LJIIIIZZ && (c1bgq = (c1bgl = this.b).LJIILJJIL) != null) {
            c1bgl.LJ.LJIJI = C1BFM.LIZJ;
            C1BFM.LIZ(c1bgq);
        }
        if (C1BFM.LJIIIIZZ && (componentActivity = this.e) != null) {
            this.b.LJIIL(componentActivity);
            Application application = this.e.getApplication();
            if (application != null) {
                application.registerActivityLifecycleCallbacks(this.b.LJIILIIL);
            }
        }
        C1BGL.LJFF(this.f, new ARunnableS0S0210100_46(this.h, this, this.b, this.i, 0));
    }

    public C1BGN(C1BGL c1bgl, InterfaceC2206281BGl interfaceC2206281BGl, InterfaceC2206251BGi interfaceC2206251BGi, ComponentActivity componentActivity, long j, C1BFL c1bfl, long j2, boolean z) {
        this.b = c1bgl;
        this.c = interfaceC2206281BGl;
        this.d = interfaceC2206251BGi;
        this.e = componentActivity;
        this.f = j;
        this.g = c1bfl;
        this.h = j2;
        this.i = z;
    }
}
