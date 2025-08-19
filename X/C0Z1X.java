package X;

import Y.AObjectS159S0100000_21;
import com.bytedance.pitaya.api.feature.IKVStore;
import com.ss.android.ugc.aweme.discover.mixfeed.strategy.SearchGeneralPitayaAsyncConfigEpt;
import com.ss.android.ugc.aweme.discover.mixfeed.strategy.SearchGeneralPitayaFeatureService;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.search.abtest.experiment.GeneralSearchLoadmoreReRankExperiment;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z1X, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z1X extends BaseModule {
    public C0Z75 d;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        GeneralSearchLoadmoreReRankExperiment.LIZIZ();
    }

    public final void K0(C0Z16 c0z16) {
        BusinessConfig businessConfig;
        GlobalDoodleConfig globalDoodleConfig;
        int i;
        C0Z75 c0z75;
        C898510Z6o c898510Z6oI0 = I0(c0z16);
        if (c898510Z6oI0 != null && (businessConfig = c898510Z6oI0.c) != null && (globalDoodleConfig = businessConfig.getGlobalDoodleConfig()) != null && (i = globalDoodleConfig.preLoadmoreLine) > 0 && (c0z75 = this.d) != null) {
            c0z75.LJIIIZ = i;
            c0z75.LIZLLL = c0z75.LJII * i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C898510Z6o I0(C0Z16 c0z16) {
        C898510Z6o c898510Z6o;
        C874120YAt c874120YAt;
        Object next;
        if (c0z16.LIZJ == ResponseType.CHUNK_STREAM) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 == null || (c874120YAt = c0zhlB0.LIZLLL) == null) {
                return null;
            }
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC887880Ylb) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC887880Ylb)) {
                next = null;
            }
            InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) next;
            if (interfaceC887880Ylb == null) {
                return null;
            }
            return interfaceC887880Ylb.h();
        }
        C1184720gpH<?> c1184720gpH = c0z16.LJI;
        if (c1184720gpH != null) {
            c898510Z6o = c1184720gpH.LIZIZ;
        } else {
            c898510Z6o = null;
        }
        if (!(c898510Z6o instanceof C898510Z6o)) {
            return null;
        }
        return c898510Z6o;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        C0Z75 c0z75J;
        Object next;
        Object next2;
        C0Z65 c0z65;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        if (!GeneralSearchLoadmoreReRankExperiment.LIZIZ()) {
            return;
        }
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            c0z75J = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof GeneralCachalotFeedViewModule) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof GeneralCachalotFeedViewModule)) {
            next = null;
        }
        CachalotFeedViewModule cachalotFeedViewModule = (CachalotFeedViewModule) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C0Z4H) {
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
        C0Z4H c0z4h = (C0Z4H) next2;
        if (cachalotFeedViewModule != null && (c0z65 = cachalotFeedViewModule.f) != null) {
            c0z75J = c0z65.j();
        }
        this.d = c0z75J;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 378));
        }
    }

    public final void J0(final String requestType, C0Z16 c0z16) {
        final String strLJIIIIZZ;
        final String string;
        final String string2;
        final ArrayList arrayList;
        final String str;
        Integer asyncTask;
        List<FeedStructModel> flatList;
        Object data;
        Object data2;
        InterfaceC888570Ymi interfaceC888570Ymi;
        Object obj;
        Object obj2;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhlB0);
        } else {
            strLJIIIIZZ = null;
        }
        Map<String, Object> map = c0z16.LIZLLL;
        if (map != null && (obj2 = map.get("search_source")) != null) {
            string = obj2.toString();
        } else {
            string = null;
        }
        Map<String, Object> map2 = c0z16.LIZLLL;
        if (map2 != null && (obj = map2.get("keyword")) != null) {
            string2 = obj.toString();
        } else {
            string2 = null;
        }
        C898510Z6o c898510Z6oI0 = I0(c0z16);
        if (c898510Z6oI0 != null && (flatList = c898510Z6oI0.getFlatList()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : flatList) {
                FeedStructModel feedStructModel = (FeedStructModel) obj3;
                BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                if (businessDataItem != null) {
                    data2 = businessDataItem.getData();
                } else {
                    data2 = null;
                }
                if (((data2 instanceof InterfaceC888570Ymi) && (interfaceC888570Ymi = (InterfaceC888570Ymi) data2) != null && !interfaceC888570Ymi.getNeedSkipRank()) || Intrinsics.areEqual(feedStructModel.getRenderId(), "11283")) {
                    arrayList2.add(obj3);
                }
            }
            arrayList = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                BusinessDataItem businessDataItem2 = ((FeedStructModel) it.next()).getBusinessDataItem();
                if (businessDataItem2 != null) {
                    data = businessDataItem2.getData();
                } else {
                    data = null;
                }
                if ((data instanceof ISearchData) && data != null) {
                    arrayList.add(data);
                }
            }
        } else {
            arrayList = null;
        }
        if (Intrinsics.areEqual(requestType, "loadmore")) {
            str = "load_more";
        } else {
            str = "search";
        }
        IKVStore iKVStore = SearchGeneralPitayaFeatureService.LIZIZ;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        if (SearchGeneralPitayaFeatureService.LIZJ()) {
            SearchGeneralPitayaAsyncConfigEpt.Config config = (SearchGeneralPitayaAsyncConfigEpt.Config) SearchGeneralPitayaAsyncConfigEpt.LIZ.getValue();
            if (config != null && (asyncTask = config.getAsyncTask()) != null && asyncTask.intValue() == 1) {
                ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: X.0Z1Y
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IKVStore iKVStore2 = SearchGeneralPitayaFeatureService.LIZIZ;
                        SearchGeneralPitayaFeatureService.LIZLLL(str, requestType, strLJIIIIZZ, string2, string, arrayList);
                    }
                });
            } else {
                SearchGeneralPitayaFeatureService.LIZLLL(str, requestType, strLJIIIIZZ, string2, string, arrayList);
            }
        }
    }
}
