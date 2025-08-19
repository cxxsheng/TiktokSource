package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iq2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262070iq2 {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C1262130iq8 LIZ = new InterfaceC1262170iqC() { // from class: X.0iq8
        public final C1262100iq5 LIZ = new C1262100iq5();
        public C1262160iqB LIZIZ;
        public long LIZJ;
        public long LIZLLL;
        public String LJ;

        @Override // X.InterfaceC1262170iqC
        public final void LIZ(String scene, long j, long j2, int i, C1262160iqB config, long j3, long j4) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(config, "config");
            this.LIZIZ = config;
            this.LIZJ = j3;
            this.LIZLLL = j4;
            this.LJ = scene;
        }

        @Override // X.InterfaceC1262170iqC
        public final void LIZIZ(String className, int i, int i2, long j, int i3, long j2, C1262190iqE trace, int i4) {
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(trace, "trace");
            trace.LIZ(this.LIZ);
            try {
                String string = this.LIZ.LIZ.toString();
                Intrinsics.checkNotNullExpressionValue(string, "result.toString()");
                if (string.length() > 0) {
                    LIZJ(i, i2, i3, i4, j, j2, className, string);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.sw.t.collector.jav3", "oit", "org/json/JSONException", ProfileManager.VERSION);
            }
            C1262100iq5 c1262100iq5 = this.LIZ;
            c1262100iq5.LIZ.setLength(0);
            c1262100iq5.LIZJ = 0;
        }

        public final void LIZJ(int i, int i2, int i3, int i4, long j, long j2, String str, String str2) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("alloc_type", i4);
            jSONObject.put("alloc_class", str);
            jSONObject.put("alloc_count", i);
            jSONObject.put("alloc_size", i2);
            C1262160iqB c1262160iqB = this.LIZIZ;
            Intrinsics.checkNotNull(c1262160iqB);
            jSONObject.put("alloc_per_thousand", c1262160iqB.LIZIZ);
            C1262160iqB c1262160iqB2 = this.LIZIZ;
            Intrinsics.checkNotNull(c1262160iqB2);
            jSONObject.put("alloc_count_threshold", c1262160iqB2.LIZLLL);
            C1262160iqB c1262160iqB3 = this.LIZIZ;
            Intrinsics.checkNotNull(c1262160iqB3);
            jSONObject.put("alloc_size_threshold", c1262160iqB3.LJ);
            jSONObject.put("alloc_cost_ms", j);
            jSONObject.put("gc_cost_ms", j2);
            jSONObject.put("alloc_gc_count", i3);
            jSONObject.put("scene_duration", (int) (this.LIZLLL - this.LIZJ));
            jSONObject.put(Scene.SCENE_SERVICE, this.LJ);
            jSONObject.put("alloc_stack", str2);
            jSONObject.put("alloc_report_time", 0L);
            C1261850ipg.LIZJ.LIZ("prf_java_alloc_report_rig", jSONObject);
        }
    };
}
