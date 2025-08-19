package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.common.monitor.event.BaseMonitorEvent;
import java.util.Map;

/* renamed from: X.0ZEV, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZEV implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BaseMonitorEvent<BaseMonitorEvent<Object>> a;

    public C0ZEV(BaseMonitorEvent<BaseMonitorEvent<Object>> baseMonitorEvent) {
        this.a = baseMonitorEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC320050CZs interfaceC320050CZs = (InterfaceC320050CZs) this.a.LJI.getValue();
        BaseMonitorEvent<BaseMonitorEvent<Object>> baseMonitorEvent = this.a;
        String str = baseMonitorEvent.LIZ;
        Map<String, Object> mapLIZ = baseMonitorEvent.LIZ();
        this.a.getClass();
        Map<String, Object> mapLIZJ = this.a.LIZJ();
        this.a.getClass();
        Map<String, Object> mapLIZIZ = this.a.LIZIZ();
        Map<String, Object> map = this.a.LJ;
        if (map != null) {
            mapLIZIZ.putAll(map);
        }
        interfaceC320050CZs.LIZ(str, mapLIZ, mapLIZJ, mapLIZIZ);
    }
}
