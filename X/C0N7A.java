package X;

import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.monitor.HybridMonitorSceneWrapper;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0N7A, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N7A extends C0N7D {
    public final HybridMonitorSceneWrapper LIZJ;
    public final FpsTracer LIZLLL;

    static {
        new Object() { // from class: X.0N7C
        };
    }

    public C0N7A(HybridMonitorSceneWrapper monitorSceneWrapper) {
        Intrinsics.checkNotNullParameter(monitorSceneWrapper, "monitorSceneWrapper");
        this.LIZJ = monitorSceneWrapper;
        FpsTracer fpsTracer = new FpsTracer(monitorSceneWrapper.LIZ);
        fpsTracer.setIFPSCallBack(new FpsTracer.IFPSCallBack() { // from class: X.0N4z
            @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
            public final void fpsCallBack(final double d) {
                ECHybrid.INSTANCE.getClass();
                ExecutorService executorServiceLIZIZ = ECHybrid.LIZIZ();
                final C0N7A c0n7a = this.LIZ;
                executorServiceLIZIZ.submit(new Runnable() { // from class: X.0N4y
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        C0N50 iHybridHostEventService;
                        Map<String, String> mapInvoke;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Django: scene fps: ");
                        sb.append(d);
                        System.out.println((Object) StringBuilderCache.release(sb));
                        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                        if (iHybridHostServiceObtainECHostService != null && (iHybridHostEventService = iHybridHostServiceObtainECHostService.getIHybridHostEventService()) != null) {
                            String str = c0n7a.LIZJ.LIZ;
                            JSONObject jSONObject = new JSONObject();
                            double d2 = d;
                            C0N7A c0n7a2 = c0n7a;
                            jSONObject.putOpt("FPS", Double.valueOf(d2));
                            jSONObject.putOpt("EVENT_ORIGIN_FEATURE", "TEMAI");
                            jSONObject.putOpt("EVENT_FUNCTION_FEATURE", "TEMAI_MONITOR");
                            ECHybridGsonUtilKt.LIZ(jSONObject, String.valueOf(c0n7a2.LIZJ.LIZIZ));
                            Function0<Map<String, String>> function0 = c0n7a2.LIZJ.LIZJ;
                            if (function0 != null && (mapInvoke = function0.invoke()) != null) {
                                for (Map.Entry<String, String> entry : mapInvoke.entrySet()) {
                                    jSONObject.putOpt(entry.getKey(), entry.getValue());
                                }
                            }
                            jSONObject.put("scroll_offset", c0n7a2.LIZIZ);
                            iHybridHostEventService.logV3(str, jSONObject);
                        }
                    }
                });
            }
        });
        this.LIZLLL = fpsTracer;
    }
}
