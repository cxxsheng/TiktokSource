package X;

import Y.ACallableS418S0100000_31;
import bolts.Task;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qFE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1546770qFE implements FpsTracer.IFPSCallBack, FpsTracer.IDropFrameCallback {
    public long LIZ = -1;
    public double LIZIZ = -1.0d;
    public JSONObject LIZJ;
    public C1224980hsD LIZLLL;
    public Scenes LJ;
    public String LJFF;
    public JSONObject LJI;
    public JSONObject LJII;

    @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
    public final void fpsCallBack(double d) {
        this.LIZIZ = d;
    }

    @Override // com.bytedance.apm.trace.fps.FpsTracer.IDropFrameCallback
    public final void LIZ(JSONObject jSONObject) {
        Object objOpt;
        Object objOpt2;
        this.LIZJ = jSONObject;
        JSONObject jSONObject2 = this.LJI;
        if (jSONObject2 != null) {
            objOpt = jSONObject2.opt("stage");
        } else {
            objOpt = null;
        }
        JSONObject jSONObject3 = this.LJII;
        if (jSONObject3 != null) {
            objOpt2 = jSONObject3.opt("stage");
        } else {
            objOpt2 = null;
        }
        if (objOpt != null && objOpt2 != null && Intrinsics.areEqual(objOpt, objOpt2) && this.LIZ >= 0) {
            double d = this.LIZIZ;
            if (d >= 0.0d && d <= C1289940jYz.LIZIZ && this.LIZJ != null) {
                Task.callInBackground(new ACallableS418S0100000_31(this, 26));
                return;
            }
        }
        BulletLogger.INSTANCE.printLog("FluencyMonitor-mergeAndReport,stage is wrong and didn't report", LogLevel.I, "");
        this.LIZ = -1L;
        this.LIZIZ = -1.0d;
        this.LIZJ = null;
        this.LJI = null;
        this.LJII = null;
    }
}
