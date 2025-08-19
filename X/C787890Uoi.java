package X;

import com.bytedance.android.ug.Log;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Uoi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787890Uoi {
    public static long LIZ() {
        long j = Keva.getRepo("jarvis.anr.crash").getLong("anr.time", 0L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAnrUploadTime: ");
        sb.append(j);
        Log.i("Jarvis.ANR", StringBuilderCache.release(sb));
        if (j == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fix-time: ");
            sb2.append(j);
            Log.i("Jarvis.ANR", StringBuilderCache.release(sb2));
            return System.currentTimeMillis();
        }
        Log.i("Jarvis.ANR", "reset-time to 0");
        Keva.getRepo("jarvis.anr.crash").storeLong("anr.time", 0L);
        return j;
    }
}
