package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.monitor.fps.FpsMonitor;
import com.bytedance.apm.trace.fps.FpsTracer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NdR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C602540NdR implements FpsMonitor {
    public final FpsTracer LIZ;

    @Override // com.bytedance.android.ec.core.monitor.fps.FpsMonitor
    public final void startRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }

    @Override // com.bytedance.android.ec.core.monitor.fps.FpsMonitor
    public final void start() {
        this.LIZ.start();
    }

    @Override // com.bytedance.android.ec.core.monitor.fps.FpsMonitor
    public final void stop() {
        this.LIZ.stop();
    }

    public C602540NdR(final Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        FpsTracer fpsTracer = new FpsTracer("ec_store_fps_preview", true);
        fpsTracer.setIFPSCallBack(new FpsTracer.IFPSCallBack() { // from class: X.0GzL
            @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
            public final void fpsCallBack(double d) {
                callback.invoke(Double.valueOf(d));
            }
        });
        this.LIZ = fpsTracer;
    }
}
