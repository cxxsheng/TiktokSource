package X;

import android.os.SystemClock;
import com.bytedance.im.core.model.Message;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0uaB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713520uaB implements InterfaceC1720030ukg {
    public Message LIZ;
    public long LIZIZ = -1;
    public long LIZJ = -1;
    public boolean LIZLLL;

    @Override // X.InterfaceC1720030ukg
    public final Message getMessage() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1720030ukg
    public final long LIZ() {
        if (!this.LIZLLL) {
            this.LIZJ = Math.max(this.LIZJ, SystemClock.elapsedRealtime() - this.LIZIZ);
        }
        return RangesKt___RangesKt.coerceAtLeast(this.LIZJ, 0L);
    }
}
