package X;

import android.os.Build;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

/* renamed from: X.13Ls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20038113Ls {
    public static LocalDateTime LIZ(long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            return LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault());
        }
        return null;
    }
}
