package X;

import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam;
import com.ss.android.ugc.aweme.search.common.repo.SearchRepo;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gkL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1181660gkL implements InterfaceC897260Z1t {
    public final SearchResultParam a;
    public final ECSearchRequestParam b;

    public final int hashCode() {
        ECSearchRequestParam eCSearchRequestParam = this.b;
        if (eCSearchRequestParam != null) {
            return eCSearchRequestParam.hashCode();
        }
        return 0;
    }

    @Override // X.InterfaceC897260Z1t
    public final void cancel() {
        C1182480glf c1182480glf = C1182480glf.LIZ;
        C1182800gmB c1182800gmBLJ = C1182480glf.LJ(this.a);
        c1182800gmBLJ.LIZJ();
        c1182800gmBLJ.LIZIZ("CancelableRequest#cancel");
        c1182800gmBLJ.LIZ();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1181660gkL.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.common.result.optimize.prefetch.ECSearchTaskRequest");
        return Intrinsics.areEqual(this.b, ((C1181660gkL) obj).b);
    }

    public final Task<? extends ChunkDataStream<? extends BaseResponse>> LIZJ(boolean z) {
        Map<String, String> linkedHashMap;
        String str;
        C1182480glf c1182480glf = C1182480glf.LIZ;
        C1182800gmB c1182800gmBLJ = C1182480glf.LJ(this.a);
        c1182800gmBLJ.getClass();
        if (!Intrinsics.areEqual(c1182800gmBLJ, C1171290gTc.LIZIZ)) {
            c1182800gmBLJ.LJ = System.currentTimeMillis();
        }
        LIZIZ(z);
        float f = C1181630gkI.LIZ;
        Map<String, Object> mapLIZ = C1181630gkI.LIZ(this.b, 0, null, "goods", false, true, 16);
        if (z) {
            Pair[] pairArr = new Pair[1];
            ECSearchRequestParam eCSearchRequestParam = this.b;
            if (eCSearchRequestParam == null || (str = eCSearchRequestParam.preFetchBtm) == null) {
                str = "";
            }
            pairArr[0] = TuplesKt.to("prefetch-btm", str);
            linkedHashMap = MapsKt__MapsKt.mutableMapOf(pairArr);
        } else {
            linkedHashMap = new LinkedHashMap<>();
        }
        if (AnonymousClass0120.LIZ(String.valueOf(mapLIZ.get("enter_from")), String.valueOf(mapLIZ.get("search_channel")))) {
            return SearchRepo.LIZLLL.chunkSearchTaskV3(mapLIZ, linkedHashMap);
        }
        return SearchRepo.LIZLLL.chunkSearchTask(mapLIZ, linkedHashMap);
    }

    public final Task<? extends BaseResponse> LIZLLL(boolean z) {
        C1182480glf c1182480glf = C1182480glf.LIZ;
        C1182800gmB c1182800gmBLJ = C1182480glf.LJ(this.a);
        c1182800gmBLJ.getClass();
        if (!Intrinsics.areEqual(c1182800gmBLJ, C1171290gTc.LIZIZ)) {
            c1182800gmBLJ.LJ = System.currentTimeMillis();
        }
        LIZIZ(z);
        float f = C1181630gkI.LIZ;
        Map<String, Object> mapLIZ = C1181630gkI.LIZ(this.b, 0, null, "goods", false, false, 48);
        if (AnonymousClass0120.LIZ(String.valueOf(mapLIZ.get("enter_from")), String.valueOf(mapLIZ.get("search_channel")))) {
            return SearchRepo.LIZLLL.searchTaskV3(mapLIZ, new LinkedHashMap());
        }
        return SearchRepo.LIZLLL.searchTask(mapLIZ, new LinkedHashMap());
    }

    public final void LIZIZ(boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = C1181710gkQ.LIZ;
        String str12 = null;
        if (j > 0 && jCurrentTimeMillis - j < 1000) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request time gap abnormal, keyword = ");
            ECSearchRequestParam eCSearchRequestParam = this.b;
            if (eCSearchRequestParam != null) {
                str4 = eCSearchRequestParam.keyword;
            } else {
                str4 = null;
            }
            sb.append(str4);
            sb.append(", enterFrom = ");
            ECSearchRequestParam eCSearchRequestParam2 = this.b;
            if (eCSearchRequestParam2 != null) {
                str5 = eCSearchRequestParam2.enterFrom;
            } else {
                str5 = null;
            }
            sb.append(str5);
            sb.append(", searchSource = ");
            ECSearchRequestParam eCSearchRequestParam3 = this.b;
            if (eCSearchRequestParam3 != null) {
                str6 = eCSearchRequestParam3.searchSource;
            } else {
                str6 = null;
            }
            sb.append(str6);
            sb.append(", clientEngineExtra = ");
            ECSearchRequestParam eCSearchRequestParam4 = this.b;
            if (eCSearchRequestParam4 != null) {
                str7 = eCSearchRequestParam4.clientEngineExtra;
            } else {
                str7 = null;
            }
            sb.append(str7);
            sb.append(", isPrefetch = ");
            sb.append(z);
            C1181130gjU.LIZIZ("ECSearchRequest", StringBuilderCache.release(sb), null);
            ECSearchRequestParam eCSearchRequestParam5 = this.b;
            if (eCSearchRequestParam5 != null) {
                str8 = eCSearchRequestParam5.keyword;
                str9 = eCSearchRequestParam5.enterFrom;
                str10 = eCSearchRequestParam5.searchSource;
                str11 = eCSearchRequestParam5.clientEngineExtra;
            } else {
                str8 = null;
                str9 = null;
                str10 = null;
                str11 = null;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            RuntimeException runtimeException = new RuntimeException("ecsearch_time_gap_abnormal");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("keyword", str8);
            linkedHashMap.put("pre_keyword", C1181710gkQ.LIZIZ);
            linkedHashMap.put("enter_from", str9);
            linkedHashMap.put("pre_enter_from", C1181710gkQ.LIZLLL);
            linkedHashMap.put("search_source", str10);
            linkedHashMap.put("pre_search_source", C1181710gkQ.LIZJ);
            linkedHashMap.put("client_engine_extra", str11);
            linkedHashMap.put("last_client_engine_extra", C1181710gkQ.LJ);
            linkedHashMap.put("is_prefetch", String.valueOf(boolValueOf));
            linkedHashMap.put("pre_is_prefetch", String.valueOf(C1181710gkQ.LJFF));
            linkedHashMap.put("time_gap", String.valueOf(System.currentTimeMillis() - C1181710gkQ.LIZ));
            EnsureManager.ensureNotReachHere(runtimeException, "ecsearch_time_gap_abnormal", linkedHashMap);
        }
        C1181710gkQ.LIZ = jCurrentTimeMillis;
        ECSearchRequestParam eCSearchRequestParam6 = this.b;
        if (eCSearchRequestParam6 != null) {
            str = eCSearchRequestParam6.keyword;
        } else {
            str = null;
        }
        C1181710gkQ.LIZIZ = str;
        if (eCSearchRequestParam6 != null) {
            str2 = eCSearchRequestParam6.enterFrom;
        } else {
            str2 = null;
        }
        C1181710gkQ.LIZLLL = str2;
        if (eCSearchRequestParam6 != null) {
            str3 = eCSearchRequestParam6.searchSource;
        } else {
            str3 = null;
        }
        C1181710gkQ.LIZJ = str3;
        if (eCSearchRequestParam6 != null) {
            str12 = eCSearchRequestParam6.clientEngineExtra;
        }
        C1181710gkQ.LJ = str12;
        C1181710gkQ.LJFF = Boolean.valueOf(z);
    }

    public C1181660gkL(SearchResultParam searchResultParam, ECSearchRequestParam eCSearchRequestParam) {
        this.a = searchResultParam;
        this.b = eCSearchRequestParam;
    }
}
