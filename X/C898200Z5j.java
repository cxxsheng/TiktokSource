package X;

import com.ss.android.ugc.aweme.commercialize.model.SearchAdInfo;
import com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeed;
import com.ss.android.ugc.aweme.discover.model.SearchNilInfo;
import com.ss.android.ugc.aweme.discover.model.SearchPreventSuicide;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.presenter.SearchUserProfileFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.GuideSearchData;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z5j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898200Z5j implements C0XH9<SearchAwemeFeed>, C0Z56 {
    public final SearchUserProfileFragment a;
    public final C1017830cU6 b;
    public C0Z5R c;

    @Override // X.C0Z56
    public final void E(QueryCorrectInfo queryCorrectInfo) {
    }

    @Override // X.C0Z56
    public final void E0(SearchNilInfo searchNilInfo) {
    }

    @Override // X.C0Z56
    public final /* synthetic */ void LLILZIL(String str) {
    }

    @Override // X.C0Z56
    public final void LLJJJIL(SearchAdInfo searchAdInfo) {
    }

    @Override // X.C0Z56
    public final void Mi(SearchPreventSuicide searchPreventSuicide) {
    }

    @Override // X.C0Z56
    public final /* synthetic */ void Nc() {
    }

    @Override // X.C0Z56
    public final void RD() {
    }

    @Override // X.C0Z56
    public final void Zj(GlobalDoodleConfig globalDoodleConfig) {
    }

    @Override // X.C0Z56
    public final /* synthetic */ void cA() {
    }

    @Override // X.C0Z56
    public final boolean u(GuideSearchData guideSearchData) {
        return false;
    }

    @Override // X.C0Z56
    public final void x() {
    }

    @Override // X.C0Z56
    public final /* synthetic */ void xF() {
    }

    @Override // X.C0Z56
    public final SearchResultParam LJJ() {
        return this.a.d;
    }

    @Override // X.C0Z56
    public final void c9() {
        this.a.getClass();
    }

    @Override // X.C0Z56
    public final ISearchKeywordContract$IKeywordPresenter p() {
        return this.a.AV();
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
        this.a.cW();
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        this.a.showLoadMoreLoading();
    }

    @Override // X.C0XH9
    public final void showLoading() {
        this.a.showLoading();
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        this.a.AW(false);
        this.a.zW(LIZ(null));
    }

    @Override // X.C0Z56
    public final void El(ISearchBusinessModel iSearchBusinessModel) {
        this.a.El(iSearchBusinessModel);
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.a.showLoadError(e);
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.a.AW(false);
        this.a.zW(LIZ(null));
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.a.AW(false);
        this.a.zW(LIZ(null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0037 A[PHI: r5
      0x0037: PHI (r5v1 java.util.ArrayList) = (r5v3 java.util.ArrayList), (r5v4 java.util.ArrayList) binds: [B:13:0x002f, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> LIZ(java.util.List<? extends com.ss.android.ugc.aweme.discover.model.SearchAwemeFeed> r7) {
        /*
            r6 = this;
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            if (r7 == 0) goto L21
            java.util.Iterator r1 = r7.iterator()
        Lb:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L21
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed r0 = (com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto Lb
            r5.add(r0)
            goto Lb
        L21:
            com.ss.android.ugc.aweme.discover.presenter.SearchUserProfileFragment r0 = r6.a
            X.0Z1j r4 = r0.V1
            r2 = 0
            if (r4 == 0) goto L56
            int r1 = r5.size()
            r3 = 0
            r0 = 10
            if (r1 <= r0) goto L37
            java.util.List r5 = r5.subList(r3, r0)
            if (r5 == 0) goto L57
        L37:
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L57
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = new com.ss.android.ugc.aweme.feed.model.Aweme
            r1.<init>()
            java.lang.String r0 = "recommend_place_holder"
            r1.setAid(r0)
            r0 = -11
            r1.setAwemeType(r0)
            r5.add(r3, r1)
            r4.LJIIZILJ(r2, r5)
            java.util.List r2 = r4.getItems()
        L56:
            return r2
        L57:
            java.util.List r2 = r4.getItems()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C898200Z5j.LIZ(java.util.List):java.util.List");
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<SearchAwemeFeed> list, boolean z) {
        this.a.AW(false);
        this.a.zW(LIZ(list));
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<SearchAwemeFeed> list, boolean z) {
        this.a.AW(false);
        this.a.zW(LIZ(list));
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<? extends SearchAwemeFeed> list, boolean z) {
        this.a.AW(false);
        this.a.zW(LIZ(list));
    }

    public C898200Z5j(SearchUserProfileFragment host, C1017830cU6 panel) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.a = host;
        this.b = panel;
    }
}
