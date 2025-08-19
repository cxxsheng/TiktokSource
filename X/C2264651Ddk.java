package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.detail.model.VerificationFilter;
import com.ss.android.ugc.aweme.detail.operators.IDetailPageOperatorViewHolder;
import com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ddk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264651Ddk implements InterfaceC2264641Ddj, IDetailPageOperatorViewHolder {
    public final InterfaceC2264641Ddj a;
    public final /* synthetic */ C1351770lAi b;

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
        this.a.Sn(z);
    }

    @Override // X.InterfaceC2264641Ddj
    public final void back() {
        this.a.back();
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
    public final Fragment getFragment() {
        return this.a.getFragment();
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
        this.a.onBatchDetailFailed(exc);
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final /* synthetic */ void onBatchDetailLoading() {
        IBatchDetailView.CC.$default$onBatchDetailLoading(this);
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final void onBatchDetailSuccess(List<Aweme> list, List<VerificationFilter> list2) {
        this.a.onBatchDetailSuccess(list, list2);
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onDelete(C083W c083w) {
    }

    @Override // X.InterfaceC2264711Ddq
    public final void onDetailFailed(Exception exc) {
        this.a.onDetailFailed(exc);
    }

    @Override // X.InterfaceC2264711Ddq
    public final void onDetailSuccess(Aweme aweme) {
        this.a.onDetailSuccess(aweme);
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onItemChanged(int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeleted(int i) {
        this.a.onItemDeleted(i);
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onItemDeletedNew(int i, String str) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemInserted(List<Aweme> list, int i) {
        this.a.onItemInserted(list, i);
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ boolean onItemInsertedNew(C21012084x<Aweme> c21012084x) {
        return false;
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        this.a.showLoadEmpty();
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        this.a.showLoadError(exc);
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
        this.a.showLoadLatestError(exc);
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
        this.a.showLoadLatestLoading();
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        this.a.showLoadMoreError(exc);
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        this.a.showLoadMoreLoading();
    }

    @Override // X.C0XH9
    public final void showLoading() {
        this.a.showLoading();
    }

    @Override // com.ss.android.ugc.aweme.detail.operators.IDetailPageOperatorViewHolder
    public final InterfaceC2264641Ddj getView() {
        return this.a;
    }

    @Override // X.InterfaceC2264641Ddj
    public final LifecycleOwner getLifecycleOwner() {
        return getFragment();
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeletedWithPosition(int i) {
        onItemDeleted(i);
    }

    public C2264651Ddk(C1351770lAi c1351770lAi, InterfaceC2264641Ddj target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.b = c1351770lAi;
        this.a = target;
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Aweme> list, boolean z) {
        C1351770lAi c1351770lAi = this.b;
        c1351770lAi.g = list;
        if (list != null) {
            for (Aweme aweme : list) {
                aweme.mixFlowParam = c1351770lAi.a;
                aweme.setSearchFeedType(Aweme.SEARCH_SOURCE_FEED);
            }
        }
        this.a.onLoadLatestResult(this.b.LIZ(), z);
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
        C1351770lAi c1351770lAi = this.b;
        c1351770lAi.g = list;
        if (list != null) {
            for (Aweme aweme : list) {
                aweme.mixFlowParam = c1351770lAi.a;
                aweme.setSearchFeedType(Aweme.SEARCH_SOURCE_FEED);
            }
        }
        C1351770lAi c1351770lAi2 = this.b;
        c1351770lAi2.j = z;
        this.a.onLoadMoreResult(c1351770lAi2.LIZ(), this.b.LIZIZ());
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) {
        C1351770lAi c1351770lAi = this.b;
        c1351770lAi.g = list;
        if (list != null) {
            for (Aweme aweme : list) {
                aweme.mixFlowParam = c1351770lAi.a;
                aweme.setSearchFeedType(Aweme.SEARCH_SOURCE_FEED);
            }
        }
        C1351770lAi c1351770lAi2 = this.b;
        c1351770lAi2.j = z;
        this.a.onRefreshResult(c1351770lAi2.LIZ(), this.b.LIZIZ());
    }
}
