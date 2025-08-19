package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z39, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z39 implements InterfaceC1351250l9s {
    public InterfaceC2264641Ddj a;
    public final C0Z38 b;
    public final C882450Ycq c;

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean cannotLoadLatest() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean cannotLoadMore() {
        return false;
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
    public final /* synthetic */ boolean isHasMore() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean isLoadMoreWhileDelete() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final Object getViewModel() {
        return this.c;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isDataEmpty() {
        C882450Ycq c882450Ycq = this.c;
        if (c882450Ycq != null) {
            return c882450Ycq.isDataEmpty();
        }
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isLoading() {
        C882450Ycq c882450Ycq = this.c;
        if (c882450Ycq != null) {
            return c882450Ycq.isLoading();
        }
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final void unInit() {
        C882450Ycq c882450Ycq = this.c;
        if (c882450Ycq != null) {
            c882450Ycq.clearNotifyListener(this.b);
        }
    }

    @Override // X.InterfaceC1351250l9s
    public final void bindView(InterfaceC2264641Ddj detailFragmentPanel) {
        Intrinsics.checkNotNullParameter(detailFragmentPanel, "detailFragmentPanel");
        this.a = detailFragmentPanel;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean init(Fragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        C882450Ycq c882450Ycq = this.c;
        if (c882450Ycq != null) {
            c882450Ycq.addNotifyListener(this.b);
            return true;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Z38] */
    public C0Z39(C882450Ycq baseModel) {
        Intrinsics.checkNotNullParameter(baseModel, "baseModel");
        this.b = new InterfaceC410620Fwf() { // from class: X.0Z38
            @Override // X.InterfaceC410620Fwf
            public final void onSuccess() {
                LIZ();
            }

            public final void LIZ() {
                List<Aweme> listEmptyList;
                boolean zIsHasMore;
                C0Z39 c0z39 = this.a;
                InterfaceC2264641Ddj interfaceC2264641Ddj = c0z39.a;
                if (interfaceC2264641Ddj != null) {
                    C882450Ycq c882450Ycq = c0z39.c;
                    if (c882450Ycq != null) {
                        listEmptyList = c882450Ycq.getAwemeList();
                    } else {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    C882450Ycq c882450Ycq2 = this.a.c;
                    if (c882450Ycq2 != null) {
                        zIsHasMore = c882450Ycq2.isHasMore();
                    } else {
                        zIsHasMore = false;
                    }
                    interfaceC2264641Ddj.onLoadMoreResult(listEmptyList, zIsHasMore);
                }
            }

            @Override // X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                LIZ();
            }
        };
        this.c = baseModel;
    }

    @Override // X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        C882450Ycq c882450Ycq = this.c;
        if (c882450Ycq != null) {
            c882450Ycq.loadMoreList(new Object[0]);
        }
    }
}
