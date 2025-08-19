package X;

import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.store.mall.follows.PageLoadStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NL9, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NL9 {
    public final JSONObject LIZ;
    public Long LIZIZ;
    public Long LIZJ;
    public Long LIZLLL;
    public Long LJ;
    public Long LJFF;
    public Long LJI;

    public final void LIZIZ() {
        String str;
        long jLongValue;
        ECMonitorService.Companion companion = ECMonitorService.Companion;
        JSONObject jSONObject = new JSONObject();
        if (this.LJI == null && this.LJFF == null) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        jSONObject.put("page_showed", str);
        JSONObject jSONObject2 = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = this.LIZJ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        jSONObject2.put("stay_duration", jCurrentTimeMillis - jLongValue);
        companion.monitorEvent("ec_perf_shop_follow_destroy", jSONObject, jSONObject2, this.LIZ);
    }

    public C0NL9(JSONObject jSONObject) {
        this.LIZ = jSONObject;
    }

    public final void LIZJ(long j, C358040Du3 c358040Du3) {
        if (c358040Du3 == null) {
            return;
        }
        ECMonitorService.Companion companion = ECMonitorService.Companion;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cursor", j);
        for (Map.Entry<String, Object> entry : c358040Du3.LIZJ.LIZ().entrySet()) {
            try {
                Result.m1866constructorimpl(jSONObject.put(entry.getKey(), entry.getValue()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.ma.fol2.fol12", "rnet1det", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry<String, Object> entry2 : c358040Du3.LIZ.LIZ().entrySet()) {
            try {
                Result.m1866constructorimpl(jSONObject2.put(entry2.getKey(), entry2.getValue()));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.sh.sto.ma.fol2.fol12", "rnet1det", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
        for (Map.Entry<String, Object> entry3 : c358040Du3.LIZIZ.LIZ().entrySet()) {
            try {
                Result.m1866constructorimpl(jSONObject2.put(entry3.getKey(), entry3.getValue()));
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.a.sh.sto.ma.fol2.fol12", "rnet1det", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th3));
            }
        }
        companion.monitorEvent("ec_perf_duration_shop_net", jSONObject, jSONObject2, this.LIZ);
    }

    public final void LIZ(boolean z, PageLoadStatus loadStatus, Integer num) {
        Object obj;
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        Long lValueOf4;
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        ECMonitorService.Companion companion = ECMonitorService.Companion;
        JSONObject jSONObject = new JSONObject();
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        jSONObject.put("is_first_screen", obj);
        jSONObject.put("load_status", loadStatus.getValue());
        jSONObject.put("error_code", num);
        if (this.LJFF == null) {
            str = "0";
        }
        jSONObject.put("flag_render_cache", str);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("t_tab_init_start", this.LIZIZ);
        jSONObject2.put("t_page_init_start", this.LIZJ);
        jSONObject2.put("t_request_start", this.LIZLLL);
        jSONObject2.put("t_request_end", this.LJ);
        jSONObject2.put("t_page_show", this.LJI);
        Long l = this.LJFF;
        if (l == null) {
            l = this.LJI;
        }
        jSONObject2.put("t_page_cache_show", l);
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            Long l2 = this.LJI;
            Long lValueOf5 = null;
            if (l2 != null) {
                lValueOf = Long.valueOf(l2.longValue() - C337620D5h.LJII(this.LIZIZ));
            } else {
                lValueOf = null;
            }
            jSONObject2.put("total_duration", lValueOf);
            Long l3 = this.LJI;
            if (l3 != null) {
                lValueOf2 = Long.valueOf(l3.longValue() - C337620D5h.LJII(this.LIZJ));
            } else {
                lValueOf2 = null;
            }
            jSONObject2.put("total_tab_duration", lValueOf2);
            Long l4 = this.LJ;
            if (l4 != null) {
                lValueOf3 = Long.valueOf(l4.longValue() - C337620D5h.LJII(this.LIZLLL));
            } else {
                lValueOf3 = null;
            }
            jSONObject2.put("api_duration", lValueOf3);
            Long l5 = this.LJI;
            if (l5 != null) {
                lValueOf4 = Long.valueOf(l5.longValue() - C337620D5h.LJII(this.LJ));
            } else {
                lValueOf4 = null;
            }
            jSONObject2.put("render_duration", lValueOf4);
            Long l6 = this.LJFF;
            if (l6 != null) {
                lValueOf5 = Long.valueOf(l6.longValue() - C337620D5h.LJII(this.LIZJ));
            }
            jSONObject2.put("cache_total_tab_duration", lValueOf5);
        }
        companion.monitorEvent("ec_perf_shop_follow", jSONObject, jSONObject2, this.LIZ);
    }
}
