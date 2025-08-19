package X;

import com.bytedance.android.live.core.monitor.trace.base.TraceMonitorConfig;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.livesdk.monitor.trace.TraceEventSenderImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Caa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237211Caa extends C2237081CaN {
    public final C2237221Cab LIZ;
    public final TraceEventSenderImpl LIZIZ;

    @Override // X.InterfaceC2237251Cae
    public final C2237221Cab LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2237251Cae
    public final TraceEventSenderImpl LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2237251Cae
    public final TraceMonitorConfig getConfig() {
        TraceMonitorConfig value = LiveInfraSettingKeys.LIVE_TRACE_MONITOR_CONFIG.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    public C2237211Caa() {
        TraceEventSenderImpl traceEventSenderImpl = new TraceEventSenderImpl();
        this.LIZ = new C2237221Cab();
        this.LIZIZ = traceEventSenderImpl;
    }
}
