package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.monitor.MonitorSceneWrapper;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitor;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0E2b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C362260E2b implements FpsMonitor {
    public final MonitorSceneWrapper LIZ;
    public final FpsTracer LIZIZ;
    public boolean LIZJ;

    @Override // com.bytedance.android.ec.core.monitor.fps.FpsMonitor
    public final void start() {
        this.LIZIZ.start();
    }

    @Override // com.bytedance.android.ec.core.monitor.fps.FpsMonitor
    public final void stop() {
        this.LIZIZ.stop();
    }

    @Override // com.bytedance.android.ec.core.monitor.fps.FpsMonitor
    public final void startRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0E2c
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        return;
                    }
                    C362260E2b c362260E2b = this.a;
                    if (c362260E2b.LIZJ) {
                        return;
                    }
                    c362260E2b.start();
                    this.a.LIZJ = true;
                    return;
                }
                this.a.stop();
                this.a.LIZJ = false;
            }
        });
    }

    public C362260E2b(MonitorSceneWrapper monitorSceneWrapper) {
        Intrinsics.checkNotNullParameter(monitorSceneWrapper, "monitorSceneWrapper");
        this.LIZ = monitorSceneWrapper;
        FpsTracer fpsTracer = new FpsTracer(monitorSceneWrapper.getSceneName());
        fpsTracer.setIFPSCallBack(new FpsTracer.IFPSCallBack() { // from class: X.0E2a
            @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
            public final void fpsCallBack(final double d) {
                String sceneName = this.LIZ.LIZ.getSceneName();
                final C362260E2b c362260E2b = this.LIZ;
                AsyncTaskKt.LIZ(new Runnable() { // from class: X.0E2Z
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        String strValueOf;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Django: ");
                        sb.append(c362260E2b.LIZ.getSceneName());
                        sb.append(" fps: ");
                        sb.append(d);
                        System.out.println((Object) StringBuilderCache.release(sb));
                        ECEventService eCEventService = ECEventService.INSTANCE;
                        String sceneName2 = c362260E2b.LIZ.getSceneName();
                        JSONObject jSONObject = new JSONObject();
                        double d2 = d;
                        C362260E2b c362260E2b2 = c362260E2b;
                        jSONObject.put("FPS", d2);
                        jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                        jSONObject.put("EVENT_FUNCTION_FEATURE", "TEMAI_MONITOR");
                        JSONObject jSONObject2 = c362260E2b2.LIZ.LIZIZ;
                        if (jSONObject2 != null) {
                            strValueOf = String.valueOf(jSONObject2);
                        } else {
                            strValueOf = "";
                        }
                        StringExtensionsKt.putJSONString(jSONObject, strValueOf);
                        eCEventService.logV3(sceneName2, jSONObject);
                    }
                }, sceneName);
            }
        });
        this.LIZIZ = fpsTracer;
    }
}
