package X;

import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReport;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.frameworks.baselib.network.connectionclass.ConnectionQuality;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.discover.metrics.ChunkMetrics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gmB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182800gmB {
    public C2052007u7 LIZ;
    public long LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public int LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public boolean LJIILL;
    public long LJIILLIIL;
    public InterfaceC1167540gNZ LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public long LJIJJLI;
    public int LJIL;
    public final int LJJ;
    public JsonObject LJJI;
    public String LJJIFFI;
    public int LJJII;
    public String LJJIII;
    public int LJJIIJ;
    public int LJJIIJZLJL;
    public ChunkReadingReport LJJIIZ;
    public C1183010gmW LJJIIZI;
    public boolean LJJIJ;
    public InterfaceC1182810gmC LJJIJIIJI;
    public final List<ChunkMetrics> LJJIJIIJIL;
    public NetworkUtils.NetworkType LJJIJIL;
    public ConnectionQuality LJJIJL;
    public final Map<String, Object> LJJIJLIJ;
    public long LJJIL;

    public final void LIZ() {
        if (Intrinsics.areEqual(this, C1171290gTc.LIZIZ)) {
            return;
        }
        C1182480glf c1182480glf = C1182480glf.LIZ;
        C1182480glf.LIZ(this.LIZ);
    }

    public final void LIZJ() {
        if (Intrinsics.areEqual(this, C1171290gTc.LIZIZ)) {
            return;
        }
        long j = this.LJ;
        if (j == 0) {
            j = this.LIZIZ;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJIILLIIL = jCurrentTimeMillis;
        this.LJIL = (int) (jCurrentTimeMillis - j);
    }

    public final void LIZLLL(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (Intrinsics.areEqual(this, C1171290gTc.LIZIZ)) {
            return;
        }
        this.LJJIJLIJ.putAll(map);
    }

    public C1182800gmB(C2052007u7 sceneKey) {
        Intrinsics.checkNotNullParameter(sceneKey, "sceneKey");
        this.LIZ = sceneKey;
        this.LJIIL = -1;
        this.LJIJ = 999;
        this.LJJ = -1;
        this.LJJII = -1;
        this.LJJIJIIJIL = new ArrayList();
        this.LJJIJLIJ = new LinkedHashMap();
    }

    public static void LJIIIIZZ(JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            Object obj = jSONObject.get(itKeys.next());
            if (((obj instanceof Integer) && ((Number) obj).intValue() < 0) || ((obj instanceof Long) && ((Number) obj).longValue() < 0)) {
                itKeys.remove();
            }
        }
    }

    public final void LIZIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (Intrinsics.areEqual(this, C1171290gTc.LIZIZ)) {
            return;
        }
        this.LJJII = 1;
        this.LJJIIJ = 2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("业务逻辑取消请求，from: ");
        sb.append(from);
        this.LJJIII = StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(boolean r20) {
        /*
            Method dump skipped, instructions count: 1041
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1182800gmB.LJ(boolean):void");
    }

    public final void LJFF(int i, JSONObject jSONObject) throws JSONException {
        JsonObject jsonObject = this.LJJI;
        if (jsonObject != null) {
            try {
                Set<String> setKeySet = jsonObject.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                for (String str : setKeySet) {
                    JsonPrimitive asJsonPrimitive = jsonObject.get(str).getAsJsonPrimitive();
                    if (asJsonPrimitive.isNumber()) {
                        jSONObject.put(str, asJsonPrimitive.getAsNumber());
                    } else if (asJsonPrimitive.isBoolean()) {
                        jSONObject.put(str, asJsonPrimitive.getAsBoolean());
                    } else if (asJsonPrimitive.isString()) {
                        jSONObject.put(str, asJsonPrimitive.getAsString());
                    }
                }
                JsonPrimitive asJsonPrimitive2 = jsonObject.getAsJsonPrimitive("stream_inner");
                int iOptInt = jSONObject.optInt("request_timing_total", 0);
                if (i > 0 && asJsonPrimitive2.isNumber()) {
                    jSONObject.put("request_timing_network", i - asJsonPrimitive2.getAsNumber().intValue());
                }
                if (iOptInt > 0 && asJsonPrimitive2.isNumber()) {
                    jSONObject.put("request_timing_network_v2", iOptInt - asJsonPrimitive2.getAsNumber().intValue());
                }
                jSONObject.toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.mob.ecs21", "puser1ticos", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LJII(long j, JSONObject jSONObject) throws JSONException {
        jSONObject.put("view_draw_cost", j - this.LJI);
        C1183010gmW c1183010gmW = this.LJJIIZI;
        if (c1183010gmW != null) {
            jSONObject.put("view_draw_cost_precise", c1183010gmW.LJIIIZ - this.LJI);
            jSONObject.put("measure", c1183010gmW.LIZIZ);
            jSONObject.put("layout", c1183010gmW.LIZJ);
            jSONObject.put("detachAndScrapAttachedViews", c1183010gmW.LJFF);
            jSONObject.put("addView", c1183010gmW.LJ);
            jSONObject.put("measureChildWithMargins", c1183010gmW.LJI);
            jSONObject.put("layoutDecoratedWithMargins", c1183010gmW.LJII);
            jSONObject.put("dispatchLayoutStep3", c1183010gmW.LJIIJ);
            jSONObject.put("draw", c1183010gmW.LJIIIIZZ);
            jSONObject.put("onLayout", c1183010gmW.LJIIJJI);
            jSONObject.put("onLayoutChildren", c1183010gmW.LIZLLL);
            jSONObject.put("subthread_layout_cost", c1183010gmW.LJIILLIIL);
            jSONObject.put("subthread_card_max_cost", c1183010gmW.LJIIZILJ);
            jSONObject.put("mainthread_wait_cost", c1183010gmW.LJIILL);
        }
        jSONObject.put("bind_total_cost", C1178640gfT.d);
        jSONObject.put("create_total_cost", C1178640gfT.e);
        long jMax = Math.max(this.LJII - this.LJI, 0L);
        jSONObject.put("data_process", jMax);
        jSONObject.put("view_draw_others_cost", (((((((((jSONObject.optLong("view_draw_cost_precise", 0L) - C1178640gfT.d) - C1178640gfT.e) - jMax) - jSONObject.optLong("measure", 0L)) - jSONObject.optLong("detachAndScrapAttachedViews", 0L)) - jSONObject.optLong("addView", 0L)) - jSONObject.optLong("measureChildWithMargins", 0L)) - jSONObject.optLong("layoutDecoratedWithMargins", 0L)) - jSONObject.optLong("dispatchLayoutStep3", 0L)) - jSONObject.optLong("draw", 0L));
        jSONObject.put("view_draw_gap", this.LJI - this.LJIILLIIL);
        jSONObject.put("switch_thread_cost", this.LJI - this.LJIILLIIL);
    }

    public final int LJI(long j, JSONObject jSONObject) throws JSONException {
        ChunkReadingReport.Snapshot snapshot;
        long j2;
        long j3;
        ChunkReadingReport chunkReadingReport = this.LJJIIZ;
        int i = 0;
        if (chunkReadingReport != null && j > 0) {
            List<ChunkReadingReport.Snapshot> listLIZ = chunkReadingReport.LIZ();
            Intrinsics.checkNotNull(listLIZ);
            if (!listLIZ.isEmpty()) {
                snapshot = listLIZ.get(listLIZ.size() - 1);
            } else {
                snapshot = null;
            }
            if (listLIZ.size() >= 2) {
                jSONObject.put("click_to_first_chunk_received", listLIZ.get(0).LJFF - this.LIZIZ);
                jSONObject.put("first_chunk_ack_chunk_gap", listLIZ.get(1).LJFF - listLIZ.get(0).LJFF);
                long j4 = this.LJI - listLIZ.get(0).LJFF;
                jSONObject.put("pre_render_cost", j4);
                if (j4 > 0) {
                    j3 = (100 * 0) / j4;
                } else {
                    j3 = -1;
                }
                jSONObject.put("pre_render_cost_lynx_percentage", j3);
            }
            if (snapshot != null) {
                int i2 = (int) (chunkReadingReport.LIZIZ - j);
                int i3 = (int) (snapshot.LJFF - chunkReadingReport.LIZIZ);
                int i4 = 0;
                for (ChunkReadingReport.Snapshot snapshot2 : listLIZ) {
                    i4 += (int) (snapshot2.LIZJ - snapshot2.LIZIZ);
                }
                int i5 = 0;
                for (ChunkReadingReport.Snapshot snapshot3 : listLIZ) {
                    i5 += (int) (snapshot3.LJ - snapshot3.LIZLLL);
                }
                i = i2 + i4;
                int i6 = i2 + i3;
                int i7 = (i3 - i4) - i5;
                int i8 = (int) (snapshot.LIZLLL - snapshot.LIZJ);
                jSONObject.put("header_reading_cost", i2);
                jSONObject.put("total_raw_response_body_reading_cost", i4);
                jSONObject.put("total_response_distribute_cost", i5);
                jSONObject.put("response_reading_cost", i3);
                if (this.LJIJJ < i) {
                    if (snapshot.LJFF > this.LJIJJLI) {
                        jSONObject.put("client_cost_absent_reason", "requestEnd > endTime");
                    } else if (j < this.LIZIZ) {
                        jSONObject.put("client_cost_absent_reason", "requestStart < start");
                    }
                }
                if (i > 0) {
                    jSONObject.put("timing_total", i);
                    jSONObject.put("request_timing_total", i6);
                    int i9 = this.LJIJJ - i;
                    jSONObject.put("client_cost", i9);
                    jSONObject.put("client_cost_v2", this.LJIJJ - i6);
                    if (i9 > 0) {
                        if (this.LJJ == 1) {
                            j2 = 0;
                        } else {
                            j2 = (100 * 0) / i9;
                        }
                    } else {
                        j2 = -1;
                    }
                    jSONObject.put("client_cost_lynx_percentage", j2);
                }
                if (i8 > 0) {
                    jSONObject.put("timing_gap_end", i8);
                    jSONObject.put("after_response_end", i8);
                }
                if (i7 > 0) {
                    jSONObject.put("chunk_data_parsing_cost", i7);
                }
            }
        }
        return i;
    }
}
