package X;

import android.os.SystemClock;
import com.bytedance.android.xr.business.manager.xr.ChannelType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xSY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1824110xSY {
    public long LIZ;
    public long LIZIZ;

    public final void LIZ() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZIZ;
        this.LIZIZ = 0L;
        this.LIZ = jElapsedRealtime;
    }

    public AbstractC1824110xSY(ChannelType type, String uid) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(uid, "uid");
    }
}
