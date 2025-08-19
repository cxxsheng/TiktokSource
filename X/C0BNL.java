package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0BNL, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BNL {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(long j) {
        String strValueOf;
        String strValueOf2;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long minutes = timeUnit.toMinutes(j);
        long seconds = timeUnit.toSeconds(j) % 60;
        if (minutes < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(minutes);
            strValueOf = StringBuilderCache.release(sb);
        } else {
            strValueOf = String.valueOf(minutes);
        }
        if (seconds < 10) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('0');
            sb2.append(seconds);
            strValueOf2 = StringBuilderCache.release(sb2);
        } else {
            strValueOf2 = String.valueOf(seconds);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strValueOf);
        sb3.append(':');
        sb3.append(strValueOf2);
        return StringBuilderCache.release(sb3);
    }
}
