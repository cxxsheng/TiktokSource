package X;

import Y.AObjectS159S0100000_21;
import androidx.fragment.app.Fragment;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.presenter.IFilterCommentCardModel;
import com.ss.android.ugc.aweme.discover.absettings.OptimizeInnerActivityExperiment;
import com.ss.android.ugc.aweme.discover.absettings.OptimizeInnerLoadmoreExperiment;
import com.ss.android.ugc.aweme.discover.absettings.OptimizeInnerLoadmoreLoadingExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchLeakOptimize;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.repo.CachalotMixRepoModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ym9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC888220Ym9<DATA> extends AbstractC1023460cdB<Aweme, Object> implements C0LMX, InterfaceC1351250l9s, IFilterCommentCardModel {
    public C0ZHL a;
    public C0Z4H<FeedModel> b;
    public AbstractC887890Ylc<DATA, FeedModel> c;
    public InterfaceC2264641Ddj d;
    public final CopyOnWriteArrayList<InterfaceC410620Fwf> e = new CopyOnWriteArrayList<>();
    public boolean f;
    public InterfaceC888240YmB g;

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean cannotLoadLatest() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean cannotLoadMore() {
        return false;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean deleteItem(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean deleteItemByUid(String str) {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        return 9;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean inOriginState() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean isLoadMoreWhileDelete() {
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isNewDataEmpty() {
        return this.f;
    }

    @Override // X.InterfaceC1351250l9s
    public final Object getViewModel() {
        return new Object();
    }

    @Override // X.InterfaceC1351250l9s
    public final void unInit() {
        this.e.clear();
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        List<Aweme> awemeList = getAwemeList();
        if (awemeList == null) {
            return new ArrayList();
        }
        return awemeList;
    }

    public final List<DATA> LJIIJJI() {
        List<DATA> list;
        AbstractC887890Ylc<DATA, FeedModel> abstractC887890Ylc = this.c;
        if (abstractC887890Ylc == null || (list = (List<DATA>) ((CachalotMixRepoModule) abstractC887890Ylc).LJJIIZ()) == null) {
            return new ArrayList();
        }
        return list;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        List<Object> listLJJIIZ;
        AbstractC887890Ylc<DATA, FeedModel> abstractC887890Ylc = this.c;
        if (abstractC887890Ylc != null && (listLJJIIZ = ((CachalotMixRepoModule) abstractC887890Ylc).LJJIIZ()) != null && (!listLJJIIZ.isEmpty())) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        C898510Z6o c898510Z6oH;
        AbstractC887890Ylc<DATA, FeedModel> abstractC887890Ylc = this.c;
        if (abstractC887890Ylc != null && (c898510Z6oH = ((AbstractC887860YlZ) abstractC887890Ylc).h()) != null) {
            return c898510Z6oH.hasMore();
        }
        return false;
    }

    @Override // X.C0G80
    public final void onUnbind() {
        super.onUnbind();
        if (((Boolean) SearchLeakOptimize.LIZ.getValue()).booleanValue()) {
            this.d = null;
        }
    }

    @Override // X.C0G80, X.InterfaceC1351250l9s
    public final boolean isLoading() {
        C0Z4H<FeedModel> c0z4h;
        if (((Number) OptimizeInnerLoadmoreLoadingExperiment.LIZ.getValue()).intValue() == 1) {
            C0Z4H<FeedModel> c0z4h2 = this.b;
            if ((c0z4h2 != null && c0z4h2.LLJJIJIL()) || ((c0z4h = this.b) != null && c0z4h.isRefreshing())) {
                return true;
            }
            return false;
        }
        return super.isLoading();
    }

    @Override // X.InterfaceC1351250l9s
    public final void bindView(InterfaceC2264641Ddj detailPageOperator) {
        Intrinsics.checkNotNullParameter(detailPageOperator, "detailPageOperator");
        this.d = detailPageOperator;
    }

    @Override // X.C0G80
    public final void clearNotifyListener(InterfaceC410620Fwf interfaceC410620Fwf) {
        this.e.clear();
    }

    @Override // X.C0G80
    public final void addNotifyListener(InterfaceC410620Fwf interfaceC410620Fwf) {
        if (interfaceC410620Fwf == null) {
            return;
        }
        this.e.add(interfaceC410620Fwf);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C0Z4H<FeedModel> c0z4h = this.b;
        if (c0z4h != null) {
            c0z4h.LJJLIIIJL(new C1172030gUo(SearchRequestTrigger.INNER_REFRESH).LIZIZ(), new HashMap());
        }
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean init(Fragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.b != null && this.c != null && owner.getActivity() != null) {
            C0Z4H<FeedModel> c0z4h = this.b;
            if (c0z4h != null) {
                c0z4h.LJJIIZI(owner, new AObjectS159S0100000_21(this, 272));
            }
            C0Z4H<FeedModel> c0z4h2 = this.b;
            if (c0z4h2 != null) {
                c0z4h2.LJJJJJ(owner, new AObjectS159S0100000_21(this, 273));
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.IFilterCommentCardModel
    public final boolean needRemove(List<Aweme> awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        for (Object obj : awemeList) {
            Integer num = (Integer) ((Aweme) obj).getOtherParam("search_doc_type");
            if (num != null && num.intValue() == 342) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        PageConfig pageConfig;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC888240YmB interfaceC888240YmB = this.g;
        if (interfaceC888240YmB != null) {
            interfaceC888240YmB.LLILLJJLI(1);
        }
        if (((Number) OptimizeInnerActivityExperiment.LIZ.getValue()).intValue() == 1) {
            C0ZHL c0zhl = this.a;
            String str = null;
            if (c0zhl == null || (fragment = c0zhl.LIZIZ) == null || fragment.getActivity() == null) {
                if (((Number) OptimizeInnerLoadmoreExperiment.LIZ.getValue()).intValue() == 1) {
                    C0Z4H<FeedModel> c0z4h = this.b;
                    if (c0z4h != null) {
                        c0z4h.LLLLZLLIL(new C1172030gUo(SearchRequestTrigger.INNER_LOAD_MORE).LIZIZ(), new HashMap());
                        return;
                    }
                    return;
                }
                InterfaceC2264641Ddj interfaceC2264641Ddj = this.d;
                if (interfaceC2264641Ddj != null) {
                    interfaceC2264641Ddj.onLoadMoreResult(getAwemeList(), false);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cachalotListModel fragment?.activity == null ： ");
                C0ZHL c0zhl2 = this.a;
                if (c0zhl2 != null && (pageConfig = c0zhl2.LJ) != null) {
                    str = pageConfig.LIZ;
                }
                sb.append(str);
                Exception exc = new Exception(StringBuilderCache.release(sb));
                Ensure.ensureNotReachHereWithLogType("cachalotListModel", exc, exc.getMessage());
                return;
            }
        }
        C0Z4H<FeedModel> c0z4h2 = this.b;
        if (c0z4h2 == null) {
            return;
        }
        c0z4h2.LLLLZLLIL(new C1172030gUo(SearchRequestTrigger.INNER_LOAD_MORE).LIZIZ(), new HashMap());
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.IFilterCommentCardModel
    public final List<Aweme> removeCommentCardDuplicateAwemes(List<Aweme> awemeList, Aweme aweme) {
        List mutableList;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : awemeList) {
            Integer num = (Integer) ((Aweme) obj).getOtherParam("search_doc_type");
            if (num != null && num.intValue() == 342) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Aweme) it.next()).getAid());
            }
            Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList2);
            ArrayList arrayList3 = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : mutableSet) {
                if (obj2 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : awemeList) {
                        if (Intrinsics.areEqual(((Aweme) obj3).getAid(), obj2)) {
                            arrayList4.add(obj3);
                        }
                    }
                    linkedHashMap.put(obj2, arrayList4);
                }
            }
            Iterator it2 = linkedHashMap.keySet().iterator();
            while (it2.hasNext()) {
                List list = (List) linkedHashMap.get(it2.next());
                if (list != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) != null && mutableList.size() != 1) {
                    if (aweme != null) {
                        Iterator it3 = mutableList.iterator();
                        while (it3.hasNext()) {
                            if (it3.next() == aweme) {
                                Iterator it4 = mutableList.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        break;
                                    }
                                    if (it4.next() == aweme) {
                                        it4.remove();
                                        break;
                                    }
                                }
                                arrayList3.addAll(mutableList);
                            }
                        }
                    }
                    mutableList.remove(CollectionsKt___CollectionsKt.first(mutableList));
                    arrayList3.addAll(mutableList);
                }
            }
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                Object next = it5.next();
                Iterator<Aweme> it6 = awemeList.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        break;
                    }
                    if (it6.next() == next) {
                        it6.remove();
                        break;
                    }
                }
            }
        }
        return awemeList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
    public AbstractC888220Ym9(C0ZHL c0zhl, C0Z4H<FeedModel> c0z4h, AbstractC887890Ylc<DATA, FeedModel> abstractC887890Ylc) {
        C874120YAt c874120YAt;
        ?? next;
        this.a = c0zhl;
        this.b = c0z4h;
        this.c = abstractC887890Ylc;
        C0ZHL c0zhl2 = this.a;
        if (c0zhl2 != null && (c874120YAt = c0zhl2.LIZLLL) != null) {
            Iterator it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC888240YmB) {
                        break;
                    }
                } else {
                    next = 0;
                    break;
                }
            }
            interfaceC888240YmB = next instanceof InterfaceC888240YmB ? next : null;
        }
        this.g = interfaceC888240YmB;
    }

    @Override // X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (i != 1) {
            if (i == 4) {
                loadMoreList(new Object[0]);
                return;
            }
            return;
        }
        refreshList(new Object[0]);
    }
}
