package X;

import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nkz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451140nkz implements C07VH, InterfaceC1450970nki {
    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        ALogger.i("BroadcastGlobalOnlyScope", "GlobalBroadcastOnlyMonitorService onStart");
    }

    @Override // X.InterfaceC1450970nki
    public final void LIZ(LiveMode liveMode, String tag) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(tag, "tag");
        LiveBroadcastBaseMonitor.LIZIZ(liveMode, tag, false);
    }
}
