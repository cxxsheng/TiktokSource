package X;

import android.os.SystemClock;
import com.google.common.base.Ticker;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1G9M, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G9M extends Ticker {
    public static final C1G9M LIZ = new C1G9M();

    @Override // com.google.common.base.Ticker
    public final long read() {
        return TimeUnit.MILLISECONDS.toNanos(SystemClock.uptimeMillis());
    }
}
