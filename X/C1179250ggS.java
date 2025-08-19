package X;

import bolts.Task;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.commodity.mob.ECSearchPrefetchStatusEvent;
import com.ss.android.ugc.aweme.search.common.ECSearchHelper;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchAddressService;
import com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0ggS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1179250ggS {
    public static final Map<C1181660gkL, Pair<C1181660gkL, Task<?>>> LIZ = new HashMap();
    public static long LIZIZ;
    public static boolean LIZJ;

    public static Task LIZ(C1181660gkL taskRequest) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        boolean z;
        String str9;
        String str10;
        String str11;
        String str12;
        Intrinsics.checkNotNullParameter(taskRequest, "taskRequest");
        HashMap map = (HashMap) LIZ;
        Task task = null;
        task = null;
        Integer numValueOf = null;
        if (map.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("taskMap empty, type = PREFETCH_NOT_SEND, keyword = ");
            ECSearchRequestParam eCSearchRequestParam = taskRequest.b;
            if (eCSearchRequestParam != null) {
                str11 = eCSearchRequestParam.keyword;
            } else {
                str11 = null;
            }
            sb.append(str11);
            sb.append(", searchSource = ");
            ECSearchRequestParam eCSearchRequestParam2 = taskRequest.b;
            if (eCSearchRequestParam2 != null) {
                str12 = eCSearchRequestParam2.searchSource;
            } else {
                str12 = null;
            }
            sb.append(str12);
            C1181120gjT.LIZLLL("ECSearchRequest", StringBuilderCache.release(sb));
            return null;
        }
        Pair pair = (Pair) map.get(taskRequest);
        if (pair == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("taskMap find nothing, type = PREFETCH_MISSED, keyword = ");
            ECSearchRequestParam eCSearchRequestParam3 = taskRequest.b;
            if (eCSearchRequestParam3 != null) {
                str9 = eCSearchRequestParam3.keyword;
            } else {
                str9 = null;
            }
            sb2.append(str9);
            sb2.append(", searchSource = ");
            ECSearchRequestParam eCSearchRequestParam4 = taskRequest.b;
            if (eCSearchRequestParam4 != null) {
                str10 = eCSearchRequestParam4.searchSource;
            } else {
                str10 = null;
            }
            sb2.append(str10);
            C1181120gjT.LIZJ("ECSearchRequest", StringBuilderCache.release(sb2), null);
        } else {
            Task task2 = (Task) pair.getSecond();
            if (task2 != null && !task2.isFaulted()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("find task type = PREFETCH_USED, keyword = ");
                ECSearchRequestParam eCSearchRequestParam5 = taskRequest.b;
                if (eCSearchRequestParam5 != null) {
                    str3 = eCSearchRequestParam5.keyword;
                } else {
                    str3 = null;
                }
                sb3.append(str3);
                sb3.append(",  searchSource = ");
                ECSearchRequestParam eCSearchRequestParam6 = taskRequest.b;
                if (eCSearchRequestParam6 != null) {
                    str4 = eCSearchRequestParam6.searchSource;
                } else {
                    str4 = null;
                }
                sb3.append(str4);
                C1181120gjT.LIZLLL("ECSearchRequest", StringBuilderCache.release(sb3));
                ECSearchPrefetchStatusEvent eCSearchPrefetchStatusEvent = new ECSearchPrefetchStatusEvent();
                ECSearchRequestParam eCSearchRequestParam7 = taskRequest.b;
                if (eCSearchRequestParam7 != null) {
                    str5 = eCSearchRequestParam7.keyword;
                } else {
                    str5 = null;
                }
                eCSearchPrefetchStatusEvent.LJJZ(str5);
                ECSearchRequestParam eCSearchRequestParam8 = taskRequest.b;
                if (eCSearchRequestParam8 != null) {
                    str6 = eCSearchRequestParam8.enterFrom;
                } else {
                    str6 = null;
                }
                eCSearchPrefetchStatusEvent.LJJIJIIJI(str6);
                ECSearchRequestParam eCSearchRequestParam9 = taskRequest.b;
                if (eCSearchRequestParam9 != null) {
                    str7 = eCSearchRequestParam9.enterFromSecond;
                } else {
                    str7 = null;
                }
                eCSearchPrefetchStatusEvent.LJJJLL(str7);
                ECSearchRequestParam eCSearchRequestParam10 = taskRequest.b;
                if (eCSearchRequestParam10 != null) {
                    str8 = eCSearchRequestParam10.searchSource;
                } else {
                    str8 = null;
                }
                eCSearchPrefetchStatusEvent.LJJI("search_source", str8);
                SearchResultParam searchResultParam = ((C1181660gkL) pair.getFirst()).a;
                if (searchResultParam != null && searchResultParam.isFromPredict()) {
                    z = true;
                } else {
                    z = false;
                }
                eCSearchPrefetchStatusEvent.LJLJL(z);
                eCSearchPrefetchStatusEvent.LJJI("prefetch_status", String.valueOf(2));
                eCSearchPrefetchStatusEvent.LJLJLJ(true);
                ECSearchRequestParam eCSearchRequestParam11 = taskRequest.b;
                if (eCSearchRequestParam11 != null) {
                    numValueOf = Integer.valueOf(eCSearchRequestParam11.pageType);
                }
                eCSearchPrefetchStatusEvent.LJJI("saas_page_type", String.valueOf(numValueOf));
                eCSearchPrefetchStatusEvent.post();
                task = task2;
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("task abandoned, type = PREFETCH_FAULTED, keyword = ");
                ECSearchRequestParam eCSearchRequestParam12 = taskRequest.b;
                if (eCSearchRequestParam12 != null) {
                    str = eCSearchRequestParam12.keyword;
                } else {
                    str = null;
                }
                sb4.append(str);
                sb4.append(", searchSource = ");
                ECSearchRequestParam eCSearchRequestParam13 = taskRequest.b;
                if (eCSearchRequestParam13 != null) {
                    str2 = eCSearchRequestParam13.searchSource;
                } else {
                    str2 = null;
                }
                sb4.append(str2);
                C1181120gjT.LIZJ("ECSearchRequest", StringBuilderCache.release(sb4), null);
            }
        }
        map.clear();
        return task;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static bolts.Task LIZIZ(X.C1181660gkL r7, java.lang.String r8) {
        /*
            long r5 = java.lang.System.currentTimeMillis()
            long r0 = X.C1179250ggS.LIZIZ
            long r3 = r5 - r0
            X.C1179250ggS.LIZIZ = r5
            r1 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r5 = 0
            if (r0 >= 0) goto L12
            return r5
        L12:
            java.lang.String r0 = "goods"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            r4 = 1
            if (r0 == 0) goto Lcf
            com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam r0 = r7.b
            if (r0 == 0) goto Lcc
            java.lang.String r0 = r0.enterFrom
        L21:
            boolean r0 = X.C014H.LIZ(r0)
            if (r0 == 0) goto Lcf
            bolts.Task r3 = r7.LIZJ(r4)
        L2b:
            java.util.Map<X.0gkL, kotlin.Pair<X.0gkL, bolts.Task<?>>> r1 = X.C1179250ggS.LIZ
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r7, r3)
            java.util.HashMap r1 = (java.util.HashMap) r1
            r1.put(r7, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "PREFETCH_SEND keyword = "
            r1.append(r0)
            com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam r0 = r7.b
            if (r0 == 0) goto Lc9
            java.lang.String r0 = r0.keyword
        L46:
            r1.append(r0)
            java.lang.String r0 = ", searchSource = "
            r1.append(r0)
            com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam r0 = r7.b
            if (r0 == 0) goto Lc7
            java.lang.String r0 = r0.searchSource
        L54:
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "ECSearchRequest"
            X.C1181120gjT.LIZLLL(r0, r1)
            com.ss.android.ugc.aweme.discover.commodity.mob.ECSearchPrefetchStatusEvent r2 = new com.ss.android.ugc.aweme.discover.commodity.mob.ECSearchPrefetchStatusEvent
            r2.<init>()
            com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam r0 = r7.b
            if (r0 == 0) goto Lc5
            java.lang.String r0 = r0.keyword
        L6b:
            r2.LJJZ(r0)
            com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam r0 = r7.b
            if (r0 == 0) goto Lc3
            java.lang.String r0 = r0.enterFrom
        L74:
            r2.LJJIJIIJI(r0)
            com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam r0 = r7.b
            if (r0 == 0) goto Lc1
            java.lang.String r0 = r0.enterFromSecond
        L7d:
            r2.LJJJLL(r0)
            com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam r0 = r7.b
            if (r0 == 0) goto Lbf
            java.lang.String r1 = r0.searchSource
        L86:
            java.lang.String r0 = "search_source"
            r2.LJJI(r0, r1)
            java.lang.String r1 = "prefetch_status"
            r0 = 3
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2.LJJI(r1, r0)
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r7.a
            if (r0 == 0) goto Lbd
            boolean r0 = r0.isFromPredict()
            if (r0 != r4) goto Lbd
            r0 = 1
        La0:
            r2.LJLJL(r0)
            r2.LJLJLJ(r4)
            com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam r0 = r7.b
            if (r0 == 0) goto Lb0
            int r0 = r0.pageType
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        Lb0:
            java.lang.String r1 = java.lang.String.valueOf(r5)
            java.lang.String r0 = "saas_page_type"
            r2.LJJI(r0, r1)
            r2.post()
            return r3
        Lbd:
            r0 = 0
            goto La0
        Lbf:
            r1 = r5
            goto L86
        Lc1:
            r0 = r5
            goto L7d
        Lc3:
            r0 = r5
            goto L74
        Lc5:
            r0 = r5
            goto L6b
        Lc7:
            r0 = r5
            goto L54
        Lc9:
            r0 = r5
            goto L46
        Lcc:
            r0 = r5
            goto L21
        Lcf:
            bolts.Task r3 = r7.LIZLLL(r4)
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1179250ggS.LIZIZ(X.0gkL, java.lang.String):bolts.Task");
    }

    public static void LIZJ(ECSearchParam eCSearchParam, String str, boolean z) throws JSONException {
        boolean z2;
        String str2;
        if (eCSearchParam == null || eCSearchParam.getSearchResultParam() == null) {
            return;
        }
        if (str != null && str.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if ((z2 || Intrinsics.areEqual(str, "goods")) && ABManager.getInstance().getIntValue(true, "ecom_search_request_enable", 31744, 0) != 0) {
            ECSearchHelper.LIZ.getClass();
            if (ECSearchHelper.LJ(eCSearchParam)) {
                return;
            }
            ECSearchRequestParam eCSearchRequestParam = new ECSearchRequestParam();
            float f = C1181630gkI.LIZ;
            C1181660gkL c1181660gkL = null;
            C1181630gkI.LIZIZ(eCSearchRequestParam, eCSearchParam, null);
            eCSearchRequestParam.instantAddress = IECSearchAddressService.DefaultImpls.getAddress$default(ECSearchAddressService.INSTANCE, null, "a1128.b4421.c0.d0", "xiaodian.supermarket_pop", 1, null);
            if (C1178790gfi.LIZIZ(eCSearchParam.getSearchEnterParam())) {
                str2 = "a1128.b4421.c0.d0";
            } else {
                str2 = "a1128.b6074.c0.d0";
            }
            eCSearchRequestParam.preFetchBtm = str2;
            SearchResultParam searchResultParam = eCSearchParam.getSearchResultParam();
            C1181660gkL c1181660gkL2 = new C1181660gkL(searchResultParam, eCSearchRequestParam);
            if (searchResultParam != null) {
                searchResultParam.setIsFromPredict(z);
            }
            HashMap map = (HashMap) LIZ;
            if (map.containsKey(c1181660gkL2)) {
                Pair pair = (Pair) map.get(c1181660gkL2);
                if (pair != null) {
                    c1181660gkL = (C1181660gkL) pair.getFirst();
                }
                C1179370gge.LIZIZ(c1181660gkL2, c1181660gkL, true);
                return;
            }
            Pair pair2 = (Pair) map.get(c1181660gkL2);
            if (pair2 != null) {
                c1181660gkL = (C1181660gkL) pair2.getFirst();
            }
            C1179370gge.LIZIZ(c1181660gkL2, c1181660gkL, false);
            LIZIZ(c1181660gkL2, "goods");
        }
    }
}
