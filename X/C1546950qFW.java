package X;

import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.sdk.xbridge.cn.runtime.thread.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qFW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1546950qFW {
    public final C1546770qFE LIZ = new C1546770qFE();
    public final FpsTracer LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public boolean LJ;

    public C1546950qFW() {
        FpsTracer fpsTracer = new FpsTracer("bullet_fluency_tracer");
        this.LIZIZ = fpsTracer;
        fpsTracer.setIFPSCallBack(new FpsTracer.IFPSCallBack() { // from class: X.0qFX
            @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
            public final void fpsCallBack(double d) {
                this.LIZ.LIZ.LIZIZ = d;
            }
        });
        fpsTracer.setDropFrameCallback(new FpsTracer.IDropFrameCallback() { // from class: X.0qFV
            @Override // com.bytedance.apm.trace.fps.FpsTracer.IDropFrameCallback
            public final void LIZ(JSONObject jSONObject) {
                this.LIZ.LIZ.LIZ(jSONObject);
            }
        });
    }

    public final void LIZ(JSONObject extraCategory) {
        Intrinsics.checkNotNullParameter(extraCategory, "extraCategory");
        if (this.LIZJ) {
            return;
        }
        C1546770qFE c1546770qFE = this.LIZ;
        c1546770qFE.getClass();
        c1546770qFE.LJI = extraCategory;
        this.LIZLLL = SystemClock.uptimeMillis();
        this.LIZIZ.start();
        this.LIZJ = true;
    }

    public final void LIZIZ(final JSONObject extraCategory) {
        Intrinsics.checkNotNullParameter(extraCategory, "extraCategory");
        if (!this.LIZJ) {
            return;
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            ThreadUtils.LIZ().post(new Runnable() { // from class: X.0qFY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ(extraCategory);
                }
            });
        } else {
            LIZJ(extraCategory);
        }
    }

    public final void LIZJ(JSONObject extraCategory) {
        C1546770qFE c1546770qFE = this.LIZ;
        c1546770qFE.getClass();
        Intrinsics.checkNotNullParameter(extraCategory, "extraCategory");
        c1546770qFE.LJII = extraCategory;
        this.LIZ.LIZ = SystemClock.uptimeMillis() - this.LIZLLL;
        this.LIZIZ.stop();
        this.LIZJ = false;
        this.LIZLLL = 0L;
    }
}
