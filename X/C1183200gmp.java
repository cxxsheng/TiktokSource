package X;

import com.bytedance.apm.perf.entity.MemoryInfo;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.lynx.abtest.SearchLynxTraceOptimize;
import com.ss.android.ugc.aweme.discover.metrics.ChunkMetrics;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gmp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183200gmp implements InterfaceC1182810gmC {
    public static final C1183200gmp LIZ = new C1183200gmp();

    @Override // X.InterfaceC1182810gmC
    public final void LIZ(SearchResultShowEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (SearchLynxTraceOptimize.LIZ()) {
            C1186340grt.LIZ(event.LJI, "request start");
            if (((ArrayList) event.LJLJJL).size() == 0) {
                C1186340grt.LIZ(event.LJJJJZI, "receive data");
            }
        }
    }

    @Override // X.InterfaceC1182810gmC
    public final void LIZLLL(List<ChunkMetrics> chunkList) {
        Intrinsics.checkNotNullParameter(chunkList, "chunkList");
        if (SearchLynxTraceOptimize.LIZ()) {
            for (ChunkMetrics chunkMetrics : chunkList) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("chunk_");
                sb.append(chunkMetrics.LIZ);
                sb.append("_receive");
                C1186340grt.LIZ(chunkMetrics.LIZLLL, StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("chunk_");
                sb2.append(chunkMetrics.LIZ);
                sb2.append("_handle_start");
                C1186340grt.LIZ(chunkMetrics.LJFF, StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("chunk_");
                sb3.append(chunkMetrics.LIZ);
                sb3.append("_handle_end");
                C1186340grt.LIZ(chunkMetrics.LJII, StringBuilderCache.release(sb3));
            }
        }
    }

    @Override // X.InterfaceC1182810gmC
    public final void LIZIZ(JSONObject jsonObject) throws JSONException {
        float fLongValue;
        MemoryInfo memoryInfo;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        C1193130h2q.a.getClass();
        jsonObject.put("has_lynx_preload_cache", C1193130h2q.c);
        jsonObject.put("lynx_preload_number", C1193130h2q.d);
        jsonObject.put("hit_lynx_preload_number", C1193130h2q.e);
        jsonObject.put("lynx_preload_fail_number", C1193130h2q.f);
        jsonObject.put("lynx_preload_first_screen_number", C1193130h2q.e + C1193130h2q.f + C1193130h2q.g);
        jsonObject.put("preload_available_duration", C1193130h2q.j);
        jsonObject.put("preload_remain_duration", C1193130h2q.k);
        jsonObject.put("preload_single_card_max_cost", C1193130h2q.l);
        jsonObject.put("preload_single_card_min_cost", C1193130h2q.f3034m);
        C1185580gqf c1185580gqf = C1193130h2q.n;
        if (c1185580gqf != null && (memoryInfo = c1185580gqf.LIZ) != null && (lValueOf = Long.valueOf(memoryInfo.javaUsedMemory)) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            fLongValue = (C1186080grT.LIZ(AppContextManager.INSTANCE.getApplicationContext()).LIZ.javaUsedMemory - lValueOf.longValue()) / 1048576.0f;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getJavaMemory cost: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            C1193130h2q.LJI(StringBuilderCache.release(sb));
        } else {
            fLongValue = -1.0f;
        }
        jsonObject.put("client_java_used_memory_cost", Float.valueOf(fLongValue));
        jsonObject.put("preload_request_cost", C1193130h2q.o);
        jsonObject.put("preload_card_type_ids_info", C1193130h2q.p);
    }

    @Override // X.InterfaceC1182810gmC
    public final void LIZJ(JSONObject jsonObject) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (SearchTool.LJIIJJI()) {
            EventBusWrapper.post(new C894860Ywr(jsonObject, null, "refresh_monitor"));
        }
        switch (jsonObject.optInt("tabType", -1)) {
            case 0:
                str = "general";
                break;
            case 1:
                str = UGCMonitor.TYPE_VIDEO;
                break;
            case 2:
                str = "user";
                break;
            case 3:
                str = "poi";
                break;
            case 4:
                str = "music";
                break;
            case 5:
                str = "hashtag";
                break;
            case 6:
                str = "goods";
                break;
            case 7:
                str = "live";
                break;
            case 8:
                str = "experience";
                break;
            default:
                str = "";
                break;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", jsonObject.optInt("status"));
        jSONObject.put("tabType", jsonObject.optInt("tabType", -1));
        jSONObject.put("tab_label_name", jsonObject.optString("tab_label_name"));
        jSONObject.put("cost", jsonObject.optInt("cost"));
        jSONObject.put("client_cost", jsonObject.optInt("client_cost"));
        jSONObject.put("view_draw_cost", jsonObject.optLong("view_draw_cost"));
        jSONObject.put("timing_total", jsonObject.optLong("timing_total"));
        jSONObject.put("hit_chunk_cache", jsonObject.optInt("hit_chunk_cache"));
        EventBusWrapper.post(new C892810YtY(str, jSONObject));
        EventBusWrapper.post(new C1183210gmq(jsonObject.optInt("scene_key_id", -1), jsonObject));
    }
}
