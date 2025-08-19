package X;

import android.os.SystemClock;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.ss.android.ugc.aweme.fps.FpsTracerUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONObject;

/* renamed from: X.0jWo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288590jWo {
    public final String LIZ;
    public final FpsTracer LIZIZ;
    public long LIZJ;
    public double LIZLLL;
    public JSONObject LJ;
    public long LJFF;

    public final void LIZ() {
        this.LJFF = SystemClock.uptimeMillis();
        FpsTracer fpsTracer = this.LIZIZ;
        if (fpsTracer != null) {
            fpsTracer.start();
        }
    }

    public final void LIZIZ() {
        this.LIZJ = SystemClock.uptimeMillis() - this.LJFF;
        FpsTracer fpsTracer = this.LIZIZ;
        if (fpsTracer != null) {
            fpsTracer.stop();
        }
        this.LJFF = 0L;
    }

    public C1288590jWo(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZJ = -1L;
        this.LIZLLL = -1.0d;
        FpsTracer fpsTracer = new FpsTracer(scene);
        this.LIZIZ = fpsTracer;
        fpsTracer.setDropFrameCallback(new FpsTracer.IDropFrameCallback() { // from class: X.0jWn
            @Override // com.bytedance.apm.trace.fps.FpsTracer.IDropFrameCallback
            public final void LIZ(JSONObject jSONObject) {
                boolean z;
                final JSONObject jSONObject2;
                this.LIZ.LJ = jSONObject;
                if (Random.Default.nextFloat() < 0.1f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    C1288590jWo c1288590jWo = this.LIZ;
                    final long j = c1288590jWo.LIZJ;
                    if (j > 0) {
                        final double d = c1288590jWo.LIZLLL;
                        if (d > 0.0d && (jSONObject2 = c1288590jWo.LJ) != null) {
                            final String str = c1288590jWo.LIZ;
                            final HashMap map = new HashMap();
                            C0H2B.LJI().post(new Runnable() { // from class: X.0jWK
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Lazy lazy = FpsTracerUtil.LIZ;
                                    String scene2 = str;
                                    double d2 = d;
                                    long j2 = j;
                                    JSONObject jSONObject3 = jSONObject2;
                                    HashMap<String, Object> extra = map;
                                    HashMap map2 = new HashMap();
                                    Intrinsics.checkNotNullParameter(scene2, "scene");
                                    Intrinsics.checkNotNullParameter(extra, "extra");
                                    FpsTracerUtil.LIZ(scene2, d2, j2, C1263420isD.LIZ(), C1263420isD.LIZIZ(), jSONObject3, extra, map2, 0L, null);
                                }
                            });
                            C1288590jWo c1288590jWo2 = this.LIZ;
                            c1288590jWo2.LIZJ = -1L;
                            c1288590jWo2.LIZLLL = -1.0d;
                            c1288590jWo2.LJ = null;
                            return;
                        }
                    }
                }
                C1288590jWo c1288590jWo3 = this.LIZ;
                c1288590jWo3.LIZJ = -1L;
                c1288590jWo3.LIZLLL = -1.0d;
                c1288590jWo3.LJ = null;
            }
        });
        fpsTracer.setIFPSCallBack(new FpsTracer.IFPSCallBack() { // from class: X.0jWp
            @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
            public final void fpsCallBack(double d) {
                this.LIZ.LIZLLL = d;
            }
        });
    }
}
