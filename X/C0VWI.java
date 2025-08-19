package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.utils.DateUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VWI, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VWI {
    public final C0VWP LIZ;
    public final C0VWX LIZIZ;
    public final C0VW8 LIZJ;

    public static int LIZ(int i, long j) {
        return DateUtils.LIZIZ(j - (((i * 60) * 60) * 1000));
    }

    public C0VWI(C0VWP param, C0VWS c0vws) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = param;
        this.LIZIZ = c0vws;
        this.LIZJ = param.LIZJ;
    }

    public static boolean LIZIZ(C0VWB c0vwb, C0VWM c0vwm) {
        String strLIZIZ = c0vwb.LIZIZ();
        String strLIZ = c0vwb.LIZ();
        boolean z = false;
        if (strLIZIZ == null || strLIZIZ.length() == 0 || strLIZ == null || strLIZ.length() == 0) {
            return true;
        }
        long jLIZIZ = C0VLU.LIZIZ(strLIZIZ);
        long jLIZIZ2 = C0VLU.LIZIZ(strLIZ);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (1 + jLIZIZ <= jCurrentTimeMillis && jCurrentTimeMillis < jLIZIZ2) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("meetSingleTimeIntervalCondition, start is ");
        sb.append(jLIZIZ);
        sb.append(",end is ");
        sb.append(jLIZIZ2);
        sb.append(",now is ");
        sb.append(jCurrentTimeMillis);
        sb.append(",result is ");
        sb.append(z);
        AccountLog.LIZJ("AccountLoginGuidePlatformization", StringBuilderCache.release(sb));
        if (!z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c0vwm.LIZIZ);
            sb2.append("do not meet time interval condition,start: ");
            sb2.append(jLIZIZ);
            sb2.append(", end: ");
            sb2.append(jLIZIZ2);
            sb2.append(", now is ");
            sb2.append(jCurrentTimeMillis);
            sb2.append(',');
            c0vwm.LIZ(StringBuilderCache.release(sb2));
        }
        return z;
    }
}
