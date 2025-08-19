package X;

import android.os.SystemClock;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* renamed from: X.0GYD, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GYD {
    public Job LIZ;
    public final long LIZIZ;
    public long LIZJ;
    public List<String> LIZLLL;

    public C0GYD(String creationId) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = null;
        this.LIZIZ = jUptimeMillis;
        this.LIZJ = -1L;
    }
}
