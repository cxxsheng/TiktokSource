package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.detail.model.VerificationFilter;
import com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewpager.AsyncQListDataSource;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13ut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20204813ut implements AsyncQListDataSource, InterfaceC2264641Ddj {
    public final InterfaceC1351250l9s a;
    public LifecycleOwner b;
    public InterfaceC20204913uu<? super QModel> c;

    @Override // X.InterfaceC2264641Ddj
    public final /* synthetic */ boolean E71(C0LO6 c0lo6) {
        return false;
    }

    @Override // X.InterfaceC2264641Ddj
    public final /* synthetic */ boolean R8(int i, Aweme aweme) {
        return false;
    }

    @Override // X.C0Z31
    public final void Sn(boolean z) {
    }

    @Override // X.InterfaceC2264641Ddj
    public final void back() {
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final /* synthetic */ void deleteItem(Object obj) {
        IBatchDetailView.CC.$default$deleteItem(this, obj);
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final /* synthetic */ void deleteItemWithSearchPosition(Object obj) {
        IBatchDetailView.CC.$default$deleteItemWithSearchPosition(this, obj);
    }

    @Override // X.InterfaceC2264641Ddj
    public final /* synthetic */ boolean gA(int i, List list) {
        return false;
    }

    @Override // X.InterfaceC2264641Ddj
    public final /* synthetic */ boolean hP(int i, List list) {
        return false;
    }

    @Override // X.InterfaceC2264641Ddj
    public final /* synthetic */ boolean lV0() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final void onBatchDetailFailed(Exception exc) {
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final /* synthetic */ void onBatchDetailLoading() {
        IBatchDetailView.CC.$default$onBatchDetailLoading(this);
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final void onBatchDetailSuccess(List<Aweme> list, List<VerificationFilter> list2) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onDelete(C083W c083w) {
    }

    @Override // X.InterfaceC2264711Ddq
    public final void onDetailFailed(Exception exc) {
    }

    @Override // X.InterfaceC2264711Ddq
    public final void onDetailSuccess(Aweme aweme) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onItemChanged(int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeleted(int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onItemDeletedNew(int i, String str) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeletedWithPosition(int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemInserted(List<Aweme> list, int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ boolean onItemInsertedNew(C21012084x<Aweme> c21012084x) {
        return false;
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
    }

    @Override // X.C0XH9
    public final void showLoading() {
    }

    @Override // X.InterfaceC2264641Ddj
    public final Fragment getFragment() {
        return new Fragment();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.AsyncQListDataSource
    public final void LIZIZ() {
        this.a.request(4, new FeedParam(), 0, false);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.AsyncQListDataSource
    public final void LIZJ() {
        this.a.request(2, new FeedParam(), 0, false);
    }

    @Override // X.InterfaceC2264641Ddj
    public final LifecycleOwner getLifecycleOwner() {
        LifecycleOwner lifecycleOwner = this.b;
        if (lifecycleOwner == null) {
            return new Fragment();
        }
        return lifecycleOwner;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.AsyncQListDataSource
    public final void LIZ(InterfaceC20204913uu<? super QModel> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.c = callback;
    }

    public C20204813ut(InterfaceC1351250l9s operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        this.a = operator;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.AsyncQListDataSource
    public final void LJI(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.b = owner;
        this.a.bindView(this);
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
        InterfaceC20204913uu<? super QModel> interfaceC20204913uu = this.c;
        if (interfaceC20204913uu != null) {
            interfaceC20204913uu.LIZJ(null, false);
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        InterfaceC20204913uu<? super QModel> interfaceC20204913uu = this.c;
        if (interfaceC20204913uu != null) {
            interfaceC20204913uu.LIZIZ(null, false);
        }
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Aweme> list, boolean z) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadLatestResult: ");
        ArrayList arrayList = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(LongerVideoProxyService.landscapeService().createLandscapeFeedItem((Aweme) it.next()));
            }
        }
        InterfaceC20204913uu<? super QModel> interfaceC20204913uu = this.c;
        if (interfaceC20204913uu != null) {
            interfaceC20204913uu.LIZJ(arrayList, z);
        }
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadMoreResult: ");
        ArrayList arrayList = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(LongerVideoProxyService.landscapeService().createLandscapeFeedItem((Aweme) it.next()));
            }
        }
        InterfaceC20204913uu<? super QModel> interfaceC20204913uu = this.c;
        if (interfaceC20204913uu != null) {
            interfaceC20204913uu.LIZIZ(arrayList, z);
        }
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRefreshResult: ");
        ArrayList arrayList = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(LongerVideoProxyService.landscapeService().createLandscapeFeedItem((Aweme) it.next()));
            }
        }
        InterfaceC20204913uu<? super QModel> interfaceC20204913uu = this.c;
        if (interfaceC20204913uu != null) {
            interfaceC20204913uu.LIZLLL(arrayList, z);
        }
    }
}
