package X;

import com.bytedance.android.live.broadcast.monitor.AnchorPerformanceMonitor;
import com.bytedance.android.livesdk.config.LIVE_CORE_PERFORMANCE_CALLBACK_LOG;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ort, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C636980Ort {
    public static AnchorPerformanceMonitor LIZ(InterfaceC639450Ovs iLiveStream, LiveMode liveMode) {
        Intrinsics.checkNotNullParameter(iLiveStream, "iLiveStream");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        if (!LIVE_CORE_PERFORMANCE_CALLBACK_LOG.INSTANCE.getValue().getEnable()) {
            return null;
        }
        return new AnchorPerformanceMonitor(iLiveStream, liveMode);
    }
}
