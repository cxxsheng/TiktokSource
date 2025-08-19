package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.search.MixFlowParam;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedbackDislikeV2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lAi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1351770lAi implements InterfaceC1351250l9s, InterfaceC1351320l9z {
    public final MixFlowParam a;
    public final MixFlowParam b;
    public int c;
    public final InterfaceC1351250l9s d;
    public final InterfaceC1351250l9s e;
    public final List<Aweme> f;
    public List<? extends Aweme> g;
    public List<? extends Aweme> h;
    public boolean i;
    public boolean j;
    public boolean k;

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean cannotLoadMore() {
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
    public final /* synthetic */ boolean isHasMore() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean isLoadMoreWhileDelete() {
        return false;
    }

    @Override // X.InterfaceC1351320l9z
    public final /* synthetic */ boolean shouldSetRefreshListener() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean cannotLoadLatest() {
        return this.d.cannotLoadLatest();
    }

    @Override // X.InterfaceC1351250l9s
    public final Object getViewModel() {
        Object viewModel = this.d.getViewModel();
        if (viewModel == null) {
            return new Object();
        }
        return viewModel;
    }

    public final boolean LIZIZ() {
        if (!this.d.inOriginState()) {
            return this.j;
        }
        if (!this.j && !this.i) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isDataEmpty() {
        if (this.e.isDataEmpty() && this.d.isDataEmpty()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isLoading() {
        if (this.e.isLoading() && this.d.isLoading()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final void unInit() {
        this.e.unInit();
        this.d.unInit();
        List<? extends Aweme> list = this.h;
        if (list != null) {
            for (Aweme aweme : list) {
                aweme.mixFlowParam = null;
                aweme.setSearchFeedType(null);
            }
        }
        List<? extends Aweme> list2 = this.g;
        if (list2 != null) {
            for (Aweme aweme2 : list2) {
                aweme2.mixFlowParam = null;
                aweme2.setSearchFeedType(null);
            }
        }
    }

    public final List<Aweme> LIZ() {
        boolean z;
        int i;
        List<? extends Aweme> list = this.g;
        List<? extends Aweme> list2 = this.h;
        if (!this.d.inOriginState()) {
            this.c = 0;
        }
        if (this.c < 0 || list2 == null || list2.isEmpty() || (!(z = C082400Cl.LIZ) ? this.c > list2.size() : this.c >= list2.size()) || !this.d.inOriginState()) {
            return this.g;
        }
        if (list != null && !list.isEmpty()) {
            if (z) {
                i = this.c + 1;
            } else {
                i = this.c;
            }
            ArrayList arrayList = new ArrayList();
            InterfaceC1351250l9s interfaceC1351250l9s = this.d;
            if ((interfaceC1351250l9s instanceof InterfaceC1351320l9z) && !interfaceC1351250l9s.cannotLoadLatest() && !this.d.cannotLoadMore()) {
                arrayList.addAll(list);
                this.k = false;
            } else {
                InterfaceC1351250l9s interfaceC1351250l9s2 = this.d;
                if ((interfaceC1351250l9s2 instanceof InterfaceC1351320l9z) && !interfaceC1351250l9s2.cannotLoadLatest() && this.d.cannotLoadMore()) {
                    arrayList.addAll(list);
                    arrayList.addAll(list2.subList(i, list2.size()));
                    this.k = false;
                } else {
                    InterfaceC1351250l9s interfaceC1351250l9s3 = this.d;
                    if (((interfaceC1351250l9s3 instanceof InterfaceC1351320l9z) && !interfaceC1351250l9s3.cannotLoadLatest()) || this.d.cannotLoadMore()) {
                        arrayList.addAll(list2.subList(0, this.c));
                        arrayList.addAll(list);
                        arrayList.addAll(list2.subList(i, list2.size()));
                        this.k = true;
                    } else {
                        arrayList.addAll(list2.subList(0, this.c));
                        arrayList.addAll(list);
                        this.k = true;
                    }
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                if (!CollectionsKt___CollectionsKt.contains(hashSet, aweme.getAid())) {
                    arrayList2.add(aweme);
                    String aid = aweme.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    hashSet.add(aid);
                }
            }
            return CollectionsKt___CollectionsKt.toList(arrayList2);
        }
        return this.h;
    }

    @Override // X.InterfaceC1351250l9s
    public final void bindView(InterfaceC2264641Ddj detailFragmentPanel) {
        Intrinsics.checkNotNullParameter(detailFragmentPanel, "detailFragmentPanel");
        this.d.bindView(new C2264651Ddk(this, detailFragmentPanel));
        this.e.bindView(new C2264661Ddl(this, detailFragmentPanel));
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean deleteItem(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (SearchFeedbackDislikeV2.INSTANCE.get().isSceneTriggerIn()) {
            this.e.deleteItem(aid);
            return false;
        }
        return false;
    }

    public final boolean LIZJ(int i) {
        int i2;
        int size;
        int i3;
        if (this.k) {
            List<? extends Aweme> list = this.h;
            i2 = this.c;
            if (list != null) {
                HashSet hashSet = new HashSet();
                int iMin = Math.min(i2, list.size() - 1);
                if (iMin >= 0) {
                    int i4 = 0;
                    i3 = 0;
                    while (true) {
                        if (!CollectionsKt___CollectionsKt.contains(hashSet, list.get(i4).getAid())) {
                            String aid = list.get(i4).getAid();
                            if (aid == null) {
                                aid = "";
                            }
                            hashSet.add(aid);
                        } else {
                            i3++;
                        }
                        if (i4 == iMin) {
                            break;
                        }
                        i4++;
                    }
                } else {
                    i3 = 0;
                }
                i2 -= i3;
            }
        } else {
            i2 = 0;
        }
        List<? extends Aweme> list2 = this.g;
        if (list2 != null) {
            size = list2.size();
        } else {
            size = 0;
        }
        int i5 = size + i2;
        if (i < i2 || i >= i5) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean init(Fragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.c < 0) {
            this.c = 0;
        }
        Object viewModel = this.e.getViewModel();
        Intrinsics.checkNotNull(viewModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.presenter.IAwemeListProvider");
        List<Aweme> awemeList = ((C0LMX) viewModel).getAwemeList();
        this.h = awemeList;
        if (awemeList != null) {
            for (Aweme aweme : awemeList) {
                aweme.mixFlowParam = this.b;
                if (!Intrinsics.areEqual(aweme.getSearchFeedType(), Aweme.SEARCH_SOURCE_FEED)) {
                    aweme.setSearchFeedType(Aweme.SEARCH_SOURCE_MIX);
                }
            }
        }
        List<Aweme> list = this.f;
        this.g = list;
        if (list != null) {
            for (Aweme aweme2 : list) {
                aweme2.mixFlowParam = this.a;
                aweme2.setSearchFeedType(Aweme.SEARCH_SOURCE_FEED);
            }
        }
        if (!this.d.init(owner) || !this.e.init(owner)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (!this.d.inOriginState()) {
            this.d.request(i, feedParam, i2, z);
            return;
        }
        if (i != 1 && i != 2) {
            if (i == 4) {
                if (!this.d.cannotLoadMore()) {
                    this.d.request(i, feedParam, i2, z);
                    return;
                } else {
                    this.e.request(i, feedParam, i2, z);
                    return;
                }
            }
            return;
        }
        this.d.request(i, feedParam, i2, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1351770lAi(MixFlowParam ownFlowParam, MixFlowParam searchFlowParam, int i, InterfaceC1351250l9s ownOperator, InterfaceC1351250l9s searchOperator, List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(ownFlowParam, "ownFlowParam");
        Intrinsics.checkNotNullParameter(searchFlowParam, "searchFlowParam");
        Intrinsics.checkNotNullParameter(ownOperator, "ownOperator");
        Intrinsics.checkNotNullParameter(searchOperator, "searchOperator");
        this.a = ownFlowParam;
        this.b = searchFlowParam;
        this.c = i;
        this.d = ownOperator;
        this.e = searchOperator;
        this.f = list;
        this.i = true;
        this.j = true;
    }
}
