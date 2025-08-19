package X;

import Y.ARunnableS4S2400000_39;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.sdk.bdlynx.base.ability.BDLynxMonitor;
import com.bytedance.sdk.bdlynx.base.ability.BDLynxThreads;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12by, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19832712by implements InterfaceC19833312c4 {
    public static final /* synthetic */ int LJFF = 0;
    public String LIZ;
    public C19831712bo LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;

    @Override // X.InterfaceC19833212c3
    public final void LIZ(C0UPO status) {
        Intrinsics.checkNotNullParameter(status, "status");
    }

    @Override // X.InterfaceC19833212c3
    public final void LIZIZ() {
    }

    public final void LJ() throws JSONException {
        this.LIZLLL = SystemClock.uptimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("trigger", "on_start_load");
        LJFF(this, "bdlynx_lynx_load_time_line_event", jSONObject, null, 12);
    }

    @Override // X.InterfaceC19833612c7
    public final void onDataUpdated() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("trigger", "on_date_updated");
        LJFF(this, "bdlynx_lynx_load_time_line_event", jSONObject, null, 12);
    }

    @Override // X.InterfaceC19833612c7
    public final void onPageUpdate() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("trigger", "on_page_update");
        LJFF(this, "bdlynx_lynx_load_time_line_event", jSONObject, null, 12);
    }

    @Override // X.InterfaceC19833612c7
    public final void onLoadSuccess() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("trigger", "on_load_success");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("interval_page_start", SystemClock.uptimeMillis() - this.LJ);
        LJFF(this, "bdlynx_lynx_load_time_line_event", jSONObject, jSONObject2, 8);
    }

    @Override // X.InterfaceC19833612c7
    public final void onRuntimeReady() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("trigger", "on_runtime_ready");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("interval_page_start", SystemClock.uptimeMillis() - this.LJ);
        LJFF(this, "bdlynx_lynx_load_time_line_event", jSONObject, jSONObject2, 8);
    }

    @Override // X.InterfaceC19833612c7
    public final void onFirstScreen() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("trigger", "on_first_screen");
        JSONObject jSONObject2 = new JSONObject();
        if (this.LJ > 0) {
            jSONObject2.put("interval_page_start", SystemClock.uptimeMillis() - this.LJ);
        }
        LJFF(this, "bdlynx_lynx_load_time_line_event", jSONObject, jSONObject2, 8);
        if (this.LIZJ > 0) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("trigger", "on_load");
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("interval_load_start", SystemClock.uptimeMillis() - this.LIZJ);
            LJFF(this, "bdlynx_load_event", jSONObject3, jSONObject4, 8);
        }
    }

    @Override // X.InterfaceC19833612c7
    public final void onReceivedError(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("trigger", "on_receive_error");
        if (str != null) {
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
        }
        LJFF(this, "bdlynx_lynx_load_receive_error_event", jSONObject, null, 12);
    }

    @Override // X.InterfaceC19833612c7
    public final void onLoadFail(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("trigger", "on_load_fail");
        if (str != null) {
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("interval_page_start", SystemClock.uptimeMillis() - this.LJ);
        LJFF(this, "bdlynx_lynx_load_fail_event", jSONObject, jSONObject2, 8);
    }

    @Override // X.InterfaceC19833612c7
    public final void LIZJ(JSONObject jSONObject) throws JSONException {
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        if (jSONObject != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("trigger", "on_update_pref_ready");
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject.has("render_page")) {
                objValueOf = Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "render_page"));
            } else {
                objValueOf = 0;
            }
            jSONObject3.put("render_page", objValueOf);
            if (jSONObject.has("diff_same_root")) {
                objValueOf2 = Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "diff_same_root"));
            } else {
                objValueOf2 = 0;
            }
            jSONObject3.put("diff_same_root", objValueOf2);
            if (jSONObject.has("layout")) {
                objValueOf3 = Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "layout"));
            } else {
                objValueOf3 = 0;
            }
            jSONObject3.put("layout", objValueOf3);
            LJFF(this, "bdlynx_lynx_load_time_line_event", jSONObject2, jSONObject3, 8);
        }
    }

    @Override // X.InterfaceC19833412c5
    public final void LIZLLL(C19832812bz tplLoadStatus) throws JSONException {
        Intrinsics.checkNotNullParameter(tplLoadStatus, "tplLoadStatus");
        tplLoadStatus.LIZLLL = SystemClock.uptimeMillis() - this.LIZJ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("trigger", "load_tpl_result");
        jSONObject.put("result_type", tplLoadStatus.LIZ);
        jSONObject.put("tpl_provider_name", tplLoadStatus.LIZJ);
        jSONObject.put("hit_cache", String.valueOf(tplLoadStatus.LIZIZ));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("tpl_size", 0);
        jSONObject2.put("duration", tplLoadStatus.LIZLLL);
        LJFF(this, "bdlynx_load_event", jSONObject, jSONObject2, 8);
    }

    @Override // X.InterfaceC19833612c7
    public final void onPageStart(String str) throws JSONException {
        this.LJ = SystemClock.uptimeMillis();
        if (TextUtils.equals(this.LIZ, "bdlynx://") && str != null && str.length() != 0) {
            this.LIZ = str;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("trigger", "on_page_start");
        JSONObject jSONObject2 = new JSONObject();
        long j = this.LIZLLL;
        if (j > 0) {
            jSONObject2.put("interval_load_start", this.LJ - j);
        }
        LJFF(this, "bdlynx_lynx_load_time_line_event", jSONObject, jSONObject2, 8);
    }

    @Override // X.InterfaceC19833612c7
    public final void onFirstLoadPerfReady(JSONObject jSONObject) throws JSONException {
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        Object objValueOf4;
        Object objValueOf5;
        Object objValueOf6;
        Object objValueOf7;
        Object objValueOf8;
        Object objValueOf9;
        Object objValueOf10;
        Object objValueOf11;
        Object objValueOf12;
        if (jSONObject != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("trigger", "on_first_load_pref");
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject.has("tasm_binary_decode")) {
                objValueOf = Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "tasm_binary_decode"));
            } else {
                objValueOf = 0;
            }
            jSONObject3.put("tasm_binary_decode", objValueOf);
            if (jSONObject.has("tasm_end_decode_finish_load_template")) {
                objValueOf2 = Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "tasm_end_decode_finish_load_template"));
            } else {
                objValueOf2 = 0;
            }
            jSONObject3.put("tasm_end_decode_finish_load_template", objValueOf2);
            if (jSONObject.has("tasm_finish_load_template")) {
                objValueOf3 = Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "tasm_finish_load_template"));
            } else {
                objValueOf3 = 0;
            }
            jSONObject3.put("tasm_finish_load_template", objValueOf3);
            if (jSONObject.has("diff_root_create")) {
                objValueOf4 = Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "diff_root_create"));
            } else {
                objValueOf4 = 0;
            }
            jSONObject3.put("diff_root_create", objValueOf4);
            if (jSONObject.has("js_finish_load_core")) {
                objValueOf5 = Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "js_finish_load_core"));
            } else {
                objValueOf5 = 0;
            }
            jSONObject3.put("js_finish_load_core", objValueOf5);
            if (jSONObject.has("js_finish_load_app")) {
                objValueOf6 = Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "js_finish_load_app"));
            } else {
                objValueOf6 = 0;
            }
            jSONObject3.put("js_finish_load_app", objValueOf6);
            if (jSONObject.has("js_and_tasm_all_ready")) {
                objValueOf7 = Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "js_and_tasm_all_ready"));
            } else {
                objValueOf7 = 0;
            }
            jSONObject3.put("js_and_tasm_all_ready", objValueOf7);
            if (jSONObject.has("tti")) {
                objValueOf8 = Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "tti"));
            } else {
                objValueOf8 = 0;
            }
            jSONObject3.put("tti", objValueOf8);
            if (jSONObject.has("js_runtime_type")) {
                objValueOf9 = Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "js_runtime_type"));
            } else {
                objValueOf9 = 0;
            }
            jSONObject3.put("js_runtime_type", objValueOf9);
            if (jSONObject.has("corejs_size")) {
                objValueOf10 = Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "corejs_size"));
            } else {
                objValueOf10 = 0;
            }
            jSONObject3.put("corejs_size", objValueOf10);
            if (jSONObject.has("layout")) {
                objValueOf11 = Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "layout"));
            } else {
                objValueOf11 = 0;
            }
            jSONObject3.put("layout", objValueOf11);
            if (jSONObject.has("first_page_layout")) {
                objValueOf12 = Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "first_page_layout"));
            } else {
                objValueOf12 = 0;
            }
            jSONObject3.put("first_page_layout", objValueOf12);
            LJFF(this, "bdlynx_lynx_load_time_line_event", jSONObject2, jSONObject3, 8);
        }
    }

    public C19832712by(String sessionId, String str, C19831712bo c19831712bo) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ = str;
        this.LIZIZ = c19831712bo;
    }

    public static void LJFF(C19832712by c19832712by, String eventName, JSONObject jSONObject, JSONObject jSONObject2, int i) {
        JSONObject jSONObject3 = jSONObject2;
        JSONObject jSONObject4 = jSONObject;
        if ((i & 2) != 0) {
            jSONObject4 = null;
        }
        if ((i & 4) != 0) {
            jSONObject3 = null;
        }
        c19832712by.getClass();
        Lazy lazy = BDLynxMonitor.LIZ;
        String str = c19832712by.LIZ;
        C19831712bo c19831712bo = c19832712by.LIZIZ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (BDLynxMonitor.LIZ.getValue() != null) {
            Lazy lazy2 = BDLynxThreads.LIZ;
            new ARunnableS4S2400000_39(jSONObject4, str, eventName, c19831712bo, jSONObject3, null, 0);
            ((InterfaceC19832212bt) BDLynxThreads.LIZ.getValue()).LJFF();
        }
    }
}
