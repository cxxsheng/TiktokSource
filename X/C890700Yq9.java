package X;

import android.os.Bundle;
import android.view.View;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdCCrRefineExperiment;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdCCrRefineExperimentV2;
import com.ss.android.ugc.aweme.commercialize.crash.CommercializeCrashDataManagerService;
import com.ss.android.ugc.aweme.commercialize.crash.recorder.AwemeDoubleFeedDataRecorder;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdLoadMoreInfo;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdStackInfo;
import com.ss.android.ugc.aweme.commercialize.search.clientAI.SearchAdCCRServiceImpl;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.service.ISearchAdStackService;
import com.ss.android.ugc.aweme.commercialize.service.SearchAdLoadMoreParamsService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamSignal;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.repo.CachalotMixRepoModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yq9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C890700Yq9 extends BaseModule implements InterfaceC888240YmB {
    public C0Z4H<C898510Z6o> d;
    public CachalotMixRepoModule e;
    public InterfaceC862090Xl6 f;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        if (SearchAdCCrRefineExperimentV2.LIZ()) {
            SearchAdCCRServiceImpl.LIZ().unRegisterReportEvent();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroyView() {
        boolean zPush = SceneContextTracker.push(this, "onDestroyView", "business");
        super.onDestroyView();
        SceneContextTracker.pop(zPush);
        SearchAdCCRServiceImpl.LIZ().setListFetch(null);
        CommercializeCrashDataManagerService.INSTANCE.unRegisterPage("search");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
        CommercializeCrashDataManagerService.INSTANCE.onPagePause("search");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onStart() {
        boolean zPush = SceneContextTracker.push(this, "onStart", "business");
        super.onStart();
        SceneContextTracker.pop(zPush);
        if (SearchAdCCrRefineExperimentV2.LIZ()) {
            SearchAdCCRServiceImpl.LIZ().registerReportEvent();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        CommercializeCrashDataManagerService.INSTANCE.onPageResume("search");
        if (SearchAdCCrRefineExperimentV2.LIZ()) {
            SearchAdCCRServiceImpl.LIZ().onResume(false);
        }
    }

    @Override // X.InterfaceC888240YmB
    public final void LLILLJJLI(int i) {
        SearchAdStackInfo searchAdStackInfoLIZLLL;
        SearchAdLoadMoreInfo searchAdLoadMoreInfo;
        if (SearchAdLoadMoreParamsService.LJ().LIZLLL() != null && (searchAdLoadMoreInfo = SearchAdLoadMoreParamsService.LJ().LIZLLL().getSearchAdLoadMoreInfo()) != null) {
            searchAdLoadMoreInfo.setLoadMoreType(i);
        }
        ISearchAdStackService iSearchAdStackServiceLJ = SearchAdLoadMoreParamsService.LJ();
        if (iSearchAdStackServiceLJ != null && (searchAdStackInfoLIZLLL = iSearchAdStackServiceLJ.LIZLLL()) != null) {
            searchAdStackInfoLIZLLL.setLoadMoreTypeForRerank(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        C0Z4H<C898510Z6o> c0z4h;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C874120YAt c874120YAt = moduleContext.LIZLLL;
        Object obj = null;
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
        this.d = c0z4h;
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
            boolean z = next3 instanceof AbstractC887860YlZ;
        }
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next = it3.next();
                if (next instanceof CachalotMixRepoModule) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof CachalotMixRepoModule)) {
            next = null;
        }
        this.e = (CachalotMixRepoModule) next;
        Iterator<T> it4 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it4.hasNext()) {
                next2 = it4.next();
                if (next2 instanceof InterfaceC862090Xl6) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (next2 instanceof InterfaceC862090Xl6) {
            obj = next2;
        }
        this.f = (InterfaceC862090Xl6) obj;
        C0Z4H<C898510Z6o> c0z4h2 = this.d;
        if (c0z4h2 != null) {
            c0z4h2.LJJJJJ(moduleContext.LIZIZ, new Observer() { // from class: X.0YY7
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    ResponseType responseType;
                    C1184710gpG c1184710gpG;
                    C1184720gpH c1184720gpH = (C1184720gpH) obj2;
                    c1184720gpH.getClass();
                    if (c1184720gpH.LIZIZ != 0 && c1184720gpH.LIZ == RequestType.REFRESH && (responseType = c1184720gpH.LIZLLL) != ResponseType.COMMON && responseType == ResponseType.CHUNK_STREAM && (c1184720gpH instanceof C1184710gpG) && (c1184710gpG = (C1184710gpG) c1184720gpH) != null && c1184710gpG.LIZIZ != 0) {
                        ChunkStreamSignal chunkStreamSignal = c1184710gpG.LJ;
                        int[] iArr = C0YY6.LIZ;
                        chunkStreamSignal.ordinal();
                    }
                }
            });
        }
        C0Z4H<C898510Z6o> c0z4h3 = this.d;
        if (c0z4h3 != null) {
            c0z4h3.LJJIIZI(moduleContext.LIZIZ, new Observer() { // from class: X.0YW4
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    C0Z16 c0z16 = (C0Z16) obj2;
                    if (C879480YVj.LIZ[c0z16.LIZIZ.ordinal()] == 1) {
                        RequestType requestType = c0z16.LIZ;
                        if (requestType == RequestType.LOAD_MORE) {
                            SearchAdLoadMoreParamsService.LJ().LIZ();
                        } else {
                            if (requestType != RequestType.REFRESH) {
                                return;
                            }
                            SearchAdDataService.LJI().LIZLLL();
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        CommercializeCrashDataManagerService.INSTANCE.registerPage("search", new AwemeDoubleFeedDataRecorder("search"));
        if (SearchAdCCrRefineExperiment.LIZ()) {
            SearchAdCCRServiceImpl.LIZ().setListFetch(new C19BV() { // from class: X.0YqA
                @Override // X.C19BV
                public final List<FeedStructModel> LIZ() {
                    C898510Z6o c898510Z6oH;
                    CachalotMixRepoModule cachalotMixRepoModule = this.LIZ.e;
                    if (cachalotMixRepoModule != null && (c898510Z6oH = cachalotMixRepoModule.h()) != null) {
                        return c898510Z6oH.getFlatList();
                    }
                    return null;
                }

                @Override // X.C19BV
                public final List<Aweme> LIZIZ() {
                    Object objLJIIZILJ;
                    C0LMX c0lmx;
                    InterfaceC862090Xl6 interfaceC862090Xl6 = this.LIZ.f;
                    if (interfaceC862090Xl6 != null) {
                        objLJIIZILJ = interfaceC862090Xl6.LJIIZILJ();
                    } else {
                        objLJIIZILJ = null;
                    }
                    if (!(objLJIIZILJ instanceof C0LMX) || (c0lmx = (C0LMX) objLJIIZILJ) == null) {
                        return null;
                    }
                    return c0lmx.getAwemeList();
                }
            });
        }
    }
}
