package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0M2l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566200M2l implements InterfaceC1351250l9s {
    public InterfaceC2264641Ddj a;
    public final C566210M2m b = new InterfaceC410620Fwf() { // from class: X.0M2m
        @Override // X.InterfaceC410620Fwf
        public final void onSuccess() throws JSONException {
            LIZ();
        }

        public final void LIZ() throws JSONException {
            List<Aweme> listEmptyList;
            boolean zIsHasMore;
            C566200M2l c566200M2l = this.a;
            InterfaceC2264641Ddj interfaceC2264641Ddj = c566200M2l.a;
            if (interfaceC2264641Ddj != null) {
                C0YWJ c0ywj = c566200M2l.c;
                if (c0ywj != null) {
                    listEmptyList = c0ywj.getAwemeList();
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                C0YWJ c0ywj2 = this.a.c;
                if (c0ywj2 != null) {
                    zIsHasMore = c0ywj2.isHasMore();
                } else {
                    zIsHasMore = false;
                }
                interfaceC2264641Ddj.onLoadMoreResult(listEmptyList, zIsHasMore);
            }
        }

        @Override // X.InterfaceC410620Fwf
        public final void onFailed(Exception exc) throws JSONException {
            LIZ();
        }
    };
    public final C0YWJ c;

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
        C0YWJ c0ywj = this.c;
        if (c0ywj != null) {
            return c0ywj.isDataEmpty();
        }
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isLoading() {
        C0YWJ c0ywj = this.c;
        if (c0ywj != null) {
            return c0ywj.isLoading();
        }
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final void unInit() {
        C0YWJ c0ywj = this.c;
        if (c0ywj != null) {
            c0ywj.clearNotifyListener(this.b);
        }
    }

    @Override // X.InterfaceC1351250l9s
    public final void bindView(InterfaceC2264641Ddj detailFragmentPanel) {
        Intrinsics.checkNotNullParameter(detailFragmentPanel, "detailFragmentPanel");
        this.a = detailFragmentPanel;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0M2m] */
    public C566200M2l(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        this.c = (C0YWJ) abstractC1023460cdB;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean init(Fragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        C0YWJ c0ywj = this.c;
        if (c0ywj != null) {
            c0ywj.addNotifyListener(this.b);
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        C0YWJ c0ywj = this.c;
        if (c0ywj != null) {
            c0ywj.loadMoreList(null);
        }
    }
}
