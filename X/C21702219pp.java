package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.preparation.PrepareInfoNG;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19pp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21702219pp {
    public static final Map<PrepareInfoNG.PreparePhase, PrepareInfoNG.PreparePhase> LJIIJJI;
    public final PrepareInfoNG LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final PrepareInfoNG.PreparePhase LIZLLL;
    public PrepareInfoNG.PreparePhase LJ;
    public long LJI;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final Map<PrepareInfoNG.PreparePhase, Long> LJII = new HashMap();
    public final Map<PrepareInfoNG.PreparePhase, Long> LJIIIIZZ = new HashMap();
    public final long LJFF = System.currentTimeMillis();

    static {
        HashMap map = new HashMap();
        LJIIJJI = map;
        PrepareInfoNG.PreparePhase preparePhase = PrepareInfoNG.PreparePhase.NOT_STARTED;
        PrepareInfoNG.PreparePhase preparePhase2 = PrepareInfoNG.PreparePhase.DOWNLOADED;
        map.put(preparePhase, preparePhase2);
        PrepareInfoNG.PreparePhase preparePhase3 = PrepareInfoNG.PreparePhase.DECOMPRESSED;
        map.put(preparePhase2, preparePhase3);
        map.put(preparePhase3, PrepareInfoNG.PreparePhase.COMPILED);
    }

    public C21702219pp(PrepareInfoNG prepareInfoNG) {
        this.LIZIZ = prepareInfoNG.a;
        this.LIZJ = prepareInfoNG.b;
        PrepareInfoNG.PreparePhase preparePhaseLJIIIIZZ = prepareInfoNG.LJIIIIZZ();
        this.LIZLLL = preparePhaseLJIIIIZZ;
        this.LJ = preparePhaseLJIIIIZZ;
        this.LJIIIZ = false;
        this.LIZ = prepareInfoNG;
    }

    public final long LIZ(PrepareInfoNG.PreparePhase preparePhase) {
        Long l = (Long) ((HashMap) this.LJII).get(preparePhase);
        Long l2 = (Long) ((HashMap) this.LJIIIIZZ).get(preparePhase);
        if (l != null && l2 != null) {
            return l2.longValue() - l.longValue();
        }
        return -1L;
    }

    public final void LIZIZ(boolean z) throws JSONException {
        this.LJIIIZ = z;
        this.LJI = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        HashMap map = new HashMap();
        try {
            jSONObject.put("upto_so", this.LIZIZ);
            jSONObject.put("core_md5", this.LIZJ);
            jSONObject.put("target_phase", this.LIZ.i.name());
            jSONObject.put("delay_millis", this.LIZ.e);
            jSONObject.put("without_post", this.LIZ.f);
            jSONObject.put("is_active", this.LIZ.g);
            jSONObject.put("escaped", this.LIZ.h);
            jSONObject.put("retry_count", this.LIZ.j);
            jSONObject.put("start_phase", this.LIZLLL.name());
            jSONObject.put("reached_phase", this.LJ.name());
            jSONObject.put("is_completed", this.LJIIIZ);
            long jCurrentTimeMillis = this.LJI;
            if (jCurrentTimeMillis <= 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            jSONObject.put("total_duration", jCurrentTimeMillis - this.LJFF);
            jSONObject.put("download_duration", LIZ(PrepareInfoNG.PreparePhase.DOWNLOADED));
            jSONObject.put("decompress_duration", LIZ(PrepareInfoNG.PreparePhase.DECOMPRESSED));
            jSONObject.put("compile_duration", LIZ(PrepareInfoNG.PreparePhase.COMPILED));
            jSONObject.put("error", this.LIZ.k);
            jSONObject.put("has_changed_last_modified", this.LJIIJ);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.get(next));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.preparation.PreparationTracker", "generateJsonData", "org/json/JSONException", ProfileManager.VERSION);
            C21704019q7.LIZJ("[PrepareNG] Error generating performance data. Error: ", e);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PrepareNG] Tracker data: ");
        sb.append(map);
        C21704019q7.LIZ(StringBuilderCache.release(sb));
        EventStatistics.LIZLLL("ttweb_prepare_pv", map, new HashMap());
    }
}
