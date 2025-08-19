package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.commodity.api.ChunkInfo;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170750gSk {
    public final SearchResultParam LIZ;
    public SearchCommodityAggregateResponse LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final List<String> LJII = new ArrayList();

    public final void LIZ() {
        int i;
        Object keyword;
        Object searchFrom;
        SearchEnterParam searchEnterParam;
        Object requestId;
        JsonObject jsonObject;
        ChunkInfo chunkInfoLJJZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", this.LJFF ? 1 : 0);
        if (this.LJI) {
            i = 6;
        } else if (this.LJ) {
            if (this.LIZLLL == 0) {
                i = 0;
            } else {
                i = 3;
            }
        } else if (this.LIZJ == 0) {
            i = 1;
        } else if (this.LIZLLL == 0) {
            i = 2;
        } else {
            i = 4;
        }
        jSONObject.put("status_detail", i);
        jSONObject.put("lite_chunk_status_code", this.LIZJ);
        jSONObject.put("full_chunk_status_code", this.LIZLLL);
        jSONObject.put("receive_full_chunk_first", this.LJ ? 1 : 0);
        SearchResultParam searchResultParam = this.LIZ;
        Object extra = null;
        if (searchResultParam != null) {
            keyword = searchResultParam.getKeyword();
        } else {
            keyword = null;
        }
        jSONObject.put("keyword", keyword);
        SearchResultParam searchResultParam2 = this.LIZ;
        if (searchResultParam2 != null) {
            searchFrom = searchResultParam2.getSearchFrom();
        } else {
            searchFrom = null;
        }
        jSONObject.put("search_from", searchFrom);
        SearchResultParam searchResultParam3 = this.LIZ;
        if (searchResultParam3 != null) {
            searchEnterParam = searchResultParam3.getSearchEnterParam();
        } else {
            searchEnterParam = null;
        }
        jSONObject.put("from_commodity_center", C1168140gOX.LIZLLL(searchEnterParam) ? 1 : 0);
        SearchCommodityAggregateResponse searchCommodityAggregateResponse = this.LIZIZ;
        if (searchCommodityAggregateResponse == null || (requestId = searchCommodityAggregateResponse.getRequestId()) == null) {
            requestId = "";
        }
        jSONObject.put("request_id", requestId);
        Iterator it = ((ArrayList) this.LJII).iterator();
        String str = null;
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (StringExtKt.isNotNullOrEmpty(str)) {
                str = str + ',' + str2;
            } else {
                str = str2;
            }
        }
        if (StringExtKt.isNotNullOrEmpty(str)) {
            jSONObject.put("patch_cards", str);
        }
        try {
            SearchCommodityAggregateResponse searchCommodityAggregateResponse2 = this.LIZIZ;
            if (searchCommodityAggregateResponse2 != null && (chunkInfoLJJZ = searchCommodityAggregateResponse2.LJJZ()) != null) {
                extra = chunkInfoLJJZ.getExtra();
            }
            if ((extra instanceof JsonObject) && (jsonObject = (JsonObject) extra) != null) {
                Set<String> setKeySet = jsonObject.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                for (String str3 : setKeySet) {
                    JsonPrimitive asJsonPrimitive = jsonObject.get(str3).getAsJsonPrimitive();
                    if (asJsonPrimitive.isNumber()) {
                        jSONObject.put(str3, asJsonPrimitive.getAsNumber());
                    } else if (asJsonPrimitive.isBoolean()) {
                        jSONObject.put(str3, asJsonPrimitive.getAsBoolean());
                    } else if (asJsonPrimitive.isString()) {
                        jSONObject.put(str3, asJsonPrimitive.getAsString());
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.chu.sea218", "puchui", "java/lang/Exception", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_commodity_refresh_chunk_monitor", jSONObject, "com.ss.android.ugc.aweme.discover.commodity.chunk.SearchCommodityRefreshChunkMonitor", "com.ss.android.ugc.aweme.discover.commodity.chunk.SearchCommodityRefreshChunkMonitor", "send", "()V", "0");
    }

    public C1170750gSk(SearchResultParam searchResultParam) {
        this.LIZ = searchResultParam;
    }
}
