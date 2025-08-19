package X;

import com.bytedance.android.live.livelink.api.multilink.monitor.LinkMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CLQ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CLQ {
    public volatile boolean LIZ;
    public volatile boolean LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;
    public volatile boolean LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initializing:");
        sb.append(this.LIZIZ);
        sb.append(", initialized:");
        sb.append(this.LIZ);
        sb.append(" , isEngineOn:");
        sb.append(this.LJ);
        sb.append(", isEngineStarting:");
        sb.append(this.LIZJ);
        sb.append(",isEngineStopping:");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        LIZIZ(source, false);
        this.LIZLLL = false;
        this.LIZJ = false;
    }

    public final void LIZIZ(String source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LJ = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEngineOn ");
        sb.append(z);
        sb.append(" source ");
        sb.append(source);
        LinkMonitor.LIZ("RtcClientState", "setIsEngineOn", StringBuilderCache.release(sb), null, null, false, 120);
    }
}
