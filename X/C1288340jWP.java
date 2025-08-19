package X;

import com.bytedance.apm.trace.fps.FpsTracer;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* renamed from: X.0jWP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1288340jWP implements InterfaceC1287800jVX, FpsTracer.IFPSCallBack, FpsTracer.IDropFrameCallback {
    public volatile InterfaceC1288380jWT LIZ;
    public volatile InterfaceC1288390jWU LIZIZ;
    public volatile AtomicInteger LIZJ = new AtomicInteger(0);
    public volatile long LIZLLL;
    public volatile long LJ;
    public volatile JSONObject LJFF;
    public volatile double LJI;

    @Override // com.bytedance.apm.trace.fps.FpsTracer.IDropFrameCallback
    public final void LIZ(JSONObject jSONObject) {
        this.LJFF = jSONObject;
        if (this.LIZJ.incrementAndGet() == 2 && this.LIZ != null) {
            this.LIZ.LIZ(this.LJI, this.LJFF);
        }
    }

    @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
    public final void fpsCallBack(double d) {
        this.LJI = d;
        if (this.LIZJ.incrementAndGet() == 2 && this.LIZ != null) {
            this.LIZ.LIZ(this.LJI, this.LJFF);
        }
    }

    @Override // X.InterfaceC1287800jVX
    public final void LIZIZ(int i, long j) {
        if (this.LIZIZ != null) {
            this.LIZIZ.LIZIZ(i, j, this.LJ - this.LIZLLL);
        }
    }
}
