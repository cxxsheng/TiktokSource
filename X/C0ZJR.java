package X;

import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.commodity.optimize.ISearchCommodityRequest;
import com.ss.android.ugc.aweme.discover.commodity.optimize.SearchCommodityPrefetch;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.GoodsCardFrameStruct;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0ZJR, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0ZJR extends AbstractC897210Z1o<SearchAggregateCommodity, SearchCommodityAggregateResponse> implements C0LMX {
    public int k = 1;
    public SearchEnterParam l;

    /* renamed from: m, reason: collision with root package name */
    public C0ZK9 f2661m;
    public FilterViewModel n;
    public SearchGridCommodityFragment o;
    public C901840ZJj p;
    public String q;
    public FragmentActivity r;
    public WeakReference<FragmentActivity> s;

    /* renamed from: t, reason: collision with root package name */
    public C0ZJY f2662t;
    public C0ZJB u;
    public String v;

    public int LJJIJL() {
        return 7;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0) {
            return ((SearchCommodityAggregateResponse) t2).getHasMore();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x028f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0012 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0132  */
    @Override // X.C0LMX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> getAwemeList() {
        /*
            Method dump skipped, instructions count: 702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZJR.getAwemeList():java.util.List");
    }

    public static int LJJIJIL(Object... params) {
        Object[] objArr;
        Intrinsics.checkNotNullParameter(params, "params");
        loop0: while (true) {
            objArr = params;
            while (objArr.length == 1) {
                Object obj = objArr[0];
                if (!(obj instanceof Object[])) {
                    break loop0;
                }
                objArr = (Object[]) obj;
                if (objArr == null) {
                    break;
                }
            }
        }
        Object obj2 = objArr[objArr.length - 1];
        if (!(obj2 instanceof Integer)) {
            return 1;
        }
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) obj2).intValue();
    }

    public final void LJJJIL(FragmentActivity activity) {
        C901750ZJa c901750ZJaLJIJ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C182200gD.LIZ()) {
            this.s = new WeakReference<>(activity);
        } else {
            this.r = activity;
        }
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        C1178130gee c1178130geeLJJJJLL = null;
        if (ecommerceServiceLIZIZ != null) {
            c901750ZJaLJIJ = ecommerceServiceLIZIZ.LJIJ();
        } else {
            c901750ZJaLJIJ = null;
        }
        this.f2662t = c901750ZJaLJIJ;
        EcommerceService ecommerceServiceLIZIZ2 = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ2 != null) {
            c1178130geeLJJJJLL = ecommerceServiceLIZIZ2.LJJJJLL();
        }
        this.u = c1178130geeLJJJJLL;
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (message != null && message.obj != null) {
            Object obj = message.obj;
            if (obj instanceof ECSearchCommodityResponse) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse");
                message.obj = C901950ZJu.LIZ((ECSearchCommodityResponse) obj);
            }
        }
        super.handleMsg(message);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1182980gmT.LJIIIIZZ(this.b).LJJI(Long.valueOf(jCurrentTimeMillis2), "handle_data_on_main_thread");
        SearchResultShowEvent searchResultShowEventLJIIIIZZ = C1182980gmT.LJIIIIZZ(this.b);
        searchResultShowEventLJIIIIZZ.getClass();
        if (!Intrinsics.areEqual(searchResultShowEventLJIIIIZZ, C1178380gf3.LIZIZ)) {
            searchResultShowEventLJIIIIZZ.LJJJJZ = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    @Override // X.AbstractC1023460cdB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void loadMoreList(java.lang.Object... r21) throws org.json.JSONException {
        /*
            r20 = this;
            java.lang.String r0 = "params"
            r2 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r8 = r20
            com.ss.android.ugc.aweme.search.model.SearchResultParam r5 = r8.b
            r3 = 1
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r1 = 0
            r0[r1] = r2
            java.lang.String r4 = r8.LJIJJ(r0)
            int r0 = r8.LJJIJL()
            X.C1184950gpe.LIZJ(r0, r5, r4, r1, r1)
            T r0 = r8.mData
            com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse r0 = (com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse) r0
            if (r0 == 0) goto L36
            int r10 = r0.getCursor()
        L26:
            int r4 = r2.length
            r0 = 4
            r18 = 0
            if (r4 <= r0) goto L33
            r15 = r2[r0]
            java.lang.Integer r15 = (java.lang.Integer) r15
        L30:
            if (r10 <= 0) goto L6a
            goto L38
        L33:
            r15 = r18
            goto L30
        L36:
            r10 = 0
            goto L26
        L38:
            com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment r0 = r8.o     // Catch: java.lang.Throwable -> L45
            if (r0 == 0) goto L6a
            java.util.List r0 = r0.PW()     // Catch: java.lang.Throwable -> L45
            java.lang.String r19 = X.C1031810cqe.LIZ(r0)     // Catch: java.lang.Throwable -> L45
            goto L6c
        L45:
            r7 = move-exception
            java.lang.String r6 = "c.s.a.u.aw.d.com5.mo.sea62"
            java.lang.String r5 = "lomorli"
            java.lang.String r4 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r6, r5, r4, r0)
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Throwable:"
            r4.append(r0)
            java.lang.String r0 = r7.getMessage()
            r4.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            java.lang.String r0 = "RealTimeRankManager loadMoreList"
            com.bytedance.common.utility.Logger.d(r0, r4)
        L6a:
            r19 = r18
        L6c:
            r8.k = r3
            com.ss.android.ugc.aweme.search.model.SearchResultParam r4 = r8.b
            if (r4 == 0) goto L7f
            T r0 = r8.mData
            com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse r0 = (com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse) r0
            if (r0 == 0) goto Lbf
            java.lang.String r0 = r0.LJJZZIII()
        L7c:
            r4.setEcomSearchPassThrough(r0)
        L7f:
            com.ss.android.ugc.aweme.search.model.SearchResultParam r4 = r8.b
            if (r4 == 0) goto L90
            T r0 = r8.mData
            com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse r0 = (com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse) r0
            if (r0 == 0) goto Lbc
            java.lang.String r0 = r0.LJJZZI()
        L8d:
            r4.setEcomSearchAllPassThrough(r0)
        L90:
            int r11 = r8.k
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r0[r1] = r2
            java.lang.String r9 = r8.LJIJJ(r0)
            java.lang.String r12 = r8.i
            java.lang.String r13 = r8.LJJ()
            java.lang.String r16 = r8.LJJI()
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r0[r1] = r2
            int r14 = LJJIJIL(r0)
            java.lang.String r1 = r8.q
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r8.l
            if (r0 == 0) goto Lb6
            java.lang.String r18 = r0.getEnterFromSecond()
        Lb6:
            r17 = r1
            r8.LJJJJ(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return
        Lbc:
            r0 = r18
            goto L8d
        Lbf:
            r0 = r18
            goto L7c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZJR.loadMoreList(java.lang.Object[]):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public void refreshList(Object... params) throws JSONException {
        String strLJJZZI;
        String enterFromSecond;
        Intrinsics.checkNotNullParameter(params, "params");
        String enterFromSecond2 = null;
        if (C893630Yus.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshList enterFrom: ");
            sb.append(LJJ());
            sb.append(", enterFromSecond: ");
            SearchEnterParam searchEnterParam = this.l;
            if (searchEnterParam != null) {
                enterFromSecond = searchEnterParam.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            sb.append(enterFromSecond);
            sb.append(", searchSource: ");
            sb.append(this.i);
            C1181130gjU.LIZJ("ECSearchRequest", StringBuilderCache.release(sb));
        }
        C1184950gpe.LIZJ(LJJIJL(), this.b, LJIJJ(params), true, false);
        SearchResultParam searchResultParam = this.b;
        if (searchResultParam != null) {
            SearchCommodityAggregateResponse searchCommodityAggregateResponse = (SearchCommodityAggregateResponse) this.mData;
            if (searchCommodityAggregateResponse != null) {
                strLJJZZI = searchCommodityAggregateResponse.LJJZZI();
            } else {
                strLJJZZI = null;
            }
            searchResultParam.setEcomSearchAllPassThrough(strLJJZZI);
        }
        String strLJIJJ = LJIJJ(params);
        String str = this.i;
        String strLJJ = LJJ();
        int iLJJIJIL = LJJIJIL(params);
        String str2 = this.q;
        SearchEnterParam searchEnterParam2 = this.l;
        if (searchEnterParam2 != null) {
            enterFromSecond2 = searchEnterParam2.getEnterFromSecond();
        }
        LJJJJ(strLJIJJ, 0, 1, str, strLJJ, iLJJIJIL, null, null, str2, enterFromSecond2, null);
        this.k = 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    @Override // X.AbstractC897210Z1o, X.C0G80
    /* renamed from: LJJIZ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleData(com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse r15) {
        /*
            Method dump skipped, instructions count: 952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZJR.handleData(com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse):void");
    }

    public static Task LJJIJIIJIL(int i, ISearchCommodityRequest searchCommodityRequest) {
        Pair<ISearchCommodityRequest, Task<?>> pairLIZJ;
        Intrinsics.checkNotNullParameter(searchCommodityRequest, "searchCommodityRequest");
        Task<?> second = null;
        if (i == 0) {
            EcommerceService.LIZ.getClass();
            C895310Yxa.LIZ().LIZJ();
            SearchCommodityPrefetch searchCommodityPrefetch = SearchCommodityPrefetch.LIZ;
            if (SearchCommodityPrefetch.LJ && (pairLIZJ = searchCommodityPrefetch.LIZJ(searchCommodityRequest)) != null) {
                ISearchCommodityRequest first = pairLIZJ.getFirst();
                if (first != null) {
                    searchCommodityRequest = first;
                }
                second = pairLIZJ.getSecond();
                if (second != null && !second.isFaulted()) {
                    searchCommodityPrefetch.LIZ(searchCommodityRequest);
                }
            }
        }
        return second;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJJI(List<SearchAggregateCommodity> list, SearchCommodityAggregateResponse searchCommodityAggregateResponse) {
        this.mData = searchCommodityAggregateResponse;
        if (searchCommodityAggregateResponse != 0 && !CollectionUtils.isEmpty(list)) {
            try {
                this.a.fl1(null, list);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.sea39", "seli", "java/lang/Throwable", ProfileManager.VERSION);
                AbstractC897210Z1o.LJIIZILJ(this, th);
                return;
            }
        }
        this.a.cl1();
    }

    public final void LJJJ(List<SearchAggregateCommodity> list, SearchCommodityAggregateResponse searchCommodityAggregateResponse) {
        LogPbBean logPb;
        GoodsCardFrameStruct goodsCardFrameStructLJLI;
        int i;
        boolean z;
        SelectStatusHelper selectStatusHelper;
        boolean z2;
        GlobalDoodleConfig globalDoodleConfig;
        GlobalDoodleConfig globalDoodleConfig2;
        GlobalDoodleConfig globalDoodleConfig3;
        LogPbBean logPb2;
        if (list == null) {
            return;
        }
        if (searchCommodityAggregateResponse != null) {
            searchCommodityAggregateResponse.u = searchCommodityAggregateResponse.getLogPb();
        }
        for (SearchAggregateCommodity searchAggregateCommodity : list) {
            Commodity commodity = searchAggregateCommodity.getCommodity();
            SearchUser searchUser = null;
            if (commodity != null) {
                if (searchCommodityAggregateResponse != null) {
                    logPb2 = searchCommodityAggregateResponse.getLogPb();
                } else {
                    logPb2 = null;
                }
                commodity.setLogPb(logPb2);
            }
            if (searchCommodityAggregateResponse != null) {
                logPb = searchCommodityAggregateResponse.getLogPb();
            } else {
                logPb = null;
            }
            searchAggregateCommodity.setLogPbBean(logPb);
            if (searchCommodityAggregateResponse != null) {
                goodsCardFrameStructLJLI = searchCommodityAggregateResponse.LJLI();
            } else {
                goodsCardFrameStructLJLI = null;
            }
            searchAggregateCommodity.setGoodsCardFrameStruct(goodsCardFrameStructLJLI);
            Aweme aweme = searchAggregateCommodity.getAweme();
            if (aweme != null) {
                aweme.setRequestId(C1164640gIt.LIZIZ(searchCommodityAggregateResponse));
            }
            C875860YHl c875860YHl = C875860YHl.LIZ;
            List<SearchUser> users = searchAggregateCommodity.getUsers();
            int i2 = 0;
            if (users != null) {
                searchUser = (SearchUser) CollectionsKt___CollectionsKt.getOrNull(users, 0);
            }
            c875860YHl.LJIIJJI(searchUser);
            if (searchCommodityAggregateResponse != null && (globalDoodleConfig3 = searchCommodityAggregateResponse.getGlobalDoodleConfig()) != null) {
                i = globalDoodleConfig3.resultFrom;
            } else {
                i = 0;
            }
            searchAggregateCommodity.setResultFrom(i);
            if (searchCommodityAggregateResponse != null && (globalDoodleConfig2 = searchCommodityAggregateResponse.getGlobalDoodleConfig()) != null) {
                z = globalDoodleConfig2.hasSideBar;
            } else {
                z = false;
            }
            searchAggregateCommodity.setHasSideBar(z);
            SearchCommodityDynamicPatch dynamicPatch = searchAggregateCommodity.getDynamicPatch();
            if (dynamicPatch != null) {
                if (searchCommodityAggregateResponse != null && (globalDoodleConfig = searchCommodityAggregateResponse.getGlobalDoodleConfig()) != null) {
                    z2 = globalDoodleConfig.hasSideBar;
                } else {
                    z2 = false;
                }
                dynamicPatch.setHasSideBar(z2);
            }
            SearchCommodityDynamicPatch dynamicPatch2 = searchAggregateCommodity.getDynamicPatch();
            if (dynamicPatch2 != null) {
                FilterViewModel filterViewModel = this.n;
                if (filterViewModel != null) {
                    i2 = filterViewModel.c;
                }
                dynamicPatch2.setSubBoardWidth(i2);
            }
            Integer resultType = searchAggregateCommodity.getResultType();
            if (resultType != null && resultType.intValue() == 22) {
                searchAggregateCommodity.setResultType(9999);
                FilterViewModel filterViewModel2 = this.n;
                if (filterViewModel2 != null && (selectStatusHelper = filterViewModel2.l) != null) {
                    selectStatusHelper.LJIJJ(searchAggregateCommodity.getUpdateSelect());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJJJ(java.lang.String r25, int r26, int r27, java.lang.String r28, java.lang.String r29, int r30, java.lang.Integer r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35) {
        /*
            r24 = this;
            java.lang.String r2 = "keyword"
            r10 = r25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r2)
            java.lang.String r0 = "searchSource"
            r11 = r28
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "enterFrom"
            r12 = r29
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r3 = "goods"
            r15 = r33
            r8 = r26
            if (r8 > 0) goto L39
            java.lang.String r0 = "search_ecommerce"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r0)
            if (r0 != 0) goto L2d
            java.lang.String r0 = "homepage_hot"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r0)
            if (r0 == 0) goto L39
        L2d:
            com.ss.android.ugc.aweme.search.smart.paging.ISearchSmartPagingService$Companion r0 = com.ss.android.ugc.aweme.search.smart.paging.ISearchSmartPagingService.Companion
            com.ss.android.ugc.aweme.search.smart.paging.ISearchSmartPagingService r0 = r0.instance()
            java.lang.String r20 = r0.getGeneralFeature(r3)
            if (r20 != 0) goto L3b
        L39:
            java.lang.String r20 = ""
        L3b:
            r1 = 0
            com.bytedance.ies.abmock.ABManager r7 = com.bytedance.ies.abmock.ABManager.getInstance()
            r6 = 31744(0x7c00, float:4.4483E-41)
            r5 = 0
            r4 = 1
            java.lang.String r0 = "hybrid_onsale_tab"
            int r0 = r7.getIntValue(r4, r0, r6, r5)
            java.lang.Integer r19 = java.lang.Integer.valueOf(r0)
            int r0 = X.C0ZJW.LIZ()
            java.lang.Integer r21 = java.lang.Integer.valueOf(r0)
            r23 = 1024(0x400, float:1.435E-42)
            r17 = r35
            r16 = r34
            r13 = r32
            r22 = r31
            r14 = r30
            r9 = r27
            r7 = r24
            r18 = r1
            com.ss.android.ugc.aweme.discover.commodity.optimize.ISearchCommodityRequest r5 = LJJIIZI(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            bolts.Task r4 = LJJIJIIJIL(r8, r5)
            boolean r0 = r4 instanceof bolts.Task
            if (r0 == 0) goto L7c
            if (r4 == 0) goto L7c
            boolean r0 = r4.isFaulted()
            if (r0 == 0) goto L82
        L7c:
            java.lang.String r0 = "goods"
            bolts.Task r4 = r5.LIZ(r0, r1)
        L82:
            r7.c = r5
            X.0Yyp r0 = com.ss.android.ugc.aweme.search.absettings.SearchBulletSurlConf.LIZ(r3)
            if (r0 == 0) goto L9d
            boolean r0 = r0.LIZLLL()
            if (r0 == 0) goto L9d
            if (r4 == 0) goto La9
            com.ss.android.ugc.aweme.search.op.tasks.SearchBulletResourceLoaderTask r1 = new com.ss.android.ugc.aweme.search.op.tasks.SearchBulletResourceLoaderTask
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r7.b
            r1.<init>(r3, r0)
            bolts.Task r4 = r4.continueWithTask(r1)
        L9d:
            if (r4 == 0) goto La9
            X.0Ymz r1 = new X.0Ymz
            com.bytedance.common.utility.collection.WeakHandler r0 = r7.mHandler
            r1.<init>(r0)
            r4.continueWith(r1)
        La9:
            X.0ZJj r1 = r7.p
            if (r1 == 0) goto Lbc
            java.lang.String r0 = r7.LJIL()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            r1.v = r0
            java.lang.String r0 = r7.LJJI()
            r1.w = r0
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZJR.LJJJJ(java.lang.String, int, int, java.lang.String, java.lang.String, int, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.discover.commodity.optimize.ISearchCommodityRequest LJJIIZI(X.C0ZJR r34, int r35, int r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, int r41, java.lang.String r42, java.lang.String r43, java.lang.String r44, java.lang.Integer r45, java.lang.Integer r46, java.lang.String r47, java.lang.Integer r48, java.lang.Integer r49, int r50) {
        /*
            Method dump skipped, instructions count: 691
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZJR.LJJIIZI(X.0ZJR, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.Integer, int):com.ss.android.ugc.aweme.discover.commodity.optimize.ISearchCommodityRequest");
    }
}
