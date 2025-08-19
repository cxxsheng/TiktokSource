package X;

import Y.AObjectS159S0100000_21;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.absettings.ResultDualDurationMobSettings;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.renderpipeline.ItemEffectiveExposureListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y3O, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y3O extends BaseModule {
    public InterfaceC891850Ys0<C898510Z6o> d;
    public RecyclerViewAbstract e;
    public C0Z4H<C898510Z6o> f;
    public boolean j;
    public final List<C0Y3P> g = new ArrayList();
    public final List<C0Y3P> h = new ArrayList();
    public final List<C0Y3P> i = new ArrayList();
    public final AObjectS159S0100000_21 k = new AObjectS159S0100000_21(this, 385);
    public final AObjectS159S0100000_21 l = new AObjectS159S0100000_21(this, 387);

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS159S0100000_21 f2497m = new AObjectS159S0100000_21(this, 386);
    public final C0Y3N n = new ByteXGenericLifecycleObserver() { // from class: X.0Y3N
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_RESUME) {
                onResume();
            } else if (event == Lifecycle.Event.ON_PAUSE) {
                onPause();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
        public final void onPause() {
            C0Y3P c0y3p;
            List<CachalotCard<?>> listLLZZZZ = this.a.LLZZZZ();
            if (listLLZZZZ != null) {
                C0Y3O c0y3o = this.a;
                for (ItemEffectiveExposureListener itemEffectiveExposureListener : listLLZZZZ) {
                    String desc = null;
                    if ((itemEffectiveExposureListener instanceof C0Y3P) && (c0y3p = (C0Y3P) itemEffectiveExposureListener) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onPause onChanged: ");
                        Aweme aweme = c0y3p.getAweme();
                        if (aweme != null) {
                            desc = aweme.getDesc();
                        }
                        sb.append(desc);
                        StringBuilderCache.release(sb);
                        C0Y3P c0y3p2 = (C0Y3P) itemEffectiveExposureListener;
                        if (!c0y3p2.LJIJI() && c0y3p2.LJJJJJL()) {
                            ((ArrayList) c0y3o.i).add(itemEffectiveExposureListener);
                        }
                        C0Y3Q.LIZ(c0y3p);
                        C0Y3Q.LIZIZ(c0y3p, c0y3p.getAweme());
                    }
                }
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
        public final void onResume() {
            String desc;
            C0Y3O c0y3o = this.a;
            Iterator it = ((ArrayList) c0y3o.i).iterator();
            while (it.hasNext()) {
                C0Y3P c0y3p = (C0Y3P) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onResume onChanged: ");
                Aweme aweme = c0y3p.getAweme();
                if (aweme != null) {
                    desc = aweme.getDesc();
                } else {
                    desc = null;
                }
                sb.append(desc);
                sb.append(" cardsAtRatioForPause size:");
                sb.append(((ArrayList) c0y3o.i).size());
                StringBuilderCache.release(sb);
                C0Y3O.I0(0, c0y3p);
            }
            ((ArrayList) this.a.i).clear();
        }
    };

    public static boolean J0() {
        return !((Boolean) ResultDualDurationMobSettings.LIZ.getValue()).booleanValue();
    }

    public final List<CachalotCard<?>> LLZZZZ() {
        List<CachalotCard<?>> listLLZZZZ;
        if (J0()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = this.d;
        if (interfaceC891850Ys0 != null && (listLLZZZZ = interfaceC891850Ys0.LLZZZZ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLLZZZZ) {
                if (obj instanceof C867660Xu5) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        RecyclerViewAbstract recyclerViewAbstractE;
        NextLiveData<TabInfo> nextLiveDataZk1;
        NextLiveData<Integer> nextLiveDataYl1;
        Object next3;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        if (J0()) {
            return;
        }
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        this.d = (InterfaceC891850Ys0) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof C0Z4H)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C0Z4H)) {
            next2 = null;
        }
        this.f = (C0Z4H) next2;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = this.d;
        if (interfaceC891850Ys0 != null) {
            recyclerViewAbstractE = interfaceC891850Ys0.e();
        } else {
            recyclerViewAbstractE = null;
        }
        this.e = recyclerViewAbstractE;
        FragmentActivity fragmentActivity = moduleContext.LIZJ;
        if (fragmentActivity == null) {
            return;
        }
        Lifecycle lifecycle = fragmentActivity.getLifecycle();
        if (lifecycle != null) {
            lifecycle.addObserver(this.n);
        }
        C874120YAt c874120YAt = moduleContext.LIZLLL;
        if (c874120YAt != null) {
            Iterator<T> it3 = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it3.hasNext()) {
                    next3 = it3.next();
                    if (next3 instanceof C0Z4H) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            if (next3 instanceof C0Z4H) {
                obj = next3;
            }
            C0Z4H c0z4h = (C0Z4H) obj;
            if (c0z4h != null) {
                c0z4h.LJJIIZI(fragmentActivity, this.f2497m);
            }
        }
        SearchIntermediateViewModel.Companion.getClass();
        SearchIntermediateViewModel searchIntermediateViewModelLIZIZ = SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity);
        if (searchIntermediateViewModelLIZIZ != null && (nextLiveDataYl1 = searchIntermediateViewModelLIZIZ.yl1()) != null) {
            nextLiveDataYl1.observe(fragmentActivity, this.k);
        }
        SearchTabStatusViewModel searchTabStatusViewModel = (SearchTabStatusViewModel) ViewModelProviders.of(fragmentActivity).get(SearchTabStatusViewModel.class);
        if (searchTabStatusViewModel != null && (nextLiveDataZk1 = searchTabStatusViewModel.Zk1()) != null) {
            nextLiveDataZk1.observe(fragmentActivity, this.l);
        }
    }

    public static void I0(int i, C0Y3P reporter) {
        String desc;
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        if (J0()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initMobData : ");
        Aweme aweme = reporter.getAweme();
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append("  isOnScreenAtRatio");
        sb.append(reporter.LJJJJJL());
        StringBuilderCache.release(sb);
        if (!reporter.LJJJJJL()) {
            C0Y3Q.LIZJ(reporter);
            long jCurrentTimeMillis = System.currentTimeMillis();
            reporter.LJJJI(jCurrentTimeMillis);
            reporter.LJJJZ(false);
            if (i == 0) {
                reporter.LJIILJJIL(jCurrentTimeMillis);
            } else {
                reporter.LJJIJIIJI(jCurrentTimeMillis);
                reporter.LJJJJZ(true);
            }
        }
        reporter.LJJIJIIJIL(true);
    }
}
