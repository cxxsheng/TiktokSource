package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eme, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106210eme {
    public static boolean LIZ = true;

    public static long LIZ() {
        long j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (LIZ) {
            TimeManager timeManager = TimeManager.INSTANCE;
            timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            long currentTime = timeManager.getCurrentTime();
            if (currentTime < 1609430400000L) {
                j = jCurrentTimeMillis;
            } else {
                j = currentTime;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ServerTimeUtil currentTimeMillis serverTime = ");
            sb.append(currentTime);
            sb.append(" localTime = ");
            sb.append(jCurrentTimeMillis);
            String message = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(message, "message");
            ALog.d("LogTeenContentIntro", message);
            jCurrentTimeMillis = j;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("currentTime = ");
        sb2.append(jCurrentTimeMillis);
        String message2 = StringBuilderCache.release(sb2);
        Intrinsics.checkNotNullParameter(message2, "message");
        ALog.d("LogTeenContentIntro", message2);
        return jCurrentTimeMillis;
    }
}
