package X;

import Y.ARunnableS175S0200000_44;
import com.bytedance.android.ad.sdk.api.thread.IAdThreadExecutorDepend;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.apm.trace.fps.FpsTracer;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* renamed from: X.18g5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21387018g5 implements InterfaceC21459918rq, FpsTracer.IFPSCallBack, FpsTracer.IDropFrameCallback {
    public final String LIZ;
    public final C1248880iUl LIZIZ;
    public final FpsTracer LIZJ;
    public volatile boolean LIZLLL;
    public long LJ;
    public long LJFF;
    public double LJI;

    @Override // X.InterfaceC21459918rq
    public final void start() {
        if (!this.LIZLLL) {
            this.LIZLLL = true;
            this.LJ = System.currentTimeMillis();
            this.LJFF = 0L;
            this.LIZJ.start();
        }
    }

    @Override // X.InterfaceC21459918rq
    public final void stop() {
        if (this.LIZLLL) {
            this.LIZLLL = false;
            this.LJFF = System.currentTimeMillis() - this.LJ;
            this.LIZJ.stop();
        }
    }

    @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
    public final void fpsCallBack(double d) {
        this.LJI = d;
    }

    @Override // com.bytedance.apm.trace.fps.FpsTracer.IDropFrameCallback
    public final void LIZ(JSONObject jSONObject) {
        ExecutorService normalThreadExecutor;
        IAdThreadExecutorDepend iAdThreadExecutorDepend = (IAdThreadExecutorDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdThreadExecutorDepend.class));
        if (iAdThreadExecutorDepend != null && (normalThreadExecutor = iAdThreadExecutorDepend.getNormalThreadExecutor()) != null) {
            normalThreadExecutor.submit(new ARunnableS175S0200000_44(this, jSONObject, 35));
        }
    }

    public C21387018g5(boolean z, C1248880iUl fpsDropFrameConfig) {
        Intrinsics.checkNotNullParameter(fpsDropFrameConfig, "fpsDropFrameConfig");
        this.LIZ = "bdar_video";
        this.LIZIZ = fpsDropFrameConfig;
        FpsTracer fpsTracer = new FpsTracer("bdar_video", true);
        this.LIZJ = fpsTracer;
        fpsTracer.setIFPSCallBack(this);
        fpsTracer.setDropFrameCallback(this);
    }
}
