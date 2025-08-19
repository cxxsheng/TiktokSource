package X;

import android.os.SystemClock;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.14wJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20468414wJ {
    public static final AtomicLong LIZ;
    public static final AtomicLong LIZIZ;
    public static final SimpleDateFormat LIZJ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    public static long LIZ() {
        return LIZ.incrementAndGet();
    }

    static {
        long jElapsedRealtime = (((SystemClock.elapsedRealtime() / 1000) * 100) + new SecureRandom().nextInt(99)) * 100000;
        LIZ = new AtomicLong(jElapsedRealtime);
        LIZIZ = new AtomicLong(jElapsedRealtime);
    }
}
