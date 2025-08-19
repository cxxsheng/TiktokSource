package X;

import Y.AConsumerS113S0100000_26;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateBundle;
import com.ss.android.ugc.aweme.discover.lynx.DataResponse;
import com.ss.android.ugc.aweme.discover.lynx.LynxSchemaPreFetcher;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.utils.SearchDensityTool;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS77S1000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

@Deprecated(message = "will be remove, use AnnieX")
/* renamed from: X.0h2q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193130h2q implements InterfaceC897260Z1t {
    public static int c;
    public static int d;
    public static int e;
    public static int f;
    public static int g;
    public static long h;
    public static long i;
    public static C1185580gqf n;
    public static final C1193130h2q a = new C1193130h2q();
    public static final CompositeDisposable b = new CompositeDisposable();
    public static long j = -1;
    public static long k = -1;
    public static long l = -1;

    /* renamed from: m, reason: collision with root package name */
    public static long f3034m = -1;
    public static long o = -1;
    public static String p = "";

    @Override // X.InterfaceC897260Z1t
    public final void cancel() {
        LJI("custom cancelled");
    }

    public static void LJII() {
        LJI("doSomePreparation");
        c = 0;
        d = 0;
        e = 0;
        f = 0;
        g = 0;
        j = -1L;
        k = -1L;
        l = -1L;
        f3034m = -1L;
        o = -1L;
        p = "";
        long jCurrentTimeMillis = System.currentTimeMillis();
        h = jCurrentTimeMillis;
        i = jCurrentTimeMillis;
        n = C1186080grT.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("javaMemory cost: ");
        sb.append(System.currentTimeMillis() - h);
        LJI(StringBuilderCache.release(sb));
    }

    public static void LJIIJ() {
        LJI("releasePreloadViews");
        b.clear();
        C1193190h2w c1193190h2w = C1193150h2s.LIZ;
        List<C1193180h2v> mViewCacheList = c1193190h2w.LIZ;
        Intrinsics.checkNotNullExpressionValue(mViewCacheList, "mViewCacheList");
        synchronized (mViewCacheList) {
            List<C1193180h2v> mViewCacheList2 = c1193190h2w.LIZ;
            Intrinsics.checkNotNullExpressionValue(mViewCacheList2, "mViewCacheList");
            for (final C1193180h2v c1193180h2v : mViewCacheList2) {
                if (!c1193180h2v.LIZIZ.LIZ.isLoading()) {
                    c1193180h2v.LIZIZ.LIZ.release();
                } else {
                    c1193180h2v.LIZIZ.LIZ.addLifeCycleListener(new IBulletLifeCycle.Base() { // from class: X.0h2u
                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadFail(Uri uri, Throwable e2) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            Intrinsics.checkNotNullParameter(e2, "e");
                            super.onLoadFail(uri, e2);
                            c1193180h2v.LIZIZ.LIZ.release();
                        }

                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            super.onLoadUriSuccess(uri, iKitViewService);
                            c1193180h2v.LIZIZ.LIZ.release();
                        }
                    });
                }
            }
            c1193190h2w.LIZ.clear();
        }
    }

    public static void LJI(String str) {
        C1181120gjT.LIZLLL("SBulletPreloadHelper", str);
    }

    public static boolean LIZIZ(SearchDynamicPatch searchDynamicPatch) {
        int iLIZIZ = C1193230h30.LIZIZ(searchDynamicPatch, C164600dN.LIZ);
        if (iLIZIZ != 0 && iLIZIZ != 6) {
            return false;
        }
        return true;
    }

    public static C894870Yws LJ(String str) {
        if (e == 0 && h != 0 && i != 0) {
            j = System.currentTimeMillis() - h;
            k = System.currentTimeMillis() - i;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchPreloadBulletView ");
        sb.append(str);
        sb.append(" cost: ");
        sb.append(System.currentTimeMillis() - h);
        LJI(StringBuilderCache.release(sb));
        if (str != null) {
            C1193190h2w c1193190h2w = C1193150h2s.LIZ;
            C1193190h2w c1193190h2w2 = C1193150h2s.LIZ;
            c1193190h2w2.getClass();
            List<C1193180h2v> mViewCacheList = c1193190h2w2.LIZ;
            Intrinsics.checkNotNullExpressionValue(mViewCacheList, "mViewCacheList");
            synchronized (mViewCacheList) {
                Iterator<C1193180h2v> it = c1193190h2w2.LIZ.iterator();
                while (it.hasNext()) {
                    C1193180h2v next = it.next();
                    if (Intrinsics.areEqual(next.LIZ, str) && (!next.LIZIZ.LIZ.isLoading() || !next.LIZIZ.LIZJ)) {
                        it.remove();
                        C894870Yws c894870Yws = next.LIZIZ;
                        if (c894870Yws != null) {
                            if (c894870Yws.LIZ.isLoadSuccess()) {
                                c = 1;
                                e++;
                                C1193130h2q c1193130h2q = a;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("has preload lynxview with schema ");
                                sb2.append(str);
                                String strRelease = StringBuilderCache.release(sb2);
                                c1193130h2q.getClass();
                                LJI(strRelease);
                                return c894870Yws;
                            }
                            f++;
                            C1193130h2q c1193130h2q2 = a;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("has preload lynxview with schema ");
                            sb3.append(str);
                            sb3.append(", bug load failed");
                            String strRelease2 = StringBuilderCache.release(sb3);
                            c1193130h2q2.getClass();
                            LJI(strRelease2);
                            c894870Yws.LIZ.release();
                            return LJ(str);
                        }
                    }
                }
            }
        }
        g++;
        return null;
    }

    public final void LIZLLL(int i2, Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        LJII();
        if (!LynxSchemaPreFetcher.LIZ(i2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not enable preload ");
            sb.append(i2);
            LJI(StringBuilderCache.release(sb));
            return;
        }
        if (!LynxSchemaPreFetcher.LIZIZ(i2) && !z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("not enable repeat search preload ");
            sb2.append(i2);
            LJI(StringBuilderCache.release(sb2));
            return;
        }
        LJFF(LynxSchemaPreFetcher.LIZJ(i2), context, C1165780gKj.LJ(i2));
    }

    public final void LJFF(DataResponse dataResponse, Context context, String str) {
        if (dataResponse != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload config ");
            sb.append(dataResponse);
            sb.append(' ');
            sb.append(dataResponse.getAsyncStrategy());
            LJI(StringBuilderCache.release(sb));
            ArrayList arrayList = new ArrayList();
            List<SearchDynamicPatch> data = dataResponse.getData();
            if (data != null) {
                for (SearchDynamicPatch searchDynamicPatch : data) {
                    DynamicCardData dynamicCardData = new DynamicCardData();
                    dynamicCardData.setDynamicPatch(searchDynamicPatch);
                    arrayList.add(dynamicCardData);
                }
            }
            LJIIIZ(context, dataResponse.getAsyncStrategy(), arrayList, str);
        }
    }

    public final void LIZJ(Context context, ArrayList channelList, boolean z) {
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        Intrinsics.checkNotNullParameter(context, "context");
        LJI("doSomeChannelListPreparation");
        c = 0;
        d = 0;
        e = 0;
        f = 0;
        g = 0;
        j = -1L;
        k = -1L;
        l = -1L;
        f3034m = -1L;
        o = -1L;
        p = "";
        long jCurrentTimeMillis = System.currentTimeMillis();
        h = jCurrentTimeMillis;
        i = jCurrentTimeMillis;
        n = C1186080grT.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("javaMemory cost: ");
        sb.append(System.currentTimeMillis() - h);
        LJI(StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        Iterator it = channelList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            int iIntValue = ((Number) next).intValue();
            if (!LynxSchemaPreFetcher.LIZ(iIntValue)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("not enable preload ");
                sb2.append(iIntValue);
                LJI(StringBuilderCache.release(sb2));
            } else if (!LynxSchemaPreFetcher.LIZIZ(iIntValue) && !z) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("not enable repeat search preload ");
                sb3.append(iIntValue);
                LJI(StringBuilderCache.release(sb3));
            } else {
                DataResponse dataResponseLIZJ = LynxSchemaPreFetcher.LIZJ(iIntValue);
                if (dataResponseLIZJ != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("preload config ");
                    sb4.append(dataResponseLIZJ);
                    sb4.append(' ');
                    sb4.append(dataResponseLIZJ.getAsyncStrategy());
                    LJI(StringBuilderCache.release(sb4));
                    List<SearchDynamicPatch> data = dataResponseLIZJ.getData();
                    if (data != null) {
                        for (SearchDynamicPatch searchDynamicPatch : data) {
                            DynamicCardData dynamicCardData = new DynamicCardData();
                            dynamicCardData.setDynamicPatch(searchDynamicPatch);
                            arrayList.add(dynamicCardData);
                        }
                    }
                }
            }
        }
        C1193200h2x.LJII = arrayList.size();
        LJIIIZ(context, 3, arrayList, null);
    }

    public static C894870Yws LJIIIIZZ(Context context, Uri uri, DynamicCardData dynamicCardData, int i2) {
        String cardTypeName;
        String rawData;
        TemplateBundle templateBundleLJIJJLI;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Uri uriBuild = uri.buildUpon().appendQueryParameter("preload_thread_name", ThreadMethodProxy.currentThread().getName()).build();
        final BulletContainerView bulletContainerViewLIZ = C894840Ywp.LIZ(context);
        Intrinsics.checkNotNull(uriBuild);
        SearchDynamicPatch dynamicPatch = dynamicCardData.getDynamicPatch();
        if (dynamicPatch != null) {
            cardTypeName = dynamicPatch.getCardTypeName();
        } else {
            cardTypeName = null;
        }
        Bundle bundleLIZ = C899040Z8p.LIZ(false, true, cardTypeName, null, i2, false, 105);
        a.getClass();
        SearchDynamicPatch dynamicPatch2 = dynamicCardData.getDynamicPatch();
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        final SearchCardUiInfo uiInfo = dynamicCardData.getUiInfo();
        if (uiInfo != null) {
            contextProviderFactory.registerHolder(InterfaceC373400Edj.class, new InterfaceC373400Edj() { // from class: X.0Yu7
                @Override // X.InterfaceC373400Edj
                public final Map<String, Object> OD() {
                    SearchDynamicTools searchDynamicTools2 = SearchDynamicTools.LIZ;
                    return SearchDynamicTools.LJII(null, uiInfo);
                }
            });
        }
        boolean z = false;
        if (dynamicPatch2 != null && (rawData = dynamicPatch2.getRawData()) != null) {
            LynxInitDataWrapper lynxInitDataWrapperFromString = LynxInitDataWrapper.Companion.fromString(rawData);
            lynxInitDataWrapperFromString.put("log_data", new JSONObject());
            lynxInitDataWrapperFromString.put("log_extra", new JSONObject());
            lynxInitDataWrapperFromString.put("ui_info", new JSONObject());
            lynxInitDataWrapperFromString.put("common_data", new JSONObject());
            lynxInitDataWrapperFromString.put("subcard_common_data", new JSONObject());
            lynxInitDataWrapperFromString.put("sub_card_info", new JSONObject());
            Lazy lazy = SearchTools.LIZ;
            lynxInitDataWrapperFromString.put("containerWidth", Integer.valueOf(SearchDensityTool.LIZJ(UIUtils.getScreenWidth(SearchTools.LJIILL()))));
            lynxInitDataWrapperFromString.put("isLandscape", Integer.valueOf(SearchTools.LJIILLIIL()));
            JSONObject jSONObjectLJ = SearchDynamicTools.LJ(dynamicPatch2, SearchTools.LJIILL());
            Iterator<String> itKeys = jSONObjectLJ.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                lynxInitDataWrapperFromString.put(next, jSONObjectLJ.get(next));
            }
            contextProviderFactory.registerHolder(LynxInitDataWrapper.class, lynxInitDataWrapperFromString);
            if (ABManager.getInstance().getIntValue(true, "ecom_search_lynx_card_decode_stand_alone", 31744, 0) == 1) {
                ISchemaData iSchemaDataGenerateSchemaData = SchemaService.Companion.getInstance().generateSchemaData("default_bid", uri);
                ECSearchHybridService.LIZ.getClass();
                ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
                if (eCSearchHybridServiceLIZ != null && (templateBundleLJIJJLI = eCSearchHybridServiceLIZ.LJIJJLI(iSchemaDataGenerateSchemaData.getQueryItems().get("channel"), iSchemaDataGenerateSchemaData.getQueryItems().get("bundle"))) != null) {
                    contextProviderFactory.registerHolder(TemplateBundle.class, templateBundleLJIJJLI);
                }
            }
        }
        bulletContainerViewLIZ.loadUri(uriBuild, bundleLIZ, contextProviderFactory, new IBulletLifeCycle.Base() { // from class: X.0gpw
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri2, Throwable e2) {
                Intrinsics.checkNotNullParameter(uri2, "uri");
                Intrinsics.checkNotNullParameter(e2, "e");
                C1193130h2q c1193130h2q = C1193130h2q.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadUriSuccess fail: ");
                sb.append(e2.getMessage());
                String strRelease = StringBuilderCache.release(sb);
                c1193130h2q.getClass();
                C1193130h2q.LJI(strRelease);
                BulletContainerView bulletContainerView = bulletContainerViewLIZ;
                if ((bulletContainerView instanceof BulletContainerView) && bulletContainerView != null) {
                    bulletContainerView.removeLifeCycleListener(this);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri2, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri2, "uri");
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                C1193130h2q.a.getClass();
                if (C1193130h2q.f3034m == -1) {
                    C1193130h2q.f3034m = jCurrentTimeMillis2;
                }
                C1193130h2q.f3034m = RangesKt___RangesKt.coerceAtMost(C1193130h2q.f3034m, jCurrentTimeMillis2);
                C1193130h2q.l = RangesKt___RangesKt.coerceAtLeast(C1193130h2q.l, jCurrentTimeMillis2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadUriSuccess totalCost: ");
                sb.append(jCurrentTimeMillis2);
                C1193130h2q.LJI(StringBuilderCache.release(sb));
                C1193130h2q.i = System.currentTimeMillis();
                BulletContainerView bulletContainerView = bulletContainerViewLIZ;
                if ((bulletContainerView instanceof BulletContainerView) && bulletContainerView != null) {
                    bulletContainerView.removeLifeCycleListener(this);
                }
            }
        });
        if (i2 != 0) {
            z = true;
        }
        C894870Yws c894870Yws = new C894870Yws(bulletContainerViewLIZ, true, z);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadBulletView loadCost: ");
        sb.append(jCurrentTimeMillis2);
        sb.append(" , ");
        sb.append(System.identityHashCode(dynamicCardData));
        sb.append(", uri: ");
        sb.append(uriBuild);
        LJI(StringBuilderCache.release(sb));
        return c894870Yws;
    }

    public final void LJIIIZ(final Context context, final int i2, List list, final String str) {
        final DynamicCardData dynamicCardData;
        final SearchDynamicPatch dynamicPatch;
        Scheduler schedulerIo;
        DynamicCardData dynamicCardData2;
        SearchDynamicPatch dynamicPatch2;
        String schema;
        String schema2;
        ArrayList arrayList = (ArrayList) list;
        d = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        for (Object obj : list) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadBulletViews: [");
            sb.append(i4);
            sb.append("] ");
            SearchDynamicPatch dynamicPatch3 = ((DynamicCardData) obj).getDynamicPatch();
            if (dynamicPatch3 != null) {
                schema2 = dynamicPatch3.getSchema();
            } else {
                schema2 = null;
            }
            sb.append(schema2);
            StringBuilderCache.release(sb);
            i4 = i5;
        }
        if (!list.isEmpty()) {
            CompositeDisposable compositeDisposable = b;
            compositeDisposable.clear();
            if (i2 != 0 && i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        final List listSynchronizedList = Collections.synchronizedList(list);
                        compositeDisposable.clear();
                        do {
                            try {
                                b.add(Observable.create(new ObservableOnSubscribe() { // from class: X.0h2r
                                    @Override // io.reactivex.ObservableOnSubscribe
                                    public final void subscribe(ObservableEmitter<C894870Yws> it) {
                                        DynamicCardData dynamicCardData3;
                                        String schema3;
                                        String schema4;
                                        SearchDynamicPatch dynamicPatch4;
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        while (true) {
                                            try {
                                                List<DynamicCardData> list2 = listSynchronizedList;
                                                Intrinsics.checkNotNull(list2);
                                                List<DynamicCardData> list3 = listSynchronizedList;
                                                synchronized (list2) {
                                                    Intrinsics.checkNotNull(list3);
                                                    dynamicCardData3 = (DynamicCardData) CollectionsKt__MutableCollectionsKt.removeFirstOrNull(list3);
                                                }
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("preloadBulletViews: check ");
                                                if (dynamicCardData3 == null || (dynamicPatch4 = dynamicCardData3.getDynamicPatch()) == null) {
                                                    schema3 = null;
                                                } else {
                                                    schema3 = dynamicPatch4.getSchema();
                                                }
                                                sb2.append(schema3);
                                                StringBuilderCache.release(sb2);
                                                if (dynamicCardData3 != null) {
                                                    SearchDynamicPatch dynamicPatch5 = dynamicCardData3.getDynamicPatch();
                                                    if (dynamicPatch5 != null) {
                                                        C1193130h2q.a.getClass();
                                                        if (C1193130h2q.LIZIZ(dynamicPatch5) && (schema4 = dynamicPatch5.getSchema()) != null) {
                                                            StringBuilder sb3 = StringBuilderCache.get();
                                                            sb3.append("start preload, ");
                                                            sb3.append(System.identityHashCode(dynamicCardData3));
                                                            sb3.append(", uri ");
                                                            sb3.append(schema4);
                                                            C1193130h2q.LJI(StringBuilderCache.release(sb3));
                                                            Context context2 = context;
                                                            SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
                                                            C1193150h2s.LIZIZ(schema4, C1193130h2q.LJIIIIZZ(context2, SearchDynamicTools.LIZ.LJFF(dynamicPatch5, str, false, null, null), dynamicCardData3, i2));
                                                        }
                                                    }
                                                } else {
                                                    return;
                                                }
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ly.SearchBulletPreloadHelper$preloadBulletViews$3$disposable$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                                                SearchTool.LJIIL("SearchCommonCustomCrash", th);
                                                return;
                                            }
                                        }
                                    }
                                }).subscribeOn(Schedulers.computation()).subscribe(new AConsumerS113S0100000_26(AFLambdaS384S0000000_26.get$arr$(20), 5), new AConsumerS113S0100000_26(AFLambdaS384S0000000_26.get$arr$(21), 5)));
                                i3++;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ly.sea193", "prebulvie", "java/lang/Throwable", ProfileManager.VERSION);
                                SearchTool.LJIIL("SearchCommonCustomCrash", th);
                                return;
                            }
                        } while (i3 < 2);
                        return;
                    }
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext() && (dynamicPatch2 = (dynamicCardData2 = (DynamicCardData) it.next()).getDynamicPatch()) != null && LIZIZ(dynamicPatch2) && (schema = dynamicPatch2.getSchema()) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("start preload, ");
                    sb2.append(System.identityHashCode(dynamicCardData2));
                    sb2.append(", uri ");
                    sb2.append(schema);
                    LJI(StringBuilderCache.release(sb2));
                    C1193150h2s.LIZIZ(schema, LJIIIIZZ(context, SearchDynamicTools.LIZ.LJFF(dynamicPatch2, str, false, null, null), dynamicCardData2, i2));
                }
                return;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext() && (dynamicPatch = (dynamicCardData = (DynamicCardData) it2.next()).getDynamicPatch()) != null && LIZIZ(dynamicPatch)) {
                String schema3 = dynamicPatch.getSchema();
                if (schema3 != null) {
                    try {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("start preload, ");
                        sb3.append(System.identityHashCode(dynamicCardData));
                        sb3.append(", uri ");
                        sb3.append(schema3);
                        LJI(StringBuilderCache.release(sb3));
                        try {
                            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0h2t
                                @Override // io.reactivex.ObservableOnSubscribe
                                public final void subscribe(ObservableEmitter<C894870Yws> it3) {
                                    Intrinsics.checkNotNullParameter(it3, "it");
                                    C1193130h2q c1193130h2q = this.LIZ;
                                    Context context2 = context;
                                    SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
                                    Uri uriLJFF = SearchDynamicTools.LIZ.LJFF(dynamicPatch, str, false, null, null);
                                    DynamicCardData dynamicCardData3 = dynamicCardData;
                                    int i6 = i2;
                                    c1193130h2q.getClass();
                                    it3.onNext(C1193130h2q.LJIIIIZZ(context2, uriLJFF, dynamicCardData3, i6));
                                }
                            });
                            if (i2 == 0) {
                                schedulerIo = Schedulers.computation();
                            } else {
                                schedulerIo = Schedulers.io();
                            }
                            Result.m1866constructorimpl(Boolean.valueOf(b.add(observableCreate.subscribeOn(schedulerIo).subscribe(new AConsumerS113S0100000_26(new ALambdaS77S1000000_26(schema3, 0), 5), new AConsumerS113S0100000_26(AFLambdaS384S0000000_26.get$arr$(19), 5)))));
                        } catch (Throwable th2) {
                            th = th2;
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ly.sea193", "prebulvie", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            }
        }
    }
}
