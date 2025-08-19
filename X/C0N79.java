package X;

import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0N79, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N79 {
    public final C0N72 LIZ;
    public final C0N7B LIZIZ;
    public final FpsTracer LIZJ;
    public boolean LIZLLL;

    public C0N79(C0N72 monitorSceneWrapper) {
        Intrinsics.checkNotNullParameter(monitorSceneWrapper, "monitorSceneWrapper");
        this.LIZ = monitorSceneWrapper;
        this.LIZIZ = new C0N7B();
        FpsTracer fpsTracer = new FpsTracer(monitorSceneWrapper.LIZ);
        fpsTracer.setIFPSCallBack(new FpsTracer.IFPSCallBack() { // from class: X.0N77
            @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
            public final void fpsCallBack(final double d) {
                try {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(this.LIZ.LIZIZ.LJ);
                    final String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                    if (str == null) {
                        str = "";
                    }
                    ECHybrid.INSTANCE.getClass();
                    ExecutorService executorServiceLIZIZ = ECHybrid.LIZIZ();
                    final C0N79 c0n79 = this.LIZ;
                    executorServiceLIZIZ.submit(new Runnable() { // from class: X.0N76
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            C0N50 iHybridHostEventService;
                            String strValueOf;
                            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                            if (iHybridHostServiceObtainECHostService != null && (iHybridHostEventService = iHybridHostServiceObtainECHostService.getIHybridHostEventService()) != null) {
                                String str2 = c0n79.LIZ.LIZ;
                                JSONObject jSONObject = new JSONObject();
                                double d2 = d;
                                C0N79 c0n792 = c0n79;
                                String str3 = str;
                                jSONObject.putOpt("FPS", Double.valueOf(d2));
                                jSONObject.putOpt("EVENT_ORIGIN_FEATURE", "TEMAI");
                                jSONObject.putOpt("EVENT_FUNCTION_FEATURE", "TEMAI_MONITOR");
                                JSONObject jSONObject2 = c0n792.LIZ.LIZIZ;
                                if (jSONObject2 != null) {
                                    strValueOf = String.valueOf(jSONObject2);
                                } else {
                                    strValueOf = "";
                                }
                                if ((!StringsKt__StringsKt.isBlank(strValueOf)) && !StringsKt__StringsJVMKt.equals(strValueOf, "null", true) && 1 != 0 && strValueOf != null) {
                                    try {
                                        if (StringUtilKt.isNotNullOrEmpty(strValueOf)) {
                                            JSONObject jSONObject3 = new JSONObject(strValueOf);
                                            Iterator<String> itKeys = jSONObject3.keys();
                                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                                            while (itKeys.hasNext()) {
                                                String next = itKeys.next();
                                                jSONObject.put(next, jSONObject3.opt(next));
                                            }
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.mul.ext1.put", "tjsonobornu", "java/lang/Exception", ProfileManager.VERSION);
                                        EnsureManager.ensureNotReachHere(e, "json_format_error");
                                    }
                                }
                                C592500N5p c592500N5p = c0n792.LIZ.LIZJ;
                                if (c592500N5p != null) {
                                    jSONObject.putOpt("start_tab", c592500N5p.dl1(c0n792.LIZIZ.LIZ));
                                    jSONObject.putOpt("stop_tab", c592500N5p.dl1(c0n792.LIZIZ.LIZJ));
                                    jSONObject.putOpt("load_page", str3);
                                }
                                iHybridHostEventService.logV3(str2, jSONObject);
                            }
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.mul.op.RealFpsMonitor$fpsTracer$1$1", "fpsCallBack", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("RealFpsMonitor ");
                    sb.append(e.getMessage());
                    EnsureManager.ensureNotReachHere(e, StringBuilderCache.release(sb));
                }
            }
        });
        this.LIZJ = fpsTracer;
    }
}
