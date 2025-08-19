package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.LoggerState;

/* renamed from: X.0UPM, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UPM {
    public LoggerState LIZ = LoggerState.RESET;
    public long LIZIZ;
    public long LIZJ;

    public final void LIZ() {
        LoggerState loggerState = this.LIZ;
        LoggerState loggerState2 = LoggerState.PAUSED;
        if (loggerState == loggerState2) {
            return;
        }
        this.LIZ = loggerState2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.LIZJ;
        if (1 <= j && j < jCurrentTimeMillis) {
            this.LIZIZ += jCurrentTimeMillis - j;
        }
    }
}
