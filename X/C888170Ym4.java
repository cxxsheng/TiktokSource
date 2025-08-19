package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.detail.model.SearchCommonDetailModel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ym4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888170Ym4 implements InterfaceC1351250l9s {
    public final SearchCommonDetailModel a;
    public final C888190Ym6 b;
    public boolean c;
    public InterfaceC2264641Ddj d;

    @Override // X.InterfaceC1351250l9s
    public final boolean cannotLoadLatest() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean cannotLoadMore() {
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
    public final boolean inOriginState() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean isHasMore() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isLoadMoreWhileDelete() {
        return this.c;
    }

    @Override // X.InterfaceC1351250l9s
    public final Object getViewModel() {
        SearchCommonDetailModel searchCommonDetailModel = this.a;
        if (searchCommonDetailModel == null) {
            return Unit.INSTANCE;
        }
        return searchCommonDetailModel;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isDataEmpty() {
        SearchCommonDetailModel searchCommonDetailModel = this.a;
        if (searchCommonDetailModel != null) {
            return searchCommonDetailModel.isDataEmpty();
        }
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isLoading() {
        SearchCommonDetailModel searchCommonDetailModel = this.a;
        if (searchCommonDetailModel != null) {
            return searchCommonDetailModel.isLoading();
        }
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final void unInit() {
        SearchCommonDetailModel searchCommonDetailModel = this.a;
        if (searchCommonDetailModel != null) {
            searchCommonDetailModel.clearNotifyListener(this.b);
        }
    }

    @Override // X.InterfaceC1351250l9s
    public final void bindView(InterfaceC2264641Ddj detailFragmentPanel) {
        Intrinsics.checkNotNullParameter(detailFragmentPanel, "detailFragmentPanel");
        this.d = detailFragmentPanel;
        SearchCommonDetailModel searchCommonDetailModel = this.a;
        if (searchCommonDetailModel != null) {
            searchCommonDetailModel.bindView(detailFragmentPanel);
        }
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean init(Fragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        SearchCommonDetailModel searchCommonDetailModel = this.a;
        if (searchCommonDetailModel != null) {
            searchCommonDetailModel.addNotifyListener(this.b);
        }
        SearchCommonDetailModel searchCommonDetailModel2 = this.a;
        if (searchCommonDetailModel2 != null) {
            searchCommonDetailModel2.LJJZ(owner);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:155:0x0209, code lost:
    
        if (r1.LLLLLZ() == true) goto L156;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f3  */
    @Override // X.InterfaceC1351250l9s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean deleteItem(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C888170Ym4.deleteItem(java.lang.String):boolean");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Ym6] */
    public C888170Ym4(FeedParam param, AbstractC1023460cdB abstractC1023460cdB) {
        SearchCommonDetailModel searchCommonDetailModel;
        Intrinsics.checkNotNullParameter(param, "param");
        if (abstractC1023460cdB instanceof SearchCommonDetailModel) {
            searchCommonDetailModel = (SearchCommonDetailModel) abstractC1023460cdB;
        } else {
            searchCommonDetailModel = null;
        }
        this.a = searchCommonDetailModel;
        this.b = new InterfaceC410620Fwf() { // from class: X.0Ym6
            @Override // X.InterfaceC410620Fwf
            public final void onSuccess() {
                LIZ();
            }

            public final void LIZ() {
                List arrayList;
                boolean zIsHasMore;
                SearchCommonDetailModel searchCommonDetailModel2 = this.a.a;
                if (searchCommonDetailModel2 == null || (arrayList = searchCommonDetailModel2.getItems()) == null) {
                    arrayList = new ArrayList();
                }
                C888170Ym4 c888170Ym4 = this.a;
                InterfaceC2264641Ddj interfaceC2264641Ddj = c888170Ym4.d;
                if (interfaceC2264641Ddj != null) {
                    SearchCommonDetailModel searchCommonDetailModel3 = c888170Ym4.a;
                    if (searchCommonDetailModel3 != null) {
                        zIsHasMore = searchCommonDetailModel3.isHasMore();
                    } else {
                        zIsHasMore = false;
                    }
                    interfaceC2264641Ddj.onLoadMoreResult(arrayList, zIsHasMore);
                }
            }

            @Override // X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                LIZ();
            }
        };
    }

    @Override // X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        SearchCommonDetailModel searchCommonDetailModel = this.a;
        if (searchCommonDetailModel != null) {
            searchCommonDetailModel.loadMoreList(new Object[0]);
        }
    }
}
