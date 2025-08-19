package X;

import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchMixBubbleAndroidPerformanceExperiment;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.widget.SearchInnerReRankPitayaManager;
import com.ss.android.ugc.aweme.discover.model.SearchLiveList;
import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.android.ugc.aweme.discover.model.request.SearchLiveListRequest;
import com.ss.android.ugc.aweme.discover.model.request.SearchLoadInnerLiveRequest;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YyO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895810YyO extends AbstractC897200Z1n<SearchLiveStruct, SearchLiveList> implements C0LMX {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public boolean e;
    public final String f;
    public String g;
    public String h;
    public C0YHF i;
    public final int j;

    @Override // X.AbstractC897200Z1n
    public final int LJJJJJ() {
        return this.j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC897200Z1n, X.AbstractC1023460cdB
    public final List<SearchLiveStruct> getItems() {
        SearchLiveList searchLiveList = (SearchLiveList) this.mData;
        if (searchLiveList == null) {
            return new ArrayList();
        }
        List<SearchLiveStruct> listLJJLL = searchLiveList.LJJLL();
        if (listLJJLL == null) {
            return new ArrayList();
        }
        return listLJJLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        if (this.e) {
            T t2 = this.mData;
            if (t2 != 0 && ((SearchLiveList) t2).hasMore()) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // X.C0LMX
    public final List<Aweme> getAwemeList() {
        ArrayList arrayList = new ArrayList();
        Iterator<SearchLiveStruct> it = getItems().iterator();
        while (it.hasNext()) {
            Aweme liveAweme = it.next().getLiveAweme();
            if (liveAweme != null) {
                arrayList.add(liveAweme);
            }
        }
        return arrayList;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJJZ(0L, LJJII(Arrays.copyOf(params, params.length)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        long jLongValue;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(params, "params");
        String strLJJII = LJJII(Arrays.copyOf(params, params.length));
        SearchLiveList searchLiveList = (SearchLiveList) this.mData;
        if (searchLiveList != null && (lValueOf = Long.valueOf(searchLiveList.getCursor())) != null) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 0;
        }
        LJJZ(jLongValue, strLJJII);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0098  */
    @Override // X.AbstractC897200Z1n, X.C0G80
    /* renamed from: LJJLL, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleData(com.ss.android.ugc.aweme.discover.model.SearchLiveList r8) {
        /*
            r7 = this;
            super.handleData(r8)
            T r0 = r7.mData
            com.ss.android.ugc.aweme.discover.model.SearchLiveList r0 = (com.ss.android.ugc.aweme.discover.model.SearchLiveList) r0
            java.lang.String r5 = X.C895870YyU.LIZ(r0)
            r3 = 0
            r7.LJJJJZI(r3)
            int r1 = r7.mListQueryType
            r6 = 0
            r4 = 1
            if (r1 == r4) goto L1f
            r0 = 4
            if (r1 != r0) goto L95
            T r2 = r7.mData
            com.ss.android.ugc.aweme.discover.model.SearchLiveList r2 = (com.ss.android.ugc.aweme.discover.model.SearchLiveList) r2
            if (r2 != 0) goto L72
            return
        L1f:
            r7.mData = r8
            if (r8 == 0) goto L6e
            java.util.List r0 = r8.LJJLL()
            r8.a = r4
            if (r0 == 0) goto L6e
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r4) goto L6e
            X.C895930Yya.LIZIZ()
            boolean r0 = r8.hasMore()
            if (r0 == 0) goto L48
            com.bytedance.common.utility.collection.WeakHandler r3 = r7.mHandler
            X.0YyX r2 = new X.0YyX
            r2.<init>()
            r0 = 50
            r3.postDelayed(r2, r0)
        L48:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[handleData] REFRESH atLeastOneRequestEnd:"
            r1.append(r0)
            boolean r0 = r7.e
            r1.append(r0)
            java.lang.String r0 = " data:"
            r1.append(r0)
            java.lang.String r0 = X.C895870YyU.LIZ(r8)
            r1.append(r0)
            java.lang.String r0 = " mData:"
            r1.append(r0)
            r1.append(r5)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L95
        L6e:
            X.C895930Yya.LIZ()
            goto L48
        L72:
            if (r8 == 0) goto Ldc
            java.util.List r1 = r8.LJJLL()
            if (r1 == 0) goto Ldd
            boolean r0 = r1.isEmpty()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto Ldd
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Ldd
            r0 = 0
        L8b:
            r7.mIsNewDataEmpty = r0
            if (r0 == 0) goto L98
            r2.setHasMore(r6)
            X.C895930Yya.LIZ()
        L95:
            r7.e = r4
            return
        L98:
            X.C895930Yya.LIZIZ()
            if (r1 == 0) goto Ld0
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Ld0
            java.util.Iterator r2 = r1.iterator()
        La7:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Ld0
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.discover.model.SearchLiveStruct r0 = (com.ss.android.ugc.aweme.discover.model.SearchLiveStruct) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getLiveAweme()
            if (r0 == 0) goto La7
            com.ss.android.ugc.aweme.feed.model.search.SearchData r1 = X.C877420YNl.LIZ(r0)
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r8.getLogPb()
            if (r0 == 0) goto Lce
            java.lang.String r0 = r0.getImprId()
        Lc7:
            r1.setInnerReRankSearchId(r0)
            r1.setRemoveSearchResultIdFromExtra(r4)
            goto La7
        Lce:
            r0 = r3
            goto Lc7
        Ld0:
            T r1 = r7.mData
            com.ss.android.ugc.aweme.discover.model.SearchLiveList r1 = (com.ss.android.ugc.aweme.discover.model.SearchLiveList) r1
            java.lang.String r0 = r7.LJJJ()
            com.ss.android.ugc.aweme.discover.ui.live.SearchLiveModel.LJJZ(r8, r1, r0)
            goto L95
        Ldc:
            r1 = r3
        Ldd:
            r0 = 1
            goto L8b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C895810YyO.handleData(com.ss.android.ugc.aweme.discover.model.SearchLiveList):void");
    }

    public final void LJJZ(final long j, final String str) {
        final String strLJJJIL = this.g;
        if (strLJJJIL == null) {
            strLJJJIL = LJJJIL();
        }
        final String strLJJJJ = LJJJJ();
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: X.0YyR
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v2, types: [com.ss.android.ugc.aweme.discover.model.request.SearchLoadInnerLiveRequest, com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest] */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                SearchLiveListRequest searchLiveListRequest;
                if (!this.a.e) {
                    String str2 = str;
                    C895810YyO c895810YyO = this.a;
                    String str3 = c895810YyO.a;
                    String str4 = c895810YyO.h;
                    if (str4 == null) {
                        str4 = "";
                    }
                    ?? searchLoadInnerLiveRequest = new SearchLoadInnerLiveRequest(str2, str3, str4);
                    searchLoadInnerLiveRequest.LJIILL(1);
                    searchLiveListRequest = searchLoadInnerLiveRequest;
                } else {
                    SearchLiveListRequest searchLiveListRequest2 = new SearchLiveListRequest(str);
                    searchLiveListRequest2.LJJJI(1);
                    searchLiveListRequest2.LJJJ(this.a.a);
                    searchLiveListRequest2.LJJJIL(this.a.b);
                    searchLiveListRequest2.LJJJJ(this.a.c);
                    searchLiveListRequest2.LJJIL(j);
                    searchLiveListRequest2.LJIILL(10);
                    C0YHF c0yhf = this.a.i;
                    searchLiveListRequest = searchLiveListRequest2;
                    if (c0yhf != null) {
                        searchLiveListRequest2.LJIJJ(SearchInnerReRankPitayaManager.LJFF(c0yhf, null));
                        searchLiveListRequest = searchLiveListRequest2;
                    }
                }
                searchLiveListRequest.LJJIJIIJI(this.a.LJJJJIZL());
                searchLiveListRequest.LJJIIZ(this.a.f);
                searchLiveListRequest.LJIJ(strLJJJIL);
                searchLiveListRequest.LJJIIZI(strLJJJJ);
                return this.a.LJJJJL(searchLiveListRequest);
            }
        }, 0);
    }

    public C895810YyO(SearchResultParam searchResultParam, String fromRoomId, String innerLiveType, String liveCardType, String initParamKeyword) {
        Intrinsics.checkNotNullParameter(fromRoomId, "fromRoomId");
        Intrinsics.checkNotNullParameter(innerLiveType, "innerLiveType");
        Intrinsics.checkNotNullParameter(liveCardType, "liveCardType");
        Intrinsics.checkNotNullParameter(initParamKeyword, "initParamKeyword");
        this.a = fromRoomId;
        this.b = innerLiveType;
        this.c = liveCardType;
        this.d = initParamKeyword;
        this.f = "";
        LJJLIIIJLLLLLLLZ(searchResultParam);
        LJJLIIJ("inner_live");
        this.f = "aweme_live";
        this.mHandler.post(new Runnable() { // from class: X.0YyW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (SearchMixBubbleAndroidPerformanceExperiment.LIZ() == 1 || SearchMixBubbleAndroidPerformanceExperiment.LIZ() == 3) {
                    C895810YyO c895810YyO = this.a;
                    c895810YyO.getClass();
                    c895810YyO.sendRequest(1, c895810YyO.d);
                }
            }
        });
        this.j = 9;
    }
}
