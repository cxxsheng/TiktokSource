package X;

import android.text.TextUtils;
import com.bytedance.android.monitorV2.base.BaseNativeInfo;
import com.bytedance.android.monitorV2.base.IMonitorData;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GVx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2337701GVx extends C1A9E {
    public final C2337711GVy LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public final JSONObject LJIILL;
    public final Set<String> LJIILLIIL;
    public JSONObject LJIIZILJ;

    @Override // com.bytedance.android.monitorV2.base.IReportData
    public final IMonitorData getContainerInfo() {
        return null;
    }

    @Override // com.bytedance.android.monitorV2.base.BaseReportData, com.bytedance.android.monitorV2.base.IReportData
    public final BaseNativeInfo getNativeInfo() {
        return this.LJFF;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1GVy] */
    public C2337701GVx(C1GWA c1gwa) {
        super(c1gwa, c1gwa.containerType);
        this.LJFF = new BaseNativeInfo() { // from class: X.1GVy
            {
                super("performance");
            }

            @Override // com.bytedance.android.monitorV2.base.BaseMonitorData
            public final void fillInJsonObject(JSONObject jSONObject) throws JSONException {
                JsonUtils.safePut(jSONObject, "page_start", this.LIZ.LJI);
                JsonUtils.safePut(jSONObject, "page_finish", this.LIZ.LJII);
                JsonUtils.safePut(jSONObject, "page_progress_100", this.LIZ.LJIIIIZZ);
                JsonUtils.safePut(jSONObject, "show_start", this.LIZ.LJIIJ);
                JsonUtils.safePut(jSONObject, "show_end", this.LIZ.LJIIJJI);
                C2337701GVx c2337701GVx = this.LIZ;
                if (c2337701GVx.LJIILIIL) {
                    JsonUtils.safePut(jSONObject, "init_time", c2337701GVx.LJIIL);
                }
                JsonUtils.safePut(jSONObject, "inject_js_time", this.LIZ.LJIIIZ);
                JsonUtils.safePut(jSONObject, "event_counts", this.LIZ.LJIILL);
                JsonUtils.safePut(jSONObject, "load_start", this.LIZ.LIZ.LIZ);
                JsonUtils.safePut(jSONObject, "is_first_page_started", Boolean.valueOf(this.LIZ.LJIILJJIL));
                JsonUtils.safePut(jSONObject, "ttwebview_timing", this.LIZ.LJIIZILJ);
            }
        };
        this.LJIILL = new JSONObject();
        this.LJIILLIIL = new HashSet();
    }

    public final void LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        JsonUtils.safePut(this.LJIILL, str, JsonUtils.safeOptInt(this.LJIILL, str) + 1);
        ((HashSet) this.LJIILLIIL).add(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addCount: ");
        sb.append(str);
        MonitorLog.d("WebPerfReportData", StringBuilderCache.release(sb));
    }
}
