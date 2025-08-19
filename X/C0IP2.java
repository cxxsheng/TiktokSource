package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import org.json.JSONObject;

/* renamed from: X.0IP2, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IP2 {
    public float LIZ = -1.0f;
    public float LIZIZ = -1.0f;
    public float LIZJ = -1.0f;
    public float LIZLLL = -1.0f;
    public int LJ = 1;

    public final float LIZIZ(int i) {
        if (this.LJ == 2) {
            if (i != 0) {
                if (i != 1) {
                    return -1.0f;
                }
                return this.LIZLLL;
            }
            return this.LIZJ;
        }
        if (i != 0) {
            if (i != 1) {
                return -1.0f;
            }
            return this.LIZIZ;
        }
        return this.LIZ;
    }

    public final void LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        if (!jSONObject.has("opening") && !jSONObject.has("ending")) {
            if (jSONObject.has("Ending") || jSONObject.has("Opening")) {
                this.LJ = 2;
                try {
                    this.LIZJ = (float) jSONObject.optDouble("Opening");
                    this.LIZLLL = (float) jSONObject.optDouble("Ending");
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.mo.vid121", "extfie1", "java/lang/Exception", ProfileManager.VERSION);
                    TTVideoEngineLog.d(e);
                    return;
                }
            }
            return;
        }
        this.LJ = 1;
        try {
            this.LIZ = (float) jSONObject.optDouble("opening");
            this.LIZIZ = (float) jSONObject.optDouble("ending");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.tt.mo.vid121", "extfie1", "java/lang/Exception", ProfileManager.VERSION);
            TTVideoEngineLog.d(e2);
        }
    }
}
