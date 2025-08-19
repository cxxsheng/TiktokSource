package X;

import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.rig.RigServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iq7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1262120iq7 implements InterfaceC1262170iqC {
    public final C1262090iq4 LIZ = new C1262090iq4();
    public C1262160iqB LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public String LJ;
    public long LJFF;
    public String LJI;
    public String LJII;
    public long LJIIIIZZ;

    @Override // X.InterfaceC1262170iqC
    public final void LIZ(String str, long j, long j2, int i, C1262160iqB c1262160iqB, long j3, long j4) {
        C1261580ipF c1261580ipFLIZ;
        this.LIZIZ = c1262160iqB;
        this.LIZJ = j3;
        this.LIZLLL = j4;
        this.LJ = str;
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            this.LJI = topActivity.getClass().getName();
        } else {
            this.LJI = "null";
        }
        if (C1261570ipE.LIZIZ() && (c1261580ipFLIZ = C1261570ipE.LIZ(C1282220jMX.LJIILJJIL)) != null) {
            Object objLIZIZ = c1261580ipFLIZ.LIZIZ();
            if (objLIZIZ instanceof C1267690iz6) {
                this.LJII = ((AbstractC1267670iz4) objLIZIZ).LIZIZ;
                this.LJIIIIZZ = System.currentTimeMillis() - c1261580ipFLIZ.LIZIZ;
            }
        }
    }

    @Override // X.InterfaceC1262170iqC
    public final void LIZIZ(String str, int i, int i2, long j, int i3, long j2, C1262190iqE c1262190iqE, int i4) {
        c1262190iqE.LIZ(this.LIZ);
        try {
            String string = this.LIZ.LIZ.toString();
            if (string.length() > 0) {
                LIZJ(i, i2, i3, i4, j, j2, str, string);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem.jav3", "oit", "org/json/JSONException", ProfileManager.VERSION);
        }
        C1262090iq4 c1262090iq4 = this.LIZ;
        c1262090iq4.LIZ.setLength(0);
        c1262090iq4.LIZJ = 0;
    }

    public final void LIZJ(int i, int i2, int i3, int i4, long j, long j2, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alloc_type", i4);
        jSONObject.put("alloc_class", str);
        jSONObject.put("alloc_count", i);
        jSONObject.put("alloc_size", i2);
        jSONObject.put("alloc_per_thousand", this.LIZIZ.LIZIZ);
        jSONObject.put("alloc_count_threshold", this.LIZIZ.LIZLLL);
        jSONObject.put("alloc_size_threshold", this.LIZIZ.LJ);
        jSONObject.put("alloc_cost_ms", j);
        jSONObject.put("gc_cost_ms", j2);
        jSONObject.put("alloc_gc_count", i3);
        jSONObject.put("scene_duration", (int) (this.LIZLLL - this.LIZJ));
        jSONObject.put(Scene.SCENE_SERVICE, this.LJ);
        jSONObject.put("alloc_stack", str2);
        jSONObject.put("alloc_report_time", this.LJFF);
        jSONObject.put("cold_boot_timestamp_ms", C997103oM.LIZ.LJIIIIZZ);
        jSONObject.put("activity", this.LJI);
        String str3 = this.LJII;
        if (str3 != null) {
            jSONObject.put("fragment", str3);
            jSONObject.put("fragment_duration", this.LJIIIIZZ);
        }
        RigServiceImpl.LIZLLL().reportEvent("prf_java_alloc_report_rig", jSONObject);
    }
}
