package X;

import com.bytedance.android.live.broadcast.api.monitor.game.CoreLinkTrace;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0nkR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final /* synthetic */ class C1450800nkR implements InterfaceC1448240ngJ {
    @Override // X.InterfaceC1448240ngJ
    public final void pJ(int i, boolean z, int i2, Throwable th) {
        int i3 = C1450730nkK.x1;
        if (z) {
            LiveMode liveMode = LiveMode.SCREEN_RECORD;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("code:");
            sb.append(i2);
            CoreLinkTrace.LJIIJ("game_broadcast_core_trace_close_room_state", StringBuilderCache.release(sb), liveMode);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("status:");
        sb2.append(i);
        sb2.append(",isFinish:");
        sb2.append(z);
        sb2.append(",errorCode");
        ALogger.e("BgBroadcastFragment", StringBuilderCache.release(sb2));
    }
}
