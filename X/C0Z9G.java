package X;

import Y.AObjectS159S0100000_21;
import Y.AObjectS77S0200000_21;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.absettings.SearchDoFrameOptExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchExactlyHeightMobAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchExactlyHeightReportLocAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchImageCacheKeyExp;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.FeedViewSignal;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.repo.CachalotMixRepoModule;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.helper.imagex.preconnect.SearchImagePreConnectHelper;
import com.ss.android.ugc.aweme.performance.ISearchDoFrameService;
import com.ss.android.ugc.aweme.search.model.SearchCardTypeId;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.android.ugc.aweme.search.monitor.SearchFastSlowSlideMonitor;
import com.ss.android.ugc.aweme.search.monitor.SearchFluencyMonitor;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.ugc.android.cachalot.api.ICommonSubBusinessData;
import com.ss.ugc.android.cachalot.common.container.core.FeedRecyclerView;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Z9G, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z9G extends BaseModule {
    public final C0ZH3 d;
    public InterfaceC891850Ys0<?> e;
    public boolean g;
    public C0Z4H<C898510Z6o> h;
    public AbstractC887860YlZ<Object> i;
    public InterfaceC899590ZAs j;
    public long k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f2651m;
    public SearchFluencyMonitor n;
    public boolean p;
    public boolean q;
    public boolean f = true;
    public final Map<String, Long> o = new LinkedHashMap();

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroyView() {
        boolean zPush = SceneContextTracker.push(this, "onDestroyView", "business");
        super.onDestroyView();
        SceneContextTracker.pop(zPush);
        C1183050gma c1183050gmaD0 = D0();
        if (c1183050gmaD0 != null) {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            C1182980gmT.LIZ(c1183050gmaD0);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
        if (((Boolean) SearchImageCacheKeyExp.LIZIZ.getValue()).booleanValue()) {
            C1888470z8M.setOptReuseBitmapCache(this.p);
        }
        if (((Boolean) SearchImageCacheKeyExp.LIZJ.getValue()).booleanValue()) {
            C1889150z9S.setOptBitmapCacheKey(this.q);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onStop() {
        SearchFastSlowSlideMonitor searchFastSlowSlideMonitor;
        boolean zPush = SceneContextTracker.push(this, "onStop", "business");
        super.onStop();
        SceneContextTracker.pop(zPush);
        SearchFluencyMonitor searchFluencyMonitor = this.n;
        if (searchFluencyMonitor != null && (searchFastSlowSlideMonitor = searchFluencyMonitor.f12140t) != null && searchFastSlowSlideMonitor.LJ == 0) {
            searchFastSlowSlideMonitor.LJ = System.currentTimeMillis();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        SearchFastSlowSlideMonitor searchFastSlowSlideMonitor;
        String strLJIIJ;
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        C1181130gjU.LIZ("PerformanceEvent", "onDestroy");
        if (((Boolean) SearchDoFrameOptExp.LJ.getValue()).booleanValue()) {
            C1181130gjU.LIZJ("PerformanceEvent", "onDestroy, endSearchResultDoFrameBoost");
            ISearchDoFrameService.LIZ.getClass();
            ISearchDoFrameService iSearchDoFrameServiceLIZ = C0Z9N.LIZ();
            if (iSearchDoFrameServiceLIZ != null) {
                iSearchDoFrameServiceLIZ.LIZIZ();
            }
        }
        SearchFluencyMonitor searchFluencyMonitor = this.n;
        if (searchFluencyMonitor != null && (searchFastSlowSlideMonitor = searchFluencyMonitor.f12140t) != null) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 == null || (strLJIIJ = C897930Z4i.LJIIJ(c0zhlB0)) == null) {
                strLJIIJ = "";
            }
            if (C0Z9M.LIZ(strLJIIJ)) {
                SearchFastSlowSlideMonitor.LIZIZ(searchFastSlowSlideMonitor, 0, null, 1, 2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        SearchFastSlowSlideMonitor searchFastSlowSlideMonitor;
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        this.g = false;
        SearchFluencyMonitor searchFluencyMonitor = this.n;
        if (searchFluencyMonitor != null && (searchFastSlowSlideMonitor = searchFluencyMonitor.f12140t) != null) {
            searchFastSlowSlideMonitor.LIZ();
        }
        if (((Boolean) SearchImageCacheKeyExp.LIZIZ.getValue()).booleanValue()) {
            C1888470z8M.setOptReuseBitmapCache(true);
        }
        if (((Boolean) SearchImageCacheKeyExp.LIZJ.getValue()).booleanValue()) {
            C1889150z9S.setOptBitmapCacheKey(true);
        }
        SearchImagePreConnectHelper.LIZIZ(2);
    }

    public C0Z9G(C0ZH3 c0zh3) {
        this.d = c0zh3;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onCreate(Bundle bundle) {
        Fragment fragment;
        boolean z;
        boolean zPush = SceneContextTracker.push(this, "onCreate", "business");
        super.onCreate(bundle);
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        this.n = C890840YqN.LIZ(fragment);
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
        C1181130gjU.LIZ("PerformanceEvent", "onCreate");
        if (((Boolean) SearchDoFrameOptExp.LJ.getValue()).booleanValue()) {
            C1181130gjU.LIZJ("PerformanceEvent", "onCreate, beginSearchResultDoFrameBoost");
            ISearchDoFrameService.LIZ.getClass();
            ISearchDoFrameService iSearchDoFrameServiceLIZ = C0Z9N.LIZ();
            if (iSearchDoFrameServiceLIZ != null) {
                iSearchDoFrameServiceLIZ.LIZ();
            }
        }
        this.p = C1888470z8M.isOptReuseBitmapCache();
        this.q = C1889150z9S.isOptBitmapCacheKey();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        SearchFluencyMonitor searchFluencyMonitor;
        SearchFastSlowSlideMonitor searchFastSlowSlideMonitor;
        boolean zPush = SceneContextTracker.push(this, "setUserVisibleHint", "business");
        super.setUserVisibleHint(z);
        SceneContextTracker.pop(zPush);
        if (z) {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            C1182980gmT.LJIIIZ(D0()).LJIILJJIL(null);
        }
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (searchFluencyMonitor = this.n) != null && (searchFastSlowSlideMonitor = searchFluencyMonitor.f12140t) != null && c0zhlB0.LIZIZ.isAdded()) {
            String strLJIIJ = C897930Z4i.LJIIJ(c0zhlB0);
            if (strLJIIJ == null) {
                strLJIIJ = "";
            }
            if (C0Z9M.LIZ(strLJIIJ)) {
                if (z) {
                    searchFastSlowSlideMonitor.LIZ();
                } else {
                    if (searchFastSlowSlideMonitor.LJ != 0) {
                        return;
                    }
                    searchFastSlowSlideMonitor.LJ = System.currentTimeMillis();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.0Z76, X.0Z7E] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(final C0ZHL moduleContext) {
        C0Z4H<C898510Z6o> c0z4h;
        AbstractC887860YlZ<Object> abstractC887860YlZ;
        InterfaceC891850Ys0<?> interfaceC891850Ys0;
        InterfaceC899590ZAs interfaceC899590ZAs;
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        final InterfaceC898280Z5r interfaceC898280Z5r;
        SearchFastSlowSlideMonitor searchFastSlowSlideMonitor;
        FeedRecyclerView feedRecyclerView;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C874120YAt c874120YAt = moduleContext.LIZLLL;
        View viewLJJIJL = null;
        if (c874120YAt != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next4 = it.next();
                    if (next4 == null || (next4 instanceof C0Z4H)) {
                        break;
                    }
                } else {
                    next4 = null;
                    break;
                }
            }
            if (!(next4 instanceof C0Z4H)) {
                next4 = null;
            }
            c0z4h = (C0Z4H) next4;
        } else {
            c0z4h = null;
        }
        this.h = c0z4h;
        C874120YAt c874120YAt2 = moduleContext.LIZLLL;
        if (c874120YAt2 != null) {
            Iterator<T> it2 = c874120YAt2.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next3 = it2.next();
                    if (next3 == null || (next3 instanceof AbstractC887860YlZ)) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            if (!(next3 instanceof AbstractC887860YlZ)) {
                next3 = null;
            }
            abstractC887860YlZ = (AbstractC887860YlZ) next3;
        } else {
            abstractC887860YlZ = null;
        }
        this.i = abstractC887860YlZ;
        C874120YAt c874120YAt3 = moduleContext.LIZLLL;
        if (c874120YAt3 != null) {
            Iterator<T> it3 = c874120YAt3.LIZIZ().iterator();
            while (true) {
                if (it3.hasNext()) {
                    next2 = it3.next();
                    if (next2 == null || (next2 instanceof InterfaceC891850Ys0)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (!(next2 instanceof InterfaceC891850Ys0)) {
                next2 = null;
            }
            interfaceC891850Ys0 = (InterfaceC891850Ys0) next2;
        } else {
            interfaceC891850Ys0 = null;
        }
        this.e = interfaceC891850Ys0;
        C874120YAt c874120YAt4 = moduleContext.LIZLLL;
        if (c874120YAt4 != null) {
            Iterator<T> it4 = c874120YAt4.LIZIZ().iterator();
            while (true) {
                if (it4.hasNext()) {
                    next = it4.next();
                    if (next == null || (next instanceof InterfaceC899590ZAs)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC899590ZAs)) {
                next = null;
            }
            interfaceC899590ZAs = (InterfaceC899590ZAs) next;
        } else {
            interfaceC899590ZAs = null;
        }
        this.j = interfaceC899590ZAs;
        C0Z4H<C898510Z6o> c0z4h2 = this.h;
        if (c0z4h2 != null) {
            c0z4h2.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 377));
        }
        C0Z4H<C898510Z6o> c0z4h3 = this.h;
        if (c0z4h3 != null) {
            c0z4h3.LJJIIZI(moduleContext.LIZIZ, new AObjectS77S0200000_21(this, moduleContext, 43));
        }
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        final long j = C1182980gmT.LJIIIZ(D0()).LIZIZ;
        InterfaceC891850Ys0<?> interfaceC891850Ys02 = this.e;
        if (interfaceC891850Ys02 != null) {
            interfaceC896970Z0qA0 = interfaceC891850Ys02.a0();
        } else {
            interfaceC896970Z0qA0 = null;
        }
        if (interfaceC896970Z0qA0 instanceof InterfaceC898280Z5r) {
            interfaceC898280Z5r = (InterfaceC898280Z5r) interfaceC896970Z0qA0;
        } else {
            interfaceC898280Z5r = 0;
        }
        final ?? r4 = new C0Z7E() { // from class: X.0Z76
            @Override // X.C0Z7E
            public final void LIZIZ() {
            }

            @Override // X.C0Z7E
            public final void LIZJ(C0Z8D record) {
                FeedModel data;
                long jLongValue;
                C898510Z6o c898510Z6o;
                Intrinsics.checkNotNullParameter(record, "record");
                InterfaceC898280Z5r interfaceC898280Z5r2 = interfaceC898280Z5r;
                String str = null;
                if (interfaceC898280Z5r2 != null) {
                    data = interfaceC898280Z5r2.getData();
                } else {
                    data = null;
                }
                if ((data instanceof C898510Z6o) && (c898510Z6o = (C898510Z6o) data) != null) {
                    str = c898510Z6o.e;
                }
                Map<String, Long> map = this.o;
                long j2 = j;
                Long l = record.LJIIIZ;
                if (l != null) {
                    jLongValue = l.longValue() - j2;
                } else {
                    jLongValue = 0;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("card_create_start_");
                sb.append(str);
                sb.append('_');
                sb.append(record.LIZIZ);
                map.put(StringBuilderCache.release(sb), Long.valueOf(jLongValue));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("card_create_cost_");
                sb2.append(str);
                sb2.append('_');
                sb2.append(record.LIZIZ);
                map.put(StringBuilderCache.release(sb2), Long.valueOf(record.LIZ));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("card_create_end_");
                sb3.append(str);
                sb3.append('_');
                sb3.append(record.LIZIZ);
                map.put(StringBuilderCache.release(sb3), Long.valueOf(System.currentTimeMillis() - j2));
            }

            @Override // X.C0Z7E
            public final void LJ(C0Z8D record) {
                FeedModel data;
                long jLongValue;
                C898510Z6o c898510Z6o;
                Intrinsics.checkNotNullParameter(record, "record");
                InterfaceC898280Z5r interfaceC898280Z5r2 = interfaceC898280Z5r;
                String str = null;
                if (interfaceC898280Z5r2 != null) {
                    data = interfaceC898280Z5r2.getData();
                } else {
                    data = null;
                }
                if ((data instanceof C898510Z6o) && (c898510Z6o = (C898510Z6o) data) != null) {
                    str = c898510Z6o.e;
                }
                Map<String, Long> map = this.o;
                long j2 = j;
                Long l = record.LJIIIZ;
                if (l != null) {
                    jLongValue = l.longValue() - j2;
                } else {
                    jLongValue = 0;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("card_bind_start_");
                sb.append(str);
                sb.append('_');
                sb.append(record.LIZIZ);
                map.put(StringBuilderCache.release(sb), Long.valueOf(jLongValue));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("card_bind_cost_");
                sb2.append(str);
                sb2.append('_');
                sb2.append(record.LIZIZ);
                map.put(StringBuilderCache.release(sb2), Long.valueOf(record.LIZ));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("card_bind_end_");
                sb3.append(str);
                sb3.append('_');
                sb3.append(record.LIZIZ);
                map.put(StringBuilderCache.release(sb3), Long.valueOf(System.currentTimeMillis() - j2));
            }

            @Override // X.C0Z7E
            public final void LIZ(long j2, long j3) {
                FeedModel data;
                C898510Z6o c898510Z6o;
                InterfaceC898280Z5r interfaceC898280Z5r2 = interfaceC898280Z5r;
                String str = null;
                if (interfaceC898280Z5r2 != null) {
                    data = interfaceC898280Z5r2.getData();
                } else {
                    data = null;
                }
                if ((data instanceof C898510Z6o) && (c898510Z6o = (C898510Z6o) data) != null) {
                    str = c898510Z6o.e;
                }
                Map<String, Long> map = this.o;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("add_view_end_");
                sb.append(str);
                map.put(StringBuilderCache.release(sb), Long.valueOf(System.currentTimeMillis() - j2));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("add_view_cost_");
                sb2.append(str);
                map.put(StringBuilderCache.release(sb2), Long.valueOf(j3));
            }

            @Override // X.C0Z7E
            public final void LIZLLL(long j2, long j3) {
                FeedModel data;
                C898510Z6o c898510Z6o;
                InterfaceC898280Z5r interfaceC898280Z5r2 = interfaceC898280Z5r;
                String str = null;
                if (interfaceC898280Z5r2 != null) {
                    data = interfaceC898280Z5r2.getData();
                } else {
                    data = null;
                }
                if ((data instanceof C898510Z6o) && (c898510Z6o = (C898510Z6o) data) != null) {
                    str = c898510Z6o.e;
                }
                Map<String, Long> map = this.o;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("layout_view_end_");
                sb.append(str);
                map.put(StringBuilderCache.release(sb), Long.valueOf(System.currentTimeMillis() - j2));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("layout_view_cost_");
                sb2.append(str);
                map.put(StringBuilderCache.release(sb2), Long.valueOf(j3));
            }

            @Override // X.C0Z7E
            public final void LJFF(long j2, long j3) {
                FeedModel data;
                C898510Z6o c898510Z6o;
                InterfaceC898280Z5r interfaceC898280Z5r2 = interfaceC898280Z5r;
                String str = null;
                if (interfaceC898280Z5r2 != null) {
                    data = interfaceC898280Z5r2.getData();
                } else {
                    data = null;
                }
                if ((data instanceof C898510Z6o) && (c898510Z6o = (C898510Z6o) data) != null) {
                    str = c898510Z6o.e;
                }
                Map<String, Long> map = this.o;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("measure_view_end_");
                sb.append(str);
                map.put(StringBuilderCache.release(sb), Long.valueOf(System.currentTimeMillis() - j2));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("measure_view_cost_");
                sb2.append(str);
                map.put(StringBuilderCache.release(sb2), Long.valueOf(j3));
            }
        };
        if (interfaceC898280Z5r != 0) {
            interfaceC898280Z5r.p(r4);
        }
        InterfaceC891850Ys0<?> interfaceC891850Ys03 = this.e;
        if (interfaceC891850Ys03 != null) {
            interfaceC891850Ys03.LLII(moduleContext.LIZIZ, new Observer() { // from class: X.0Z6z
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    int size;
                    List<Object> listLJJIIZ;
                    Long l;
                    FeedViewSignal feedViewSignal = (FeedViewSignal) obj;
                    if (feedViewSignal != null) {
                        int i = C898330Z5w.LIZ[feedViewSignal.ordinal()];
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i == 5) {
                                        InterfaceC898280Z5r interfaceC898280Z5r2 = interfaceC898280Z5r;
                                        if (interfaceC898280Z5r2 != null) {
                                            interfaceC898280Z5r2.S(r4);
                                        }
                                        Object what = FeedViewSignal.ON_REFRESH_VIEW_DRAW_END.getWhat();
                                        C1183010gmW c1183010gmWLLLLZLL = null;
                                        if ((what instanceof Long) && (l = (Long) what) != null) {
                                            C0Z9G c0z9g = this.a;
                                            long jLongValue = l.longValue();
                                            InterfaceC891850Ys0<?> interfaceC891850Ys04 = c0z9g.e;
                                            if (interfaceC891850Ys04 != null) {
                                                c1183010gmWLLLLZLL = interfaceC891850Ys04.LLLLZLL(jLongValue);
                                            }
                                            C1182980gmT c1182980gmT2 = C1182980gmT.LIZ;
                                            C1182980gmT.LJIIIZ(this.a.D0()).LJLILLLLZI = c1183010gmWLLLLZLL;
                                        } else {
                                            C1181130gjU.LIZJ("PerformanceEvent", "layoutCostRecord tag is null");
                                        }
                                        Lazy lazy = SearchExactlyHeightReportLocAB.LIZ;
                                        if (!((Boolean) lazy.getValue()).booleanValue()) {
                                            this.a.I0(moduleContext);
                                        }
                                        C1182980gmT c1182980gmT3 = C1182980gmT.LIZ;
                                        C1182980gmT.LJIIIZ(this.a.D0()).LJJIFFI(this.a.o);
                                        C1182980gmT.LIZIZ(this.a.D0());
                                        if (((Boolean) lazy.getValue()).booleanValue()) {
                                            this.a.I0(moduleContext);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                C1182980gmT c1182980gmT4 = C1182980gmT.LIZ;
                                SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(this.a.D0());
                                searchResultShowEventLJIIIZ.getClass();
                                if (Intrinsics.areEqual(searchResultShowEventLJIIIZ, C1178380gf3.LIZIZ)) {
                                    return;
                                }
                                searchResultShowEventLJIIIZ.LJJJ = System.currentTimeMillis() - searchResultShowEventLJIIIZ.LIZIZ;
                                return;
                            }
                            C1182980gmT c1182980gmT5 = C1182980gmT.LIZ;
                            SearchResultShowEvent searchResultShowEventLJIIIZ2 = C1182980gmT.LJIIIZ(this.a.D0());
                            searchResultShowEventLJIIIZ2.getClass();
                            if (Intrinsics.areEqual(searchResultShowEventLJIIIZ2, C1178380gf3.LIZIZ)) {
                                return;
                            }
                            searchResultShowEventLJIIIZ2.LJJIZ = System.currentTimeMillis() - searchResultShowEventLJIIIZ2.LIZIZ;
                            if (searchResultShowEventLJIIIZ2.LJIIL > 0) {
                                searchResultShowEventLJIIIZ2.LJIILIIL = System.currentTimeMillis() - searchResultShowEventLJIIIZ2.LJIIL;
                            }
                            C0Z71.LIZ("predict reload end");
                            C0Z71.LIZJ("predict reload");
                            return;
                        }
                        C1182980gmT c1182980gmT6 = C1182980gmT.LIZ;
                        C1182980gmT.LJIIIZ(this.a.D0()).LJ();
                        C0Z9G c0z9g2 = this.a;
                        if (c0z9g2.f2651m != 0) {
                            return;
                        }
                        AbstractC887860YlZ<Object> abstractC887860YlZ2 = c0z9g2.i;
                        if (abstractC887860YlZ2 != null && (listLJJIIZ = ((CachalotMixRepoModule) abstractC887860YlZ2).LJJIIZ()) != null) {
                            size = listLJJIIZ.size();
                        } else {
                            size = 0;
                        }
                        c0z9g2.f2651m = size;
                    }
                }
            });
        }
        InterfaceC891850Ys0<?> interfaceC891850Ys04 = this.e;
        if (interfaceC891850Ys04 != null) {
            viewLJJIJL = interfaceC891850Ys04.LJJIJL();
        }
        if ((viewLJJIJL instanceof FeedRecyclerView) && (feedRecyclerView = (FeedRecyclerView) viewLJJIJL) != null) {
            feedRecyclerView.h.add(new C0Z7K() { // from class: X.0Z9J
                public boolean LIZ;

                @Override // X.C0Z7K
                public final void LIZ() {
                    C1181130gjU.LIZJ("PerformanceEvent", "onDrawEnd");
                    if (!this.LIZ) {
                        if (((Boolean) SearchDoFrameOptExp.LIZIZ.getValue()).booleanValue() || ((Boolean) SearchDoFrameOptExp.LIZLLL.getValue()).booleanValue()) {
                            this.LIZ = true;
                            C1181130gjU.LIZ("PerformanceEvent", "onDrawEnd, endSearchResultDoFrameBoost");
                            ISearchDoFrameService.LIZ.getClass();
                            ISearchDoFrameService iSearchDoFrameServiceLIZ = C0Z9N.LIZ();
                            if (iSearchDoFrameServiceLIZ != null) {
                                iSearchDoFrameServiceLIZ.LIZIZ();
                            }
                        }
                    }
                }

                @Override // X.C0Z7K
                public final void LIZIZ() {
                    C1181130gjU.LIZJ("PerformanceEvent", "onSetData");
                    this.LIZ = false;
                    if (((Boolean) SearchDoFrameOptExp.LIZIZ.getValue()).booleanValue() || ((Boolean) SearchDoFrameOptExp.LIZLLL.getValue()).booleanValue()) {
                        C1181130gjU.LIZ("PerformanceEvent", "onSetData, beginSearchResultDoFrameBoost");
                        ISearchDoFrameService.LIZ.getClass();
                        ISearchDoFrameService iSearchDoFrameServiceLIZ = C0Z9N.LIZ();
                        if (iSearchDoFrameServiceLIZ != null) {
                            iSearchDoFrameServiceLIZ.LIZ();
                        }
                    }
                }
            });
        }
        SearchFluencyMonitor searchFluencyMonitor = this.n;
        if (searchFluencyMonitor != null && (searchFastSlowSlideMonitor = searchFluencyMonitor.f12140t) != null) {
            searchFastSlowSlideMonitor.LIZJ(moduleContext);
        }
    }

    public final void I0(C0ZHL c0zhl) {
        List<CachalotCard<?>> listLLZZZZ;
        C898510Z6o c898510Z6oH;
        String str;
        final Integer numValueOf;
        Object data;
        final String cardName;
        Object data2;
        final String fp;
        ICommonSubBusinessData iCommonSubBusinessData;
        ISearchData iSearchData;
        SearchCardTypeId cardTypeId;
        String id;
        BusinessDataItem businessDataItem;
        Integer type;
        View viewLJJIJL;
        int iLJIIZILJ;
        Integer numValueOf2;
        int bottom;
        AbstractC887460Ykv<?> abstractC887460YkvLIZJ;
        int i;
        Integer numValueOf3;
        int cardBottom;
        int iIntValue;
        Integer numValueOf4;
        int iLJIIZILJ2;
        int i2;
        this.k = System.currentTimeMillis();
        if (SearchExactlyHeightMobAB.LIZ()) {
            InterfaceC891850Ys0<?> interfaceC891850Ys0 = this.e;
            if (interfaceC891850Ys0 != null) {
                int size = interfaceC891850Ys0.LLZZZZ().size() - 1;
                RecyclerViewAbstract recyclerViewAbstractE = interfaceC891850Ys0.e();
                if (recyclerViewAbstractE != null) {
                    iLJIIZILJ2 = recyclerViewAbstractE.LJIIZILJ(size);
                } else {
                    iLJIIZILJ2 = 0;
                }
                if (iLJIIZILJ2 > interfaceC891850Ys0.LJJIJL().getHeight()) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                this.l = i2;
            }
            InterfaceC891850Ys0<?> interfaceC891850Ys02 = this.e;
            C1183050gma c1183050gmaD0 = D0();
            int i3 = this.f2651m;
            final int height = -1;
            if (interfaceC891850Ys02 != null && SearchExactlyHeightMobAB.LIZ()) {
                C0Z9L c0z9l = new C0Z9L(0);
                int size2 = interfaceC891850Ys02.LLZZZZ().size() - 1;
                RecyclerViewAbstract recyclerViewAbstractE2 = interfaceC891850Ys02.e();
                if (recyclerViewAbstractE2 != null) {
                    iLJIIZILJ = recyclerViewAbstractE2.LJIIZILJ(size2);
                } else {
                    iLJIIZILJ = 0;
                }
                c0z9l.LIZ = iLJIIZILJ;
                c0z9l.LIZIZ = interfaceC891850Ys02.LJJIJL().getHeight();
                RecyclerViewAbstract recyclerViewAbstractE3 = interfaceC891850Ys02.e();
                if (recyclerViewAbstractE3 != null) {
                    numValueOf2 = Integer.valueOf(recyclerViewAbstractE3.LJIIJJI());
                } else {
                    numValueOf2 = null;
                }
                if (c0z9l.LIZ > c0z9l.LIZIZ) {
                    if (numValueOf2 != null && (numValueOf3 = Integer.valueOf(numValueOf2.intValue() + 1)) != null && new IntRange(0, size2).contains(numValueOf3.intValue())) {
                        AbstractC887460Ykv<?> abstractC887460YkvLIZJ2 = interfaceC891850Ys02.LIZJ(numValueOf3.intValue());
                        if (abstractC887460YkvLIZJ2 != null) {
                            cardBottom = abstractC887460YkvLIZJ2.getCardBottom() - interfaceC891850Ys02.LJJIJL().getBottom();
                        } else {
                            cardBottom = -1;
                        }
                        c0z9l.LIZJ = cardBottom;
                        if (i3 >= 1 && (numValueOf4 = Integer.valueOf(i3 - 1)) != null) {
                            iIntValue = numValueOf4.intValue() - numValueOf3.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        c0z9l.LIZLLL = iIntValue;
                    } else {
                        c0z9l.LIZJ = -1;
                        c0z9l.LIZLLL = -1;
                    }
                } else {
                    if (numValueOf2 != null && (abstractC887460YkvLIZJ = interfaceC891850Ys02.LIZJ(numValueOf2.intValue())) != null) {
                        bottom = interfaceC891850Ys02.LJJIJL().getBottom() - abstractC887460YkvLIZJ.getCardBottom();
                    } else {
                        bottom = -1;
                    }
                    c0z9l.LJ = bottom;
                }
                if (SearchExactlyHeightMobAB.LIZ()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (c0z9l.LIZ > c0z9l.LIZIZ) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    linkedHashMap.put("cover_first_screen", Integer.valueOf(i));
                    int i4 = c0z9l.LIZIZ;
                    if (i4 == 0) {
                        linkedHashMap.put("out_first_screen_height", -1);
                        linkedHashMap.put("no_cover_delta_height", -1);
                    } else {
                        float f = c0z9l.LIZJ / i4;
                        float f2 = 1000;
                        linkedHashMap.put("out_first_screen_height", Float.valueOf(f * f2));
                        linkedHashMap.put("no_cover_delta_height", Float.valueOf((c0z9l.LJ / c0z9l.LIZIZ) * f2));
                        linkedHashMap.put("out_first_screen_num", Integer.valueOf(c0z9l.LIZLLL));
                    }
                    C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                    C1182980gmT.LJIIIZ(c1183050gmaD0).LJJIFFI(linkedHashMap);
                }
            }
            InterfaceC891850Ys0<?> interfaceC891850Ys03 = this.e;
            if (interfaceC891850Ys03 != null) {
                listLLZZZZ = interfaceC891850Ys03.LLZZZZ();
            } else {
                listLLZZZZ = null;
            }
            final int fixedScreenWidth = ScreenUtils.getFixedScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
            final int i5 = c0zhl.LIZ.getResources().getDisplayMetrics().heightPixels;
            final int i6 = c0zhl.LIZ.getResources().getDisplayMetrics().densityDpi;
            AbstractC887860YlZ<Object> abstractC887860YlZ = this.i;
            if (abstractC887860YlZ != null) {
                c898510Z6oH = abstractC887860YlZ.h();
            } else {
                c898510Z6oH = null;
            }
            if (!(c898510Z6oH instanceof C898510Z6o) || c898510Z6oH == null || (str = c898510Z6oH.a) == null) {
                str = "";
            }
            InterfaceC891850Ys0<?> interfaceC891850Ys04 = this.e;
            if (interfaceC891850Ys04 != null && (viewLJJIJL = interfaceC891850Ys04.LJJIJL()) != null) {
                height = viewLJJIJL.getHeight();
            }
            if (SearchExactlyHeightMobAB.LIZ() && listLLZZZZ != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Iterator<T> it = listLLZZZZ.iterator();
                int bindPosition = 0;
                while (it.hasNext()) {
                    final CachalotCard cachalotCard = (CachalotCard) it.next();
                    FeedStructModel feedStructModelM1036getParent = cachalotCard.getModel().m1036getParent();
                    if (feedStructModelM1036getParent != null && (id = feedStructModelM1036getParent.getId()) != null && (businessDataItem = feedStructModelM1036getParent.getBusinessDataItem()) != null && (type = businessDataItem.getType()) != null && type.intValue() == 996) {
                        if (!linkedHashMap2.containsKey(id)) {
                            linkedHashMap2.put(id, Integer.valueOf(cachalotCard.getBindPosition() - bindPosition));
                        }
                        bindPosition = cachalotCard.getBindPosition();
                        numValueOf = (Integer) linkedHashMap2.get(id);
                    } else {
                        numValueOf = Integer.valueOf(cachalotCard.getBindPosition() - bindPosition);
                    }
                    BusinessDataItem businessDataItem2 = cachalotCard.getModel().getBusinessDataItem();
                    if (businessDataItem2 != null) {
                        data = businessDataItem2.getData();
                    } else {
                        data = null;
                    }
                    if ((data instanceof ISearchData) && (iSearchData = (ISearchData) data) != null && (cardTypeId = iSearchData.getCardTypeId()) != null) {
                        cardName = cardTypeId.getCardName();
                    } else {
                        cardName = null;
                    }
                    BusinessDataItem businessDataItem3 = cachalotCard.getModel().getBusinessDataItem();
                    if (businessDataItem3 != null) {
                        data2 = businessDataItem3.getData();
                    } else {
                        data2 = null;
                    }
                    if ((data2 instanceof ICommonSubBusinessData) && (iCommonSubBusinessData = (ICommonSubBusinessData) data2) != null) {
                        fp = iCommonSubBusinessData.getFp();
                    } else {
                        fp = null;
                    }
                    final String str2 = str;
                    Task.callInBackground(new Callable() { // from class: X.0Z9Q
                        @Override // java.util.concurrent.Callable
                        public final Object call() throws JSONException {
                            Object objValueOf;
                            JSONObject jSONObject = new JSONObject();
                            try {
                                int cardBottom2 = cachalotCard.getCardBottom() - cachalotCard.getCardTop();
                                int i7 = height;
                                if (i7 == 0) {
                                    objValueOf = -1;
                                } else {
                                    objValueOf = Float.valueOf((cardBottom2 / i7) * 1000);
                                }
                                jSONObject.put("card_height", objValueOf);
                                jSONObject.put("rank", numValueOf);
                                String str3 = cardName;
                                if (str3 != null) {
                                    jSONObject.put("card_name", str3);
                                }
                                jSONObject.put("device_os", "android");
                                jSONObject.put("screen_width", fixedScreenWidth);
                                jSONObject.put("screen_height", i5);
                                jSONObject.put("screen_dpi", i6);
                                jSONObject.put("log_id", str2);
                                String str4 = fp;
                                if (str4 != null) {
                                    jSONObject.put("fp_md5", Md5Utils.hexDigest(str4));
                                }
                                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("exactly_height_card_info", jSONObject, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.ExactlyHeightMobHelper", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.ExactlyHeightMobHelper$mobExactlyHeightCardInfo$1$1", "call", "()V", "0");
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.mob.ExactlyHeightMobHelper$mobExactlyHeightCardInfo$1$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        }
    }
}
